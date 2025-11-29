package d.e.d.z0;

import com.duoduo.data.model.q;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.b.f.u;
import d.e.d.h1.d;
import d.e.d.n0;
import d.e.d.o;
import i.b.a.c;
import i.b.a.j;
import java.util.ArrayList;

/* compiled from: MVLibFragment.java */
/* loaded from: classes.dex */
public class e extends d {
    public e() {
        this.z0 = new ArrayList();
        this.z0.add(new n0(k0.b((int) R.string.tab_video_hot), new q(q.b.Video, q.c.Video, q.c.Hottest, 100, "最热")));
        this.z0.add(new n0(k0.b((int) R.string.tab_video_new), new q(q.b.Video, q.c.Video, q.c.Latest, 102, "最新")));
        this.y0 = "MV";
        this.e0 = 0;
        this.v0 = false;
        this.w0 = true;
        this.L0 = false;
        if (this.z0.size() < 6) {
            this.M0 = true;
            this.N0 = 0;
            return;
        }
        this.M0 = false;
    }

    @Override // d.e.d.h1.d
    protected void A0() {
        this.F0.setVisibility(0);
        this.F0.setImageResource(R.drawable.search_selector);
    }

    @Override // d.e.d.h1.d
    protected void D0() {
        o.r(b());
    }

    public void e0() {
        e.super.e0();
        o0.b("MVLibFragment");
    }

    public void f0() {
        e.super.f0();
        o0.c("MVLibFragment");
    }

    public void g0() {
        e.super.g0();
        c.e().e(this);
    }

    public void h0() {
        e.super.h0();
        c.e().g(this);
    }

    @j(threadMode = i.b.a.o.MAIN)
    public void onEventThemeChange(u uVar) {
        this.K0.b();
    }
}
