package android.support.p036v7.view;

import android.support.p025v4.view.ViewPropertyAnimatorCompat;
import android.support.p025v4.view.ViewPropertyAnimatorListener;
import android.support.p025v4.view.ViewPropertyAnimatorListenerAdapter;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: android.support.v7.view.h */
/* loaded from: classes.dex */
public class ViewPropertyAnimatorCompatSet {

    /* renamed from: b */
    ViewPropertyAnimatorListener f3098b;

    /* renamed from: d */
    private Interpolator f3100d;

    /* renamed from: e */
    private boolean f3101e;

    /* renamed from: c */
    private long f3099c = -1;

    /* renamed from: f */
    private final ViewPropertyAnimatorListenerAdapter f3102f = new ViewPropertyAnimatorListenerAdapter() { // from class: android.support.v7.view.h.1

        /* renamed from: b */
        private boolean f3104b = false;

        /* renamed from: c */
        private int f3105c = 0;

        @Override // android.support.p025v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p025v4.view.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo21949a(View view) {
            if (!this.f3104b) {
                this.f3104b = true;
                if (ViewPropertyAnimatorCompatSet.this.f3098b != null) {
                    ViewPropertyAnimatorCompatSet.this.f3098b.mo21949a(null);
                }
            }
        }

        /* renamed from: a */
        void m23057a() {
            this.f3105c = 0;
            this.f3104b = false;
            ViewPropertyAnimatorCompatSet.this.m23059b();
        }

        @Override // android.support.p025v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p025v4.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo21948b(View view) {
            int i = this.f3105c + 1;
            this.f3105c = i;
            if (i == ViewPropertyAnimatorCompatSet.this.f3097a.size()) {
                if (ViewPropertyAnimatorCompatSet.this.f3098b != null) {
                    ViewPropertyAnimatorCompatSet.this.f3098b.mo21948b(null);
                }
                m23057a();
            }
        }
    };

    /* renamed from: a */
    final ArrayList<ViewPropertyAnimatorCompat> f3097a = new ArrayList<>();

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m23062a(ViewPropertyAnimatorCompat zVar) {
        if (!this.f3101e) {
            this.f3097a.add(zVar);
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m23061a(ViewPropertyAnimatorCompat zVar, ViewPropertyAnimatorCompat zVar2) {
        this.f3097a.add(zVar);
        zVar2.m23617b(zVar.m23626a());
        this.f3097a.add(zVar2);
        return this;
    }

    /* renamed from: a */
    public void m23065a() {
        if (!this.f3101e) {
            Iterator<ViewPropertyAnimatorCompat> it2 = this.f3097a.iterator();
            while (it2.hasNext()) {
                ViewPropertyAnimatorCompat next = it2.next();
                long j = this.f3099c;
                if (j >= 0) {
                    next.m23624a(j);
                }
                Interpolator interpolator = this.f3100d;
                if (interpolator != null) {
                    next.m23620a(interpolator);
                }
                if (this.f3098b != null) {
                    next.m23623a(this.f3102f);
                }
                next.m23616c();
            }
            this.f3101e = true;
        }
    }

    /* renamed from: b */
    void m23059b() {
        this.f3101e = false;
    }

    /* renamed from: c */
    public void m23058c() {
        if (this.f3101e) {
            Iterator<ViewPropertyAnimatorCompat> it2 = this.f3097a.iterator();
            while (it2.hasNext()) {
                it2.next().m23619b();
            }
            this.f3101e = false;
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m23064a(long j) {
        if (!this.f3101e) {
            this.f3099c = j;
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m23060a(Interpolator interpolator) {
        if (!this.f3101e) {
            this.f3100d = interpolator;
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m23063a(ViewPropertyAnimatorListener aaVar) {
        if (!this.f3101e) {
            this.f3098b = aaVar;
        }
        return this;
    }
}
