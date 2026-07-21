package estudos.udemy.produtosapi.controller;

import estudos.udemy.produtosapi.model.Produto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("produtos")
public class ProdutosController {

    @PostMapping
    public Produto salvar(@RequestBody Produto produto){
        System.out.println("Produtos recebidos: " + produto);
        return produto;
    }
}
