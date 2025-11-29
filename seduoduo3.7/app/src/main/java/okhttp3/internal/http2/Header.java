package okhttp3.internal.http2;

import okhttp3.internal.Util;
import okio.ByteString;

/* loaded from: classes3.dex */
public final class Header {

    /* renamed from: a */
    public static final ByteString f41915a = ByteString.m2521d(":");

    /* renamed from: b */
    public static final ByteString f41916b = ByteString.m2521d(":status");

    /* renamed from: c */
    public static final ByteString f41917c = ByteString.m2521d(":method");

    /* renamed from: d */
    public static final ByteString f41918d = ByteString.m2521d(":path");

    /* renamed from: e */
    public static final ByteString f41919e = ByteString.m2521d(":scheme");

    /* renamed from: f */
    public static final ByteString f41920f = ByteString.m2521d(":authority");

    /* renamed from: g */
    public final ByteString f41921g;

    /* renamed from: h */
    public final ByteString f41922h;

    /* renamed from: i */
    public final int f41923i;

    public Header(String str, String str2) {
        this(ByteString.m2521d(str), ByteString.m2521d(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return this.f41921g.equals(header.f41921g) && this.f41922h.equals(header.f41922h);
    }

    public int hashCode() {
        return ((527 + this.f41921g.hashCode()) * 31) + this.f41922h.hashCode();
    }

    public String toString() {
        return Util.m3060a("%s: %s", this.f41921g.mo2432p(), this.f41922h.mo2432p());
    }

    public Header(ByteString byteString, String str) {
        this(byteString, ByteString.m2521d(str));
    }

    public Header(ByteString byteString, ByteString byteString2) {
        this.f41921g = byteString;
        this.f41922h = byteString2;
        this.f41923i = byteString.mo2435h() + 32 + byteString2.mo2435h();
    }
}
