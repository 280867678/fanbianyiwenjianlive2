package d.e.d;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.g;
import d.e.d.h1.u;

/* compiled from: CategoryFragment.java */
/* loaded from: classes.dex */
public class e extends g {
    public static e b(String str, n0[] n0VarArr, int i2) {
        e eVar = new e();
        eVar.x0 = false;
        eVar.A0 = true;
        eVar.m(g.a(str, n0VarArr, i2));
        return eVar;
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
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View a2 = super.a(layoutInflater, viewGroup, bundle);
        a2.findViewById(R.id.layout_controller).setVisibility(0);
        u.a(h(), (int) R.id.layout_controller, (u.b) null);
        RootActivity.a(a2);
        return a2;
    }

    public void e0() {
        e.super.e0();
        o0.b("CategoryFragment");
    }

    public void f0() {
        e.super.f0();
        o0.c("CategoryFragment");
    }
}
