package com.slzhibo.library.ui.adapter;

import android.graphics.drawable.Drawable;
import android.support.p001v4.content.ContextCompat;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.LYModelDataEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import p067e.slzhibo.library.utils.C5970b0;

/* renamed from: com.slzhibo.library.ui.adapter.LYModelAdapter */
/* loaded from: classes2.dex */
public class LYModelAdapter extends BaseQuickAdapter<LYModelDataEntity.Data, BaseViewHolder> {

    /* renamed from: a */
    public int f5685a = -1;

    public LYModelAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LYModelDataEntity.Data data) {
        boolean z = this.f5685a == baseViewHolder.getAdapterPosition();
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_mode_name);
        textView.setText(C5970b0.m1622a(data.name, 4));
        Drawable drawable = ContextCompat.getDrawable(this.mContext, z ? R$drawable.fq_shape_top_tag_red_divider : R$drawable.fq_shape_top_tag_white_divider);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(null, null, null, drawable);
        textView.setTextSize(2, z ? 16.0f : 14.0f);
    }

    /* renamed from: a */
    public void m16991a(int i) {
        this.f5685a = i;
        notifyDataSetChanged();
    }
}
