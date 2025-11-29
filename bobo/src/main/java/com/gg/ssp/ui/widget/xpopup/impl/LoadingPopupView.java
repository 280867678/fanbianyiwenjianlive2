package com.gg.ssp.ui.widget.xpopup.impl;

import android.content.Context;
import android.support.annotation.NonNull;
import android.widget.TextView;
import com.gg.ssp.R;
import com.gg.ssp.ui.widget.xpopup.core.CenterPopupView;

public class LoadingPopupView extends CenterPopupView {
    private TextView h;
    private String i;

    public LoadingPopupView(@NonNull Context context) {
        super(context);
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView, com.gg.ssp.ui.widget.xpopup.core.CenterPopupView
    public int getImplLayoutId() {
        return this.g != 0 ? this.g : R.layout.ssp_popup_center_impl_loading;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView, com.gg.ssp.ui.widget.xpopup.core.CenterPopupView
    public void i() {
        super.i();
        this.h = (TextView) findViewById(R.id.tv_title);
        q();
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    public void q() {
        TextView textView;
        if (this.i != null && (textView = this.h) != null) {
            textView.setVisibility(0);
            this.h.setText(this.i);
        }
    }
}
