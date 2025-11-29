package cd;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22516 extends AnimatorListenerAdapter {

    /* renamed from: ̙̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22499 f68345;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22516(C22499 r1) {
        this.f68345 = r1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        ArrayList arrayList;
        arrayList = this.f68345.f68314;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC22482) arrayList2.get(i)).onAnimationStart(this.f68345);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        arrayList = this.f68345.f68314;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC22482) arrayList2.get(i)).onAnimationEnd(this.f68345);
        }
    }
}
