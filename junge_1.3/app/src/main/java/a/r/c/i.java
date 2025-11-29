package a.r.c;

import a.r.c.k;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class i extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.a f1295a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1296b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f1297c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ k f1298d;

    public i(k kVar, k.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f1298d = kVar;
        this.f1295a = aVar;
        this.f1296b = viewPropertyAnimator;
        this.f1297c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1296b.setListener(null);
        this.f1297c.setAlpha(1.0f);
        this.f1297c.setTranslationX(0.0f);
        this.f1297c.setTranslationY(0.0f);
        this.f1298d.c(this.f1295a.f1303a);
        this.f1298d.r.remove(this.f1295a.f1303a);
        this.f1298d.k();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        k kVar = this.f1298d;
        RecyclerView.z zVar = this.f1295a.f1303a;
        kVar.getClass();
    }
}
