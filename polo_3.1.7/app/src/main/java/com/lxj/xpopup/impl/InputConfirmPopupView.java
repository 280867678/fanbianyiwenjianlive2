package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Color;
import android.support.annotation.NonNull;
import android.support.v7.widget.AppCompatEditText;
import android.text.TextUtils;
import android.view.View;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import e.q.c.d.e;
import e.q.c.f.c;

/* loaded from: classes.dex */
public class InputConfirmPopupView extends ConfirmPopupView implements View.OnClickListener {
    public AppCompatEditText B;
    public e.q.c.d.a C;
    public e D;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InputConfirmPopupView.this.B.setBackgroundDrawable(c.a(c.a(InputConfirmPopupView.this.getResources(), InputConfirmPopupView.this.B.getMeasuredWidth(), Color.parseColor("#888888")), c.a(InputConfirmPopupView.this.getResources(), InputConfirmPopupView.this.B.getMeasuredWidth(), e.q.c.a.b())));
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
    public void k() {
        this.B = (AppCompatEditText) findViewById(R$id.tv_input);
        this.B.setVisibility(0);
        super.k();
        if (!TextUtils.isEmpty(this.x)) {
            this.B.setHint(this.x);
        }
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.t) {
            e.q.c.d.a aVar = this.C;
            if (aVar != null) {
                aVar.onCancel();
            }
            c();
        } else if (view == this.u) {
            e eVar = this.D;
            if (eVar != null) {
                eVar.a(this.B.getText().toString().trim());
            }
            if (this.f2849b.f11556d.booleanValue()) {
                c();
            }
        }
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView
    public void q() {
        super.q();
        c.a(this.B, e.q.c.a.b());
        this.B.post(new a());
    }

    public void setListener(e eVar, e.q.c.d.a aVar) {
        this.C = aVar;
        this.D = eVar;
    }
}
