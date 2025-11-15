package school.sptech.exemplo_lombok;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

public record  UsuarioRequest (
        @Schema(name = "name", example = "feilipe", description = "Esse campo espera receber um nome")
        String nome,
        @Schema(name = "email", example = "test@gmail.com", description = "Esse campo espera receber um email")
        String email
){

}
