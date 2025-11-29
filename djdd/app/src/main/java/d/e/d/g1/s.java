package d.e.d.g1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.o0;
import d.e.d.h1.g;
import d.e.d.n0;
import d.e.d.o;

/* compiled from: UserBangFragment.java */
/* loaded from: classes.dex */
public class s extends g {
    public static s b(String str, n0[] n0VarArr, int i2) {
        s sVar = new s();
        sVar.x0 = false;
        sVar.A0 = true;
        sVar.m(g.a(str, n0VarArr, i2));
        return sVar;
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
        RootActivity.a(a2);
        return a2;
    }

    public void e0() {
        s.super.e0();
        o0.b("UserBangFragment");
    }

    public void f0() {
        s.super.f0();
        o0.c("UserBangFragment");
    }
}
