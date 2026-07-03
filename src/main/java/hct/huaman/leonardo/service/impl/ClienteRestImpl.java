package hct.huaman.leonardo.service.impl;


import hct.huaman.leonardo.model.Cliente;
import hct.huaman.leonardo.repository.ClienteRepository;
import hct.huaman.leonardo.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static reactor.netty.http.HttpConnectionLiveness.log;

@Service
@RequiredArgsConstructor
public class ClienteRestImpl implements ClienteService {

    private final ClienteRepository clienteRepository;


    @Override
    public Flux<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    @Override
    public Mono<Cliente> findById(Long id) {
        return clienteRepository.findById(id);
    }

    @Override
    public Mono<Cliente> save(Cliente cliente) {
        if (cliente.getEstado() == null) {
            cliente.setEstado(true);
        }
        return clienteRepository.save(cliente)
                .doOnNext(saved -> log.info("Registrar: Estudiante registrado con éxito: {}", saved));
    }

    @Override
    public Mono<Cliente> update(Long id, Cliente cliente) {
        return clienteRepository.findById(id).flatMap(
                existing -> {
                    existing.setId(cliente.getId());
                    existing.setDni(cliente.getDni());
                    existing.setNombres(cliente.getNombres());
                    existing.setApellidos(cliente.getApellidos());
                    existing.setCelular(cliente.getCelular());
                    existing.setCorreo(cliente.getCorreo());
                    existing.setLicencia(cliente.getLicencia());
                    return clienteRepository.save(existing);
                }
        );
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return clienteRepository.findById(id).flatMap(
                cliente -> {
                    cliente.setEstado(false);

                    return clienteRepository.save(cliente);
                }
        )
                .then();
    }

    @Override
    public Mono<Cliente> restoreById(Long id) {
        return clienteRepository.findById(id).flatMap(
                cliente -> {
                    cliente.setEstado(true);
                    return clienteRepository.save(cliente);
                }
        );
    }
}
