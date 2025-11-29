package a.r.c;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class f extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.z f1281a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1282b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f1283c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ k f1284d;

    public f(k kVar, RecyclerView.z zVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f1284d = kVar;
        this.f1281a = zVar;
        this.f1282b = viewPropertyAnimator;
        this.f1283c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1282b.setListener(null);
        this.f1283c.setAlpha(1.0f);
        this.f1284d.c(this.f1281a);
        this.f1284d.q.remove(this.f1281a);
        this.f1284d.k();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f1284d.getClass();
    }
}
