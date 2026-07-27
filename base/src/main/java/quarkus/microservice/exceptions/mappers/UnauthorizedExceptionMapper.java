package quarkus.microservice.exceptions.mappers;


import io.quarkus.security.UnauthorizedException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import quarkus.microservice.dtos.BaseResponse;

@Provider
public class UnauthorizedExceptionMapper implements ExceptionMapper<UnauthorizedException> {

    @Override
    public Response toResponse(UnauthorizedException e) {
        BaseResponse<String> response = BaseResponse.<String>builder()
                .data("access denied")
                .message("there is a missing token")
                .success(false)
                .build();

        return Response.status(401)
                .entity(response)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}