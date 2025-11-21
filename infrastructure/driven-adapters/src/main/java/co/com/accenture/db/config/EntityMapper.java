package co.com.accenture.db.config;

import org.modelmapper.ModelMapper;

public class EntityMapper<E, D> {

    private final ModelMapper mapper;
    private final Class<E> entityClass;
    private final Class<D> dtoClass;

    public EntityMapper(ModelMapper mapper, Class<E> entityClass, Class<D> dtoClass) {
        this.mapper = mapper;
        this.entityClass = entityClass;
        this.dtoClass = dtoClass;
    }

    public D toDto(E entity) {
        return mapper.map(entity, dtoClass);
    }

    public E toEntity(D dto) {
        return mapper.map(dto, entityClass);
    }
}
