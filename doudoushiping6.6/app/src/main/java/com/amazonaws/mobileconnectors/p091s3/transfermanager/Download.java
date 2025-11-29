package com.amazonaws.mobileconnectors.p091s3.transfermanager;

import com.amazonaws.mobileconnectors.p091s3.transfermanager.exception.PauseException;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import java.io.IOException;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.Download */
/* loaded from: classes2.dex */
public interface Download extends Transfer {
    /* renamed from: a */
    ObjectMetadata mo64867a();

    /* renamed from: b */
    String mo64864b();

    /* renamed from: c */
    String mo64863c();

    /* renamed from: d */
    void mo64862d() throws IOException;

    /* renamed from: e */
    PersistableDownload mo64861e() throws PauseException;
}
