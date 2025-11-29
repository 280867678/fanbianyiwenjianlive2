package com.huawei.hms.common.internal;

import android.app.Fragment;
import android.os.Bundle;
import android.util.SparseArray;
import com.huawei.hms.p313c.HuaweiApiClient;

/* loaded from: classes.dex */
public class AutoLifecycleFragment extends Fragment {

    /* renamed from: a */
    private final SparseArray<C3249a> f15478a = new SparseArray<>();

    /* renamed from: b */
    private boolean f15479b;

    /* renamed from: com.huawei.hms.common.internal.AutoLifecycleFragment$a */
    /* loaded from: classes.dex */
    private class C3249a {

        /* renamed from: a */
        public final HuaweiApiClient f15480a;
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f15479b = true;
        for (int i = 0; i < this.f15478a.size(); i++) {
            this.f15478a.valueAt(i).f15480a.mo9245a(null);
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f15479b = false;
        for (int i = 0; i < this.f15478a.size(); i++) {
            this.f15478a.valueAt(i).f15480a.mo9247a();
        }
    }
}
