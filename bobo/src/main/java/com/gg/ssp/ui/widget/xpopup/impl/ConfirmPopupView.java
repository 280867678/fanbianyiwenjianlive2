package com.gg.ssp.ui.widget.xpopup.impl;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.gg.ssp.R;
import com.gg.ssp.ui.widget.xpopup.c.a;
import com.gg.ssp.ui.widget.xpopup.c.b;
import com.gg.ssp.ui.widget.xpopup.core.CenterPopupView;

public class ConfirmPopupView extends CenterPopupView implements View.OnClickListener {
    a h;
    b i;
    TextView j;
    TextView k;
    TextView l;
    TextView m;
    String n;
    String o;
    String p;
    String q;
    boolean r = false;

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    public void q() {
    }

    public ConfirmPopupView(@NonNull Context context) {
        super(context);
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView, com.gg.ssp.ui.widget.xpopup.core.CenterPopupView
    public int getImplLayoutId() {
        return this.g != 0 ? this.g : R.layout.ssp_popup_center_confirm;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView, com.gg.ssp.ui.widget.xpopup.core.CenterPopupView
    public void i() {
        super.i();
        this.j = (TextView) findViewById(R.id.tv_title);
        this.k = (TextView) findViewById(R.id.tv_content);
        this.l = (TextView) findViewById(R.id.tv_cancel);
        this.m = (TextView) findViewById(R.id.tv_confirm);
        if (this.g == 0) {
            q();
        }
        this.l.setOnClickListener(this);
        this.m.setOnClickListener(this);
        if (!TextUtils.isEmpty(this.n)) {
            this.j.setText(this.n);
        } else {
            this.j.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.o)) {
            this.k.setText(this.o);
        } else {
            this.k.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.p)) {
            this.l.setText(this.p);
        }
        if (!TextUtils.isEmpty(this.q)) {
            this.m.setText(this.q);
        }
        if (this.r) {
            this.l.setVisibility(8);
        }
    }

    public void onClick(View view) {
        if (view == this.l) {
            a aVar = this.h;
            if (aVar != null) {
                aVar.a();
            }
            l();
        } else if (view == this.m) {
            b bVar = this.i;
            if (bVar != null) {
                bVar.a();
            }
            if (this.a.d.booleanValue()) {
                l();
            }
        }
    }
}
