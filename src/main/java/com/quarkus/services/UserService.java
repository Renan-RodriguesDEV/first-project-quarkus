package com.quarkus.services;

import java.util.List;

import com.quarkus.entities.User;
import com.quarkus.repositories.UserRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped // anotação para que o Quarkus possa gerenciar a instância do serviço
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User fetchOne(Long id) {
        return userRepository.findById(id);
    }

    public List<User> fetchAll() {
        return userRepository.findAll().list();
    }

    @Transactional // garantir que a operação de persistência seja realizada dentro de uma
                   // transação
    // basicamente faz o getTransaction().begin() e getTransaction().commit() para
    // você, dps dá o close() na conexão ou roolback() em caso de erro
    public User save(User user) {
        userRepository.persist(user);
        return user;
    }

    @Transactional // garantir que a operação de exclusão seja realizada dentro de uma transação
    public void delete(Long id) {
        User user = this.fetchOne(id);
        if (user == null) {
            return;
        }
        userRepository.delete(user);
    }

    @Transactional // garantir que a operação de atualização seja realizada dentro de uma transação
    public User update(Long id, User user) {
        User userDB = this.fetchOne(id);
        if (userDB == null) {
            return null;
        }
        userDB.setUsername(user.getUsername());
        userRepository.persist(userDB);
        return userDB;
    }

}
