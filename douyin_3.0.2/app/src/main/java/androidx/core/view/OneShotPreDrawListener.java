package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.view.y */
/* loaded from: classes.dex */
public final class OneShotPreDrawListener implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a */
    private final View f4170a;

    /* renamed from: b */
    private ViewTreeObserver f4171b;

    /* renamed from: c */
    private final Runnable f4172c;

    private OneShotPreDrawListener(View view, Runnable runnable) {
        this.f4170a = view;
        this.f4171b = view.getViewTreeObserver();
        this.f4172c = runnable;
    }

    @NonNull
    /* renamed from: a */
    public static OneShotPreDrawListener m34613a(@NonNull View view, @NonNull Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        } else if (runnable != null) {
            OneShotPreDrawListener yVar = new OneShotPreDrawListener(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(yVar);
            view.addOnAttachStateChangeListener(yVar);
            return yVar;
        } else {
            throw new NullPointerException("runnable == null");
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m34614a();
        this.f4172c.run();
        return true;
    }

    /* renamed from: a */
    public void m34614a() {
        if (this.f4171b.isAlive()) {
            this.f4171b.removeOnPreDrawListener(this);
        } else {
            this.f4170a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f4170a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f4171b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m34614a();
    }
}
