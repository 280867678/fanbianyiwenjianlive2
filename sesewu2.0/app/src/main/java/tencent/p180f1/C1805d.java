package tencent.p180f1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;

/* compiled from: DefaultItemAnimator.java */
/* renamed from: tencent.f1.d */
/* loaded from: classes.dex */
public class C1805d extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ RecyclerView.AbstractC0155d0 f8645a;

    /* renamed from: b */
    public final /* synthetic */ ViewPropertyAnimator f8646b;

    /* renamed from: c */
    public final /* synthetic */ View f8647c;
    public final /* synthetic */ DefaultItemAnimator this$0;

    public C1805d(DefaultItemAnimator cVar, RecyclerView.AbstractC0155d0 d0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.this$0 = cVar;
        this.f8645a = d0Var;
        this.f8646b = viewPropertyAnimator;
        this.f8647c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f8646b.setListener(null);
        this.f8647c.setAlpha(1.0f);
        this.this$0.m12227d(this.f8645a);
        this.this$0.f8629q.remove(this.f8645a);
        this.this$0.m8808p();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Objects.requireNonNull(this.this$0);
    }
}
