package tencent.p180f1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;

/* compiled from: DefaultItemAnimator.java */
/* renamed from: tencent.f1.e */
/* loaded from: classes.dex */
public class C1806e extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ RecyclerView.AbstractC0155d0 f8648a;

    /* renamed from: b */
    public final /* synthetic */ View f8649b;

    /* renamed from: c */
    public final /* synthetic */ ViewPropertyAnimator f8650c;
    public final /* synthetic */ DefaultItemAnimator this$0;

    public C1806e(DefaultItemAnimator cVar, RecyclerView.AbstractC0155d0 d0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.this$0 = cVar;
        this.f8648a = d0Var;
        this.f8649b = view;
        this.f8650c = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f8649b.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f8650c.setListener(null);
        this.this$0.m12227d(this.f8648a);
        this.this$0.f8627o.remove(this.f8648a);
        this.this$0.m8808p();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Objects.requireNonNull(this.this$0);
    }
}
