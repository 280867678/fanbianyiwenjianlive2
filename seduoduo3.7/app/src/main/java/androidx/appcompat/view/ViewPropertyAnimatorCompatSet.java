package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ViewPropertyAnimatorCompatSet {

    /* renamed from: c */
    public Interpolator f559c;

    /* renamed from: d */
    public ViewPropertyAnimatorListener f560d;

    /* renamed from: e */
    public boolean f561e;

    /* renamed from: b */
    public long f558b = -1;

    /* renamed from: f */
    public final ViewPropertyAnimatorListenerAdapter f562f = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.1

        /* renamed from: a */
        public boolean f563a = false;

        /* renamed from: b */
        public int f564b = 0;

        /* renamed from: a */
        public void m42346a() {
            this.f564b = 0;
            this.f563a = false;
            ViewPropertyAnimatorCompatSet.this.m42348b();
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo39524b(View view) {
            int i = this.f564b + 1;
            this.f564b = i;
            if (i == ViewPropertyAnimatorCompatSet.this.f557a.size()) {
                ViewPropertyAnimatorListener viewPropertyAnimatorListener = ViewPropertyAnimatorCompatSet.this.f560d;
                if (viewPropertyAnimatorListener != null) {
                    viewPropertyAnimatorListener.mo39524b(null);
                }
                m42346a();
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo39523c(View view) {
            if (!this.f563a) {
                this.f563a = true;
                ViewPropertyAnimatorListener viewPropertyAnimatorListener = ViewPropertyAnimatorCompatSet.this.f560d;
                if (viewPropertyAnimatorListener != null) {
                    viewPropertyAnimatorListener.mo39523c(null);
                }
            }
        }
    };

    /* renamed from: a */
    public final ArrayList<ViewPropertyAnimatorCompat> f557a = new ArrayList<>();

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m42351a(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat) {
        if (!this.f561e) {
            this.f557a.add(viewPropertyAnimatorCompat);
        }
        return this;
    }

    /* renamed from: b */
    public void m42348b() {
        this.f561e = false;
    }

    /* renamed from: c */
    public void m42347c() {
        if (!this.f561e) {
            Iterator<ViewPropertyAnimatorCompat> it = this.f557a.iterator();
            while (it.hasNext()) {
                ViewPropertyAnimatorCompat next = it.next();
                long j = this.f558b;
                if (j >= 0) {
                    next.m39534a(j);
                }
                Interpolator interpolator = this.f559c;
                if (interpolator != null) {
                    next.m39532a(interpolator);
                }
                if (this.f560d != null) {
                    next.m39531a(this.f562f);
                }
                next.m39526c();
            }
            this.f561e = true;
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m42350a(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat, ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2) {
        this.f557a.add(viewPropertyAnimatorCompat);
        viewPropertyAnimatorCompat2.m39527b(viewPropertyAnimatorCompat.m39529b());
        this.f557a.add(viewPropertyAnimatorCompat2);
        return this;
    }

    /* renamed from: a */
    public void m42354a() {
        if (this.f561e) {
            Iterator<ViewPropertyAnimatorCompat> it = this.f557a.iterator();
            while (it.hasNext()) {
                it.next().m39536a();
            }
            this.f561e = false;
        }
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m42353a(long j) {
        if (!this.f561e) {
            this.f558b = j;
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m42352a(Interpolator interpolator) {
        if (!this.f561e) {
            this.f559c = interpolator;
        }
        return this;
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompatSet m42349a(ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        if (!this.f561e) {
            this.f560d = viewPropertyAnimatorListener;
        }
        return this;
    }
}
