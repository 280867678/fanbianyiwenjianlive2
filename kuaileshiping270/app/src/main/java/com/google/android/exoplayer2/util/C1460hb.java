package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.google.android.exoplayer2.util.hb */
/* loaded from: classes6.dex */
public final class C1460hb<ObjectType> extends C1425gb<ObjectType> {
    public C1460hb(AbstractC1529jb<ObjectType> jbVar) {
        super(jbVar);
    }

    @Override // com.google.android.exoplayer2.util.C1425gb, com.google.android.exoplayer2.util.AbstractC1529jb
    public final ObjectType OooO00o(InputStream inputStream) throws IOException {
        Throwable th;
        GZIPInputStream gZIPInputStream = null;
        if (inputStream == null) {
            return null;
        }
        try {
            GZIPInputStream gZIPInputStream2 = new GZIPInputStream(inputStream);
            try {
                ObjectType objecttype = (ObjectType) super.OooO00o(gZIPInputStream2);
                C1780qb.OooO0o(gZIPInputStream2);
                return objecttype;
            } catch (Throwable th2) {
                th = th2;
                gZIPInputStream = gZIPInputStream2;
                C1780qb.OooO0o(gZIPInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.google.android.exoplayer2.util.C1425gb, com.google.android.exoplayer2.util.AbstractC1529jb
    public final void OooO0O0(OutputStream outputStream, ObjectType objecttype) throws IOException {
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
                super.OooO0O0(gZIPOutputStream, objecttype);
                C1780qb.OooO0o(gZIPOutputStream);
            } catch (Throwable th3) {
                th = th3;
                gZIPOutputStream2 = gZIPOutputStream;
                C1780qb.OooO0o(gZIPOutputStream2);
                throw th;
            }
        }
    }
}
