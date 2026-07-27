package quarkus.microservice.exceptions.mappers;

import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import quarkus.microservice.dtos.BaseResponse;

@Provider
public class BadRequestExceptionMapper implements ExceptionMapper<BadRequestException> {

    @Override
    public Response toResponse(BadRequestException e) {
        BaseResponse<String> response = BaseResponse.<String>builder()
                .data("bad request")
                .message(e.getMessage())
                .success(false)
                .build();

        return Response.status(400)
                .entity(response)
                .build();
    }
}
