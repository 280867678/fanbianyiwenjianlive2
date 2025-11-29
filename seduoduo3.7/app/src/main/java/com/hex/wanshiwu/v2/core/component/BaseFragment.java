package com.hex.wanshiwu.v2.core.component;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: com.hex.wanshiwu.v2.core.component.BaseFragment */
/* loaded from: classes2.dex */
public abstract class BaseFragment extends Fragment {

    /* renamed from: ba */
    public Unbinder f29026ba;

    /* renamed from: ca */
    public CompositeDisposable f29027ca = new CompositeDisposable();

    @LayoutRes
    /* renamed from: Ia */
    public abstract int mo8968Ia();

    /* renamed from: Ja */
    public void mo9255Ja() {
    }

    /* renamed from: Ka */
    public void mo8967Ka() {
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    /* renamed from: a */
    public View mo9145a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(mo8968Ia(), viewGroup, false);
        this.f29026ba = ButterKnife.m36112a(this, inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m38720h(false);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: la */
    public void mo9833la() {
        this.f29026ba.mo8934a();
        this.f29027ca.mo124a();
        super.mo9833la();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NonNull View view, @Nullable Bundle bundle) {
        super.mo9235a(view, bundle);
        mo9255Ja();
        mo8967Ka();
    }
}
