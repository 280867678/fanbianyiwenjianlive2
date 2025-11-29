package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;

/* renamed from: com.slzhibo.library.ui.view.custom.AddressInfoView */
/* loaded from: classes2.dex */
public class AddressInfoView extends RelativeLayout {

    /* renamed from: b */
    public Context f5917b;

    /* renamed from: c */
    public TextView f5918c;

    /* renamed from: d */
    public TextView f5919d;

    public AddressInfoView(Context context) {
        super(context);
        this.f5917b = context;
        m16618a();
    }

    /* renamed from: a */
    public final void m16618a() {
        RelativeLayout.inflate(this.f5917b, R$layout.fq_hd_address_info_view, this);
        this.f5918c = (TextView) findViewById(R$id.tv_address);
        this.f5919d = (TextView) findViewById(R$id.tv_has_given_prize);
    }

    public void setText(String str) {
        this.f5918c.setText(str);
    }

    public void showHasGivePrizeBtn(View.OnClickListener onClickListener) {
        this.f5919d.setVisibility(0);
        this.f5919d.setOnClickListener(onClickListener);
    }
}
