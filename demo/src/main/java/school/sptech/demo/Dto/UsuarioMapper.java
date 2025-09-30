package school.sptech.demo.Dto;

import school.sptech.demo.Entity.Usuario;

import java.util.List;

public class UsuarioMapper {

    public static Usuario toEntity(UsuarioRequestDto dto){
        if (dto == null){
            return null;
        }

        Usuario entity = new Usuario();
        entity.setNome(dto.getNome());
        entity.setEmail(dto.getEmail());
        entity.setSenha(dto.getSenha());

        return entity;
    }

    public static UsuarioResponseDto toResponse(Usuario u){
        if (u == null){
            return null;
        }

        UsuarioResponseDto response = new UsuarioResponseDto();
//        response.setId(u.getId());
        response.setNome(u.getNome());
        response.setEmail(u.getEmail());

        return response;

    }

    public static List<UsuarioResponseDto> toResponseDto(List<Usuario> entity){
        return entity.stream().map(UsuarioMapper::toResponse).toList();
    }

}
