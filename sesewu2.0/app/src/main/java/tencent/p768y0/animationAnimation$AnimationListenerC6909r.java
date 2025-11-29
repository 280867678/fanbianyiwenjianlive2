package tencent.p768y0;

import android.view.ViewGroup;
import android.view.animation.Animation;
import tencent.p334k0.CancellationSignal;
import tencent.p768y0.C6906q0;
import tencent.p768y0.FragmentManager;

/* compiled from: FragmentAnim.java */
/* renamed from: tencent.y0.r  reason: invalid class name */
/* loaded from: classes.dex */
public class animationAnimation$AnimationListenerC6909r implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f26097a;

    /* renamed from: b */
    public final /* synthetic */ Fragment f26098b;

    /* renamed from: c */
    public final /* synthetic */ C6906q0.AbstractC6907a f26099c;

    /* renamed from: d */
    public final /* synthetic */ CancellationSignal f26100d;

    /* compiled from: FragmentAnim.java */
    /* renamed from: tencent.y0.r$a */
    /* loaded from: classes.dex */
    public class RunnableC6910a implements Runnable {
        public RunnableC6910a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (animationAnimation$AnimationListenerC6909r.this.f26098b.m896z() != null) {
                animationAnimation$AnimationListenerC6909r.this.f26098b.m942O0(null);
                animationAnimation$AnimationListenerC6909r rVar = animationAnimation$AnimationListenerC6909r.this;
                ((FragmentManager.C6855d) rVar.f26099c).m1026a(rVar.f26098b, rVar.f26100d);
            }
        }
    }

    public animationAnimation$AnimationListenerC6909r(ViewGroup viewGroup, Fragment mVar, C6906q0.AbstractC6907a aVar, CancellationSignal aVar2) {
        this.f26097a = viewGroup;
        this.f26098b = mVar;
        this.f26099c = aVar;
        this.f26100d = aVar2;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f26097a.post(new RunnableC6910a());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
