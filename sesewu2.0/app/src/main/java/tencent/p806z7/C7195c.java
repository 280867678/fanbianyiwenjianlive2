package tencent.p806z7;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;
import java.util.Objects;

/* compiled from: BottomAppBar.java */
/* renamed from: tencent.z7.c */
/* loaded from: classes.dex */
public class C7195c extends AnimatorListenerAdapter {

    /* renamed from: a */
    public boolean f27384a;

    /* renamed from: b */
    public final /* synthetic */ ActionMenuView f27385b;

    /* renamed from: c */
    public final /* synthetic */ int f27386c;

    /* renamed from: d */
    public final /* synthetic */ boolean f27387d;
    public final /* synthetic */ BottomAppBar this$0;

    public C7195c(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i, boolean z) {
        this.this$0 = bottomAppBar;
        this.f27385b = actionMenuView;
        this.f27386c = i;
        this.f27387d = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f27384a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (!this.f27384a) {
            BottomAppBar bottomAppBar = this.this$0;
            int i = bottomAppBar.f2026n0;
            boolean z = i != 0;
            if (i != 0) {
                bottomAppBar.f2026n0 = 0;
                bottomAppBar.getMenu().clear();
                bottomAppBar.m12445n(i);
            }
            BottomAppBar bottomAppBar2 = this.this$0;
            ActionMenuView actionMenuView = this.f27385b;
            int i2 = this.f27386c;
            boolean z2 = this.f27387d;
            Objects.requireNonNull(bottomAppBar2);
            RunnableC7196d dVar = new RunnableC7196d(bottomAppBar2, actionMenuView, i2, z2);
            if (z) {
                actionMenuView.post(dVar);
            } else {
                dVar.run();
            }
        }
    }
}
