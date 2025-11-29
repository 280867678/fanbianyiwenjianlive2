package com.flurry.sdk;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes.dex */
public final class dq<ObjectType> extends dp<ObjectType> {
    public dq(ds<ObjectType> dsVar) {
        super(dsVar);
    }

    @Override // com.flurry.sdk.dp, com.flurry.sdk.ds
    public final void a(OutputStream outputStream, ObjectType objecttype) throws IOException {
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
                super.a(gZIPOutputStream, objecttype);
                dz.a(gZIPOutputStream);
            } catch (Throwable th3) {
                th = th3;
                gZIPOutputStream2 = gZIPOutputStream;
                dz.a(gZIPOutputStream2);
                throw th;
            }
        }
    }

    @Override // com.flurry.sdk.dp, com.flurry.sdk.ds
    public final ObjectType a(InputStream inputStream) throws IOException {
        Throwable th;
        GZIPInputStream gZIPInputStream = null;
        if (inputStream == null) {
            return null;
        }
        try {
            GZIPInputStream gZIPInputStream2 = new GZIPInputStream(inputStream);
            try {
                ObjectType objecttype = (ObjectType) super.a(gZIPInputStream2);
                dz.a(gZIPInputStream2);
                return objecttype;
            } catch (Throwable th2) {
                th = th2;
                gZIPInputStream = gZIPInputStream2;
                dz.a(gZIPInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
