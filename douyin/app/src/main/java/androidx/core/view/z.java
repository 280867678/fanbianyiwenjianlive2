package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* compiled from: OneShotPreDrawListener.java */
/* loaded from: classes.dex */
public final class z implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    private final View o0;
    private ViewTreeObserver p0;
    private final Runnable q0;

    private z(View view, Runnable runnable) {
        this.o0 = view;
        this.p0 = view.getViewTreeObserver();
        this.q0 = runnable;
    }

    @NonNull
    public static z a(@NonNull View view, @NonNull Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        } else if (runnable != null) {
            z zVar = new z(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(zVar);
            view.addOnAttachStateChangeListener(zVar);
            return zVar;
        } else {
            throw new NullPointerException("runnable == null");
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        a();
        this.q0.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.p0 = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        a();
    }

    public void a() {
        if (this.p0.isAlive()) {
            this.p0.removeOnPreDrawListener(this);
        } else {
            this.o0.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.o0.removeOnAttachStateChangeListener(this);
    }
}
