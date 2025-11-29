package com.gyf.barlibrary;

import android.support.p019v4.app.Fragment;

@Deprecated
/* loaded from: classes4.dex */
public abstract class ImmersionFragment extends Fragment {
    @Deprecated
    /* renamed from: a */
    protected boolean m45062a() {
        return true;
    }

    @Deprecated
    /* renamed from: b */
    protected abstract void m45061b();

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && isResumed()) {
            onResume();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint() && m45062a()) {
            m45061b();
        }
    }
}
