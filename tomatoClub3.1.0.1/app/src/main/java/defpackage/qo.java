package defpackage;

import android.content.Context;
import com.youdao.sdk.app.other.h;
import com.youdao.sdk.app.other.l;
import com.youdao.sdk.app.other.n;
import java.util.Map;

/* renamed from: qo  reason: default package */
/* loaded from: classes2.dex */
public class qo extends l {
    public qo(Context context) {
        super(context);
    }

    public Map<String, String> c() {
        d(this.c);
        h(this.d);
        h a = h.a(this.b);
        p(a.o());
        n(a.p());
        a(a.l(), a.m(), a.n());
        c(a.i());
        a(a.j());
        m(n.e());
        k(a.a());
        a(a.e());
        String f = a.f();
        i(f);
        j(f);
        f(a.c());
        g(a.g());
        e(a.h());
        a(a.b());
        a(a.d());
        b(a.q());
        l(a.r());
        d();
        a();
        o(a.k());
        return this.a;
    }

    protected void d() {
        a("osType", "Android");
    }

    protected void n(String str) {
        a("version", str);
    }

    protected void o(String str) {
        a("screen", str);
    }

    protected void p(String str) {
        a("sdkversion", str);
    }

    public qo q(String str) {
        this.c = str;
        return this;
    }
}
