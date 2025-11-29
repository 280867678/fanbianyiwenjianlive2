package com.seven.movie.common.adapter;

import android.widget.CheckBox;
import android.widget.CompoundButton;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.common.C3954R;
import com.seven.movie.commonservice.user.bean.FeedBackDetailBean;

/* loaded from: classes10.dex */
public class FeedBackDetailAdapter extends BaseQuickAdapter<FeedBackDetailBean, BaseViewHolder> {
    private OnItemStateChange onItemStateChange;

    /* loaded from: classes10.dex */
    public interface OnItemStateChange {
        void onStateChange();
    }

    public FeedBackDetailAdapter() {
        super(C3954R.C3961layout.item_feed_back);
    }

    public void setOnItemStateChange(OnItemStateChange onItemStateChange) {
        this.onItemStateChange = onItemStateChange;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final BaseViewHolder baseViewHolder, FeedBackDetailBean feedBackDetailBean) {
        CheckBox checkBox = (CheckBox) baseViewHolder.getView(C3954R.C3959id.cb_user_feed_back);
        checkBox.setText(feedBackDetailBean.getText());
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.seven.movie.common.adapter.-$$Lambda$FeedBackDetailAdapter$fq-KDkVtBCBZQDG5tXBvBt1Hn0E
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                FeedBackDetailAdapter.this.lambda$convert$0$FeedBackDetailAdapter(baseViewHolder, compoundButton, z);
            }
        });
    }

    public /* synthetic */ void lambda$convert$0$FeedBackDetailAdapter(BaseViewHolder baseViewHolder, CompoundButton compoundButton, boolean z) {
        getData().get(getCurrentPosition(baseViewHolder)).setChecked(z);
        OnItemStateChange onItemStateChange = this.onItemStateChange;
        if (onItemStateChange != null) {
            onItemStateChange.onStateChange();
        }
    }

    private int getCurrentPosition(BaseViewHolder baseViewHolder) {
        return baseViewHolder.getLayoutPosition() - getHeaderLayoutCount();
    }
}
