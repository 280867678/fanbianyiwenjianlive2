package com.one.tomato.mvp.p080ui.cinema.adapter;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.PostList;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;
import java.util.Date;

/* renamed from: com.one.tomato.mvp.ui.cinema.adapter.CinemaDetailHotAdapter */
/* compiled from: CinemaDetailHotAdapter.kt */
public final class CinemaDetailHotAdapter extends BaseRecyclerViewAdapter<PostList> {
    public CinemaDetailHotAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_cinema_detail_hot_item, recyclerView);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, PostList postList) {
        String str;
        String str2;
        super.convert(baseViewHolder, (Object) postList);
        ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.image_tip) : null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.recomment_time) : null;
        ImageView imageView2 = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.recomment_round) : null;
        TextView textView2 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_hot_video_title) : null;
        TextView textView3 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.text_hot_video_time) : null;
        ImageLoaderUtil.loadRecyclerThumbImage(this.mContext, imageView2, new ImageBean(postList != null ? postList.getSecVideoCover() : null));
        if (textView != null) {
            if (postList == null || (str2 = postList.getVideoTime()) == null) {
                str2 = "";
            }
            textView.setText(str2);
        }
        if (textView2 != null) {
            if (postList == null || (str = postList.getTitle()) == null) {
                str = "";
            }
            textView2.setText(str);
        }
        String formatTime = FormatUtil.formatTime(FormatUtil.formatTimeToDate("yyyy-MM-dd HH:mm:ss", postList != null ? postList.getCreateTime() : null), new Date());
        if (textView3 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(formatTime);
            sb.append("·");
            sb.append(postList != null ? Integer.valueOf(postList.getViewCount()) : null);
            sb.append(AppUtil.getString(R.string.cinema_video_play_count));
            textView3.setText(sb.toString());
        }
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        if ((postList != null ? postList.getPrice() : 0) > 0) {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.tag_pay);
            }
        } else if (postList != null && postList.getHotFlag() == 1 && imageView != null) {
            imageView.setImageResource(R.drawable.tag_pay_hot);
        }
    }
}
