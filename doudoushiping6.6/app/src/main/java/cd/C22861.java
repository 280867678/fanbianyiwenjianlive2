package cd;

import android.support.annotation.RestrictTo;
import android.support.p019v4.view.ViewPropertyAnimatorCompat;
import android.support.p019v4.view.ViewPropertyAnimatorListener;
import android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̗̙̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22861 {
    private Interpolator mInterpolator;

    /* renamed from: ̗̖̖̖̖̗̙  reason: not valid java name and contains not printable characters */
    ViewPropertyAnimatorListener f69355;

    /* renamed from: ̙̗̖̙̙̖  reason: not valid java name and contains not printable characters */
    private boolean f69359;

    /* renamed from: ̗̙̖̙̗̙̖  reason: not valid java name and contains not printable characters */
    private long f69357 = -1;

    /* renamed from: ̗̖̙̙̖̖̙  reason: not valid java name and contains not printable characters */
    private final ViewPropertyAnimatorListenerAdapter f69356 = new C22860(this);

    /* renamed from: ̙̖̙̖̙̖  reason: not valid java name and contains not printable characters */
    final ArrayList<ViewPropertyAnimatorCompat> f69358 = new ArrayList<>();

    /* renamed from: ̗ */
    public C22861 m68906(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat) {
        if (!this.f69359) {
            this.f69358.add(viewPropertyAnimatorCompat);
        }
        return this;
    }

    /* renamed from: ̗ */
    public C22861 m68905(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat, ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2) {
        this.f69358.add(viewPropertyAnimatorCompat);
        viewPropertyAnimatorCompat2.setStartDelay(viewPropertyAnimatorCompat.getDuration());
        this.f69358.add(viewPropertyAnimatorCompat2);
        return this;
    }

    public void start() {
        if (!this.f69359) {
            Iterator<ViewPropertyAnimatorCompat> it2 = this.f69358.iterator();
            while (it2.hasNext()) {
                ViewPropertyAnimatorCompat next = it2.next();
                long j = this.f69357;
                if (j >= 0) {
                    next.setDuration(j);
                }
                Interpolator interpolator = this.mInterpolator;
                if (interpolator != null) {
                    next.setInterpolator(interpolator);
                }
                if (this.f69355 != null) {
                    next.setListener(this.f69356);
                }
                next.start();
            }
            this.f69359 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̙̖̗̙̗  reason: not valid java name and contains not printable characters */
    public void m73304() {
        this.f69359 = false;
    }

    public void cancel() {
        if (this.f69359) {
            Iterator<ViewPropertyAnimatorCompat> it2 = this.f69358.iterator();
            while (it2.hasNext()) {
                it2.next().cancel();
            }
            this.f69359 = false;
        }
    }

    /* renamed from: ̗ */
    public C22861 m68907(long j) {
        if (!this.f69359) {
            this.f69357 = j;
        }
        return this;
    }

    /* renamed from: ̗ */
    public C22861 m68903(Interpolator interpolator) {
        if (!this.f69359) {
            this.mInterpolator = interpolator;
        }
        return this;
    }

    /* renamed from: ̗ */
    public C22861 m68904(ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        if (!this.f69359) {
            this.f69355 = viewPropertyAnimatorListener;
        }
        return this;
    }
}
