package androidx.appcompat.c;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;
import androidx.core.view.i0;
import androidx.core.view.j0;
import androidx.core.view.k0;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ViewPropertyAnimatorCompatSet.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class h {

    /* renamed from: c  reason: collision with root package name */
    private Interpolator f144c;

    /* renamed from: d  reason: collision with root package name */
    j0 f145d;
    private boolean e;

    /* renamed from: b  reason: collision with root package name */
    private long f143b = -1;
    private final k0 f = new a();

    /* renamed from: a  reason: collision with root package name */
    final ArrayList<i0> f142a = new ArrayList<>();

    /* compiled from: ViewPropertyAnimatorCompatSet.java */
    /* loaded from: classes.dex */
    class a extends k0 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f146a = false;

        /* renamed from: b  reason: collision with root package name */
        private int f147b = 0;

        a() {
        }

        void a() {
            this.f147b = 0;
            this.f146a = false;
            h.this.b();
        }

        @Override // androidx.core.view.k0, androidx.core.view.j0
        public void b(View view) {
            int i = this.f147b + 1;
            this.f147b = i;
            if (i == h.this.f142a.size()) {
                j0 j0Var = h.this.f145d;
                if (j0Var != null) {
                    j0Var.b(null);
                }
                a();
            }
        }

        @Override // androidx.core.view.k0, androidx.core.view.j0
        public void c(View view) {
            if (!this.f146a) {
                this.f146a = true;
                j0 j0Var = h.this.f145d;
                if (j0Var != null) {
                    j0Var.c(null);
                }
            }
        }
    }

    public h a(i0 i0Var) {
        if (!this.e) {
            this.f142a.add(i0Var);
        }
        return this;
    }

    void b() {
        this.e = false;
    }

    public void c() {
        if (!this.e) {
            Iterator<i0> it = this.f142a.iterator();
            while (it.hasNext()) {
                i0 next = it.next();
                long j = this.f143b;
                if (j >= 0) {
                    next.a(j);
                }
                Interpolator interpolator = this.f144c;
                if (interpolator != null) {
                    next.a(interpolator);
                }
                if (this.f145d != null) {
                    next.a(this.f);
                }
                next.e();
            }
            this.e = true;
        }
    }

    public h a(i0 i0Var, i0 i0Var2) {
        this.f142a.add(i0Var);
        i0Var2.b(i0Var.b());
        this.f142a.add(i0Var2);
        return this;
    }

    public void a() {
        if (this.e) {
            Iterator<i0> it = this.f142a.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.e = false;
        }
    }

    public h a(long j) {
        if (!this.e) {
            this.f143b = j;
        }
        return this;
    }

    public h a(Interpolator interpolator) {
        if (!this.e) {
            this.f144c = interpolator;
        }
        return this;
    }

    public h a(j0 j0Var) {
        if (!this.e) {
            this.f145d = j0Var;
        }
        return this;
    }
}
