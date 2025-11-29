package com.one.tomato.mvp.ui.post.adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.TopicHomeBean;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;

/* compiled from: PostTopicItemAdapter.kt */
/* loaded from: classes3.dex */
public final class PostTopicItemAdapter extends BaseRecyclerViewAdapter<TopicHomeBean> {
    public PostTopicItemAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.post_topic_item_view, recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, TopicHomeBean topicHomeBean) {
        String str;
        super.convert(baseViewHolder, (BaseViewHolder) topicHomeBean);
        String str2 = null;
        RoundedImageView roundedImageView = baseViewHolder != null ? (RoundedImageView) baseViewHolder.getView(R.id.topic_round) : null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.topic_text_title) : null;
        TextView textView2 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.topic_text_hot) : null;
        ImageLoaderUtil.loadRecyclerThumbImage(this.mContext, roundedImageView, new ImageBean(topicHomeBean != null ? topicHomeBean.getTopicCoverUrl() : null));
        if (textView != null) {
            if (topicHomeBean == null || (str = topicHomeBean.getTopicName()) == null) {
                str = "";
            }
            textView.setText(str);
        }
        if (textView2 != null) {
            if (topicHomeBean != null) {
                str2 = topicHomeBean.getScore();
            }
            textView2.setText(FormatUtil.formatNumOverTenThousand(str2));
        }
    }
}
