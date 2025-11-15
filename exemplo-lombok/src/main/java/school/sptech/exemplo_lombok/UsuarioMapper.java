package school.sptech.exemplo_lombok;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

public class UsuarioMapper {
    public static Usuario toEntity(UsuarioRequest dto){
        if (dto == null){
            return null;
        }

        Usuario entity = Usuario.builder()
                .email(dto.email())
                .nome(dto.nome())
                .build();

        return entity;
    }

//    public static List<Usuario> toEntityList(List<UsuarioRequest> dtos){
//        List<Usuario> lista = new ArrayList<>();
//        lista.stream().map(Usuario dtos ::)
//    }
}
