package com.limit.cache.adapter;

import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MoviesTag;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class TagGroupAdapter extends BaseMultiItemQuickAdapter<MoviesTag, BaseViewHolder> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MoviesTag moviesTag) {
        Resources resources;
        int i;
        if (moviesTag.getItemType() != 0) {
            return;
        }
        TextView textView = (TextView) baseViewHolder.getView(R.id.tx_name);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_selected);
        C1478j.m21679o(moviesTag.getTitle(), textView);
        if (moviesTag.isClicked()) {
            textView.setBackgroundResource(R.drawable.shape_tag_selected);
            resources = this.mContext.getResources();
            i = R.color.white;
        } else {
            textView.setBackgroundResource(R.drawable.shape_tag_normal);
            resources = this.mContext.getResources();
            i = R.color.colorBlackText;
        }
        textView.setTextColor(resources.getColor(i));
        imageView.setVisibility(moviesTag.isSelected() ? 0 : 8);
    }
}
