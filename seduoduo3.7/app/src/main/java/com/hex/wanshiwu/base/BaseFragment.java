package com.hex.wanshiwu.base;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.hex.wanshiwu.ui.CommonNavBar;

/* loaded from: classes2.dex */
public abstract class BaseFragment extends Fragment {

    /* renamed from: ba */
    public BaseActivity f28537ba;

    /* renamed from: ca */
    public View f28538ca;

    /* renamed from: da */
    public Unbinder f28539da;

    /* renamed from: ea */
    public CommonNavBar f28540ea;

    /* renamed from: fa */
    public BaseActivityWithNavBar f28541fa;

    /* renamed from: ga */
    public boolean f28542ga = false;

    /* renamed from: ha */
    public boolean f28543ha = false;

    /* renamed from: ia */
    public boolean f28544ia = false;

    /* renamed from: ja */
    public Handler f28545ja;

    /* renamed from: Ia */
    public abstract void mo14959Ia();

    /* renamed from: Ja */
    public abstract void mo14760Ja();

    /* renamed from: Ka */
    public final void m14971Ka() {
        if (this.f28544ia && this.f28543ha) {
            mo14760Ja();
            this.f28544ia = false;
            this.f28543ha = false;
        }
    }

    /* renamed from: La */
    public void m14970La() {
    }

    @LayoutRes
    /* renamed from: Ma */
    public abstract int mo14759Ma();

    /* renamed from: Na */
    public void mo14776Na() {
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9105a(Context context) {
        super.mo9105a(context);
        if (context instanceof BaseActivity) {
            this.f28537ba = (BaseActivity) context;
        } else {
            this.f28537ba = (BaseActivity) m38733e();
        }
        try {
            this.f28541fa = (BaseActivityWithNavBar) context;
            this.f28540ea = this.f28541fa.getNavBar();
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        this.f28542ga = true;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: ja */
    public void mo10742ja() {
        Handler handler = this.f28545ja;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f28539da.mo8934a();
        super.mo10742ja();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: m */
    public void mo14969m(boolean z) {
        super.mo14969m(z);
        if (z) {
            this.f28543ha = true;
            m14971Ka();
            m14970La();
            return;
        }
        this.f28543ha = false;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo14958a(Activity activity) {
        super.mo14958a(activity);
        if (activity instanceof BaseActivity) {
            this.f28537ba = (BaseActivity) activity;
        } else {
            this.f28537ba = (BaseActivity) m38733e();
        }
        try {
            this.f28541fa = (BaseActivityWithNavBar) activity;
            this.f28540ea = this.f28541fa.getNavBar();
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    /* renamed from: a */
    public View mo9145a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.f28538ca == null) {
            if (mo14759Ma() != 0) {
                this.f28538ca = layoutInflater.inflate(mo14759Ma(), (ViewGroup) null);
            } else {
                throw new RuntimeException("must set a layout for this fragment");
            }
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f28538ca.getParent();
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.f28538ca);
        }
        this.f28539da = ButterKnife.m36112a(this, this.f28538ca);
        try {
            this.f28541fa = (BaseActivityWithNavBar) this.f28537ba;
            this.f28540ea = this.f28541fa.getNavBar();
        } catch (Exception unused) {
        }
        mo14959Ia();
        return this.f28538ca;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(View view, @Nullable Bundle bundle) {
        super.mo9235a(view, bundle);
        this.f28544ia = true;
        m14971Ka();
    }
}
