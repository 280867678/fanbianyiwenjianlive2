package com.limit.cache.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.R$id;
import com.limit.cache.bean.Category;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.Collection;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class AllChannelAdapter extends BaseQuickAdapter<Category, BaseViewHolder> {

    /* renamed from: a */
    private final ArrayList<Category> f22882a;

    /* renamed from: b */
    private final ArrayList<Category> f22883b;

    /* renamed from: c */
    private boolean f22884c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllChannelAdapter(ArrayList<Category> arrayList, ArrayList<Category> arrayList2) {
        super(R.layout.item_channel, arrayList);
        C7603l.m1980e(arrayList, "list");
        C7603l.m1980e(arrayList2, "myChannels");
        this.f22882a = arrayList;
        this.f22883b = arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Category category) {
        boolean z;
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(category, "item");
        View view = baseViewHolder.itemView;
        ((TextView) view.findViewById(R$id.tvName)).setText(category.getTitle());
        int i = R$id.ivFunction;
        int i2 = 0;
        ((ImageView) view.findViewById(i)).setVisibility(m8761b() ? 0 : 8);
        ImageView imageView = (ImageView) view.findViewById(i);
        ArrayList<Category> m8760c = m8760c();
        boolean z2 = true;
        if (!(m8760c instanceof Collection) || !m8760c.isEmpty()) {
            for (Category category2 : m8760c) {
                if (category2.getId() == category.getId()) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
        }
        z2 = false;
        if (!z2) {
            i2 = R.drawable.ic_channel_add;
        }
        imageView.setImageResource(i2);
    }

    /* renamed from: b */
    public final boolean m8761b() {
        return this.f22884c;
    }

    /* renamed from: c */
    public final ArrayList<Category> m8760c() {
        return this.f22883b;
    }

    /* renamed from: d */
    public final void m8759d(boolean z) {
        this.f22884c = z;
        notifyDataSetChanged();
    }
}
