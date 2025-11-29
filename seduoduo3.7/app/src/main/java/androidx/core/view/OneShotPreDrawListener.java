package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public final class OneShotPreDrawListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final View f3596a;

    /* renamed from: b */
    public ViewTreeObserver f3597b;

    /* renamed from: c */
    public final Runnable f3598c;

    public OneShotPreDrawListener(View view, Runnable runnable) {
        this.f3596a = view;
        this.f3597b = view.getViewTreeObserver();
        this.f3598c = runnable;
    }

    @NonNull
    /* renamed from: a */
    public static OneShotPreDrawListener m39681a(@NonNull View view, @NonNull Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        } else if (runnable != null) {
            OneShotPreDrawListener oneShotPreDrawListener = new OneShotPreDrawListener(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(oneShotPreDrawListener);
            view.addOnAttachStateChangeListener(oneShotPreDrawListener);
            return oneShotPreDrawListener;
        } else {
            throw new NullPointerException("runnable == null");
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m39682a();
        this.f3598c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f3597b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m39682a();
    }

    /* renamed from: a */
    public void m39682a() {
        if (this.f3597b.isAlive()) {
            this.f3597b.removeOnPreDrawListener(this);
        } else {
            this.f3596a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f3596a.removeOnAttachStateChangeListener(this);
    }
}
