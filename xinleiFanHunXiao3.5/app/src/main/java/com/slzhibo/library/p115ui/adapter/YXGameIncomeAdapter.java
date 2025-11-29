package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.GameEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import org.slf4j.Marker;

/* renamed from: com.slzhibo.library.ui.adapter.YXGameIncomeAdapter */
/* loaded from: classes6.dex */
public class YXGameIncomeAdapter extends BaseQuickAdapter<GameEntity, BaseViewHolder> {
    private boolean isClanIncome;

    public YXGameIncomeAdapter(int i, boolean z) {
        super(i);
        this.isClanIncome = false;
        this.isClanIncome = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, GameEntity gameEntity) {
        int i = 0;
        baseViewHolder.setText(C6134R.C6139id.tv_user_name, gameEntity.userName).setText(C6134R.C6139id.tv_title_1, getViewTitle_1(gameEntity)).setText(C6134R.C6139id.tv_day_income, this.mContext.getString(C6134R.string.fq_yx_day_income, AppUtils.formatDisplayPrice(gameEntity.costPrice, false))).setText(C6134R.C6139id.tv_income_amount, getIncomeAmount(gameEntity));
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_game_icon), gameEntity.gameImgUrl, 10);
        TextView textView = (TextView) baseViewHolder.getView(C6134R.C6139id.tv_title_2);
        if (!this.isClanIncome) {
            i = 8;
        }
        textView.setVisibility(i);
        if (this.isClanIncome) {
            textView.setText(gameEntity.gameName);
        }
    }

    private String getViewTitle_1(GameEntity gameEntity) {
        return this.isClanIncome ? this.mContext.getString(C6134R.string.fq_yx_promote_anchor, gameEntity.anchorName) : gameEntity.gameName;
    }

    private String getIncomeAmount(GameEntity gameEntity) {
        String str = gameEntity.anchorIncomePrice;
        if (this.isClanIncome) {
            str = gameEntity.clanAdminIncomePrice;
        }
        return Marker.ANY_NON_NULL_MARKER + AppUtils.formatDisplayPrice(str, false);
    }
}
