package a.l.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public class n extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1052a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f1053b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Fragment f1054c;

    public n(k kVar, ViewGroup viewGroup, View view, Fragment fragment) {
        this.f1052a = viewGroup;
        this.f1053b = view;
        this.f1054c = fragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1052a.endViewTransition(this.f1053b);
        animator.removeListener(this);
        Fragment fragment = this.f1054c;
        View view = fragment.F;
        if (view != null && fragment.z) {
            view.setVisibility(8);
        }
    }
}
