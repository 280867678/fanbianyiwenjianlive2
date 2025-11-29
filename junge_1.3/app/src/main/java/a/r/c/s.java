package a.r.c;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class s extends t {
    public s(RecyclerView.l lVar) {
        super(lVar, null);
    }

    @Override // a.r.c.t
    public int b(View view) {
        return this.f1351a.B(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).bottomMargin;
    }

    @Override // a.r.c.t
    public int c(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        return this.f1351a.E(view) + ((ViewGroup.MarginLayoutParams) mVar).topMargin + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin;
    }

    @Override // a.r.c.t
    public int d(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        return this.f1351a.F(view) + ((ViewGroup.MarginLayoutParams) mVar).leftMargin + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
    }

    @Override // a.r.c.t
    public int e(View view) {
        return this.f1351a.H(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).topMargin;
    }

    @Override // a.r.c.t
    public int f() {
        return this.f1351a.q;
    }

    @Override // a.r.c.t
    public int g() {
        RecyclerView.l lVar = this.f1351a;
        return lVar.q - lVar.M();
    }

    @Override // a.r.c.t
    public int h() {
        return this.f1351a.M();
    }

    @Override // a.r.c.t
    public int i() {
        return this.f1351a.o;
    }

    @Override // a.r.c.t
    public int j() {
        return this.f1351a.n;
    }

    @Override // a.r.c.t
    public int k() {
        return this.f1351a.P();
    }

    @Override // a.r.c.t
    public int l() {
        RecyclerView.l lVar = this.f1351a;
        return (lVar.q - lVar.P()) - this.f1351a.M();
    }

    @Override // a.r.c.t
    public int n(View view) {
        this.f1351a.U(view, true, this.f1353c);
        return this.f1353c.bottom;
    }

    @Override // a.r.c.t
    public int o(View view) {
        this.f1351a.U(view, true, this.f1353c);
        return this.f1353c.top;
    }

    @Override // a.r.c.t
    public void p(int i) {
        this.f1351a.b0(i);
    }
}
