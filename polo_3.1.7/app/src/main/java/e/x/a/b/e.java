package e.x.a.b;

import android.content.Context;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.youdao.sdk.app.other.h;
import e.x.a.a.j.k;
import e.x.a.a.j.m;
import java.util.Map;

/* loaded from: classes2.dex */
public class e extends k {
    public e(Context context) {
        super(context);
    }

    public Map<String, String> c() {
        e(this.f14247c);
        i(this.f14248d);
        h a2 = h.a(this.f14246b);
        q(a2.o());
        o(a2.p());
        a(a2.l(), a2.m(), a2.n());
        c(a2.i());
        a(a2.j());
        n(m.e());
        l(a2.a());
        a(a2.e());
        String f2 = a2.f();
        j(f2);
        k(f2);
        g(a2.c());
        h(a2.g());
        f(a2.h());
        a(a2.b());
        a(a2.d());
        b(a2.q());
        m(a2.r());
        d();
        a();
        p(a2.k());
        return this.f14243a;
    }

    public void d() {
        a("osType", "Android");
    }

    public void o(String str) {
        a(LitePalParser.NODE_VERSION, str);
    }

    public void p(String str) {
        a("screen", str);
    }

    public void q(String str) {
        a("sdkversion", str);
    }

    public e r(String str) {
        this.f14247c = str;
        return this;
    }
}
