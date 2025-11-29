package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0621f;
import androidx.lifecycle.AbstractC0623h;

/* loaded from: classes.dex */
class FragmentStateAdapter$5 implements AbstractC0621f {

    /* renamed from: a */
    final /* synthetic */ Handler f4131a;

    /* renamed from: b */
    final /* synthetic */ Runnable f4132b;

    @Override // androidx.lifecycle.AbstractC0621f
    /* renamed from: c */
    public void mo23871c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
        if (enumC0619a == AbstractC0618e.EnumC0619a.ON_DESTROY) {
            this.f4131a.removeCallbacks(this.f4132b);
            abstractC0623h.getLifecycle().mo24995c(this);
        }
    }
}
