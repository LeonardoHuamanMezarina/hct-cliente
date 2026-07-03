package hct.huaman.leonardo.rest;


import hct.huaman.leonardo.model.Cliente;
import hct.huaman.leonardo.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@CrossOrigin("*")
@RequestMapping("/v1/api/cliente")
@RequiredArgsConstructor
public class ClienteRest {

    private final ClienteService clienteService;

    @GetMapping
    public Flux<Cliente> getAll() {
        return clienteService.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Cliente> getById(@PathVariable Long id){
        return clienteService.findById(id);
    }

    @PostMapping
    public Mono<Cliente> create(@RequestBody Cliente cliente){
        return clienteService.save(cliente);
    }

    @PutMapping("/{id}")
    public Mono<Cliente> update(@PathVariable Long id, @RequestBody Cliente cliente){
        return clienteService.update(id, cliente);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id){
        return clienteService.deleteById(id);
    }

    @PutMapping("/restore/{id}")
    public Mono<Cliente> restore(@PathVariable Long id){
        return clienteService.restoreById(id);
    }

}
