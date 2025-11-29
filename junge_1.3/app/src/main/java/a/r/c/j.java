package a.r.c;

import a.r.c.k;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class j extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.a f1299a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1300b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f1301c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ k f1302d;

    public j(k kVar, k.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f1302d = kVar;
        this.f1299a = aVar;
        this.f1300b = viewPropertyAnimator;
        this.f1301c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1300b.setListener(null);
        this.f1301c.setAlpha(1.0f);
        this.f1301c.setTranslationX(0.0f);
        this.f1301c.setTranslationY(0.0f);
        this.f1302d.c(this.f1299a.f1304b);
        this.f1302d.r.remove(this.f1299a.f1304b);
        this.f1302d.k();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        k kVar = this.f1302d;
        RecyclerView.z zVar = this.f1299a.f1304b;
        kVar.getClass();
    }
}
