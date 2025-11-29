package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.AbstractC0608f;
import androidx.lifecycle.AbstractC0610h;

/* loaded from: classes.dex */
class FragmentStateAdapter$5 implements AbstractC0608f {

    /* renamed from: a */
    final /* synthetic */ Handler f4140a;

    /* renamed from: b */
    final /* synthetic */ Runnable f4141b;

    @Override // androidx.lifecycle.AbstractC0608f
    /* renamed from: c */
    public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
        if (enumC0606a == AbstractC0605e.EnumC0606a.ON_DESTROY) {
            this.f4140a.removeCallbacks(this.f4141b);
            abstractC0610h.getLifecycle().mo3580c(this);
        }
    }
}
