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
    ViewPropertyAnimatorListener f629b;

    /* renamed from: d */
    private Interpolator f631d;

    /* renamed from: e */
    private boolean f632e;

    /* renamed from: c */
    private long f630c = -1;

    /* renamed from: f */
    private final ViewPropertyAnimatorListenerAdapter f633f = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.view.h.1

        /* renamed from: b */
        private boolean f635b = false;

        /* renamed from: c */
        private int f636c = 0;

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo28499a(View view) {
            if (!this.f635b) {
                this.f635b = true;
                if (ViewPropertyAnimatorCompatSet.this.f629b != null) {
                    ViewPropertyAnimatorCompatSet.this.f629b.mo28499a(null);
                }
            }
        }

        /* renamed from: a */
        void m38357a() {
            this.f636c = 0;
            this.f635b = false;
            ViewPropertyAnimatorCompatSet.this.m38359b();
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo28498b(View view) {
            int i = this.f636c + 1;
            this.f636c = i;
            if (i == ViewPropertyAnimatorCompatSet.this.f628a.size()) {
                if (ViewPropertyAnimatorCompatSet.this.f629b != null) {
                    ViewPropertyAnimatorCompatSet.this.f629b.mo28498b(null);
                }
                m38357a();
            }
        }
    };

    /* renamed from: a */
    final ArrayList<ViewPropertyAnimatorCompat> f628a = new ArrayList<>();

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m38362a(ViewPropertyAnimatorCompat ahVar) {
        if (!this.f632e) {
            this.f628a.add(ahVar);
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m38361a(ViewPropertyAnimatorCompat ahVar, ViewPropertyAnimatorCompat ahVar2) {
        this.f628a.add(ahVar);
        ahVar2.m34821b(ahVar.m34831a());
        this.f628a.add(ahVar2);
        return this;
    }

    /* renamed from: a */
    public void m38365a() {
        if (!this.f632e) {
            Iterator<ViewPropertyAnimatorCompat> it = this.f628a.iterator();
            while (it.hasNext()) {
                ViewPropertyAnimatorCompat next = it.next();
                long j = this.f630c;
                if (j >= 0) {
                    next.m34829a(j);
                }
                Interpolator interpolator = this.f631d;
                if (interpolator != null) {
                    next.m34827a(interpolator);
                }
                if (this.f629b != null) {
                    next.m34826a(this.f633f);
                }
                next.m34815e();
            }
            this.f632e = true;
        }
    }

    /* renamed from: b */
    void m38359b() {
        this.f632e = false;
    }

    /* renamed from: c */
    public void m38358c() {
        if (this.f632e) {
            Iterator<ViewPropertyAnimatorCompat> it = this.f628a.iterator();
            while (it.hasNext()) {
                it.next().m34817d();
            }
            this.f632e = false;
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m38364a(long j) {
        if (!this.f632e) {
            this.f630c = j;
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m38363a(Interpolator interpolator) {
        if (!this.f632e) {
            this.f631d = interpolator;
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m38360a(ViewPropertyAnimatorListener aiVar) {
        if (!this.f632e) {
            this.f629b = aiVar;
        }
        return this;
    }
}
