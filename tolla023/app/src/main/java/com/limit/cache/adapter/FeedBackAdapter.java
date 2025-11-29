package com.limit.cache.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.FeedBack;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class FeedBackAdapter extends BaseQuickAdapter<FeedBack, BaseViewHolder> {
    public FeedBackAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, FeedBack feedBack) {
        C1478j.m21679o("反馈时间 " + feedBack.getCreate_time(), (TextView) baseViewHolder.getView(R.id.tv_feedback_time));
        C1478j.m21679o(feedBack.getFeedback_type(), (TextView) baseViewHolder.getView(R.id.tv_feedback_type));
        C1478j.m21679o(feedBack.getContent(), (TextView) baseViewHolder.getView(R.id.tv_feedback_content));
    }
}
