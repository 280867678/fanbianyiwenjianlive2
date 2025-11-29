package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.GameEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import org.slf4j.Marker;

public class YXGameIncomeAdapter extends BaseQuickAdapter<GameEntity, BaseViewHolder> {
    private boolean isClanIncome = false;

    public YXGameIncomeAdapter(int i, boolean z) {
        super(i);
        this.isClanIncome = z;
    }

    protected void convert(BaseViewHolder baseViewHolder, GameEntity gameEntity) {
        BaseViewHolder text = baseViewHolder.setText(R.id.tv_user_name, gameEntity.userName).setText(R.id.tv_title_1, getViewTitle_1(gameEntity));
        int i = R.id.tv_day_income;
        Context context = this.mContext;
        int i2 = R.string.fq_yx_day_income;
        Object[] objArr = new Object[1];
        int i3 = 0;
        objArr[0] = AppUtils.formatDisplayPrice(gameEntity.costPrice, false);
        text.setText(i, context.getString(i2, objArr)).setText(R.id.tv_income_amount, getIncomeAmount(gameEntity));
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_game_icon), gameEntity.gameImgUrl, 10);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_title_2);
        if (!this.isClanIncome) {
            i3 = 8;
        }
        textView.setVisibility(i3);
        if (this.isClanIncome) {
            textView.setText(gameEntity.gameName);
        }
    }

    private String getViewTitle_1(GameEntity gameEntity) {
        if (!this.isClanIncome) {
            return gameEntity.gameName;
        }
        return this.mContext.getString(R.string.fq_yx_promote_anchor, new Object[]{gameEntity.anchorName});
    }

    private String getIncomeAmount(GameEntity gameEntity) {
        String str = gameEntity.anchorIncomePrice;
        if (this.isClanIncome) {
            str = gameEntity.clanAdminIncomePrice;
        }
        gameEntity = new StringBuilder();
        gameEntity.append(Marker.ANY_NON_NULL_MARKER);
        gameEntity.append(AppUtils.formatDisplayPrice(str, false));
        return gameEntity.toString();
    }
}
