package com.one.cucumber.game.components;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.p292ui.main.IncomeActivity;
import com.one.cucumber.p292ui.pay.game.GameExchangeActivity;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.p292ui.video.C10537c;

/* loaded from: classes4.dex */
public class GameHeaderOptView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    private ImageView f29606a;

    public GameHeaderOptView(Context context) {
        super(context);
        m41220a();
    }

    public GameHeaderOptView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m41220a();
    }

    public GameHeaderOptView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m41220a();
    }

    /* renamed from: a */
    private void m41220a() {
        LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.component_game_header_opt_view, (ViewGroup) this, true);
        this.f29606a = (ImageView) findViewById(C8607R.C8610id.iv_give_vip);
        this.f29606a.setVisibility(8);
        findViewById(C8607R.C8610id.btn_recharge).setOnClickListener(this);
        findViewById(C8607R.C8610id.btn_withdraw).setOnClickListener(this);
        findViewById(C8607R.C8610id.btn_exchange).setOnClickListener(this);
    }

    public void setShowGiveVip(boolean z) {
        this.f29606a.setVisibility(z ? 0 : 8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (getContext() != null) {
            if (view.getId() == C8607R.C8610id.btn_recharge) {
                WalletActivity.m38329a(getContext(), 1);
            } else if (view.getId() == C8607R.C8610id.btn_withdraw) {
                if (C10537c.m36867b(getContext())) {
                    getContext().startActivity(new Intent(getContext(), IncomeActivity.class));
                }
            } else if (view.getId() == C8607R.C8610id.btn_exchange) {
                GameExchangeActivity.m38424a(getContext());
            }
        }
    }
}
