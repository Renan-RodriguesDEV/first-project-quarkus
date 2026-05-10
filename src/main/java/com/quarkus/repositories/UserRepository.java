package com.quarkus.repositories;

import com.quarkus.entities.User;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped // injeção de dependência para que o Quarkus possa gerenciar a instância do
                   // repositório
public class UserRepository implements PanacheRepositoryBase<User, Long> {

}
