package com.lxj.xpopup.impl;

import android.content.Context;
import android.support.annotation.NonNull;
import android.widget.TextView;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.CenterPopupView;

/* loaded from: classes.dex */
public class LoadingPopupView extends CenterPopupView {

    /* renamed from: p */
    public TextView f4179p;

    /* renamed from: q */
    public String f4180q;

    public LoadingPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout._xpopup_center_impl_loading;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo18592k() {
        super.mo18592k();
        this.f4179p = (TextView) findViewById(R$id.tv_title);
        if (this.f4180q != null) {
            this.f4179p.setVisibility(0);
            this.f4179p.setText(this.f4180q);
        }
    }
}
