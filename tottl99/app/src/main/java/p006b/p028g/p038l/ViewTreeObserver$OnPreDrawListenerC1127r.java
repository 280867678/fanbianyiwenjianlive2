package p006b.p028g.p038l;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Objects;

/* renamed from: b.g.l.r */
/* loaded from: classes.dex */
public final class ViewTreeObserver$OnPreDrawListenerC1127r implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    private final View f5772a;

    /* renamed from: b */
    private ViewTreeObserver f5773b;

    /* renamed from: c */
    private final Runnable f5774c;

    private ViewTreeObserver$OnPreDrawListenerC1127r(View view, Runnable runnable) {
        this.f5772a = view;
        this.f5773b = view.getViewTreeObserver();
        this.f5774c = runnable;
    }

    /* renamed from: a */
    public static ViewTreeObserver$OnPreDrawListenerC1127r m6242a(View view, Runnable runnable) {
        Objects.requireNonNull(view, "view == null");
        Objects.requireNonNull(runnable, "runnable == null");
        ViewTreeObserver$OnPreDrawListenerC1127r viewTreeObserver$OnPreDrawListenerC1127r = new ViewTreeObserver$OnPreDrawListenerC1127r(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserver$OnPreDrawListenerC1127r);
        view.addOnAttachStateChangeListener(viewTreeObserver$OnPreDrawListenerC1127r);
        return viewTreeObserver$OnPreDrawListenerC1127r;
    }

    /* renamed from: b */
    public void mo6094b() {
        (this.f5773b.isAlive() ? this.f5773b : this.f5772a.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.f5772a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        mo6094b();
        this.f5774c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f5773b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        mo6094b();
    }
}
