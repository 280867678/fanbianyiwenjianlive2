package b.b.a.a.n;

import android.view.View;

/* loaded from: classes.dex */
public class l implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f2180b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f f2181c;

    public l(f fVar, r rVar) {
        this.f2181c = fVar;
        this.f2180b = rVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int l1 = this.f2181c.c0().l1() - 1;
        if (l1 >= 0) {
            this.f2181c.e0(this.f2180b.g(l1));
        }
    }
}
