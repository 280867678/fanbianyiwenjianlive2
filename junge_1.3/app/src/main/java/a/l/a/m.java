package a.l.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public class m extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1048a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f1049b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Fragment f1050c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ k f1051d;

    public m(k kVar, ViewGroup viewGroup, View view, Fragment fragment) {
        this.f1051d = kVar;
        this.f1048a = viewGroup;
        this.f1049b = view;
        this.f1050c = fragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1048a.endViewTransition(this.f1049b);
        Animator g2 = this.f1050c.g();
        this.f1050c.U(null);
        if (g2 != null && this.f1048a.indexOfChild(this.f1049b) < 0) {
            k kVar = this.f1051d;
            Fragment fragment = this.f1050c;
            kVar.e0(fragment, fragment.u(), 0, 0, false);
        }
    }
}
