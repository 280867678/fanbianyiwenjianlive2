package okhttp3.internal.http2;

import okhttp3.i0.c;
import okhttp3.u;
import okio.ByteString;

/* compiled from: Header.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final ByteString f10463a;

    /* renamed from: b  reason: collision with root package name */
    public final ByteString f10464b;

    /* renamed from: c  reason: collision with root package name */
    final int f10465c;

    /* renamed from: d  reason: collision with root package name */
    public static final ByteString f10462d = ByteString.encodeUtf8(":");
    public static final String e = ":status";
    public static final ByteString j = ByteString.encodeUtf8(e);
    public static final String f = ":method";
    public static final ByteString k = ByteString.encodeUtf8(f);
    public static final String g = ":path";
    public static final ByteString l = ByteString.encodeUtf8(g);
    public static final String h = ":scheme";
    public static final ByteString m = ByteString.encodeUtf8(h);
    public static final String i = ":authority";
    public static final ByteString n = ByteString.encodeUtf8(i);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Header.java */
    /* renamed from: okhttp3.internal.http2.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0393a {
        void a(u uVar);
    }

    public a(String str, String str2) {
        this(ByteString.encodeUtf8(str), ByteString.encodeUtf8(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f10463a.equals(aVar.f10463a) && this.f10464b.equals(aVar.f10464b);
    }

    public int hashCode() {
        return ((527 + this.f10463a.hashCode()) * 31) + this.f10464b.hashCode();
    }

    public String toString() {
        return c.a("%s: %s", this.f10463a.utf8(), this.f10464b.utf8());
    }

    public a(ByteString byteString, String str) {
        this(byteString, ByteString.encodeUtf8(str));
    }

    public a(ByteString byteString, ByteString byteString2) {
        this.f10463a = byteString;
        this.f10464b = byteString2;
        this.f10465c = byteString.size() + 32 + byteString2.size();
    }
}
