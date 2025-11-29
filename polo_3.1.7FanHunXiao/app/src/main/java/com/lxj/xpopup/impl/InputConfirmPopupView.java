package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Color;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.AppCompatEditText;
import android.text.TextUtils;
import android.view.View;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import p067e.p273q.p276c.XPopup;
import p067e.p273q.p276c.p279d.OnCancelListener;
import p067e.p273q.p276c.p279d.OnInputConfirmListener;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* loaded from: classes.dex */
public class InputConfirmPopupView extends ConfirmPopupView implements View.OnClickListener {

    /* renamed from: B */
    public AppCompatEditText f4175B;

    /* renamed from: C */
    public OnCancelListener f4176C;

    /* renamed from: D */
    public OnInputConfirmListener f4177D;

    /* renamed from: com.lxj.xpopup.impl.InputConfirmPopupView$a */
    /* loaded from: classes.dex */
    public class RunnableC1763a implements Runnable {
        public RunnableC1763a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InputConfirmPopupView.this.f4175B.setBackgroundDrawable(XPopupUtils.m4769a(XPopupUtils.m4770a(InputConfirmPopupView.this.getResources(), InputConfirmPopupView.this.f4175B.getMeasuredWidth(), Color.parseColor("#888888")), XPopupUtils.m4770a(InputConfirmPopupView.this.getResources(), InputConfirmPopupView.this.f4175B.getMeasuredWidth(), XPopup.m4897b())));
        }
    }

    public InputConfirmPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout._xpopup_center_impl_confirm;
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo18592k() {
        this.f4175B = (AppCompatEditText) findViewById(R$id.tv_input);
        this.f4175B.setVisibility(0);
        super.mo18592k();
        if (!TextUtils.isEmpty(this.f4170x)) {
            this.f4175B.setHint(this.f4170x);
        }
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f4166t) {
            OnCancelListener aVar = this.f4176C;
            if (aVar != null) {
                aVar.onCancel();
            }
            mo18613c();
        } else if (view == this.f4167u) {
            OnInputConfirmListener eVar = this.f4177D;
            if (eVar != null) {
                eVar.m4872a(this.f4175B.getText().toString().trim());
            }
            if (this.f4068b.f17253d.booleanValue()) {
                mo18613c();
            }
        }
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView
    /* renamed from: q */
    public void mo18593q() {
        super.mo18593q();
        XPopupUtils.m4765a(this.f4175B, XPopup.m4897b());
        this.f4175B.post(new RunnableC1763a());
    }

    public void setListener(OnInputConfirmListener eVar, OnCancelListener aVar) {
        this.f4176C = aVar;
        this.f4177D = eVar;
    }
}
