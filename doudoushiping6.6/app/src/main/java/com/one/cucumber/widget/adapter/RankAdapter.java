package com.one.cucumber.widget.adapter;

import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.rank.RankBeans;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.utils.C10724x;
import java.util.List;

/* loaded from: classes4.dex */
public class RankAdapter extends BaseQuickAdapter<RankBeans.ResultBean, BaseViewHolder> {
    public RankAdapter(@AbstractC0209ag List<RankBeans.ResultBean> list) {
        super(C8607R.C8611layout.layout_rank_item, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, RankBeans.ResultBean resultBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
        if (resultBean.getUrl() == null || TextUtils.isEmpty(resultBean.getUrl().getHorizontal_small())) {
            C8930b.m41333c(imageView, resultBean.getPhotoUrl());
        } else {
            C8930b.m41335b(imageView, resultBean.getUrl().getVertical_small(), C8930b.m41352a(10));
        }
        baseViewHolder.setText(C8607R.C8610id.tv_name, resultBean.getName());
        baseViewHolder.setGone(C8607R.C8610id.tv_name, false);
        baseViewHolder.setText(C8607R.C8610id.tv_score, C10724x.m35985e(resultBean.getMins()));
        baseViewHolder.setBackgroundRes(C8607R.C8610id.tv_num, m35080a(baseViewHolder.getLayoutPosition()));
        int i = C8607R.C8610id.tv_num;
        baseViewHolder.setText(i, "" + (baseViewHolder.getLayoutPosition() + 1));
        baseViewHolder.setVisible(C8607R.C8610id.tv_num, true);
    }

    /* renamed from: a */
    public static int m35080a(int i) {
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
