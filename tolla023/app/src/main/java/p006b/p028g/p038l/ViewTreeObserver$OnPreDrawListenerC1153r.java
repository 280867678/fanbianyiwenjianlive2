package p006b.p028g.p038l;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Objects;

/* renamed from: b.g.l.r */
/* loaded from: classes.dex */
public final class ViewTreeObserver$OnPreDrawListenerC1153r implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    private final View f5763a;

    /* renamed from: b */
    private ViewTreeObserver f5764b;

    /* renamed from: c */
    private final Runnable f5765c;

    private ViewTreeObserver$OnPreDrawListenerC1153r(View view, Runnable runnable) {
        this.f5763a = view;
        this.f5764b = view.getViewTreeObserver();
        this.f5765c = runnable;
    }

    /* renamed from: a */
    public static ViewTreeObserver$OnPreDrawListenerC1153r m22651a(View view, Runnable runnable) {
        Objects.requireNonNull(view, "view == null");
        Objects.requireNonNull(runnable, "runnable == null");
        ViewTreeObserver$OnPreDrawListenerC1153r viewTreeObserver$OnPreDrawListenerC1153r = new ViewTreeObserver$OnPreDrawListenerC1153r(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserver$OnPreDrawListenerC1153r);
        view.addOnAttachStateChangeListener(viewTreeObserver$OnPreDrawListenerC1153r);
        return viewTreeObserver$OnPreDrawListenerC1153r;
    }

    /* renamed from: b */
    public void m22650b() {
        (this.f5764b.isAlive() ? this.f5764b : this.f5763a.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.f5763a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m22650b();
        this.f5765c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f5764b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m22650b();
    }
}
