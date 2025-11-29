package com.amazonaws.services.p025s3.model;

@Deprecated
/* renamed from: com.amazonaws.services.s3.model.EncryptionMaterialsProvider */
/* loaded from: classes6.dex */
public interface EncryptionMaterialsProvider extends EncryptionMaterialsAccessor {
    EncryptionMaterials getEncryptionMaterials();

    void refresh();
}
