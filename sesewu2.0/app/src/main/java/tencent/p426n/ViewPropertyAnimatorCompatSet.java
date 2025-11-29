package tencent.p426n;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import tencent.p458o0.ViewPropertyAnimatorCompat;
import tencent.p458o0.ViewPropertyAnimatorListener;
import tencent.p458o0.ViewPropertyAnimatorListenerAdapter;

/* renamed from: tencent.n.g */
/* loaded from: classes.dex */
public class ViewPropertyAnimatorCompatSet {

    /* renamed from: c */
    public Interpolator f14136c;

    /* renamed from: d */
    public ViewPropertyAnimatorListener f14137d;

    /* renamed from: e */
    public boolean f14138e;

    /* renamed from: b */
    public long f14135b = -1;

    /* renamed from: f */
    public final ViewPropertyAnimatorListenerAdapter f14139f = new C3328a();

    /* renamed from: a */
    public final ArrayList<ViewPropertyAnimatorCompat> f14134a = new ArrayList<>();

    /* compiled from: ViewPropertyAnimatorCompatSet.java */
    /* renamed from: tencent.n.g$a */
    /* loaded from: classes.dex */
    public class C3328a extends ViewPropertyAnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f14140a = false;

        /* renamed from: b */
        public int f14141b = 0;

        public C3328a() {
        }

        @Override // tencent.p458o0.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo5149b(View view) {
            int i = this.f14141b + 1;
            this.f14141b = i;
            if (i == ViewPropertyAnimatorCompatSet.this.f14134a.size()) {
                ViewPropertyAnimatorListener yVar = ViewPropertyAnimatorCompatSet.this.f14137d;
                if (yVar != null) {
                    yVar.mo5149b(null);
                }
                this.f14141b = 0;
                this.f14140a = false;
                ViewPropertyAnimatorCompatSet.this.f14138e = false;
            }
        }

        @Override // tencent.p458o0.ViewPropertyAnimatorListenerAdapter, tencent.p458o0.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo5148c(View view) {
            if (!this.f14140a) {
                this.f14140a = true;
                ViewPropertyAnimatorListener yVar = ViewPropertyAnimatorCompatSet.this.f14137d;
                if (yVar != null) {
                    yVar.mo5148c(null);
                }
            }
        }
    }

    /* renamed from: a */
    public void m6913a() {
        if (this.f14138e) {
            Iterator<ViewPropertyAnimatorCompat> it = this.f14134a.iterator();
            while (it.hasNext()) {
                it.next().m6506b();
            }
            this.f14138e = false;
        }
    }

    /* renamed from: b */
    public void m6912b() {
        View view;
        if (!this.f14138e) {
            Iterator<ViewPropertyAnimatorCompat> it = this.f14134a.iterator();
            while (it.hasNext()) {
                ViewPropertyAnimatorCompat next = it.next();
                long j = this.f14135b;
                if (j >= 0) {
                    next.m6505c(j);
                }
                Interpolator interpolator = this.f14136c;
                if (!(interpolator == null || (view = next.f15300a.get()) == null)) {
                    view.animate().setInterpolator(interpolator);
                }
                if (this.f14137d != null) {
                    next.m6504d(this.f14139f);
                }
                View view2 = next.f15300a.get();
                if (view2 != null) {
                    view2.animate().start();
                }
            }
            this.f14138e = true;
        }
    }
}
