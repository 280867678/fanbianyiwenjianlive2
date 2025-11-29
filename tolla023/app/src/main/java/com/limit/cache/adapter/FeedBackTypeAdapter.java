package com.limit.cache.adapter;

import android.content.res.Resources;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.FeedBackType;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class FeedBackTypeAdapter extends BaseQuickAdapter<FeedBackType, BaseViewHolder> {
    public FeedBackTypeAdapter(int i, List<FeedBackType> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, FeedBackType feedBackType) {
        Resources resources;
        int i;
        TextView textView = (TextView) baseViewHolder.getView(R.id.tx_name);
        C1478j.m21679o(feedBackType.getTitle(), textView);
        if (feedBackType.isSelected()) {
            textView.setTextColor(this.mContext.getResources().getColor(R.color.white));
            resources = this.mContext.getResources();
            i = R.drawable.normal_btn_selector;
        } else {
            textView.setTextColor(this.mContext.getResources().getColor(R.color.color_33));
            resources = this.mContext.getResources();
            i = R.drawable.feedback_type_normal;
        }
        textView.setBackground(resources.getDrawable(i));
    }
}
