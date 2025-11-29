package tencent.p180f1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import tencent.p180f1.DefaultItemAnimator;

/* compiled from: DefaultItemAnimator.java */
/* renamed from: tencent.f1.g */
/* loaded from: classes.dex */
public class C1808g extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ DefaultItemAnimator.C1803d f8656a;

    /* renamed from: b */
    public final /* synthetic */ ViewPropertyAnimator f8657b;

    /* renamed from: c */
    public final /* synthetic */ View f8658c;
    public final /* synthetic */ DefaultItemAnimator this$0;

    public C1808g(DefaultItemAnimator cVar, DefaultItemAnimator.C1803d dVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.this$0 = cVar;
        this.f8656a = dVar;
        this.f8657b = viewPropertyAnimator;
        this.f8658c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f8657b.setListener(null);
        this.f8658c.setAlpha(1.0f);
        this.f8658c.setTranslationX(0.0f);
        this.f8658c.setTranslationY(0.0f);
        this.this$0.m12227d(this.f8656a.f8634a);
        this.this$0.f8630r.remove(this.f8656a.f8634a);
        this.this$0.m8808p();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        DefaultItemAnimator cVar = this.this$0;
        RecyclerView.AbstractC0155d0 d0Var = this.f8656a.f8634a;
        Objects.requireNonNull(cVar);
    }
}
