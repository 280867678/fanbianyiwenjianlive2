package p067e.p475x.p476a.p479b;

import android.content.Context;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.youdao.sdk.app.other.C3903h;
import java.util.Map;
import p067e.p475x.p476a.p477a.p478j.AbstractC6126k;
import p067e.p475x.p476a.p477a.p478j.C6128m;

/* renamed from: e.x.a.b.e */
/* loaded from: classes2.dex */
public class C6136e extends AbstractC6126k {
    public C6136e(Context context) {
        super(context);
    }

    /* renamed from: c */
    public Map<String, String> m734c() {
        m755e(this.f20510c);
        m751i(this.f20511d);
        C3903h a = C3903h.m11094a(this.f20509b);
        m730q(a.m11076o());
        m732o(a.m11075p());
        m774a(a.m11079l(), a.m11078m(), a.m11077n());
        m772c(a.m11082i());
        m776a(a.m11081j());
        m746n(C6128m.m741e());
        m748l(a.m11095a());
        m761a(a.m11087e());
        String f = a.m11085f();
        m750j(f);
        m749k(f);
        m753g(a.m11091c());
        m752h(a.m11084g());
        m754f(a.m11083h());
        m759a(a.m11093b());
        m760a(a.m11089d());
        m773b(a.m11074q());
        m747m(a.m11073r());
        m733d();
        m762a();
        m731p(a.m11080k());
        return this.f20506a;
    }

    /* renamed from: d */
    public void m733d() {
        m775a("osType", "Android");
    }

    /* renamed from: o */
    public void m732o(String str) {
        m775a(LitePalParser.NODE_VERSION, str);
    }

    /* renamed from: p */
    public void m731p(String str) {
        m775a("screen", str);
    }

    /* renamed from: q */
    public void m730q(String str) {
        m775a("sdkversion", str);
    }

    /* renamed from: r */
    public C6136e m729r(String str) {
        this.f20510c = str;
        return this;
    }
}
