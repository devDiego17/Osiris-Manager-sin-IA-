package com.osirisManager.backend.client;
import org.springframework.stereotype.Service;
import java.util.List;


    @Service
    public class ClientService{

        private final ClientRepository clientRepository;

        public ClientService(ClientRepository clientRepository) {
            this.clientRepository = clientRepository;
        }

        public Client create(Client client){
            return clientRepository.save(client);
        }
        public List<Client> findAll(){
            return clientRepository.findAll();
        }

    }

