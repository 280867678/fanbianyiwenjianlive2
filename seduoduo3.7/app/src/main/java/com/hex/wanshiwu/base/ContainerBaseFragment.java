package com.hex.wanshiwu.base;

import android.app.Activity;
import android.content.Context;
import com.hex.wanshiwu.ui.CommonNavBar;

/* loaded from: classes2.dex */
public abstract class ContainerBaseFragment extends BaseFragment {
    @Override // com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Ia */
    public void mo14959Ia() {
        CommonNavBar commonNavBar = this.f28540ea;
        if (commonNavBar != null) {
            commonNavBar.setOnNavbarClickListener(new CommonNavBar.OnNavBarClicked() { // from class: com.hex.wanshiwu.base.ContainerBaseFragment.1
                @Override // com.hex.wanshiwu.p344ui.CommonNavBar.OnNavBarClicked
                /* renamed from: a */
                public void mo14731a() {
                    ContainerBaseFragment.this.f28537ba.finish();
                }

                @Override // com.hex.wanshiwu.p344ui.CommonNavBar.OnNavBarClicked
                /* renamed from: b */
                public void mo14730b() {
                }
            });
        }
        mo14758a(this.f28540ea);
    }

    @Override // com.hex.wanshiwu.base.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9105a(Context context) {
        super.mo9105a(context);
        try {
            this.f28541fa = (BaseActivityWithNavBar) context;
            this.f28540ea = this.f28541fa.getNavBar();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public abstract void mo14758a(CommonNavBar commonNavBar);

    @Override // com.hex.wanshiwu.base.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo14958a(Activity activity) {
        super.mo14958a(activity);
        try {
            this.f28541fa = (BaseActivityWithNavBar) activity;
            this.f28540ea = this.f28541fa.getNavBar();
        } catch (Exception unused) {
        }
    }
}
