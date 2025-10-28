package com.cars.cars.service;

import com.cars.cars.dto.MarcaDTO;
import com.cars.cars.dto.CriarCarsRequest;
import com.cars.cars.dto.EditarCarsRequest;
import com.cars.cars.entity.Cars;
import com.cars.cars.repository.CarsRepository;
import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Classe responsável por toda lógica de negócios
 * Esta classe que deve acessar o banco de dados via Repository
 */
@Service
public class CarsService {

    private final CarsRepository carsRepository;

    public CarsService(CarsRepository carsRepository) {
        this.carsRepository = carsRepository;
    }

    public List<Cars> findAll() {
        return carsRepository.findAll();
    }

    public void adicionarCars(){
        var carro = new Cars();
        carro.setMarca("Ford");
        carro.setModelo("Mustang");
        carro.setAno(2023);
        carro.setCor("Vermelho");
        carro.setPlaca("ABC1D234");
        carro.setPreco(350000.00);
        carro.setTipoCombustivel("Gasolina");
        carro.setFotoUrl("https://live.dealer-asset.co/images/br1001/news/ford-brasil-noticia-mustang-gt-lancamento-lote-esgotado-260324.jpg?s=1024");
        carsRepository.save(carro);

        carro = new Cars();
        carro.setMarca("Toyota");
        carro.setModelo("Corolla");
        carro.setAno(2024);
        carro.setCor("Prata");
        carro.setPlaca("EFG5H678");
        carro.setPreco(150000.00);
        carro.setTipoCombustivel("Flex");
        carro.setFotoUrl("https://revistacarro.com.br/wp-content/uploads/2019/12/Toyota-Corolla-XEi_4.jpg");
        carsRepository.save(carro);

        carro = new Cars();
        carro.setMarca("Volkswagen");
        carro.setModelo("Golf GTI");
        carro.setAno(2023);
        carro.setCor("Preto");
        carro.setPlaca("IJK9L012");
        carro.setPreco(220000.00);
        carro.setTipoCombustivel("Gasolina");
        carro.setFotoUrl("https://cdn.motor1.com/images/mgl/XxZyk/s1/manhart-vw-golf-gti-290.webp");
        carsRepository.save(carro);

        carro = new Cars();
        carro.setMarca("Fiat");
        carro.setModelo("Uno");
        carro.setAno(2022);
        carro.setCor("Branco");
        carro.setPlaca("MNO3P456");
        carro.setPreco(45000.00);
        carro.setTipoCombustivel("Flex");
        carro.setFotoUrl("https://s2-autoesporte.glbimg.com/q_0g1-sZz3HIehziJkjI_4mFSQU=/0x0:620x400/984x0/smart/filters:strip_icc()/i.s3.glbimg.com/v1/AUTH_cf9d035bf26b4646b105bd958f32089d/internal_photos/bs/2020/4/m/PHopS0QmaYCyGjznjqMg/2018-06-14-fiat-uno-1.jpg");
        carsRepository.save(carro);

        carro = new Cars();
        carro.setMarca("Chevrolet");
        carro.setModelo("Onix");
        carro.setAno(2024);
        carro.setCor("Azul");
        carro.setPlaca("QRS7T890");
        carro.setPreco(80000.00);
        carro.setTipoCombustivel("Flex");
        carro.setFotoUrl("https://www.autossegredos.com.br/wp-content/webp-express/webp-images/uploads/2019/06/chevrolet-onix-sedan-2020-1.jpg.webp");
        carsRepository.save(carro);

        carro = new Cars();
        carro.setMarca("BMW");
        carro.setModelo("X1");
        carro.setAno(2023);
        carro.setCor("Cinza");
        carro.setPlaca("UVW1X234");
        carro.setPreco(280000.00);
        carro.setTipoCombustivel("Gasolina");
        carro.setFotoUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTGZMtjMNYaL5EQsEWyHZkJdIlSWOb9vFVpig&s");
        carsRepository.save(carro);

        carro = new Cars();
        carro.setMarca("Tesla");
        carro.setModelo("Model 3");
        carro.setAno(2024);
        carro.setCor("Branco");
        carro.setPlaca("YZA5B678");
        carro.setPreco(420000.00);
        carro.setTipoCombustivel("Elétrico");
        carro.setFotoUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSZSCD1ZqHE9nFUVUYWUjiQRDTGBuHJDWQWCQ&s");
        carsRepository.save(carro);
    }

    public void deletarTudo(){
        carsRepository.deleteAll();
    }

    /**
     * Consulta todos os carros e escolhe um aleatoriamente
     * Caso não possuir carros cadastrados, ele retorna um Optional.empty()
     * @return
     */
    public Optional<Cars> obterUmCarsAleatoriamente() {
        var lista = findAll();
        if(lista.isEmpty()){ return Optional.empty();}
        return Optional.ofNullable(lista.get((int) (Math.random() * lista.size())));
    }

    public List<MarcaDTO> obterTodosAgrupadosPorMarca(){
        var lista = new ArrayList<MarcaDTO>();
        var marcas = carsRepository.findAllMarcas();

        for(var marca : marcas){
            var carros = carsRepository.findByMarcaOrderByModelo(marca);
            lista.add(new MarcaDTO(marca, carros));
        }
        return lista;
    }

    public Cars criar(CriarCarsRequest request) {
        StringBuilder builder = new StringBuilder();
        if(Strings.isBlank(request.marca())){
            builder.append("Favor informar a marca.").append("\n");
        }
        if(Strings.isBlank(request.modelo())){
            builder.append("Favor informar o modelo.").append("\n");
        }
        if(request.ano() == null || request.ano() < 1900 || request.ano() > 2030){
            builder.append("Favor informar um ano válido (1900-2030).").append("\n");
        }
        if(Strings.isBlank(request.cor())){
            builder.append("Favor informar a cor.").append("\n");
        }
        if(Strings.isBlank(request.placa())){
            builder.append("Favor informar a placa.").append("\n");
        }
        if(request.preco() == null || request.preco() <= 0){
            builder.append("Favor informar um preço válido.").append("\n");
        }
        if(Strings.isBlank(request.tipoCombustivel())){
            builder.append("Favor informar o tipo de combustível.").append("\n");
        }

        if (!builder.isEmpty()){
            throw new RuntimeException(builder.toString());
        }

        var carro = new Cars();
        carro.setMarca(request.marca());
        carro.setModelo(request.modelo());
        carro.setAno(request.ano());
        carro.setCor(request.cor());
        carro.setPlaca(request.placa());
        carro.setPreco(request.preco());
        carro.setTipoCombustivel(request.tipoCombustivel());
        carro.setFotoUrl(request.fotoUrl());
        return carsRepository.save(carro);
    }

    public Optional<Cars> obterPeloId(Long id) {
        return carsRepository.findById(id);
    }

    public Cars editar(EditarCarsRequest request) {
        StringBuilder builder = new StringBuilder();
        if(Strings.isBlank(request.marca())){
            builder.append("Favor informar a marca.").append("\n");
        }
        if(Strings.isBlank(request.modelo())){
            builder.append("Favor informar o modelo.").append("\n");
        }
        if(request.ano() == null || request.ano() < 1900 || request.ano() > 2030){
            builder.append("Favor informar um ano válido (1900-2030).").append("\n");
        }
        if(Strings.isBlank(request.cor())){
            builder.append("Favor informar a cor.").append("\n");
        }
        if(Strings.isBlank(request.placa())){
            builder.append("Favor informar a placa.").append("\n");
        }
        if(request.preco() == null || request.preco() <= 0){
            builder.append("Favor informar um preço válido.").append("\n");
        }
        if(Strings.isBlank(request.tipoCombustivel())){
            builder.append("Favor informar o tipo de combustível.").append("\n");
        }

        if (!builder.isEmpty()){
            throw new RuntimeException(builder.toString());
        }

        var old = carsRepository.findById(request.id()).orElseThrow();
        old.setMarca(request.marca());
        old.setModelo(request.modelo());
        old.setAno(request.ano());
        old.setCor(request.cor());
        old.setPlaca(request.placa());
        old.setPreco(request.preco());
        old.setTipoCombustivel(request.tipoCombustivel());
        old.setFotoUrl(request.fotoUrl());
        return carsRepository.save(old);
    }

    public void deletarPeloId(Long id) {
        carsRepository.deleteById(id);
    }

    // Métodos adicionais úteis
    public List<Cars> buscarPorMarca(String marca) {
        return carsRepository.findByMarcaOrderByModelo(marca);
    }

    public List<Cars> buscarPorAno(Integer ano) {
        return carsRepository.findByAnoOrderByMarcaAscModeloAsc(ano);
    }

    public List<Cars> buscarPorFaixaDePreco(Double precoMin, Double precoMax) {
        return carsRepository.findByPrecoBetween(precoMin, precoMax);
    }
}