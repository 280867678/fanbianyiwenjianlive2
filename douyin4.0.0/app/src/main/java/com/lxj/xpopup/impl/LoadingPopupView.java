package com.lxj.xpopup.impl;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4885R;
import com.lxj.xpopup.core.CenterPopupView;

/* loaded from: classes2.dex */
public class LoadingPopupView extends CenterPopupView {

    /* renamed from: d */
    private TextView f28048d;

    /* renamed from: e */
    private String f28049e;

    public LoadingPopupView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return this.f27871b != 0 ? this.f27871b : C4885R.C4888layout._xpopup_center_impl_loading;
    }

    /* renamed from: a */
    public LoadingPopupView m12955a(int i) {
        this.f27871b = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f28048d = (TextView) findViewById(C4885R.C4887id.tv_title);
        m12953b();
    }

    /* renamed from: b */
    protected void m12953b() {
        TextView textView;
        if (this.f28049e != null && (textView = this.f28048d) != null) {
            textView.setVisibility(0);
            this.f28048d.setText(this.f28049e);
        }
    }

    /* renamed from: a */
    public LoadingPopupView m12954a(String str) {
        this.f28049e = str;
        m12953b();
        return this;
    }
}
