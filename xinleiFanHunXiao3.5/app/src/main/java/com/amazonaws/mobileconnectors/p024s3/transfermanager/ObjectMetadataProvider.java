package com.amazonaws.mobileconnectors.p024s3.transfermanager;

import com.amazonaws.services.p025s3.model.ObjectMetadata;
import java.io.File;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.ObjectMetadataProvider */
/* loaded from: classes.dex */
public interface ObjectMetadataProvider {
    void provideObjectMetadata(File file, ObjectMetadata objectMetadata);
}
