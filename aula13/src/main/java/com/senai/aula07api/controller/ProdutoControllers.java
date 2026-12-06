package com.senai.aula07api.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import com.senai.aula07api.models.Produto;
import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/produtos")
public class ProdutoControllers {
    private final List<Produto> produtos = new ArrayList<>();
    public ProdutoControllers(){
        produtos.add(new Produto(1,"Notebook",3500,1));
        produtos.add(new Produto(2,"Mouse",100,1));
        produtos.add(new Produto(3,"Teclado",250,1));
    }
    @GetMapping public List<Produto> listarProdutos(){return produtos;}
    @GetMapping("/{id}") public Produto buscarProduto(@PathVariable int id){
        return produtos.stream().filter(p->p.getId()==id).findFirst().orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    @PostMapping public Produto cadastrarProduto(@RequestBody Produto produto){
        if(produtos.stream().anyMatch(p->p.getId()==produto.getId())) throw new ResponseStatusException(HttpStatus.CONFLICT,"ID existente");
        produtos.add(produto); return produto;
    }
    @PutMapping("/{id}") public Produto atualizarProduto(@PathVariable int id,@RequestBody Produto atualizado){
        Produto p=buscarProduto(id); p.setNome(atualizado.getNome()); p.setPreco(atualizado.getPreco()); p.setQuantidade(atualizado.getQuantidade()); return p;
    }
    @DeleteMapping("/{id}") public String excluirProduto(@PathVariable int id){
        produtos.remove(buscarProduto(id)); return "Produto removido com sucesso";
    }
}
