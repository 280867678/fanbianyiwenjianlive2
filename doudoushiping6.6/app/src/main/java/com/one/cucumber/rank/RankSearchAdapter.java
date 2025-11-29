package com.one.cucumber.rank;

import android.support.annotation.AbstractC0209ag;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.rank.RankBeans;
import java.util.List;

/* loaded from: classes4.dex */
public class RankSearchAdapter extends BaseQuickAdapter<RankBeans.ResultBean, BaseViewHolder> {
    public RankSearchAdapter(@AbstractC0209ag List<RankBeans.ResultBean> list) {
        super(C8607R.C8611layout.layout_rank_search_item, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, RankBeans.ResultBean resultBean) {
        int i;
        baseViewHolder.setText(C8607R.C8610id.tv_name, resultBean.getKeyWord());
        int arrowState = resultBean.getArrowState();
        if (arrowState == 1) {
            i = C8607R.C8609drawable.ranked_icon_up;
        } else {
            i = arrowState == 2 ? C8607R.C8609drawable.ranked_icon_split : C8607R.C8609drawable.ranked_icon_down;
        }
        baseViewHolder.setImageResource(C8607R.C8610id.iv_icon, i);
        baseViewHolder.setBackgroundRes(C8607R.C8610id.tv_num, m40643a(baseViewHolder.getLayoutPosition()));
        int i2 = C8607R.C8610id.tv_num;
        baseViewHolder.setText(i2, "" + (baseViewHolder.getLayoutPosition() + 1));
        baseViewHolder.setVisible(C8607R.C8610id.tv_num, true);
    }

    /* renamed from: a */
    public static int m40643a(int i) {
        if (i == 0) {
            return C8607R.C8609drawable.ranked_no1_label;
        }
        if (i == 1) {
            return C8607R.C8609drawable.ranked_no2_label;
        }
        if (i == 2) {
            return C8607R.C8609drawable.ranked_no3_label;
        }
        return C8607R.C8609drawable.ranked_default_label;
    }
}
