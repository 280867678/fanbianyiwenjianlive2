package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Build;
import android.support.annotation.AbstractC0208af;

/* renamed from: android.support.transition.a */
/* loaded from: classes3.dex */
class C0596a {

    /* renamed from: a */
    private static final AbstractC0649d f2587a;

    C0596a() {
    }

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            f2587a = new C0648c();
        } else {
            f2587a = new C0642b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m70664a(@AbstractC0208af Animator animator, @AbstractC0208af AnimatorListenerAdapter animatorListenerAdapter) {
        f2587a.mo70574a(animator, animatorListenerAdapter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m70665a(@AbstractC0208af Animator animator) {
        f2587a.mo70575a(animator);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m70663b(@AbstractC0208af Animator animator) {
        f2587a.mo70573b(animator);
    }
}
