package com.one.tomato.mvp.ui.post.adapter;

import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.HotMessageBean;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.PreferencesUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PostHotHeadAdapter.kt */
/* loaded from: classes3.dex */
public final class PostHotHeadAdapter extends BaseQuickAdapter<HotMessageBean, BaseViewHolder> {
    public PostHotHeadAdapter() {
        super((int) R.layout.post_hot_head_item);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HotMessageBean hotMessageBean) {
        TextView textView;
        RelativeLayout relativeLayout;
        TextView textView2;
        String str;
        Drawable drawable = null;
        ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.image) : null;
        if (baseViewHolder != null) {
            textView = (TextView) baseViewHolder.getView(R.id.text);
        } else {
            textView = null;
        }
        if (baseViewHolder != null) {
            relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.background_view);
        } else {
            relativeLayout = null;
        }
        if (baseViewHolder != null) {
            textView2 = (TextView) baseViewHolder.getView(R.id.text_tag);
        } else {
            textView2 = null;
        }
        if (hotMessageBean != null) {
            int imageId = hotMessageBean.getImageId();
            if (imageView != null) {
                imageView.setImageResource(imageId);
            }
        }
        if (textView != null) {
            if (hotMessageBean == null || (str = hotMessageBean.getTextTitle()) == null) {
                str = "";
            }
            textView.setText(str);
        }
        if (relativeLayout != null) {
            if (hotMessageBean != null) {
                drawable = ContextCompat.getDrawable(this.mContext, hotMessageBean.getBackgroundId());
            }
            relativeLayout.setBackground(drawable);
        }
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        String string = PreferencesUtil.getInstance().getString("review_new", "0");
        if (getData().indexOf(hotMessageBean) == 1 && Intrinsics.areEqual(string, "0")) {
            if (textView2 != null) {
                textView2.setText("NEW");
            }
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        String string2 = PreferencesUtil.getInstance().getString("review_new", "0");
        if (getData().indexOf(hotMessageBean) == 0 && Intrinsics.areEqual(string2, "0")) {
            if (textView2 != null) {
                textView2.setText("NEW");
            }
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        if (getData().indexOf(hotMessageBean) == 3) {
            if (textView2 != null) {
                textView2.setText(AppUtil.getString(R.string.post_home_give));
            }
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
    }
}
