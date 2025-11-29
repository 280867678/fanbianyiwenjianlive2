package com.amazonaws.services.s3.model;

import java.util.Map;

public class StaticEncryptionMaterialsProvider implements EncryptionMaterialsProvider {
    private final EncryptionMaterials materials;

    public void refresh() {
    }

    public StaticEncryptionMaterialsProvider(EncryptionMaterials encryptionMaterials) {
        this.materials = encryptionMaterials;
    }

    public EncryptionMaterials getEncryptionMaterials() {
        return this.materials;
    }

    public EncryptionMaterials getEncryptionMaterials(Map<String, String> map) {
        Map materialsDescription = this.materials.getMaterialsDescription();
        if (map != null && map.equals(materialsDescription)) {
            return this.materials;
        }
        EncryptionMaterialsAccessor accessor = this.materials.getAccessor();
        if (accessor != null) {
            EncryptionMaterials encryptionMaterials = accessor.getEncryptionMaterials(map);
            if (encryptionMaterials != null) {
                return encryptionMaterials;
            }
        }
        Object obj = null;
        if (map != null) {
            if (map.size() != null) {
                map = null;
                if (materialsDescription == null || materialsDescription.size() == 0) {
                    obj = 1;
                }
                map = (map != null || obj == null) ? null : this.materials;
                return map;
            }
        }
        map = true;
        obj = 1;
        if (map != null) {
        }
        return map;
    }
}
