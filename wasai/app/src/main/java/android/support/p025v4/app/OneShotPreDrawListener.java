package android.support.p025v4.app;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: android.support.v4.app.ab */
/* loaded from: classes.dex */
class OneShotPreDrawListener implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a */
    private final View f1586a;

    /* renamed from: b */
    private ViewTreeObserver f1587b;

    /* renamed from: c */
    private final Runnable f1588c;

    private OneShotPreDrawListener(View view, Runnable runnable) {
        this.f1586a = view;
        this.f1587b = view.getViewTreeObserver();
        this.f1588c = runnable;
    }

    /* renamed from: a */
    public static OneShotPreDrawListener m24847a(View view, Runnable runnable) {
        OneShotPreDrawListener abVar = new OneShotPreDrawListener(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(abVar);
        view.addOnAttachStateChangeListener(abVar);
        return abVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m24848a();
        this.f1588c.run();
        return true;
    }

    /* renamed from: a */
    public void m24848a() {
        if (this.f1587b.isAlive()) {
            this.f1587b.removeOnPreDrawListener(this);
        } else {
            this.f1586a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f1586a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f1587b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m24848a();
    }
}
