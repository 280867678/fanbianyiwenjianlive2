package com.bilibili.boxing_impl.p137ui;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/* renamed from: com.bilibili.boxing_impl.ui.a */
/* loaded from: classes.dex */
public class BoxingBaseFragment extends Fragment {

    /* renamed from: a */
    private boolean f12157a;

    /* renamed from: b */
    private boolean f12158b;

    /* renamed from: a */
    void mo31637a(boolean z) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (this.f12157a) {
            mo31637a(this.f12158b);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (getActivity() == null) {
            this.f12157a = true;
            this.f12158b = z;
            return;
        }
        mo31637a(z);
    }
}
