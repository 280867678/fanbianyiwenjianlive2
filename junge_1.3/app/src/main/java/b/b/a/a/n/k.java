package b.b.a.a.n;

import android.view.View;

/* loaded from: classes.dex */
public class k implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f2178b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f f2179c;

    public k(f fVar, r rVar) {
        this.f2179c = fVar;
        this.f2178b = rVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int j1 = this.f2179c.c0().j1() + 1;
        if (j1 < this.f2179c.d0.getAdapter().a()) {
            this.f2179c.e0(this.f2178b.g(j1));
        }
    }
}
