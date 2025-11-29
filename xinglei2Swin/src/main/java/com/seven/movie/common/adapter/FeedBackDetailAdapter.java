package com.seven.movie.common.adapter;

import android.widget.CheckBox;
import android.widget.CompoundButton;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.common.R;
import com.seven.movie.commonservice.user.bean.FeedBackDetailBean;

public class FeedBackDetailAdapter extends BaseQuickAdapter<FeedBackDetailBean, BaseViewHolder> {
    private FeedBackDetailAdapter$OnItemStateChange onItemStateChange;

    public FeedBackDetailAdapter() {
        super(R.layout.item_feed_back);
    }

    public void setOnItemStateChange(FeedBackDetailAdapter$OnItemStateChange feedBackDetailAdapter$OnItemStateChange) {
        this.onItemStateChange = feedBackDetailAdapter$OnItemStateChange;
    }

    protected void convert(BaseViewHolder baseViewHolder, FeedBackDetailBean feedBackDetailBean) {
        CheckBox checkBox = (CheckBox) baseViewHolder.getView(R.id.cb_user_feed_back);
        checkBox.setText(feedBackDetailBean.getText());
        checkBox.setOnCheckedChangeListener(new -$$Lambda$FeedBackDetailAdapter$fq-KDkVtBCBZQDG5tXBvBt1Hn0E(this, baseViewHolder));
    }

    public /* synthetic */ void lambda$convert$0$FeedBackDetailAdapter(BaseViewHolder baseViewHolder, CompoundButton compoundButton, boolean z) {
        ((FeedBackDetailBean) getData().get(getCurrentPosition(baseViewHolder))).setChecked(z);
        baseViewHolder = this.onItemStateChange;
        if (baseViewHolder != null) {
            baseViewHolder.onStateChange();
        }
    }

    private int getCurrentPosition(BaseViewHolder baseViewHolder) {
        return baseViewHolder.getLayoutPosition() - getHeaderLayoutCount();
    }
}
