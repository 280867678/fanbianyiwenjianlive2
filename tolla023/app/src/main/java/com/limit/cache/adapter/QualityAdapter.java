package com.limit.cache.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.core.content.C0464b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.Quality;
import com.p490wr.p491xf0493707.R;
import java.util.List;

/* loaded from: classes.dex */
public class QualityAdapter extends BaseQuickAdapter<Quality, BaseViewHolder> {

    /* renamed from: a */
    public int f22930a;

    public QualityAdapter(int i, List<Quality> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Quality quality) {
        Context context;
        int i;
        TextView textView = (TextView) baseViewHolder.getView(R.id.simple_text);
        textView.setText(quality.getName());
        if (this.f22930a == baseViewHolder.getLayoutPosition()) {
            context = this.mContext;
            i = R.color.color_fff22a;
        } else {
            context = this.mContext;
            i = R.color.white;
        }
        textView.setTextColor(C0464b.m25682b(context, i));
        if (quality.isVip()) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, C0464b.m25680d(this.mContext, R.drawable.icon_vip), (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: b */
    public void m8633b(int i) {
        this.f22930a = i;
        notifyDataSetChanged();
    }
}
