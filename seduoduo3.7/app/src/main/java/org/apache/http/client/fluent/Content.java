package org.apache.http.client.fluent;

import java.nio.charset.Charset;
import org.apache.http.Consts;
import org.apache.http.entity.ContentType;

/* loaded from: classes3.dex */
public class Content {

    /* renamed from: a */
    public static final Content f42677a = new Content(new byte[0], ContentType.f42963w);

    /* renamed from: b */
    public final byte[] f42678b;

    /* renamed from: c */
    public final ContentType f42679c;

    public Content(byte[] bArr, ContentType contentType) {
        this.f42678b = bArr;
        this.f42679c = contentType;
    }

    /* renamed from: a */
    public String m2015a() {
        Charset b = this.f42679c.m1734b();
        if (b == null) {
            b = Consts.f42556c;
        }
        return m2014a(b);
    }

    public String toString() {
        return m2015a();
    }

    /* renamed from: a */
    public String m2014a(Charset charset) {
        return new String(this.f42678b, charset);
    }
}
