package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MineBean;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class MyFootprintFragmentAdapter extends BaseQuickAdapter<MineBean, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22926a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyFootprintFragmentAdapter(List<MineBean> list, boolean z) {
        super(R.layout.item_my_foot_print, list);
        C7603l.m1980e(list, "list");
        this.f22926a = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MineBean mineBean) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(mineBean, "item");
        baseViewHolder.setImageResource(R.id.ivMenu, mineBean.getDrawableRes());
    }
}
