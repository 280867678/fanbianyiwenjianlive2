package tencent.p458o0;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Objects;

/* renamed from: tencent.o0.o */
/* loaded from: classes.dex */
public final class OneShotPreDrawListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final View f15280a;

    /* renamed from: b */
    public ViewTreeObserver f15281b;

    /* renamed from: c */
    public final Runnable f15282c;

    public OneShotPreDrawListener(View view, Runnable runnable) {
        this.f15280a = view;
        this.f15281b = view.getViewTreeObserver();
        this.f15282c = runnable;
    }

    /* renamed from: a */
    public static OneShotPreDrawListener m6540a(View view, Runnable runnable) {
        Objects.requireNonNull(view, "view == null");
        OneShotPreDrawListener oVar = new OneShotPreDrawListener(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(oVar);
        view.addOnAttachStateChangeListener(oVar);
        return oVar;
    }

    /* renamed from: b */
    public void m6539b() {
        if (this.f15281b.isAlive()) {
            this.f15281b.removeOnPreDrawListener(this);
        } else {
            this.f15280a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f15280a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m6539b();
        this.f15282c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f15281b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m6539b();
    }
}
