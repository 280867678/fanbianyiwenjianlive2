package com.one.tomato.mvp.p080ui.cinema.adapter;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.p080ui.cinema.view.CinemaDetailActivity;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.mvp.ui.cinema.adapter.CinemaHotDetailAdapter */
/* compiled from: CinemaHotDetailAdapter.kt */
public final class CinemaHotDetailAdapter extends BaseRecyclerViewAdapter<PostList> {
    public CinemaHotDetailAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_cinema_home_recomment_item, recyclerView);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, PostList postList) {
        String str;
        String str2;
        super.convert(baseViewHolder, (Object) postList);
        ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.recomment_round) : null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.recomment_text_title) : null;
        ImageView imageView2 = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.image_tip) : null;
        TextView textView2 = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.recomment_time) : null;
        ImageLoaderUtil.loadRecyclerThumbImage(this.mContext, imageView, new ImageBean(postList != null ? postList.getSecVideoCover() : null));
        if (textView2 != null) {
            if (postList == null || (str2 = postList.getVideoTime()) == null) {
                str2 = "";
            }
            textView2.setText(str2);
        }
        if (textView != null) {
            if (postList == null || (str = postList.getTitle()) == null) {
                str = "";
            }
            textView.setText(str);
        }
        if (imageView2 != null) {
            imageView2.setImageBitmap(null);
        }
        if ((postList != null ? postList.getPrice() : 0) > 0) {
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.tag_pay);
            }
        } else if (postList != null && postList.getHotFlag() == 1 && imageView2 != null) {
            imageView2.setImageResource(R.drawable.tag_pay_hot);
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        PostList postList = (PostList) getItem(i);
        CinemaDetailActivity.Companion.startAct(this.mContext, postList != null ? postList.getId() : 0);
    }
}
