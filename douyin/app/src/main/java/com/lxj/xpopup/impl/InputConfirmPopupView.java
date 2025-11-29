package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatEditText;
import com.lxj.xpopup.R;
import com.lxj.xpopup.b;
import com.lxj.xpopup.d.e;
import com.lxj.xpopup.e.c;

/* loaded from: classes2.dex */
public class InputConfirmPopupView extends ConfirmPopupView implements View.OnClickListener {
    AppCompatEditText R0;
    public String S0;
    com.lxj.xpopup.d.a T0;
    e U0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InputConfirmPopupView.this.R0.setBackgroundDrawable(c.a(c.a(InputConfirmPopupView.this.getResources(), InputConfirmPopupView.this.R0.getMeasuredWidth(), Color.parseColor("#888888")), c.a(InputConfirmPopupView.this.getResources(), InputConfirmPopupView.this.R0.getMeasuredWidth(), b.b())));
        }
    }

    public InputConfirmPopupView(@NonNull Context context) {
        super(context);
    }

    public AppCompatEditText getEditText() {
        return this.R0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.impl.ConfirmPopupView, com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public void l() {
        super.l();
        this.R0 = (AppCompatEditText) findViewById(R.id.et_input);
        this.R0.setVisibility(0);
        if (!TextUtils.isEmpty(this.N0)) {
            this.R0.setHint(this.N0);
        }
        if (!TextUtils.isEmpty(this.S0)) {
            this.R0.setText(this.S0);
            this.R0.setSelection(this.S0.length());
        }
        w();
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.J0) {
            com.lxj.xpopup.d.a aVar = this.T0;
            if (aVar != null) {
                aVar.onCancel();
            }
            c();
        } else if (view == this.K0) {
            e eVar = this.U0;
            if (eVar != null) {
                eVar.a(this.R0.getText().toString().trim());
            }
            if (this.o0.f8084d.booleanValue()) {
                c();
            }
        }
    }

    protected void w() {
        super.u();
        c.a(this.R0, b.b());
        this.R0.post(new a());
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView
    public InputConfirmPopupView a(int i) {
        this.D0 = i;
        return this;
    }

    public void a(e eVar, com.lxj.xpopup.d.a aVar) {
        this.T0 = aVar;
        this.U0 = eVar;
    }
}
