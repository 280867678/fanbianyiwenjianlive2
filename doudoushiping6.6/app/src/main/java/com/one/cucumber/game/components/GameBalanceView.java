package com.one.cucumber.game.components;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class GameBalanceView extends LinearLayout {

    /* renamed from: a */
    private TextView f29605a;

    public GameBalanceView(Context context) {
        super(context);
        m41221a();
    }

    public GameBalanceView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m41221a();
    }

    public GameBalanceView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m41221a();
    }

    /* renamed from: a */
    private void m41221a() {
        LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.component_game_balance_view, (ViewGroup) this, true);
        this.f29605a = (TextView) findViewById(C8607R.C8610id.tv_balance);
    }

    public void setGameBalance(String str) {
        this.f29605a.setText(getContext().getString(C8607R.string.f_game_balance, str));
    }

    public void setGameBalanceFetching() {
        this.f29605a.setText(getContext().getString(C8607R.string.f_game_balance, getContext().getString(C8607R.string.game_balance_fetching)));
    }

    public void setGameBalanceFetchFailed() {
        this.f29605a.setText(getContext().getString(C8607R.string.f_game_balance, getContext().getString(C8607R.string.game_balance_fetch_failed)));
    }
}
