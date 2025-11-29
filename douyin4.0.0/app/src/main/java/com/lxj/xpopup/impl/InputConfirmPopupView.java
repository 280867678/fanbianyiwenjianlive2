package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatEditText;
import com.lxj.xpopup.C4885R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.p276b.OnCancelListener;
import com.lxj.xpopup.p276b.OnInputConfirmListener;
import com.lxj.xpopup.p277c.XPopupUtils;

/* loaded from: classes2.dex */
public class InputConfirmPopupView extends ConfirmPopupView implements View.OnClickListener {

    /* renamed from: u */
    AppCompatEditText f28043u;

    /* renamed from: v */
    public String f28044v;

    /* renamed from: w */
    OnCancelListener f28045w;

    /* renamed from: x */
    OnInputConfirmListener f28046x;

    public InputConfirmPopupView(@NonNull Context context) {
        super(context);
    }

    /* renamed from: b */
    public InputConfirmPopupView mo12959a(int i) {
        this.f27871b = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.impl.ConfirmPopupView, com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f28043u = (AppCompatEditText) findViewById(C4885R.C4887id.et_input);
        this.f28043u.setVisibility(0);
        if (!TextUtils.isEmpty(this.f28037q)) {
            this.f28043u.setHint(this.f28037q);
        }
        if (!TextUtils.isEmpty(this.f28044v)) {
            this.f28043u.setText(this.f28044v);
            this.f28043u.setSelection(this.f28044v.length());
        }
        m12956v();
    }

    public AppCompatEditText getEditText() {
        return this.f28043u;
    }

    /* renamed from: v */
    protected void m12956v() {
        super.m12963b();
        XPopupUtils.m13085a(this.f28043u, XPopup.m13186b());
        this.f28043u.post(new Runnable() { // from class: com.lxj.xpopup.impl.InputConfirmPopupView.1
            @Override // java.lang.Runnable
            public void run() {
                InputConfirmPopupView.this.f28043u.setBackgroundDrawable(XPopupUtils.m13089a(XPopupUtils.m13090a(InputConfirmPopupView.this.getResources(), InputConfirmPopupView.this.f28043u.getMeasuredWidth(), Color.parseColor("#888888")), XPopupUtils.m13090a(InputConfirmPopupView.this.getResources(), InputConfirmPopupView.this.f28043u.getMeasuredWidth(), XPopup.m13186b())));
            }
        });
    }

    /* renamed from: a */
    public void m12958a(OnInputConfirmListener eVar, OnCancelListener aVar) {
        this.f28045w = aVar;
        this.f28046x = eVar;
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f28033h) {
            OnCancelListener aVar = this.f28045w;
            if (aVar != null) {
                aVar.m13181a();
            }
            mo6285n();
        } else if (view == this.f28034i) {
            OnInputConfirmListener eVar = this.f28046x;
            if (eVar != null) {
                eVar.m13131a(this.f28043u.getText().toString().trim());
            }
            if (this.f27851k.f27970d.booleanValue()) {
                mo6285n();
            }
        }
    }
}
