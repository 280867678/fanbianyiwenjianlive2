package com.limit.cache.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.HotChannel;
import com.limit.cache.p348ui.page.main.SpecialDetailActivity;
import com.p490wr.p491xf0493707.R;
import java.util.List;

/* loaded from: classes.dex */
public class HotSpecialListAdapter extends BaseQuickAdapter<List<HotChannel>, BaseViewHolder> {

    /* renamed from: a */
    private Activity f22898a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.adapter.HotSpecialListAdapter$a */
    /* loaded from: classes.dex */
    public class C5373a extends GridLayoutManager {
        C5373a(Context context, int i) {
            super(context, i);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: w */
        public boolean mo5400w() {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8707c(SpecialPageAdapter specialPageAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Activity activity = this.f22898a;
        SpecialDetailActivity.m6380Z0(activity, specialPageAdapter.getItem(i).getId() + "");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, List<HotChannel> list) {
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R.id.recyclerView);
        recyclerView.setLayoutManager(new C5373a(this.mContext, 4));
        recyclerView.setHasFixedSize(true);
        final SpecialPageAdapter specialPageAdapter = new SpecialPageAdapter(R.layout.item_special_page_item, list);
        recyclerView.setAdapter(specialPageAdapter);
        specialPageAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.adapter.d
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HotSpecialListAdapter.this.m8707c(specialPageAdapter, baseQuickAdapter, view, i);
            }
        });
    }
}
