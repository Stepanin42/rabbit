package com.ipr.resource;

import com.ipr.dto.OrderRequest;
import com.ipr.service.order.OrderProducer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;

@ApplicationScoped
@Path("/orders")
@RequiredArgsConstructor
public class OrderResource {

    private final OrderProducer orderProducer;

    @POST
    @Path("/send")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response submit(OrderRequest request) {
        orderProducer.sendOrder(request);
        return Response.ok().build();
    }
}
