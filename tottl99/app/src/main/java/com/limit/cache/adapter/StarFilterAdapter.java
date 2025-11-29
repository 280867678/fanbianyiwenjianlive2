package com.limit.cache.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.C0453b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.R$id;
import com.limit.cache.p341h.C5508k;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6520d;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class StarFilterAdapter extends BaseQuickAdapter<String, BaseViewHolder> {

    /* renamed from: a */
    private int f20578a;

    public StarFilterAdapter() {
        super((int) R.layout.item_star_filter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(str, "item");
        View view = baseViewHolder.itemView;
        int i = R$id.tvItem;
        ((TextView) view.findViewById(i)).setText(str);
        ((TextView) view.findViewById(i)).setTextColor(C0453b.m2466b(view.getContext(), baseViewHolder.getAdapterPosition() == mo19308b() ? R.color.color_F29B3B : R.color.color_33));
        TextView textView = (TextView) view.findViewById(i);
        Context context = view.getContext();
        C7234l.m30616d(context, C6520d.f24300R);
        textView.setBackground(C5508k.m24460j(context, R.drawable.bg_item_star_filter, baseViewHolder.getAdapterPosition() == mo19308b() ? R.color.color_FCEED5 : R.color.color_F5F5F5));
    }

    /* renamed from: b */
    public final int mo19308b() {
        return this.f20578a;
    }

    /* renamed from: c */
    public final void mo19309c(int i) {
        this.f20578a = i;
        notifyDataSetChanged();
    }
}
