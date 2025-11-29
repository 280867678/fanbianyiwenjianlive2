package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0621f;
import androidx.lifecycle.AbstractC0623h;

/* loaded from: classes.dex */
class FragmentStateAdapter$5 implements AbstractC0621f {

    /* renamed from: a */
    final /* synthetic */ Handler f4146a;

    /* renamed from: b */
    final /* synthetic */ Runnable f4147b;

    @Override // androidx.lifecycle.AbstractC0621f
    /* renamed from: c */
    public void mo22826c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
        if (enumC0619a == AbstractC0618e.EnumC0619a.ON_DESTROY) {
            this.f4146a.removeCallbacks(this.f4147b);
            abstractC0623h.getLifecycle().mo23960c(this);
        }
    }
}
