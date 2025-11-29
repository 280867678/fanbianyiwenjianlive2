package com.seven.movie.lvideo.mvp.p093ui.adapter;

import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.lvideo.C4721R;
import org.apache.commons.cli.HelpFormatter;

/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.LevelDetailAdapter */
/* loaded from: classes14.dex */
public class LevelDetailAdapter extends HLWBaseAdapter<LevelDataBean.LevelListBean, HLWBaseViewHolder> {
    public LevelDetailAdapter() {
        super(C4721R.C4728layout.item_level_detail);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, LevelDataBean.LevelListBean levelListBean) {
        int i = C4721R.C4726id.tv_proportion_one;
        hLWBaseViewHolder.setText(i, levelListBean.getYearRate() + "%");
        boolean z = true;
        if (levelListBean.getLevel() == 0) {
            hLWBaseViewHolder.setText(C4721R.C4726id.tv_name, "未认证");
            hLWBaseViewHolder.setText(C4721R.C4726id.tv_income_name, HelpFormatter.DEFAULT_OPT_PREFIX);
        } else if (levelListBean.getLevel() == 1) {
            int i2 = C4721R.C4726id.tv_name;
            hLWBaseViewHolder.setText(i2, levelListBean.getLevel() + "");
            hLWBaseViewHolder.setText(C4721R.C4726id.tv_income_name, "认证通过即可");
        } else {
            int i3 = C4721R.C4726id.tv_name;
            hLWBaseViewHolder.setText(i3, levelListBean.getLevel() + "");
            int i4 = C4721R.C4726id.tv_income_name;
            hLWBaseViewHolder.setText(i4, "累计" + MoneyUtils.getRealMoneyCorner(levelListBean.getIncome()) + "元");
        }
        int i5 = C4721R.C4726id.tv_proportion_num;
        hLWBaseViewHolder.setText(i5, levelListBean.getVodUpNum() + "/" + levelListBean.getShortUpNum());
        if (hLWBaseViewHolder.getLayoutPosition() % 2 != 0) {
            z = false;
        }
        hLWBaseViewHolder.setBackgroundColor(C4721R.C4726id.tv_name, ContextCompat.getColor(this.mContext, z ? C4721R.C4724color.level_name_bg : C4721R.C4724color.bg_color));
        hLWBaseViewHolder.setBackgroundColor(C4721R.C4726id.tv_income_name, ContextCompat.getColor(this.mContext, z ? C4721R.C4724color.level_name_bg : C4721R.C4724color.bg_color));
        hLWBaseViewHolder.setBackgroundColor(C4721R.C4726id.tv_proportion_one, ContextCompat.getColor(this.mContext, z ? C4721R.C4724color.level_name_bg : C4721R.C4724color.bg_color));
        hLWBaseViewHolder.setBackgroundColor(C4721R.C4726id.tv_proportion_num, ContextCompat.getColor(this.mContext, z ? C4721R.C4724color.level_name_bg : C4721R.C4724color.bg_color));
    }
}
