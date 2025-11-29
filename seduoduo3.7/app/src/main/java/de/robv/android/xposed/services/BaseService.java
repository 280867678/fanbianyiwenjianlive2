package de.robv.android.xposed.services;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/* loaded from: classes2.dex */
public abstract class BaseService {
    /* renamed from: a */
    public abstract FileResult mo6067a(String str) throws IOException;

    /* renamed from: a */
    public FileResult mo6066a(String str, long j, long j2) throws IOException {
        FileResult b = mo6064b(str, j, j2);
        byte[] bArr = b.f35163a;
        return bArr == null ? b : new FileResult(new ByteArrayInputStream(bArr), b.f35165c, b.f35166d);
    }

    /* renamed from: b */
    public abstract FileResult mo6064b(String str, long j, long j2) throws IOException;
}
