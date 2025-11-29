package okhttp3.internal.http2;

import com.xiaomi.mipush.sdk.C16737c;
import okhttp3.C20154u;
import okhttp3.internal.C20026c;
import okio.ByteString;

/* renamed from: okhttp3.internal.http2.a */
/* loaded from: classes3.dex */
public final class C20077a {

    /* renamed from: l */
    public final ByteString f61880l;

    /* renamed from: m */
    public final ByteString f61881m;

    /* renamed from: n */
    final int f61882n;

    /* renamed from: a */
    public static final ByteString f61869a = ByteString.encodeUtf8(C16737c.f52579I);

    /* renamed from: b */
    public static final String f61870b = ":status";

    /* renamed from: g */
    public static final ByteString f61875g = ByteString.encodeUtf8(f61870b);

    /* renamed from: c */
    public static final String f61871c = ":method";

    /* renamed from: h */
    public static final ByteString f61876h = ByteString.encodeUtf8(f61871c);

    /* renamed from: d */
    public static final String f61872d = ":path";

    /* renamed from: i */
    public static final ByteString f61877i = ByteString.encodeUtf8(f61872d);

    /* renamed from: e */
    public static final String f61873e = ":scheme";

    /* renamed from: j */
    public static final ByteString f61878j = ByteString.encodeUtf8(f61873e);

    /* renamed from: f */
    public static final String f61874f = ":authority";

    /* renamed from: k */
    public static final ByteString f61879k = ByteString.encodeUtf8(f61874f);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: okhttp3.internal.http2.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC20078a {
        /* renamed from: a */
        void m8130a(C20154u uVar);
    }

    public C20077a(String str, String str2) {
        this(ByteString.encodeUtf8(str), ByteString.encodeUtf8(str2));
    }

    public C20077a(ByteString byteString, String str) {
        this(byteString, ByteString.encodeUtf8(str));
    }

    public C20077a(ByteString byteString, ByteString byteString2) {
        this.f61880l = byteString;
        this.f61881m = byteString2;
        this.f61882n = byteString.size() + 32 + byteString2.size();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C20077a)) {
            return false;
        }
        C20077a aVar = (C20077a) obj;
        return this.f61880l.equals(aVar.f61880l) && this.f61881m.equals(aVar.f61881m);
    }

    public int hashCode() {
        return ((527 + this.f61880l.hashCode()) * 31) + this.f61881m.hashCode();
    }

    public String toString() {
        return C20026c.m8325a("%s: %s", this.f61880l.utf8(), this.f61881m.utf8());
    }
}
