package tencent.p311j8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import tencent.p311j8.C2606h;

/* renamed from: tencent.j8.f */
/* loaded from: classes.dex */
public class FloatingActionButtonImpl extends AnimatorListenerAdapter {

    /* renamed from: a */
    public boolean f11625a;

    /* renamed from: b */
    public final /* synthetic */ boolean f11626b;

    /* renamed from: c */
    public final /* synthetic */ C2606h.AbstractC2612f f11627c;
    public final /* synthetic */ C2606h this$0;

    public FloatingActionButtonImpl(C2606h hVar, boolean z, C2606h.AbstractC2612f fVar) {
        this.this$0 = hVar;
        this.f11626b = z;
        this.f11627c = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f11625a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        C2606h hVar = this.this$0;
        hVar.f11662u = 0;
        hVar.f11656o = null;
        if (!this.f11625a) {
            FloatingActionButton floatingActionButton = hVar.f11666y;
            boolean z = this.f11626b;
            floatingActionButton.m11753b(z ? 8 : 4, z);
            C2606h.AbstractC2612f fVar = this.f11627c;
            if (fVar != null) {
                FloatingActionButton eVar = (FloatingActionButton) fVar;
                eVar.f11624a.mo118a(eVar.this$0);
            }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.this$0.f11666y.m11753b(0, this.f11626b);
        C2606h hVar = this.this$0;
        hVar.f11662u = 1;
        hVar.f11656o = animator;
        this.f11625a = false;
    }
}
