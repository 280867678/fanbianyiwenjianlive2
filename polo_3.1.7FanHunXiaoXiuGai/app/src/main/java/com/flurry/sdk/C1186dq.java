package com.flurry.sdk;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.flurry.sdk.dq */
/* loaded from: classes.dex */
public final class C1186dq<ObjectType> extends C1185dp<ObjectType> {
    public C1186dq(AbstractC1190ds<ObjectType> dsVar) {
        super(dsVar);
    }

    @Override // com.flurry.sdk.C1185dp, com.flurry.sdk.AbstractC1190ds
    /* renamed from: a */
    public final void mo19524a(OutputStream outputStream, ObjectType objecttype) throws IOException {
        Throwable th;
        GZIPOutputStream gZIPOutputStream;
        if (outputStream != null) {
            GZIPOutputStream gZIPOutputStream2 = null;
            try {
                gZIPOutputStream = new GZIPOutputStream(outputStream);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                super.mo19524a(gZIPOutputStream, objecttype);
                C1200dz.m19510a(gZIPOutputStream);
            } catch (Throwable th3) {
                th = th3;
                gZIPOutputStream2 = gZIPOutputStream;
                C1200dz.m19510a(gZIPOutputStream2);
                throw th;
            }
        }
    }

    @Override // com.flurry.sdk.C1185dp, com.flurry.sdk.AbstractC1190ds
    /* renamed from: a */
    public final ObjectType mo19525a(InputStream inputStream) throws IOException {
        Throwable th;
        GZIPInputStream gZIPInputStream = null;
        if (inputStream == null) {
            return null;
        }
        try {
            GZIPInputStream gZIPInputStream2 = new GZIPInputStream(inputStream);
            try {
                ObjectType objecttype = (ObjectType) super.mo19525a(gZIPInputStream2);
                C1200dz.m19510a(gZIPInputStream2);
                return objecttype;
            } catch (Throwable th2) {
                th = th2;
                gZIPInputStream = gZIPInputStream2;
                C1200dz.m19510a(gZIPInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
