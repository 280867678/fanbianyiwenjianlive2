package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.utils.CacheUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.LiveGamePrizeView */
/* loaded from: classes2.dex */
public class LiveGamePrizeView extends RelativeLayout {

    /* renamed from: b */
    public TextView f6172b;

    /* renamed from: c */
    public TextView f6173c;

    public LiveGamePrizeView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m16306a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_live_game_open_prize_view, this);
        this.f6172b = (TextView) findViewById(R$id.tv_game_title);
        this.f6173c = (TextView) findViewById(R$id.tv_game_content);
    }

    public LiveGamePrizeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m16306a(context);
    }

    /* renamed from: a */
    public void m16305a(SocketMessageEvent.ResultData resultData) {
        String string = getContext().getString(R$string.fq_game_open_prize_result);
        ComponentsEntity localCacheComponentsByGameId = CacheUtils.getLocalCacheComponentsByGameId(resultData.gameId);
        if (localCacheComponentsByGameId != null) {
            string = localCacheComponentsByGameId.name;
        }
        TextView textView = this.f6172b;
        if (TextUtils.isEmpty(string)) {
            string = getContext().getString(R$string.fq_game_open_prize_result);
        }
        textView.setText(string);
        this.f6173c.setText(resultData.content);
    }
}
