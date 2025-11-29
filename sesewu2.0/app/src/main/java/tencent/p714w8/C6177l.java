package tencent.p714w8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: DropdownMenuEndIconDelegate.java */
/* renamed from: tencent.w8.l */
/* loaded from: classes.dex */
public class C6177l extends AnimatorListenerAdapter {
    public final /* synthetic */ DropdownMenuEndIconDelegate this$0;

    public C6177l(DropdownMenuEndIconDelegate hVar) {
        this.this$0 = hVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        DropdownMenuEndIconDelegate hVar = this.this$0;
        hVar.f23633c.setChecked(hVar.f23621j);
        this.this$0.f23627p.start();
    }
}
