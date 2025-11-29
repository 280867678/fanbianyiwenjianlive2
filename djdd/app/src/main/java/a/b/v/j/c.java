package a.b.v.j;

import a.b.a.e;
import a.b.a.g0;
import a.b.a.h0;
import a.b.a.o0;
import a.b.v.l.q;
import android.util.Base64;
import java.util.List;

/* compiled from: FontRequest.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final String f428a;

    /* renamed from: b  reason: collision with root package name */
    private final String f429b;

    /* renamed from: c  reason: collision with root package name */
    private final String f430c;

    /* renamed from: d  reason: collision with root package name */
    private final List<List<byte[]>> f431d;

    /* renamed from: e  reason: collision with root package name */
    private final int f432e;

    /* renamed from: f  reason: collision with root package name */
    private final String f433f;

    public c(@g0 String str, @g0 String str2, @g0 String str3, @g0 List<List<byte[]>> list) {
        this.f428a = (String) q.a(str);
        this.f429b = (String) q.a(str2);
        this.f430c = (String) q.a(str3);
        this.f431d = (List) q.a(list);
        this.f432e = 0;
        this.f433f = this.f428a + "-" + this.f429b + "-" + this.f430c;
    }

    @h0
    public List<List<byte[]>> a() {
        return this.f431d;
    }

    @e
    public int b() {
        return this.f432e;
    }

    @o0({o0.a.LIBRARY_GROUP})
    public String c() {
        return this.f433f;
    }

    @g0
    public String d() {
        return this.f428a;
    }

    @g0
    public String e() {
        return this.f429b;
    }

    @g0
    public String f() {
        return this.f430c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f428a + ", mProviderPackage: " + this.f429b + ", mQuery: " + this.f430c + ", mCertificates:");
        for (int i2 = 0; i2 < this.f431d.size(); i2++) {
            sb.append(" [");
            List<byte[]> list = this.f431d.get(i2);
            for (int i3 = 0; i3 < list.size(); i3++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i3), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f432e);
        return sb.toString();
    }

    public c(@g0 String str, @g0 String str2, @g0 String str3, @e int i2) {
        this.f428a = (String) q.a(str);
        this.f429b = (String) q.a(str2);
        this.f430c = (String) q.a(str3);
        this.f431d = null;
        q.a(i2 != 0);
        this.f432e = i2;
        this.f433f = this.f428a + "-" + this.f429b + "-" + this.f430c;
    }
}
