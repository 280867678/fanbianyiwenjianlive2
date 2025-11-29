package com.one.tomato.mvp.p080ui.cinema.adapter;

import android.app.Activity;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.mvp.p080ui.cinema.view.PostCommentReplyActivity;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.mvp.ui.cinema.adapter.PostDetailImgUploadAdapter */
public class PostDetailImgUploadAdapter extends BaseRecyclerViewAdapter<String> {
    private Activity activity;

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onEmptyRefresh(int i) {
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onLoadMore() {
    }

    public PostDetailImgUploadAdapter(Activity activity2, int i, RecyclerView recyclerView) {
        super(activity2, i, recyclerView);
        this.activity = activity2;
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        super.convert(baseViewHolder, (Object) str);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_pic);
        baseViewHolder.addOnClickListener(R.id.iv_delete);
        ImageLoaderUtil.loadNormalLocalImage(this.activity, imageView, str, ImageLoaderUtil.getCenterInsideImageOption(imageView));
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        Activity activity2 = this.activity;
        if (activity2 instanceof PostCommentReplyActivity) {
            ((PostCommentReplyActivity) activity2).startImgShowActivity(i);
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.onRecyclerItemChildClick(baseQuickAdapter, view, i);
        if (view.getId() == R.id.iv_delete) {
            Activity activity2 = this.activity;
            if (activity2 instanceof PostCommentReplyActivity) {
                ((PostCommentReplyActivity) activity2).removeLocalImg(i);
            }
        }
    }
}
