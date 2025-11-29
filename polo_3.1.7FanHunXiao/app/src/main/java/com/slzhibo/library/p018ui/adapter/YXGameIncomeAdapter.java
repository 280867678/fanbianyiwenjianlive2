package com.slzhibo.library.p018ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.GameEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.YXGameIncomeAdapter */
/* loaded from: classes2.dex */
public class YXGameIncomeAdapter extends BaseQuickAdapter<GameEntity, BaseViewHolder> {

    /* renamed from: a */
    public boolean f5733a;

    public YXGameIncomeAdapter(int i, boolean z) {
        super(i);
        this.f5733a = false;
        this.f5733a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, GameEntity gameEntity) {
        int i = 0;
        baseViewHolder.setText(R$id.tv_user_name, gameEntity.userName).setText(R$id.tv_title_1, m16852b(gameEntity)).setText(R$id.tv_day_income, this.mContext.getString(R$string.fq_yx_day_income, AppUtils.formatDisplayPrice(gameEntity.costPrice, false))).setText(R$id.tv_income_amount, m16854a(gameEntity));
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_game_icon), gameEntity.gameImgUrl, 10);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_title_2);
        if (!this.f5733a) {
            i = 8;
        }
        textView.setVisibility(i);
        if (this.f5733a) {
            textView.setText(gameEntity.gameName);
        }
    }

    /* renamed from: b */
    public final String m16852b(GameEntity gameEntity) {
        return this.f5733a ? this.mContext.getString(R$string.fq_yx_promote_anchor, gameEntity.anchorName) : gameEntity.gameName;
    }

    /* renamed from: a */
    public final String m16854a(GameEntity gameEntity) {
        String str = gameEntity.anchorIncomePrice;
        if (this.f5733a) {
            str = gameEntity.clanAdminIncomePrice;
        }
        return "+" + AppUtils.formatDisplayPrice(str, false);
    }
}
