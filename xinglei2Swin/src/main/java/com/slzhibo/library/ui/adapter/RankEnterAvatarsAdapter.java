package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.SystemUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class RankEnterAvatarsAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public RankEnterAvatarsAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, String str) {
        float f;
        Object obj;
        View view = baseViewHolder.getView(R.id.fl_avatar_bg);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_avatar);
        float dp2px = SystemUtils.dp2px(3.0f);
        Drawable drawable = null;
        float f2 = 0.0f;
        if (getData().size() == 1) {
            dp2px = SystemUtils.dp2px(5.0f);
            drawable = ContextCompat.getDrawable(this.mContext, R.drawable.fq_ic_top_crown);
        } else {
            if (baseViewHolder.getLayoutPosition() != 0) {
                if (baseViewHolder.getLayoutPosition() == getData().size() - 1) {
                    drawable = ContextCompat.getDrawable(this.mContext, R.drawable.fq_ic_top_crown);
                    dp2px = SystemUtils.dp2px(5.0f);
                    f2 = SystemUtils.dp2px(-20.0f);
                } else {
                    f2 = SystemUtils.dp2px(-20.0f);
                }
            }
            f = dp2px;
            obj = 1;
            view.setBackground(drawable);
            setMargins(baseViewHolder.getView(R.id.fl_root), 0, 0, (int) f2, 0);
            setPadding(view, (int) f);
            if (obj == null) {
                Context context = this.mContext;
                GlideUtils.loadAvatar(context, imageView, str, 4, ContextCompat.getColor(context, R.color.fq_colorWhite));
            }
            GlideUtils.loadAvatar(this.mContext, imageView, str, R.drawable.fq_ic_placeholder_avatar);
            return;
        }
        f = dp2px;
        obj = null;
        view.setBackground(drawable);
        setMargins(baseViewHolder.getView(R.id.fl_root), 0, 0, (int) f2, 0);
        setPadding(view, (int) f);
        if (obj == null) {
            GlideUtils.loadAvatar(this.mContext, imageView, str, R.drawable.fq_ic_placeholder_avatar);
            return;
        }
        Context context2 = this.mContext;
        GlideUtils.loadAvatar(context2, imageView, str, 4, ContextCompat.getColor(context2, R.color.fq_colorWhite));
    }

    public void setMargins(View view, int i, int i2, int i3, int i4) {
        if (view.getLayoutParams() instanceof MarginLayoutParams) {
            ((MarginLayoutParams) view.getLayoutParams()).setMargins(i, i2, i3, i4);
            view.requestLayout();
        }
    }

    public void setPadding(View view, int i) {
        view.setPadding(i, i, i, i);
    }
}
