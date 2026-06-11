package com.test.repro.domain;

import com.test.repro.jpa.ObjectMetadataMapConverter;
import com.test.repro.util.ObjectMetadataMap;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "Migration")
public class MigrationEntity extends AbstractUUIDPersistable {
    
    @Column(name = "objectInfo", nullable = false, updatable = false)
    @Convert(converter = ObjectMetadataMapConverter.class)
    private ObjectMetadataMap objectInfo;

    @Column(name = "ModuleName", nullable = false, updatable = false)
    private String moduleName;

    public ObjectMetadataMap getObjectInfo() {
        return objectInfo;
    }

    public void setObjectInfo(ObjectMetadataMap objectInfo) {
        this.objectInfo = objectInfo;
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }
}
