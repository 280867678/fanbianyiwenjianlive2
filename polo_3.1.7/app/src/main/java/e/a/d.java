package e.a;

import com.amazonaws.Protocol;
import e.a.t.a;
import e.a.t.b;
import e.a.w.r;
import javax.net.ssl.TrustManager;

/* compiled from: ClientConfiguration.java */
/* loaded from: classes.dex */
public class d {
    public static final String k = r.b();
    public static final b l = a.f7742b;

    /* renamed from: g  reason: collision with root package name */
    public String f7530g;

    /* renamed from: a  reason: collision with root package name */
    public String f7524a = k;

    /* renamed from: b  reason: collision with root package name */
    public int f7525b = -1;

    /* renamed from: c  reason: collision with root package name */
    public b f7526c = l;

    /* renamed from: d  reason: collision with root package name */
    public Protocol f7527d = Protocol.HTTPS;

    /* renamed from: e  reason: collision with root package name */
    public int f7528e = 15000;

    /* renamed from: f  reason: collision with root package name */
    public int f7529f = 15000;

    /* renamed from: h  reason: collision with root package name */
    public TrustManager f7531h = null;

    /* renamed from: i  reason: collision with root package name */
    public boolean f7532i = false;
    public boolean j = false;

    public void a(Protocol protocol) {
        this.f7527d = protocol;
    }

    public int b() {
        return this.f7525b;
    }

    public void b(int i2) {
    }

    public Protocol c() {
        return this.f7527d;
    }

    public b d() {
        return this.f7526c;
    }

    public String e() {
        return this.f7530g;
    }

    public int f() {
        return this.f7528e;
    }

    public TrustManager g() {
        return this.f7531h;
    }

    public String h() {
        return this.f7524a;
    }

    public boolean i() {
        return this.f7532i;
    }

    public boolean j() {
        return this.j;
    }

    public int a() {
        return this.f7529f;
    }

    public void c(int i2) {
        if (i2 >= 0) {
            this.f7525b = i2;
            return;
        }
        throw new IllegalArgumentException("maxErrorRetry shoud be non-negative");
    }

    public void d(int i2) {
        this.f7528e = i2;
    }

    public void a(int i2) {
        this.f7529f = i2;
    }
}
