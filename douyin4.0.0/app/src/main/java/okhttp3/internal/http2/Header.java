package okhttp3.internal.http2;

import okhttp3.C7580u;
import okhttp3.internal.C7516c;
import okio.ByteString;

/* renamed from: okhttp3.internal.http2.a */
/* loaded from: classes2.dex */
public final class Header {

    /* renamed from: l */
    public final ByteString f36944l;

    /* renamed from: m */
    public final ByteString f36945m;

    /* renamed from: n */
    final int f36946n;

    /* renamed from: a */
    public static final ByteString f36933a = ByteString.encodeUtf8(":");

    /* renamed from: b */
    public static final String f36934b = ":status";

    /* renamed from: g */
    public static final ByteString f36939g = ByteString.encodeUtf8(f36934b);

    /* renamed from: c */
    public static final String f36935c = ":method";

    /* renamed from: h */
    public static final ByteString f36940h = ByteString.encodeUtf8(f36935c);

    /* renamed from: d */
    public static final String f36936d = ":path";

    /* renamed from: i */
    public static final ByteString f36941i = ByteString.encodeUtf8(f36936d);

    /* renamed from: e */
    public static final String f36937e = ":scheme";

    /* renamed from: j */
    public static final ByteString f36942j = ByteString.encodeUtf8(f36937e);

    /* renamed from: f */
    public static final String f36938f = ":authority";

    /* renamed from: k */
    public static final ByteString f36943k = ByteString.encodeUtf8(f36938f);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Header.java */
    /* renamed from: okhttp3.internal.http2.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7537a {
        /* renamed from: a */
        void m1423a(C7580u uVar);
    }

    public Header(String str, String str2) {
        this(ByteString.encodeUtf8(str), ByteString.encodeUtf8(str2));
    }

    public Header(ByteString byteString, String str) {
        this(byteString, ByteString.encodeUtf8(str));
    }

    public Header(ByteString byteString, ByteString byteString2) {
        this.f36944l = byteString;
        this.f36945m = byteString2;
        this.f36946n = byteString.size() + 32 + byteString2.size();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Header)) {
            return false;
        }
        Header aVar = (Header) obj;
        return this.f36944l.equals(aVar.f36944l) && this.f36945m.equals(aVar.f36945m);
    }

    public int hashCode() {
        return ((527 + this.f36944l.hashCode()) * 31) + this.f36945m.hashCode();
    }

    public String toString() {
        return C7516c.m1630a("%s: %s", this.f36944l.utf8(), this.f36945m.utf8());
    }
}
