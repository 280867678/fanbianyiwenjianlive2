package org.apache.http;

/* loaded from: classes3.dex */
public final class HttpVersion extends ProtocolVersion {

    /* renamed from: d */
    public static final HttpVersion f42564d = new HttpVersion(0, 9);

    /* renamed from: e */
    public static final HttpVersion f42565e = new HttpVersion(1, 0);

    /* renamed from: f */
    public static final HttpVersion f42566f = new HttpVersion(1, 1);

    public HttpVersion(int i, int i2) {
        super("HTTP", i, i2);
    }

    @Override // org.apache.http.ProtocolVersion
    /* renamed from: a */
    public ProtocolVersion mo2108a(int i, int i2) {
        if (i == this.f42569b && i2 == this.f42570c) {
            return this;
        }
        if (i == 1) {
            if (i2 == 0) {
                return f42565e;
            }
            if (i2 == 1) {
                return f42566f;
            }
        }
        if (i == 0 && i2 == 9) {
            return f42564d;
        }
        return new HttpVersion(i, i2);
    }
}
