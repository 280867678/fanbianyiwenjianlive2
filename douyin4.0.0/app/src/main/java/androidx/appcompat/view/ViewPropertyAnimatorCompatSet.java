package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.h */
/* loaded from: classes.dex */
public class ViewPropertyAnimatorCompatSet {

    /* renamed from: b */
    ViewPropertyAnimatorListener f627b;

    /* renamed from: d */
    private Interpolator f629d;

    /* renamed from: e */
    private boolean f630e;

    /* renamed from: c */
    private long f628c = -1;

    /* renamed from: f */
    private final ViewPropertyAnimatorListenerAdapter f631f = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.view.h.1

        /* renamed from: b */
        private boolean f633b = false;

        /* renamed from: c */
        private int f634c = 0;

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo32343a(View view) {
            if (!this.f633b) {
                this.f633b = true;
                if (ViewPropertyAnimatorCompatSet.this.f627b != null) {
                    ViewPropertyAnimatorCompatSet.this.f627b.mo32343a(null);
                }
            }
        }

        /* renamed from: a */
        void m43281a() {
            this.f634c = 0;
            this.f633b = false;
            ViewPropertyAnimatorCompatSet.this.m43283b();
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo32342b(View view) {
            int i = this.f634c + 1;
            this.f634c = i;
            if (i == ViewPropertyAnimatorCompatSet.this.f626a.size()) {
                if (ViewPropertyAnimatorCompatSet.this.f627b != null) {
                    ViewPropertyAnimatorCompatSet.this.f627b.mo32342b(null);
                }
                m43281a();
            }
        }
    };

    /* renamed from: a */
    final ArrayList<ViewPropertyAnimatorCompat> f626a = new ArrayList<>();

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m43286a(ViewPropertyAnimatorCompat aiVar) {
        if (!this.f630e) {
            this.f626a.add(aiVar);
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m43285a(ViewPropertyAnimatorCompat aiVar, ViewPropertyAnimatorCompat aiVar2) {
        this.f626a.add(aiVar);
        aiVar2.m38573b(aiVar.m38583a());
        this.f626a.add(aiVar2);
        return this;
    }

    /* renamed from: a */
    public void m43289a() {
        if (!this.f630e) {
            Iterator<ViewPropertyAnimatorCompat> it = this.f626a.iterator();
            while (it.hasNext()) {
                ViewPropertyAnimatorCompat next = it.next();
                long j = this.f628c;
                if (j >= 0) {
                    next.m38581a(j);
                }
                Interpolator interpolator = this.f629d;
                if (interpolator != null) {
                    next.m38579a(interpolator);
                }
                if (this.f627b != null) {
                    next.m38578a(this.f631f);
                }
                next.m38567e();
            }
            this.f630e = true;
        }
    }

    /* renamed from: b */
    void m43283b() {
        this.f630e = false;
    }

    /* renamed from: c */
    public void m43282c() {
        if (this.f630e) {
            Iterator<ViewPropertyAnimatorCompat> it = this.f626a.iterator();
            while (it.hasNext()) {
                it.next().m38569d();
            }
            this.f630e = false;
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m43288a(long j) {
        if (!this.f630e) {
            this.f628c = j;
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m43287a(Interpolator interpolator) {
        if (!this.f630e) {
            this.f629d = interpolator;
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m43284a(ViewPropertyAnimatorListener ajVar) {
        if (!this.f630e) {
            this.f627b = ajVar;
        }
        return this;
    }
}
