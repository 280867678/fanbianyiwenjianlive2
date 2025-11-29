package com;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: ۖۖۢۖۢۖۢۖۖۢۢۢۖۢۢۢۢۖۢۢۢۢۢۖۖۢۖۢۢۖ */
/* renamed from: com.pf */
/* loaded from: classes6.dex */
public class ViewTreeObserver$OnPreDrawListenerC11263pf implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final View f38520a;

    /* renamed from: b */
    public ViewTreeObserver f38521b;

    /* renamed from: c */
    public final Runnable f38522c;

    public ViewTreeObserver$OnPreDrawListenerC11263pf(View view, Runnable runnable) {
        this.f38520a = view;
        this.f38521b = view.getViewTreeObserver();
        this.f38522c = runnable;
    }

    /* renamed from: a */
    public static ViewTreeObserver$OnPreDrawListenerC11263pf m34082a(View view, Runnable runnable) {
        ViewTreeObserver$OnPreDrawListenerC11263pf pfVar = new ViewTreeObserver$OnPreDrawListenerC11263pf(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(pfVar);
        view.addOnAttachStateChangeListener(pfVar);
        return pfVar;
    }

    /* renamed from: a */
    public void m34083a() {
        (this.f38521b.isAlive() ? this.f38521b : this.f38520a.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.f38520a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m34083a();
        this.f38522c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f38521b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m34083a();
    }
}
