package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p001v4.content.ContextCompat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import p067e.slzhibo.library.utils.SystemUtils;

/* renamed from: com.slzhibo.library.ui.adapter.RankEnterAvatarsAdapter */
/* loaded from: classes2.dex */
public class RankEnterAvatarsAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public RankEnterAvatarsAdapter(int i) {
        super(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0088  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        boolean z;
        float f;
        View view = baseViewHolder.getView(R$id.fl_avatar_bg);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_avatar);
        float a = SystemUtils.m1600a(3.0f);
        Drawable drawable = null;
        float f2 = 0.0f;
        if (getData().size() == 1) {
            f = SystemUtils.m1600a(5.0f);
            drawable = ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_top_crown);
        } else {
            if (baseViewHolder.getLayoutPosition() != 0) {
                if (baseViewHolder.getLayoutPosition() == getData().size() - 1) {
                    drawable = ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_top_crown);
                    f = SystemUtils.m1600a(5.0f);
                    f2 = SystemUtils.m1600a(-20.0f);
                } else {
                    f2 = SystemUtils.m1600a(-20.0f);
                }
            }
            f = a;
            z = true;
            view.setBackground(drawable);
            m16911a(baseViewHolder.getView(R$id.fl_root), 0, 0, (int) f2, 0);
            m16912a(view, (int) f);
            if (!z) {
                Context context = this.mContext;
                GlideUtils.loadAvatar(context, imageView, str, 4, ContextCompat.getColor(context, R$color.fq_colorWhite));
                return;
            }
            GlideUtils.loadAvatar(this.mContext, imageView, str, R$drawable.fq_ic_placeholder_avatar);
            return;
        }
        z = false;
        view.setBackground(drawable);
        m16911a(baseViewHolder.getView(R$id.fl_root), 0, 0, (int) f2, 0);
        m16912a(view, (int) f);
        if (!z) {
        }
    }

    /* renamed from: a */
    public void m16911a(View view, int i, int i2, int i3, int i4) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMargins(i, i2, i3, i4);
            view.requestLayout();
        }
    }

    /* renamed from: a */
    public void m16912a(View view, int i) {
        view.setPadding(i, i, i, i);
    }
}
