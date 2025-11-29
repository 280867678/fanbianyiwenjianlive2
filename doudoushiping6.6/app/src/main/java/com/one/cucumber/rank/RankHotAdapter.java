package com.one.cucumber.rank;

import android.support.annotation.AbstractC0209ag;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.rank.RankBeans;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.widget.UserBadgeView;
import java.util.List;

/* loaded from: classes4.dex */
public class RankHotAdapter extends BaseQuickAdapter<RankBeans.ResultBean, BaseViewHolder> {
    public RankHotAdapter(@AbstractC0209ag List<RankBeans.ResultBean> list) {
        super(C8607R.C8611layout.layout_rank_hot_item, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, RankBeans.ResultBean resultBean) {
        C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), resultBean.getIcon());
        ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge)).m35132a(resultBean);
        baseViewHolder.setText(C8607R.C8610id.tv_size, this.mContext.getResources().getString(C8607R.string.text_mov_num, Integer.valueOf(resultBean.getUploadNumber())));
        baseViewHolder.setText(C8607R.C8610id.tv_name, resultBean.getAliasName());
        baseViewHolder.setBackgroundRes(C8607R.C8610id.tv_num, m40645a(baseViewHolder.getLayoutPosition()));
        int i = C8607R.C8610id.tv_num;
        baseViewHolder.setText(i, "" + (baseViewHolder.getLayoutPosition() + 1));
    }

    /* renamed from: a */
    public static int m40645a(int i) {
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
