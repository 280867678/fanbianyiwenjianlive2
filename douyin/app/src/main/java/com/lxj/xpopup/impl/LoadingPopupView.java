package com.lxj.xpopup.impl;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R;
import com.lxj.xpopup.core.CenterPopupView;

/* loaded from: classes2.dex */
public class LoadingPopupView extends CenterPopupView {
    private TextView F0;
    private String G0;

    public LoadingPopupView(@NonNull Context context) {
        super(context);
    }

    public LoadingPopupView a(int i) {
        this.D0 = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.D0;
        return i != 0 ? i : R.layout._xpopup_center_impl_loading;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public void l() {
        super.l();
        this.F0 = (TextView) findViewById(R.id.tv_title);
        u();
    }

    protected void u() {
        TextView textView;
        if (this.G0 != null && (textView = this.F0) != null) {
            textView.setVisibility(0);
            this.F0.setText(this.G0);
        }
    }

    public LoadingPopupView a(String str) {
        this.G0 = str;
        u();
        return this;
    }
}
