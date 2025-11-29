package com.amazonaws.services.s3.model;

@Deprecated
/* loaded from: classes6.dex */
public interface EncryptionMaterialsProvider extends EncryptionMaterialsAccessor {
    EncryptionMaterials getEncryptionMaterials();

    void refresh();
}
