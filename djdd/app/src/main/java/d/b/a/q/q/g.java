package d.b.a.q.q;

import a.b.a.g0;
import a.b.a.h0;
import android.net.Uri;
import android.text.TextUtils;
import d.b.a.q.h;
import d.b.a.w.j;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* compiled from: GlideUrl.java */
/* loaded from: classes.dex */
public class g implements h {

    /* renamed from: h  reason: collision with root package name */
    private static final String f6841h = "@#&=*+-_.,:!?()/~'%;$";

    /* renamed from: a  reason: collision with root package name */
    private final h f6842a;
    @h0

    /* renamed from: b  reason: collision with root package name */
    private final URL f6843b;
    @h0

    /* renamed from: c  reason: collision with root package name */
    private final String f6844c;
    @h0

    /* renamed from: d  reason: collision with root package name */
    private String f6845d;
    @h0

    /* renamed from: e  reason: collision with root package name */
    private URL f6846e;
    @h0

    /* renamed from: f  reason: collision with root package name */
    private volatile byte[] f6847f;

    /* renamed from: g  reason: collision with root package name */
    private int f6848g;

    public g(URL url) {
        this(url, h.DEFAULT);
    }

    private byte[] e() {
        if (this.f6847f == null) {
            this.f6847f = a().getBytes(h.CHARSET);
        }
        return this.f6847f;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f6845d)) {
            String str = this.f6844c;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) j.a(this.f6843b)).toString();
            }
            this.f6845d = Uri.encode(str, f6841h);
        }
        return this.f6845d;
    }

    private URL g() throws MalformedURLException {
        if (this.f6846e == null) {
            this.f6846e = new URL(f());
        }
        return this.f6846e;
    }

    public String a() {
        String str = this.f6844c;
        return str != null ? str : ((URL) j.a(this.f6843b)).toString();
    }

    public Map<String, String> b() {
        return this.f6842a.a();
    }

    public String c() {
        return f();
    }

    public URL d() throws MalformedURLException {
        return g();
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return a().equals(gVar.a()) && this.f6842a.equals(gVar.f6842a);
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        if (this.f6848g == 0) {
            this.f6848g = a().hashCode();
            this.f6848g = (this.f6848g * 31) + this.f6842a.hashCode();
        }
        return this.f6848g;
    }

    public String toString() {
        return a();
    }

    public g(String str) {
        this(str, h.DEFAULT);
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        messageDigest.update(e());
    }

    public g(URL url, h hVar) {
        this.f6843b = (URL) j.a(url);
        this.f6844c = null;
        this.f6842a = (h) j.a(hVar);
    }

    public g(String str, h hVar) {
        this.f6843b = null;
        this.f6844c = j.a(str);
        this.f6842a = (h) j.a(hVar);
    }
}
