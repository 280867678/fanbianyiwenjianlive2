package com.one.cucumber.game.components;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.GameNoticeBean;

/* loaded from: classes4.dex */
public class GameNoticeView extends LinearLayout {

    /* renamed from: a */
    private TextView f29612a;

    public GameNoticeView(Context context) {
        super(context);
        m41217a();
    }

    public GameNoticeView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m41217a();
    }

    public GameNoticeView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m41217a();
    }

    /* renamed from: a */
    private void m41217a() {
        LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.component_game_notice_view, (ViewGroup) this, true);
        this.f29612a = (TextView) findViewById(C8607R.C8610id.tv_notice);
    }

    public void setNotice(GameNoticeBean gameNoticeBean) {
        if (gameNoticeBean == null || gameNoticeBean.getDays() <= 0) {
            setVisibility(8);
            return;
        }
        this.f29612a.setText(getContext().getString(C8607R.string.f_game_user_first_recharge, Integer.valueOf(gameNoticeBean.getDays())));
        setVisibility(0);
    }
}
