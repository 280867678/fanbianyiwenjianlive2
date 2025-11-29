package okhttp3.internal.http2;

import okhttp3.C6512u;
import okhttp3.internal.C6448c;
import okio.ByteString;

/* renamed from: okhttp3.internal.http2.a */
/* loaded from: classes2.dex */
public final class Header {

    /* renamed from: l */
    public final ByteString f33426l;

    /* renamed from: m */
    public final ByteString f33427m;

    /* renamed from: n */
    final int f33428n;

    /* renamed from: a */
    public static final ByteString f33415a = ByteString.encodeUtf8(":");

    /* renamed from: b */
    public static final String f33416b = ":status";

    /* renamed from: g */
    public static final ByteString f33421g = ByteString.encodeUtf8(f33416b);

    /* renamed from: c */
    public static final String f33417c = ":method";

    /* renamed from: h */
    public static final ByteString f33422h = ByteString.encodeUtf8(f33417c);

    /* renamed from: d */
    public static final String f33418d = ":path";

    /* renamed from: i */
    public static final ByteString f33423i = ByteString.encodeUtf8(f33418d);

    /* renamed from: e */
    public static final String f33419e = ":scheme";

    /* renamed from: j */
    public static final ByteString f33424j = ByteString.encodeUtf8(f33419e);

    /* renamed from: f */
    public static final String f33420f = ":authority";

    /* renamed from: k */
    public static final ByteString f33425k = ByteString.encodeUtf8(f33420f);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Header.java */
    /* renamed from: okhttp3.internal.http2.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6469a {
        /* renamed from: a */
        void m1423a(C6512u uVar);
    }

    public Header(String str, String str2) {
        this(ByteString.encodeUtf8(str), ByteString.encodeUtf8(str2));
    }

    public Header(ByteString byteString, String str) {
        this(byteString, ByteString.encodeUtf8(str));
    }

    public Header(ByteString byteString, ByteString byteString2) {
        this.f33426l = byteString;
        this.f33427m = byteString2;
        this.f33428n = byteString.size() + 32 + byteString2.size();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Header)) {
            return false;
        }
        Header aVar = (Header) obj;
        return this.f33426l.equals(aVar.f33426l) && this.f33427m.equals(aVar.f33427m);
    }

    public int hashCode() {
        return ((527 + this.f33426l.hashCode()) * 31) + this.f33427m.hashCode();
    }

    public String toString() {
        return C6448c.m1630a("%s: %s", this.f33426l.utf8(), this.f33427m.utf8());
    }
}
