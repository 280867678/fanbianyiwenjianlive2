package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MineBean;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class MyFootprintFragmentAdapter extends BaseQuickAdapter<MineBean, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22721a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyFootprintFragmentAdapter(List<MineBean> list, boolean z) {
        super(R.layout.item_my_foot_print, list);
        C7261l.m1863e(list, "list");
        this.f22721a = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MineBean mineBean) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(mineBean, "item");
        baseViewHolder.setImageResource(R.id.ivMenu, mineBean.getDrawableRes());
    }
}
