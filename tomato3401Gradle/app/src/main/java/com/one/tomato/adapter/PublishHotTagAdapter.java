package com.one.tomato.adapter;

import android.support.v4.content.ContextCompat;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.db.Tag;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PublishHotTagAdapter.kt */
/* loaded from: classes3.dex */
public final class PublishHotTagAdapter extends BaseQuickAdapter<Tag, BaseViewHolder> {
    private String businessType;

    public PublishHotTagAdapter(String str) {
        super((int) R.layout.publish_post_hot_tag_item);
        this.businessType = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, Tag tag) {
        RelativeLayout relativeLayout;
        ImageView imageView;
        String str;
        ImageView imageView2 = null;
        TextView textView = baseViewHolder != null ? (TextView) baseViewHolder.getView(R.id.tv_content) : null;
        if (baseViewHolder != null) {
            relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.relate_tag);
        } else {
            relativeLayout = null;
        }
        if (baseViewHolder != null) {
            imageView = (ImageView) baseViewHolder.getView(R.id.iv_clear);
        } else {
            imageView = null;
        }
        if (baseViewHolder != null) {
            imageView2 = (ImageView) baseViewHolder.getView(R.id.image_tag);
        }
        if (textView != null) {
            if (tag == null || (str = tag.getTagName()) == null) {
                str = "";
            }
            textView.setText(str);
        }
        if (tag == null || !tag.isSelect()) {
            if (relativeLayout != null) {
                relativeLayout.setBackground(ContextCompat.getDrawable(this.mContext, R.drawable.common_shape_solid_corner4_f5f5f7));
            }
            if (textView != null) {
                textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.text_dark));
            }
        } else {
            if (relativeLayout != null) {
                relativeLayout.setBackground(ContextCompat.getDrawable(this.mContext, R.drawable.common_shape_solid_corner5_coloraccent));
            }
            if (textView != null) {
                textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.white));
            }
        }
        if (tag != null && tag.getTagId() == -10) {
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        } else if (Intrinsics.areEqual(this.businessType, "review_post_pre") || Intrinsics.areEqual(this.businessType, "review_post")) {
            if (relativeLayout != null) {
                relativeLayout.setBackground(ContextCompat.getDrawable(this.mContext, R.drawable.common_shape_solid_corner5_coloraccent));
            }
            if (textView != null) {
                textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.white));
            }
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        } else {
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
    }
}
