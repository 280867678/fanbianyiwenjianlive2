package com.bilibili.boxing_impl.p130ui;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/* renamed from: com.bilibili.boxing_impl.ui.a */
/* loaded from: classes.dex */
public class BoxingBaseFragment extends Fragment {

    /* renamed from: a */
    private boolean f10639a;

    /* renamed from: b */
    private boolean f10640b;

    /* renamed from: a */
    void mo27758a(boolean z) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (this.f10639a) {
            mo27758a(this.f10640b);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (getActivity() == null) {
            this.f10639a = true;
            this.f10640b = z;
            return;
        }
        mo27758a(z);
    }
}
