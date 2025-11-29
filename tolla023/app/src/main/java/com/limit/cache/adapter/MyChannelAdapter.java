package com.limit.cache.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseItemDraggableAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.R$id;
import com.limit.cache.bean.Category;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class MyChannelAdapter extends BaseItemDraggableAdapter<Category, BaseViewHolder> {

    /* renamed from: a */
    private final ArrayList<Category> f22924a;

    /* renamed from: b */
    private boolean f22925b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyChannelAdapter(ArrayList<Category> arrayList) {
        super(R.layout.item_channel, arrayList);
        C7603l.m1980e(arrayList, "list");
        this.f22924a = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Category category) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(category, "item");
        View view = baseViewHolder.itemView;
        ((TextView) view.findViewById(R$id.tvName)).setText(category.getTitle());
        int i = R$id.ivFunction;
        ((ImageView) view.findViewById(i)).setVisibility(m8654b() ? 0 : 8);
        ((ImageView) view.findViewById(i)).setImageResource(R.drawable.ic_channel_remove);
    }

    /* renamed from: b */
    public final boolean m8654b() {
        return this.f22925b;
    }

    /* renamed from: c */
    public final void m8653c() {
        this.itemDragEnabled = this.f22925b;
    }

    /* renamed from: d */
    public final void m8652d(boolean z) {
        this.f22925b = z;
        setOnItemDragListener(this.mOnItemDragListener);
        notifyDataSetChanged();
    }
}
