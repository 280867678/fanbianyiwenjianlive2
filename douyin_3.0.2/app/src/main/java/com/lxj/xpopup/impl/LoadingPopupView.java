package com.lxj.xpopup.impl;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4496R;
import com.lxj.xpopup.core.CenterPopupView;

/* loaded from: classes2.dex */
public class LoadingPopupView extends CenterPopupView {

    /* renamed from: d */
    private TextView f25864d;

    /* renamed from: e */
    private String f25865e;

    public LoadingPopupView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return this.f25687b != 0 ? this.f25687b : C4496R.C4499layout._xpopup_center_impl_loading;
    }

    /* renamed from: a */
    public LoadingPopupView m10543a(int i) {
        this.f25687b = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        this.f25864d = (TextView) findViewById(C4496R.C4498id.tv_title);
        m10541b();
    }

    /* renamed from: b */
    protected void m10541b() {
        TextView textView;
        if (this.f25865e != null && (textView = this.f25864d) != null) {
            textView.setVisibility(0);
            this.f25864d.setText(this.f25865e);
        }
    }

    /* renamed from: a */
    public LoadingPopupView m10542a(String str) {
        this.f25865e = str;
        m10541b();
        return this;
    }
}
