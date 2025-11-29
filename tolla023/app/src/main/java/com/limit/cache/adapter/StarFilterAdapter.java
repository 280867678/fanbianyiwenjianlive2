package com.limit.cache.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.C0464b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.R$id;
import com.limit.cache.p346h.C5677p;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6889d;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class StarFilterAdapter extends BaseQuickAdapter<String, BaseViewHolder> {

    /* renamed from: a */
    private int f22938a;

    public StarFilterAdapter() {
        super((int) R.layout.item_star_filter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(str, "item");
        View view = baseViewHolder.itemView;
        int i = R$id.tvItem;
        ((TextView) view.findViewById(i)).setText(str);
        ((TextView) view.findViewById(i)).setTextColor(C0464b.m25682b(view.getContext(), baseViewHolder.getAdapterPosition() == m8599b() ? R.color.colorPrimary : R.color.color_33));
        TextView textView = (TextView) view.findViewById(i);
        Context context = view.getContext();
        C7603l.m1981d(context, C6889d.f27219R);
        textView.setBackground(C5677p.m7636j(context, R.drawable.bg_item_star_filter, baseViewHolder.getAdapterPosition() == m8599b() ? R.color.color_fef1f8 : R.color.color_F5F5F5));
    }

    /* renamed from: b */
    public final int m8599b() {
        return this.f22938a;
    }

    /* renamed from: c */
    public final void m8598c(int i) {
        this.f22938a = i;
        notifyDataSetChanged();
    }
}
