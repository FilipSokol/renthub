package com.sokol.renthub.common;

import org.springframework.boot.info.BuildProperties;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class MetaController {
    private final BuildProperties buildProperties;
    private final Environment environment;
    private final RentHubProperties properties;

    public MetaController(BuildProperties buildProperties, Environment environment, RentHubProperties properties) {
        this.buildProperties = buildProperties;
        this.environment = environment;
        this.properties = properties;
    }

    @GetMapping("/meta")
    public MetaResponse meta() {
        return new MetaResponse(buildProperties.getName(), buildProperties.getVersion(), List.of(environment.getActiveProfiles()), properties.supportEmail());
    }

    public record MetaResponse(String name, String version, List<String>activeProfiles, String supportEmail) {}
}
