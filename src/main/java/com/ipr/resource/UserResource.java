package com.ipr.resource;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.ipr.dto.UserRequest;
import com.ipr.service.user.UserProducer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;

@ApplicationScoped
@Path("/users")
@RequiredArgsConstructor
public class UserResource {

    private final UserProducer userProducer;

    @POST
    @Path("/send")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response submit(UserRequest request) throws JsonProcessingException {
        userProducer.sendUser(request);
        return Response.ok().build();
    }
}
