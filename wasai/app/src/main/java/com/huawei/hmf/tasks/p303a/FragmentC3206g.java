package com.huawei.hmf.tasks.p303a;

import android.app.Activity;
import android.app.Fragment;
import com.huawei.hmf.tasks.AbstractC3207b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: com.huawei.hmf.tasks.a.g */
/* loaded from: classes.dex */
public final class FragmentC3206g extends Fragment {

    /* renamed from: b */
    private static final WeakHashMap<Activity, WeakReference<FragmentC3206g>> f15291b = new WeakHashMap<>();

    /* renamed from: a */
    private final List<WeakReference<AbstractC3207b<?>>> f15292a = new ArrayList();

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        synchronized (this.f15292a) {
            for (WeakReference<AbstractC3207b<?>> weakReference : this.f15292a) {
                AbstractC3207b<?> bVar = weakReference.get();
                if (bVar != null) {
                    bVar.mo9429a();
                }
            }
            this.f15292a.clear();
        }
    }
}
