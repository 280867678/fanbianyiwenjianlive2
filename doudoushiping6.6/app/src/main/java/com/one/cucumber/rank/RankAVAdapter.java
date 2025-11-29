package com.one.cucumber.rank;

import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.rank.RankBeans;
import com.one.cucumber.p280d.C8930b;
import java.util.List;

/* loaded from: classes4.dex */
public class RankAVAdapter extends BaseQuickAdapter<RankBeans.ResultBean, BaseViewHolder> {
    /* renamed from: a */
    private float m40648a(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 5.0f) {
            return 5.0f;
        }
        for (int i = 0; i < 6; i++) {
            float f2 = i;
            if (f == f2) {
                return f;
            }
            if (f - f2 < 0.0f) {
                return f2 - 0.5f;
            }
        }
        return f;
    }

    public RankAVAdapter(@AbstractC0209ag List<RankBeans.ResultBean> list) {
        super(C8607R.C8611layout.layout_rank_av_item, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, RankBeans.ResultBean resultBean) {
        C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), resultBean.getPhotoUrl());
        String starLevel = resultBean.getStarLevel();
        float f = 0.0f;
        if (!TextUtils.isEmpty(starLevel)) {
            try {
                f = Float.parseFloat(starLevel);
            } catch (NumberFormatException unused) {
            }
            f = m40648a(f);
        }
        baseViewHolder.setRating(C8607R.C8610id.rating_bar, f);
        baseViewHolder.setText(C8607R.C8610id.tv_name, resultBean.getName());
        baseViewHolder.setText(C8607R.C8610id.tv_size, this.mContext.getResources().getString(C8607R.string.text_mov_num, Integer.valueOf(resultBean.getMovNumber())));
        baseViewHolder.setBackgroundRes(C8607R.C8610id.tv_num, m40647a(baseViewHolder.getLayoutPosition()));
        int i = C8607R.C8610id.tv_num;
        baseViewHolder.setText(i, "" + (baseViewHolder.getLayoutPosition() + 1));
    }

    /* renamed from: a */
    public static int m40647a(int i) {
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
