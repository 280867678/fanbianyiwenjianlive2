package a.r.c;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class r extends t {
    public r(RecyclerView.l lVar) {
        super(lVar, null);
    }

    @Override // a.r.c.t
    public int b(View view) {
        return this.f1351a.G(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).rightMargin;
    }

    @Override // a.r.c.t
    public int c(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        return this.f1351a.F(view) + ((ViewGroup.MarginLayoutParams) mVar).leftMargin + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
    }

    @Override // a.r.c.t
    public int d(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        return this.f1351a.E(view) + ((ViewGroup.MarginLayoutParams) mVar).topMargin + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin;
    }

    @Override // a.r.c.t
    public int e(View view) {
        return this.f1351a.D(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).leftMargin;
    }

    @Override // a.r.c.t
    public int f() {
        return this.f1351a.p;
    }

    @Override // a.r.c.t
    public int g() {
        RecyclerView.l lVar = this.f1351a;
        return lVar.p - lVar.O();
    }

    @Override // a.r.c.t
    public int h() {
        return this.f1351a.O();
    }

    @Override // a.r.c.t
    public int i() {
        return this.f1351a.n;
    }

    @Override // a.r.c.t
    public int j() {
        return this.f1351a.o;
    }

    @Override // a.r.c.t
    public int k() {
        return this.f1351a.N();
    }

    @Override // a.r.c.t
    public int l() {
        RecyclerView.l lVar = this.f1351a;
        return (lVar.p - lVar.N()) - this.f1351a.O();
    }

    @Override // a.r.c.t
    public int n(View view) {
        this.f1351a.U(view, true, this.f1353c);
        return this.f1353c.right;
    }

    @Override // a.r.c.t
    public int o(View view) {
        this.f1351a.U(view, true, this.f1353c);
        return this.f1353c.left;
    }

    @Override // a.r.c.t
    public void p(int i) {
        this.f1351a.a0(i);
    }
}
