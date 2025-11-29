package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatEditText;
import com.lxj.xpopup.C4496R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.p252b.OnCancelListener;
import com.lxj.xpopup.p252b.OnInputConfirmListener;
import com.lxj.xpopup.p253c.XPopupUtils;

/* loaded from: classes2.dex */
public class InputConfirmPopupView extends ConfirmPopupView implements View.OnClickListener {

    /* renamed from: u */
    AppCompatEditText f25859u;

    /* renamed from: v */
    public String f25860v;

    /* renamed from: w */
    OnCancelListener f25861w;

    /* renamed from: x */
    OnInputConfirmListener f25862x;

    public InputConfirmPopupView(@NonNull Context context) {
        super(context);
    }

    /* renamed from: b */
    public InputConfirmPopupView mo10547a(int i) {
        this.f25687b = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.impl.ConfirmPopupView, com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        this.f25859u = (AppCompatEditText) findViewById(C4496R.C4498id.et_input);
        this.f25859u.setVisibility(0);
        if (!TextUtils.isEmpty(this.f25853q)) {
            this.f25859u.setHint(this.f25853q);
        }
        if (!TextUtils.isEmpty(this.f25860v)) {
            this.f25859u.setText(this.f25860v);
            this.f25859u.setSelection(this.f25860v.length());
        }
        m10544v();
    }

    public AppCompatEditText getEditText() {
        return this.f25859u;
    }

    /* renamed from: v */
    protected void m10544v() {
        super.m10551b();
        XPopupUtils.m10683a(this.f25859u, XPopup.m10784b());
        this.f25859u.post(new Runnable() { // from class: com.lxj.xpopup.impl.InputConfirmPopupView.1
            @Override // java.lang.Runnable
            public void run() {
                InputConfirmPopupView.this.f25859u.setBackgroundDrawable(XPopupUtils.m10687a(XPopupUtils.m10688a(InputConfirmPopupView.this.getResources(), InputConfirmPopupView.this.f25859u.getMeasuredWidth(), Color.parseColor("#888888")), XPopupUtils.m10688a(InputConfirmPopupView.this.getResources(), InputConfirmPopupView.this.f25859u.getMeasuredWidth(), XPopup.m10784b())));
            }
        });
    }

    /* renamed from: a */
    public void m10546a(OnInputConfirmListener eVar, OnCancelListener aVar) {
        this.f25861w = aVar;
        this.f25862x = eVar;
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f25849h) {
            OnCancelListener aVar = this.f25861w;
            if (aVar != null) {
                aVar.m10779a();
            }
            mo10588n();
        } else if (view == this.f25850i) {
            OnInputConfirmListener eVar = this.f25862x;
            if (eVar != null) {
                eVar.m10729a(this.f25859u.getText().toString().trim());
            }
            if (this.f25667k.f25786d.booleanValue()) {
                mo10588n();
            }
        }
    }
}
