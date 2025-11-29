package a.b.c;

import a.h.j.m;
import a.h.j.r;
import a.h.j.t;
import android.view.View;

/* loaded from: classes.dex */
public class q implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m f74b;

    /* loaded from: classes.dex */
    public class a extends t {
        public a() {
        }

        @Override // a.h.j.s
        public void a(View view) {
            q.this.f74b.p.setAlpha(1.0f);
            q.this.f74b.s.d(null);
            q.this.f74b.s = null;
        }

        @Override // a.h.j.t, a.h.j.s
        public void b(View view) {
            q.this.f74b.p.setVisibility(0);
        }
    }

    public q(m mVar) {
        this.f74b = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f74b;
        mVar.q.showAtLocation(mVar.p, 55, 0, 0);
        this.f74b.J();
        if (this.f74b.W()) {
            this.f74b.p.setAlpha(0.0f);
            m mVar2 = this.f74b;
            r a2 = m.a(mVar2.p);
            a2.a(1.0f);
            mVar2.s = a2;
            r rVar = this.f74b.s;
            a aVar = new a();
            View view = rVar.f924a.get();
            if (view != null) {
                rVar.e(view, aVar);
                return;
            }
            return;
        }
        this.f74b.p.setAlpha(1.0f);
        this.f74b.p.setVisibility(0);
    }
}
