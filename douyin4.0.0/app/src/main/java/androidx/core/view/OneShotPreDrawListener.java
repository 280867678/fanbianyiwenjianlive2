package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.view.z */
/* loaded from: classes.dex */
public final class OneShotPreDrawListener implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a */
    private final View f5598a;

    /* renamed from: b */
    private ViewTreeObserver f5599b;

    /* renamed from: c */
    private final Runnable f5600c;

    private OneShotPreDrawListener(View view, Runnable runnable) {
        this.f5598a = view;
        this.f5599b = view.getViewTreeObserver();
        this.f5600c = runnable;
    }

    @NonNull
    /* renamed from: a */
    public static OneShotPreDrawListener m38317a(@NonNull View view, @NonNull Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        } else if (runnable != null) {
            OneShotPreDrawListener zVar = new OneShotPreDrawListener(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(zVar);
            view.addOnAttachStateChangeListener(zVar);
            return zVar;
        } else {
            throw new NullPointerException("runnable == null");
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m38318a();
        this.f5600c.run();
        return true;
    }

    /* renamed from: a */
    public void m38318a() {
        if (this.f5599b.isAlive()) {
            this.f5599b.removeOnPreDrawListener(this);
        } else {
            this.f5598a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f5598a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f5599b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m38318a();
    }
}
