package p006b.p028g.p038l;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Objects;

/* renamed from: b.g.l.r */
/* loaded from: classes.dex */
public final class ViewTreeObserver$OnPreDrawListenerC1145r implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    private final View f5778a;

    /* renamed from: b */
    private ViewTreeObserver f5779b;

    /* renamed from: c */
    private final Runnable f5780c;

    private ViewTreeObserver$OnPreDrawListenerC1145r(View view, Runnable runnable) {
        this.f5778a = view;
        this.f5779b = view.getViewTreeObserver();
        this.f5780c = runnable;
    }

    /* renamed from: a */
    public static ViewTreeObserver$OnPreDrawListenerC1145r m21606a(View view, Runnable runnable) {
        Objects.requireNonNull(view, "view == null");
        Objects.requireNonNull(runnable, "runnable == null");
        ViewTreeObserver$OnPreDrawListenerC1145r viewTreeObserver$OnPreDrawListenerC1145r = new ViewTreeObserver$OnPreDrawListenerC1145r(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserver$OnPreDrawListenerC1145r);
        view.addOnAttachStateChangeListener(viewTreeObserver$OnPreDrawListenerC1145r);
        return viewTreeObserver$OnPreDrawListenerC1145r;
    }

    /* renamed from: b */
    public void m21605b() {
        (this.f5779b.isAlive() ? this.f5779b : this.f5778a.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.f5778a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m21605b();
        this.f5780c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f5779b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m21605b();
    }
}
