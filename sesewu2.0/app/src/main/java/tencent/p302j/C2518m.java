package tencent.p302j;

import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.ViewPropertyAnimatorListenerAdapter;

/* compiled from: AppCompatDelegateImpl.java */
/* renamed from: tencent.j.m */
/* loaded from: classes.dex */
public class C2518m extends ViewPropertyAnimatorListenerAdapter {
    public final /* synthetic */ AppCompatDelegateImpl this$0;

    public C2518m(AppCompatDelegateImpl iVar) {
        this.this$0 = iVar;
    }

    @Override // tencent.p458o0.ViewPropertyAnimatorListener
    /* renamed from: b */
    public void mo5149b(View view) {
        this.this$0.f11050o.setAlpha(1.0f);
        this.this$0.f11053r.m6504d(null);
        this.this$0.f11053r = null;
    }

    @Override // tencent.p458o0.ViewPropertyAnimatorListenerAdapter, tencent.p458o0.ViewPropertyAnimatorListener
    /* renamed from: c */
    public void mo5148c(View view) {
        this.this$0.f11050o.setVisibility(0);
        this.this$0.f11050o.sendAccessibilityEvent(32);
        if (this.this$0.f11050o.getParent() instanceof View) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            ((View) this.this$0.f11050o.getParent()).requestApplyInsets();
        }
    }
}
