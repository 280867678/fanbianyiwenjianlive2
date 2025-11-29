package com.shizhefei.fragment;

import android.os.Bundle;
import android.support.p025v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class ProxyLazyFragment extends Fragment {

    /* renamed from: b */
    private FrameLayout f17832b;

    /* renamed from: a */
    private boolean f17831a = false;

    /* renamed from: c */
    private int f17833c = -1;

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f17832b = new FrameLayout(getContext());
        this.f17832b.setId(666);
        this.f17832b.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return this.f17832b;
    }

    @Override // android.support.p025v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f17833c = z ? 1 : 0;
        if (z && !this.f17831a && this.f17832b != null) {
            this.f17831a = true;
            m6454a();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        super.onViewCreated(view, bundle);
        int i = this.f17833c;
        if (i == -1) {
            z = getUserVisibleHint();
        } else {
            z = i == 1;
        }
        if (z && !this.f17831a) {
            this.f17831a = true;
            m6454a();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f17832b = null;
        this.f17831a = false;
    }

    /* renamed from: a */
    private void m6454a() {
        if (getChildFragmentManager().mo24728a(666) == null) {
            Bundle arguments = getArguments();
            Fragment instantiate = Fragment.instantiate(getContext(), arguments.getString("extra_class_name"));
            instantiate.setArguments((Bundle) arguments.getParcelable("extra_arguments"));
            getChildFragmentManager().mo24729a().mo24601b(666, instantiate).mo24596d();
        }
    }
}
