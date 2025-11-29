package com.squareup.okhttp;

import com.squareup.okhttp.internal.C11892i;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import okio.AbstractC20177d;
import okio.AbstractC20204w;
import okio.C20188o;

/* renamed from: com.squareup.okhttp.t */
/* loaded from: classes5.dex */
public abstract class AbstractC11955t {
    /* renamed from: a */
    public abstract C11945o mo31946a();

    /* renamed from: a */
    public abstract void mo31945a(AbstractC20177d dVar) throws IOException;

    /* renamed from: b */
    public long mo31944b() {
        return -1L;
    }

    /* renamed from: a */
    public static AbstractC11955t m31948a(C11945o oVar, String str) {
        Charset charset = C11892i.f40402d;
        if (oVar != null && (charset = oVar.m32058c()) == null) {
            charset = C11892i.f40402d;
            oVar = C11945o.m32061a(oVar + "; charset=utf-8");
        }
        return m31947a(oVar, str.getBytes(charset));
    }

    /* renamed from: a */
    public static AbstractC11955t m31947a(final C11945o oVar, final byte[] bArr) {
        if (bArr != null) {
            return new AbstractC11955t() { // from class: com.squareup.okhttp.t.1
                @Override // com.squareup.okhttp.AbstractC11955t
                /* renamed from: a */
                public C11945o mo31946a() {
                    return C11945o.this;
                }

                @Override // com.squareup.okhttp.AbstractC11955t
                /* renamed from: b */
                public long mo31944b() {
                    return bArr.length;
                }

                @Override // com.squareup.okhttp.AbstractC11955t
                /* renamed from: a */
                public void mo31945a(AbstractC20177d dVar) throws IOException {
                    dVar.mo7378d(bArr);
                }
            };
        }
        throw new NullPointerException("content == null");
    }

    /* renamed from: a */
    public static AbstractC11955t m31949a(final C11945o oVar, final File file) {
        if (file != null) {
            return new AbstractC11955t() { // from class: com.squareup.okhttp.t.2
                @Override // com.squareup.okhttp.AbstractC11955t
                /* renamed from: a */
                public C11945o mo31946a() {
                    return C11945o.this;
                }

                @Override // com.squareup.okhttp.AbstractC11955t
                /* renamed from: b */
                public long mo31944b() {
                    return file.length();
                }

                @Override // com.squareup.okhttp.AbstractC11955t
                /* renamed from: a */
                public void mo31945a(AbstractC20177d dVar) throws IOException {
                    AbstractC20204w wVar = null;
                    try {
                        wVar = C20188o.m7410a(file);
                        dVar.mo7386a(wVar);
                    } finally {
                        C11892i.m32366a(wVar);
                    }
                }
            };
        }
        throw new NullPointerException("content == null");
    }
}
