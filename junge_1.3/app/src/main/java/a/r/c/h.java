package a.r.c;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class h extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.z f1289a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1290b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f1291c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1292d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1293e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ k f1294f;

    public h(k kVar, RecyclerView.z zVar, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1294f = kVar;
        this.f1289a = zVar;
        this.f1290b = i;
        this.f1291c = view;
        this.f1292d = i2;
        this.f1293e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f1290b != 0) {
            this.f1291c.setTranslationX(0.0f);
        }
        if (this.f1292d != 0) {
            this.f1291c.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1293e.setListener(null);
        this.f1294f.c(this.f1289a);
        this.f1294f.p.remove(this.f1289a);
        this.f1294f.k();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f1294f.getClass();
    }
}
