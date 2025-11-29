package com.limit.cache.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.C0464b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.R$id;
import com.limit.cache.p340h.C5534k;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6547d;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class StarFilterAdapter extends BaseQuickAdapter<String, BaseViewHolder> {

    /* renamed from: a */
    private int f22731a;

    public StarFilterAdapter() {
        super((int) R.layout.item_star_filter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(str, "item");
        View view = baseViewHolder.itemView;
        int i = R$id.tvItem;
        ((TextView) view.findViewById(i)).setText(str);
        ((TextView) view.findViewById(i)).setTextColor(C0464b.m24647b(view.getContext(), baseViewHolder.getAdapterPosition() == m7731b() ? R.color.color_F29B3B : R.color.color_33));
        TextView textView = (TextView) view.findViewById(i);
        Context context = view.getContext();
        C7261l.m1864d(context, C6547d.f26461R);
        textView.setBackground(C5534k.m6981j(context, R.drawable.bg_item_star_filter, baseViewHolder.getAdapterPosition() == m7731b() ? R.color.color_FCEED5 : R.color.color_F5F5F5));
    }

    /* renamed from: b */
    public final int m7731b() {
        return this.f22731a;
    }

    /* renamed from: c */
    public final void m7730c(int i) {
        this.f22731a = i;
        notifyDataSetChanged();
    }
}
