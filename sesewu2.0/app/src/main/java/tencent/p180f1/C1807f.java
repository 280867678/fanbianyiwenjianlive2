package tencent.p180f1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;

/* compiled from: DefaultItemAnimator.java */
/* renamed from: tencent.f1.f */
/* loaded from: classes.dex */
public class C1807f extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ RecyclerView.AbstractC0155d0 f8651a;

    /* renamed from: b */
    public final /* synthetic */ int f8652b;

    /* renamed from: c */
    public final /* synthetic */ View f8653c;

    /* renamed from: d */
    public final /* synthetic */ int f8654d;

    /* renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f8655e;
    public final /* synthetic */ DefaultItemAnimator this$0;

    public C1807f(DefaultItemAnimator cVar, RecyclerView.AbstractC0155d0 d0Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
        this.this$0 = cVar;
        this.f8651a = d0Var;
        this.f8652b = i;
        this.f8653c = view;
        this.f8654d = i2;
        this.f8655e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f8652b != 0) {
            this.f8653c.setTranslationX(0.0f);
        }
        if (this.f8654d != 0) {
            this.f8653c.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f8655e.setListener(null);
        this.this$0.m12227d(this.f8651a);
        this.this$0.f8628p.remove(this.f8651a);
        this.this$0.m8808p();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Objects.requireNonNull(this.this$0);
    }
}
