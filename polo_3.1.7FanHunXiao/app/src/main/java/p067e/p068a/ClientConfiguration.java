package p067e.p068a;

import com.amazonaws.Protocol;
import javax.net.ssl.TrustManager;
import p067e.p068a.p088t.PredefinedRetryPolicies;
import p067e.p068a.p088t.RetryPolicy;
import p067e.p068a.p097w.VersionInfoUtils;

/* renamed from: e.a.d */
/* loaded from: classes.dex */
public class ClientConfiguration {

    /* renamed from: k */
    public static final String f11733k = VersionInfoUtils.m10444b();

    /* renamed from: l */
    public static final RetryPolicy f11734l = PredefinedRetryPolicies.f11984b;

    /* renamed from: g */
    public String f11741g;

    /* renamed from: a */
    public String f11735a = f11733k;

    /* renamed from: b */
    public int f11736b = -1;

    /* renamed from: c */
    public RetryPolicy f11737c = f11734l;

    /* renamed from: d */
    public Protocol f11738d = Protocol.HTTPS;

    /* renamed from: e */
    public int f11739e = 15000;

    /* renamed from: f */
    public int f11740f = 15000;

    /* renamed from: h */
    public TrustManager f11742h = null;

    /* renamed from: i */
    public boolean f11743i = false;

    /* renamed from: j */
    public boolean f11744j = false;

    /* renamed from: a */
    public void m11000a(Protocol protocol) {
        this.f11738d = protocol;
    }

    /* renamed from: b */
    public int m10999b() {
        return this.f11736b;
    }

    /* renamed from: b */
    public void m10998b(int i) {
    }

    /* renamed from: c */
    public Protocol m10997c() {
        return this.f11738d;
    }

    /* renamed from: d */
    public RetryPolicy m10995d() {
        return this.f11737c;
    }

    /* renamed from: e */
    public String m10993e() {
        return this.f11741g;
    }

    /* renamed from: f */
    public int m10992f() {
        return this.f11739e;
    }

    /* renamed from: g */
    public TrustManager m10991g() {
        return this.f11742h;
    }

    /* renamed from: h */
    public String m10990h() {
        return this.f11735a;
    }

    /* renamed from: i */
    public boolean m10989i() {
        return this.f11743i;
    }

    /* renamed from: j */
    public boolean m10988j() {
        return this.f11744j;
    }

    /* renamed from: a */
    public int m11002a() {
        return this.f11740f;
    }

    /* renamed from: c */
    public void m10996c(int i) {
        if (i >= 0) {
            this.f11736b = i;
            return;
        }
        throw new IllegalArgumentException("maxErrorRetry shoud be non-negative");
    }

    /* renamed from: d */
    public void m10994d(int i) {
        this.f11739e = i;
    }

    /* renamed from: a */
    public void m11001a(int i) {
        this.f11740f = i;
    }
}
