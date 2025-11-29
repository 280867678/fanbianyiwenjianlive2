package b.b.a.a.g;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2106a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f2107b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2108c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f2109d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f2110e;

    public d(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i, boolean z) {
        this.f2110e = bottomAppBar;
        this.f2107b = actionMenuView;
        this.f2108c = i;
        this.f2109d = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f2106a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (!this.f2106a) {
            BottomAppBar bottomAppBar = this.f2110e;
            ActionMenuView actionMenuView = this.f2107b;
            int i = this.f2108c;
            boolean z = this.f2109d;
            int i2 = BottomAppBar.b0;
            actionMenuView.setTranslationX(bottomAppBar.z(actionMenuView, i, z));
        }
    }
}
