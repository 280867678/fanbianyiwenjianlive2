package a.b.c;

import a.h.j.j;
import a.h.j.m;
import a.h.j.v;
import android.view.View;

/* loaded from: classes.dex */
public class n implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f71a;

    public n(m mVar) {
        this.f71a = mVar;
    }

    @Override // a.h.j.j
    public v a(View view, v vVar) {
        int d2 = vVar.d();
        int Y = this.f71a.Y(d2);
        if (d2 != Y) {
            vVar = vVar.f(vVar.b(), Y, vVar.c(), vVar.a());
        }
        return m.q(view, vVar);
    }
}
