package a.h.j;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class k implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: b  reason: collision with root package name */
    public final View f907b;

    /* renamed from: c  reason: collision with root package name */
    public ViewTreeObserver f908c;

    /* renamed from: d  reason: collision with root package name */
    public final Runnable f909d;

    public k(View view, Runnable runnable) {
        this.f907b = view;
        this.f908c = view.getViewTreeObserver();
        this.f909d = runnable;
    }

    public static k a(View view, Runnable runnable) {
        if (view != null) {
            k kVar = new k(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(kVar);
            view.addOnAttachStateChangeListener(kVar);
            return kVar;
        }
        throw new NullPointerException("view == null");
    }

    public void b() {
        (this.f908c.isAlive() ? this.f908c : this.f907b.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.f907b.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f909d.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f908c = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
