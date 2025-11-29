package com.flurry.sdk;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.flurry.sdk.dp */
/* loaded from: classes.dex */
public class C1185dp<ObjectType> implements AbstractC1190ds<ObjectType> {

    /* renamed from: a */
    public final AbstractC1190ds<ObjectType> f2741a;

    public C1185dp(AbstractC1190ds<ObjectType> dsVar) {
        this.f2741a = dsVar;
    }

    @Override // com.flurry.sdk.AbstractC1190ds
    /* renamed from: a */
    public void mo19524a(OutputStream outputStream, ObjectType objecttype) throws IOException {
        AbstractC1190ds<ObjectType> dsVar = this.f2741a;
        if (dsVar != null && outputStream != null && objecttype != null) {
            dsVar.mo19524a(outputStream, objecttype);
        }
    }

    @Override // com.flurry.sdk.AbstractC1190ds
    /* renamed from: a */
    public ObjectType mo19525a(InputStream inputStream) throws IOException {
        AbstractC1190ds<ObjectType> dsVar = this.f2741a;
        if (dsVar == null || inputStream == null) {
            return null;
        }
        return dsVar.mo19525a(inputStream);
    }
}
