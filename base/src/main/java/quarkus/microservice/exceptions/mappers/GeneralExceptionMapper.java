package quarkus.microservice.exceptions.mappers;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import quarkus.microservice.dtos.BaseResponse;

@Provider
public class GeneralExceptionMapper implements ExceptionMapper<Exception> {
    @Override
    public Response toResponse(Exception e) {

        BaseResponse<String> response = BaseResponse.<String>builder()
                .data("Internal server error")
                .message(e.getMessage())
                .success(false)
                .build();

        return Response.status(500)
                .entity(response)
                .build();
    }
}