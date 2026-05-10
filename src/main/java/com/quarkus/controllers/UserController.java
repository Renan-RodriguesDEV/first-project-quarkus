package com.quarkus.controllers;

import java.util.List;

import com.quarkus.dtos.request.UserRequest;
import com.quarkus.dtos.response.UserResponse;
import com.quarkus.entities.User;
import com.quarkus.services.UserService;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GET
    public Response getUsers() {
        List<User> users = userService.fetchAll();
        return Response.ok(users.stream().map(u -> UserResponse.fromEntity(u)).toList()).build();
    }

    @GET
    @Path("/{id}")
    public Response getUser(@PathParam("id") Long id) {
        User user = userService.fetchOne(id);
        return Response.ok(UserResponse.fromEntity(user)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        userService.delete(id);
        return Response.noContent().build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, UserRequest user) {
        User entity = user.toEntity();
        User userDB = userService.update(id, entity);
        return Response.ok(UserResponse.fromEntity(userDB)).build();
    }

    @POST
    public Response save(UserRequest user) {
        User entity = user.toEntity();
        userService.save(entity);
        return Response.ok(UserResponse.fromEntity(entity)).build();
    }
}
