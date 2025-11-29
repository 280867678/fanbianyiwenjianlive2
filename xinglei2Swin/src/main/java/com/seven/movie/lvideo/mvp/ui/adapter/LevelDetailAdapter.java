package com.seven.movie.lvideo.mvp.ui.adapter;

import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean.LevelListBean;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.lvideo.R;
import org.apache.commons.cli.HelpFormatter;

public class LevelDetailAdapter extends HLWBaseAdapter<LevelListBean, HLWBaseViewHolder> {
    public LevelDetailAdapter() {
        super(R.layout.item_level_detail);
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, LevelListBean levelListBean) {
        StringBuilder stringBuilder;
        int i = R.id.tv_proportion_one;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(levelListBean.getYearRate());
        stringBuilder2.append("%");
        hLWBaseViewHolder.setText(i, stringBuilder2.toString());
        Object obj = 1;
        if (levelListBean.getLevel() == 0) {
            hLWBaseViewHolder.setText(R.id.tv_name, "未认证");
            hLWBaseViewHolder.setText(R.id.tv_income_name, HelpFormatter.DEFAULT_OPT_PREFIX);
        } else {
            String str = "";
            StringBuilder stringBuilder3;
            if (levelListBean.getLevel() == 1) {
                i = R.id.tv_name;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(levelListBean.getLevel());
                stringBuilder3.append(str);
                hLWBaseViewHolder.setText(i, stringBuilder3.toString());
                hLWBaseViewHolder.setText(R.id.tv_income_name, "认证通过即可");
            } else {
                i = R.id.tv_name;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(levelListBean.getLevel());
                stringBuilder3.append(str);
                hLWBaseViewHolder.setText(i, stringBuilder3.toString());
                i = R.id.tv_income_name;
                stringBuilder = new StringBuilder();
                stringBuilder.append("累计");
                stringBuilder.append(MoneyUtils.getRealMoneyCorner((long) levelListBean.getIncome()));
                stringBuilder.append("元");
                hLWBaseViewHolder.setText(i, stringBuilder.toString());
            }
        }
        i = R.id.tv_proportion_num;
        stringBuilder = new StringBuilder();
        stringBuilder.append(levelListBean.getVodUpNum());
        stringBuilder.append("/");
        stringBuilder.append(levelListBean.getShortUpNum());
        hLWBaseViewHolder.setText(i, stringBuilder.toString());
        if (hLWBaseViewHolder.getLayoutPosition() % 2 != null) {
            obj = null;
        }
        hLWBaseViewHolder.setBackgroundColor(R.id.tv_name, ContextCompat.getColor(this.mContext, obj != null ? R.color.level_name_bg : R.color.bg_color));
        hLWBaseViewHolder.setBackgroundColor(R.id.tv_income_name, ContextCompat.getColor(this.mContext, obj != null ? R.color.level_name_bg : R.color.bg_color));
        hLWBaseViewHolder.setBackgroundColor(R.id.tv_proportion_one, ContextCompat.getColor(this.mContext, obj != null ? R.color.level_name_bg : R.color.bg_color));
        hLWBaseViewHolder.setBackgroundColor(R.id.tv_proportion_num, ContextCompat.getColor(this.mContext, obj != null ? R.color.level_name_bg : R.color.bg_color));
    }
}
