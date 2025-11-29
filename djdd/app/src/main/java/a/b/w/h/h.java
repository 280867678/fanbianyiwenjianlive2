package a.b.w.h;

import a.b.a.o0;
import android.support.v4.view.f0;
import android.support.v4.view.g0;
import android.support.v4.view.h0;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ViewPropertyAnimatorCompatSet.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class h {

    /* renamed from: c  reason: collision with root package name */
    private Interpolator f897c;

    /* renamed from: d  reason: collision with root package name */
    g0 f898d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f899e;

    /* renamed from: b  reason: collision with root package name */
    private long f896b = -1;

    /* renamed from: f  reason: collision with root package name */
    private final h0 f900f = new a();

    /* renamed from: a  reason: collision with root package name */
    final ArrayList<f0> f895a = new ArrayList<>();

    /* compiled from: ViewPropertyAnimatorCompatSet.java */
    /* loaded from: classes.dex */
    class a extends h0 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f901a = false;

        /* renamed from: b  reason: collision with root package name */
        private int f902b = 0;

        a() {
        }

        void a() {
            this.f902b = 0;
            this.f901a = false;
            h.this.b();
        }

        public void b(View view) {
            int i2 = this.f902b + 1;
            this.f902b = i2;
            if (i2 == h.this.f895a.size()) {
                g0 g0Var = h.this.f898d;
                if (g0Var != null) {
                    g0Var.b((View) null);
                }
                a();
            }
        }

        public void c(View view) {
            if (!this.f901a) {
                this.f901a = true;
                g0 g0Var = h.this.f898d;
                if (g0Var != null) {
                    g0Var.c((View) null);
                }
            }
        }
    }

    public h a(f0 f0Var) {
        if (!this.f899e) {
            this.f895a.add(f0Var);
        }
        return this;
    }

    void b() {
        this.f899e = false;
    }

    public void c() {
        if (!this.f899e) {
            Iterator<f0> it = this.f895a.iterator();
            while (it.hasNext()) {
                f0 next = it.next();
                long j2 = this.f896b;
                if (j2 >= 0) {
                    next.a(j2);
                }
                Interpolator interpolator = this.f897c;
                if (interpolator != null) {
                    next.a(interpolator);
                }
                if (this.f898d != null) {
                    next.a(this.f900f);
                }
                next.e();
            }
            this.f899e = true;
        }
    }

    public h a(f0 f0Var, f0 f0Var2) {
        this.f895a.add(f0Var);
        f0Var2.b(f0Var.b());
        this.f895a.add(f0Var2);
        return this;
    }

    public void a() {
        if (this.f899e) {
            Iterator<f0> it = this.f895a.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.f899e = false;
        }
    }

    public h a(long j2) {
        if (!this.f899e) {
            this.f896b = j2;
        }
        return this;
    }

    public h a(Interpolator interpolator) {
        if (!this.f899e) {
            this.f897c = interpolator;
        }
        return this;
    }

    public h a(g0 g0Var) {
        if (!this.f899e) {
            this.f898d = g0Var;
        }
        return this;
    }
}
