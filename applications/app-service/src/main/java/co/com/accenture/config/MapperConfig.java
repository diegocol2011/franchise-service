package co.com.accenture.config;

import co.com.accenture.db.config.EntityMapper;
import co.com.accenture.db.model.Franchise;
import co.com.accenture.model.dto.FranchiseDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();
        mapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
        return mapper;
    }

    @Bean(name = "franchiseMapper")
    public EntityMapper<Franchise, FranchiseDto> franchiseMapper(ModelMapper modelMapper) {
        return new EntityMapper<>(modelMapper, Franchise.class, FranchiseDto.class);
    }
}

