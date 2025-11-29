package a.b.c;

import a.h.j.m;
import a.h.j.t;
import android.view.View;

/* loaded from: classes.dex */
public class r extends t {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f76a;

    public r(m mVar) {
        this.f76a = mVar;
    }

    @Override // a.h.j.s
    public void a(View view) {
        this.f76a.p.setAlpha(1.0f);
        this.f76a.s.d(null);
        this.f76a.s = null;
    }

    @Override // a.h.j.t, a.h.j.s
    public void b(View view) {
        this.f76a.p.setVisibility(0);
        this.f76a.p.sendAccessibilityEvent(32);
        if (this.f76a.p.getParent() instanceof View) {
            m.u((View) this.f76a.p.getParent());
        }
    }
}
