package tencent.p302j;

import android.view.View;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.ViewPropertyAnimatorCompat;
import tencent.p458o0.ViewPropertyAnimatorListenerAdapter;

/* compiled from: AppCompatDelegateImpl.java */
/* renamed from: tencent.j.l */
/* loaded from: classes.dex */
public class RunnableC2516l implements Runnable {
    public final /* synthetic */ AppCompatDelegateImpl this$0;

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: tencent.j.l$a */
    /* loaded from: classes.dex */
    public class C2517a extends ViewPropertyAnimatorListenerAdapter {
        public C2517a() {
        }

        @Override // tencent.p458o0.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo5149b(View view) {
            RunnableC2516l.this.this$0.f11050o.setAlpha(1.0f);
            RunnableC2516l.this.this$0.f11053r.m6504d(null);
            RunnableC2516l.this.this$0.f11053r = null;
        }

        @Override // tencent.p458o0.ViewPropertyAnimatorListenerAdapter, tencent.p458o0.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo5148c(View view) {
            RunnableC2516l.this.this$0.f11050o.setVisibility(0);
        }
    }

    public RunnableC2516l(AppCompatDelegateImpl iVar) {
        this.this$0 = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppCompatDelegateImpl iVar = this.this$0;
        iVar.f11051p.showAtLocation(iVar.f11050o, 55, 0, 0);
        this.this$0.m8042J();
        if (this.this$0.m8029W()) {
            this.this$0.f11050o.setAlpha(0.0f);
            AppCompatDelegateImpl iVar2 = this.this$0;
            ViewPropertyAnimatorCompat b = ViewCompat.m6537b(iVar2.f11050o);
            b.m6507a(1.0f);
            iVar2.f11053r = b;
            ViewPropertyAnimatorCompat xVar = this.this$0.f11053r;
            C2517a aVar = new C2517a();
            View view = xVar.f15300a.get();
            if (view != null) {
                xVar.m6503e(view, aVar);
                return;
            }
            return;
        }
        this.this$0.f11050o.setAlpha(1.0f);
        this.this$0.f11050o.setVisibility(0);
    }
}
