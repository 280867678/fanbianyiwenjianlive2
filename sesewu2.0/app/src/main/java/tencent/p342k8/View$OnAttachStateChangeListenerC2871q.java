package tencent.p342k8;

import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;

/* compiled from: ViewUtils.java */
/* renamed from: tencent.k8.q */
/* loaded from: classes.dex */
public final class View$OnAttachStateChangeListenerC2871q implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        view.removeOnAttachStateChangeListener(this);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
