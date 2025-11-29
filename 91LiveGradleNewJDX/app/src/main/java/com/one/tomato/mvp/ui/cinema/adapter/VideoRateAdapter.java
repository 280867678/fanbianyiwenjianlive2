package com.one.tomato.mvp.ui.cinema.adapter;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.RecyclerView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.VideoRateBean;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.totfq.liverr.R;

/* compiled from: VideoRateAdapter.kt */
/* loaded from: classes3.dex */
public final class VideoRateAdapter extends BaseRecyclerViewAdapter<VideoRateBean> {
    public VideoRateAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_video_rate, recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, VideoRateBean videoRateBean) {
        String str;
        super.convert(baseViewHolder, (BaseViewHolder) videoRateBean);
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_rate) : null;
        if (textView != null) {
            if (videoRateBean == null || (str = videoRateBean.getCodeRate()) == null) {
                str = "";
            }
            textView.setText(str);
        }
        if (videoRateBean == null || !videoRateBean.isSelect()) {
            if (textView != null) {
                textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.white));
            }
        } else if (textView != null) {
            textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.color_FC4C7B));
        }
    }
}
