package org.example.moderngateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "migration")
public class MigrationRegistry {

    private List<String> migratedCustomerIds = List.of();

    public List<String> getMigratedCustomerIds() {
        return migratedCustomerIds;
    }

    public void setMigratedCustomerIds(List<String> migratedCustomerIds) {
        this.migratedCustomerIds = migratedCustomerIds;
    }

    public boolean isMigrated(String customerId) {
        return migratedCustomerIds.contains(customerId);
    }
}
