package com.lxj.xpopup.impl;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.CenterPopupView;
import p067e.p273q.p276c.XPopup;
import p067e.p273q.p276c.p279d.OnCancelListener;
import p067e.p273q.p276c.p279d.OnConfirmListener;

/* loaded from: classes.dex */
public class ConfirmPopupView extends CenterPopupView implements View.OnClickListener {

    /* renamed from: A */
    public boolean f4161A = false;

    /* renamed from: p */
    public OnCancelListener f4162p;

    /* renamed from: q */
    public OnConfirmListener f4163q;

    /* renamed from: r */
    public TextView f4164r;

    /* renamed from: s */
    public TextView f4165s;

    /* renamed from: t */
    public TextView f4166t;

    /* renamed from: u */
    public TextView f4167u;

    /* renamed from: v */
    public String f4168v;

    /* renamed from: w */
    public String f4169w;

    /* renamed from: x */
    public String f4170x;

    /* renamed from: y */
    public String f4171y;

    /* renamed from: z */
    public String f4172z;

    public ConfirmPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout._xpopup_center_impl_confirm;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo18592k() {
        super.mo18592k();
        this.f4164r = (TextView) findViewById(R$id.tv_title);
        this.f4165s = (TextView) findViewById(R$id.tv_content);
        this.f4166t = (TextView) findViewById(R$id.tv_cancel);
        this.f4167u = (TextView) findViewById(R$id.tv_confirm);
        mo18593q();
        this.f4166t.setOnClickListener(this);
        this.f4167u.setOnClickListener(this);
        if (!TextUtils.isEmpty(this.f4168v)) {
            this.f4164r.setText(this.f4168v);
        }
        if (!TextUtils.isEmpty(this.f4169w)) {
            this.f4165s.setText(this.f4169w);
        }
        if (!TextUtils.isEmpty(this.f4171y)) {
            this.f4166t.setText(this.f4171y);
        }
        if (!TextUtils.isEmpty(this.f4172z)) {
            this.f4167u.setText(this.f4172z);
        }
        if (this.f4161A) {
            this.f4166t.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f4166t) {
            OnCancelListener aVar = this.f4162p;
            if (aVar != null) {
                aVar.onCancel();
            }
            mo18613c();
        } else if (view == this.f4167u) {
            OnConfirmListener cVar = this.f4163q;
            if (cVar != null) {
                cVar.m4875a();
            }
            if (this.f4068b.f17253d.booleanValue()) {
                mo18613c();
            }
        }
    }

    /* renamed from: q */
    public void mo18593q() {
        this.f4166t.setTextColor(XPopup.m4897b());
        this.f4167u.setTextColor(XPopup.m4897b());
    }
}
