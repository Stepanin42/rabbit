package com.ipr.resource;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.ipr.dto.BillingRequest;
import com.ipr.service.billing.BillingProducer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;

@ApplicationScoped
@Path("/billings")
@RequiredArgsConstructor
public class BillingResource {

    private final BillingProducer billingProducer;

    @POST
    @Path("/send")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response submit(BillingRequest request) throws JsonProcessingException {
        billingProducer.sendBilling(request);
        return Response.ok().build();
    }
}
