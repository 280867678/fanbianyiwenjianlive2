package d.e.d.g1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duoduo.data.model.d;
import com.duoduo.data.model.q;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.g;
import d.e.d.h1.u;
import d.e.d.n0;
import d.e.d.o;

/* compiled from: ChannelDetailFragment.java */
/* loaded from: classes.dex */
public class b extends g {
    private d S0;

    public static b a(d dVar) {
        n0[] n0VarArr = {new n0(k0.b((int) R.string.ui_hot), new q(q.b.USongList, q.c.Channel, q.c.Hottest, dVar.f3607a, dVar.f3608b)), new n0(k0.b((int) R.string.ui_new), new q(q.b.USongList, q.c.Channel, q.c.Latest, dVar.f3607a, dVar.f3608b))};
        b bVar = new b();
        bVar.x0 = false;
        bVar.A0 = true;
        bVar.S0 = dVar;
        bVar.m(g.a(dVar.f3608b, n0VarArr, 0));
        return bVar;
    }

    @Override // d.e.d.h1.g
    protected void A0() {
        this.H0.setVisibility(0);
    }

    @Override // d.e.d.h1.g
    protected void D0() {
        o.b(b());
    }

    @Override // d.e.d.h1.g
    protected void d(View view) {
        super.d(view);
        view.findViewById(R.id.layout_controller).setVisibility(0);
        u.a(h(), (int) R.id.layout_controller, (u.b) null);
    }

    public void e0() {
        b.super.e0();
        o0.b("ChannelFragment");
    }

    public void f0() {
        b.super.f0();
        o0.c("ChannelFragment");
    }

    @Override // d.e.d.h1.g
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View a2 = super.a(layoutInflater, viewGroup, bundle);
        RootActivity.a(a2);
        return a2;
    }
}
