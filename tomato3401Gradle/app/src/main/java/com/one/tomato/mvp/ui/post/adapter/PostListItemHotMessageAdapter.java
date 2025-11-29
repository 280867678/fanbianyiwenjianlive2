package com.one.tomato.mvp.ui.post.adapter;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.db.PostHotMessageBean;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;

/* compiled from: PostListItemHotMessageAdapter.kt */
/* loaded from: classes3.dex */
public final class PostListItemHotMessageAdapter extends BaseQuickAdapter<PostHotMessageBean, BaseViewHolder> {
    public PostListItemHotMessageAdapter() {
        super((int) R.layout.item_post_list_hot_message_item);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, PostHotMessageBean postHotMessageBean) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        String str;
        String str2 = null;
        ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.image) : null;
        if (baseViewHolder != null) {
            textView = (TextView) baseViewHolder.getView(R.id.text_title);
        } else {
            textView = null;
        }
        if (baseViewHolder != null) {
            textView2 = (TextView) baseViewHolder.getView(R.id.text_time);
        } else {
            textView2 = null;
        }
        if (baseViewHolder != null) {
            textView3 = (TextView) baseViewHolder.getView(R.id.text_hot);
        } else {
            textView3 = null;
        }
        if (textView != null) {
            StringBuilder sb = new StringBuilder();
            sb.append('#');
            sb.append(postHotMessageBean != null ? postHotMessageBean.getEventName() : null);
            textView.setText(sb.toString());
        }
        if (postHotMessageBean != null) {
            str = postHotMessageBean.getEventStartDate();
        } else {
            str = null;
        }
        if (textView2 != null) {
            if (str == null) {
                str = "";
            }
            textView2.setText(str);
        }
        if (textView3 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(AppUtil.getString(R.string.serach_des_hot));
            sb2.append(' ');
            sb2.append(FormatUtil.formatNumOverTenThousand(String.valueOf(postHotMessageBean != null ? Integer.valueOf(postHotMessageBean.getHotViewNum()) : null)));
            textView3.setText(sb2.toString());
        }
        Context context = this.mContext;
        if (postHotMessageBean != null) {
            str2 = postHotMessageBean.getEventCoverUrl();
        }
        ImageLoaderUtil.loadRecyclerThumbImage(context, imageView, new ImageBean(str2));
    }
}
