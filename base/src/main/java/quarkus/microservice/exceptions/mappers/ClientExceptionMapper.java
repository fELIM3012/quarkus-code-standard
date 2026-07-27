package quarkus.microservice.exceptions.mappers;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.jboss.resteasy.reactive.ClientWebApplicationException;
import quarkus.microservice.dtos.BaseResponse;

@Provider
public class ClientExceptionMapper implements ExceptionMapper<ClientWebApplicationException> {
    @Override
    public Response toResponse(ClientWebApplicationException e) {
        BaseResponse<String> response = BaseResponse.<String>builder()
                .data("Client Error")
                .message(e.getMessage())
                .success(false)
                .build();

        return Response.status(e.getResponse().getStatus())
                .entity(response)
                .build();
    }
}
