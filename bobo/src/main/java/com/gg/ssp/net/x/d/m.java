package com.gg.ssp.net.x.d;

import android.content.Context;
import android.text.TextUtils;
import com.gg.ssp.net.x.d.a.a;
import com.gg.ssp.net.x.d.b.c;
import com.gg.ssp.net.x.d.b.d;
import com.gg.ssp.net.x.d.b.e;
import com.gg.ssp.net.x.d.b.f;
import com.gg.ssp.net.x.d.b.h;
import java.net.Proxy;
import java.util.concurrent.Executor;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: RequestParams */
public class m extends a {
    private static final c a = new c();
    private d A;
    private h B;
    private f C;
    private boolean D;
    private a b;
    private String c;
    private final String[] d;
    private final String[] e;
    private e f;
    private String g;
    private String h;
    private SSLSocketFactory i;
    private Context j;
    private Proxy k;
    private HostnameVerifier l;
    private boolean m;
    private String n;
    private long o;
    private long p;
    private Executor q;
    private com.gg.ssp.net.x.a.a.c r;
    private int s;
    private int t;
    private boolean u;
    private boolean v;
    private int w;
    private String x;
    private boolean y;
    private int z;

    public m() {
        this(null, null, null, null);
    }

    public m(String str) {
        this(str, null, null, null);
    }

    public m(String str, e eVar, String[] strArr, String[] strArr2) {
        this.m = true;
        this.r = com.gg.ssp.net.x.a.a.c.DEFAULT;
        this.s = 15000;
        this.t = 15000;
        this.u = true;
        this.v = false;
        this.w = 2;
        this.y = false;
        this.z = 300;
        this.C = a;
        this.D = false;
        if (str != null && eVar == null) {
            eVar = new com.gg.ssp.net.x.d.b.a();
        }
        this.c = str;
        this.d = strArr;
        this.e = strArr2;
        this.f = eVar;
        this.j = com.gg.ssp.net.x.a.b();
    }

    /* access modifiers changed from: package-private */
    public void g() {
        if (TextUtils.isEmpty(this.g)) {
            if (!TextUtils.isEmpty(this.c) || F() != null) {
                E();
                this.g = this.c;
                a F = F();
                if (F != null) {
                    this.f = (e) F.c().newInstance();
                    this.g = this.f.a(this, F);
                    this.f.a(this);
                    this.f.b(this, F.d());
                    if (this.i == null) {
                        this.i = this.f.a();
                        return;
                    }
                    return;
                }
                e eVar = this.f;
                if (eVar != null) {
                    eVar.a(this);
                    this.f.b(this, this.d);
                    if (this.i == null) {
                        this.i = this.f.a();
                        return;
                    }
                    return;
                }
                return;
            }
            throw new IllegalStateException("uri is empty && @HttpRequest == null");
        }
    }

    public String h() {
        return TextUtils.isEmpty(this.g) ? this.c : this.g;
    }

    public void c(String str) {
        if (TextUtils.isEmpty(this.g)) {
            this.c = str;
        } else {
            this.g = str;
        }
    }

    public String i() {
        if (TextUtils.isEmpty(this.h) && this.f != null) {
            a F = F();
            if (F != null) {
                this.h = this.f.a(this, F.e());
            } else {
                this.h = this.f.a(this, this.e);
            }
        }
        return this.h;
    }

    public SSLSocketFactory j() {
        return this.i;
    }

    public HostnameVerifier k() {
        return this.l;
    }

    public boolean l() {
        return this.m;
    }

    public void a(boolean z2) {
        this.m = z2;
    }

    public Context m() {
        return this.j;
    }

    public void a(Context context) {
        this.j = context;
    }

    public Proxy n() {
        return this.k;
    }

    public com.gg.ssp.net.x.a.a.c o() {
        return this.r;
    }

    public void a(com.gg.ssp.net.x.a.a.c cVar) {
        this.r = cVar;
    }

    public int p() {
        return this.s;
    }

    public void a(int i2) {
        if (i2 > 0) {
            this.s = i2;
        }
    }

    public int q() {
        return this.t;
    }

    public void b(int i2) {
        if (i2 > 0) {
            this.t = i2;
        }
    }

    public String r() {
        return this.n;
    }

    public void d(String str) {
        this.n = str;
    }

    public long s() {
        return this.o;
    }

    public long t() {
        return this.p;
    }

    public Executor u() {
        return this.q;
    }

    public void a(Executor executor) {
        this.q = executor;
    }

    public boolean v() {
        return this.u;
    }

    public void b(boolean z2) {
        this.u = z2;
    }

    public boolean w() {
        return this.v;
    }

    public void c(boolean z2) {
        this.v = z2;
    }

    public String x() {
        return this.x;
    }

    public void e(String str) {
        this.x = str;
    }

    public int y() {
        return this.w;
    }

    public boolean z() {
        return this.y;
    }

    public void d(boolean z2) {
        this.y = z2;
    }

    public int A() {
        return this.z;
    }

    public d B() {
        return this.A;
    }

    public f C() {
        return this.C;
    }

    public h D() {
        return this.B;
    }

    private void E() {
        o.a(this, getClass(), new n(this));
    }

    private a F() {
        if (this.b == null && !this.D) {
            this.D = true;
            Class<?> cls = getClass();
            if (cls != m.class) {
                this.b = (a) cls.getAnnotation(a.class);
            }
        }
        return this.b;
    }

    @Override // com.gg.ssp.net.x.d.a
    public String toString() {
        String h2 = h();
        String aVar = super.toString();
        if (TextUtils.isEmpty(h2)) {
            return aVar;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(h2);
        String str = "?";
        if (h2.contains(str)) {
            str = "&";
        }
        sb.append(str);
        sb.append(aVar);
        return sb.toString();
    }
}
