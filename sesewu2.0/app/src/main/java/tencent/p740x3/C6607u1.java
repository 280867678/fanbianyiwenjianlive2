package tencent.p740x3;

import android.app.Activity;
import android.view.ViewTreeObserver;
import tencent.p740x3.C6634w1;

/* renamed from: tencent.x3.u1 */
/* loaded from: classes.dex */
public final class C6607u1 implements C6634w1.AbstractC6636b {

    /* renamed from: a */
    public final /* synthetic */ C6618v1 f24669a;

    /* renamed from: tencent.x3.u1$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC6608a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f24670a;

        public ViewTreeObserver$OnGlobalLayoutListenerC6608a(Activity activity) {
            this.f24670a = activity;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            this.f24670a.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            C6618v1 v1Var = C6607u1.this.f24669a;
            this.f24670a.getApplication();
            if (v1Var.f24703e != null) {
                C6634w1 a = C6634w1.m1498a();
                C6634w1.AbstractC6636b bVar = v1Var.f24703e;
                synchronized (a.f24791b) {
                    a.f24791b.remove(bVar);
                }
                v1Var.f24703e = null;
            }
            C6618v1.m1509b(C6607u1.this.f24669a, this.f24670a, "onGlobalLayout", "fl.layout.time", "fl.layout.runtime.memory", "fl.layout.system.memory");
            C6618v1 v1Var2 = C6607u1.this.f24669a;
            v1Var2.f24705g = true;
            if (v1Var2.f24704f) {
                v1Var2.m1508c();
            }
        }
    }

    public C6607u1(C6618v1 v1Var) {
        this.f24669a = v1Var;
    }

    @Override // tencent.p740x3.C6634w1.AbstractC6636b
    /* renamed from: a */
    public final void mo1478a() {
    }

    @Override // tencent.p740x3.C6634w1.AbstractC6636b
    /* renamed from: a */
    public final void mo1477a(Activity activity) {
        activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC6608a(activity));
    }

    @Override // tencent.p740x3.C6634w1.AbstractC6636b
    /* renamed from: b */
    public final void mo1476b(Activity activity) {
    }

    @Override // tencent.p740x3.C6634w1.AbstractC6636b
    /* renamed from: c */
    public final void mo1475c(Activity activity) {
        C6618v1.m1509b(this.f24669a, activity, "onActivityResumed", "fl.resume.time", "fl.resume.runtime.memory", "fl.resume.system.memory");
    }
}
