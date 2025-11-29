package tencent.p180f1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import tencent.p180f1.DefaultItemAnimator;

/* compiled from: DefaultItemAnimator.java */
/* renamed from: tencent.f1.h */
/* loaded from: classes.dex */
public class C1809h extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ DefaultItemAnimator.C1803d f8659a;

    /* renamed from: b */
    public final /* synthetic */ ViewPropertyAnimator f8660b;

    /* renamed from: c */
    public final /* synthetic */ View f8661c;
    public final /* synthetic */ DefaultItemAnimator this$0;

    public C1809h(DefaultItemAnimator cVar, DefaultItemAnimator.C1803d dVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.this$0 = cVar;
        this.f8659a = dVar;
        this.f8660b = viewPropertyAnimator;
        this.f8661c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f8660b.setListener(null);
        this.f8661c.setAlpha(1.0f);
        this.f8661c.setTranslationX(0.0f);
        this.f8661c.setTranslationY(0.0f);
        this.this$0.m12227d(this.f8659a.f8635b);
        this.this$0.f8630r.remove(this.f8659a.f8635b);
        this.this$0.m8808p();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        DefaultItemAnimator cVar = this.this$0;
        RecyclerView.AbstractC0155d0 d0Var = this.f8659a.f8635b;
        Objects.requireNonNull(cVar);
    }
}
