package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MineBean;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class TopMenuAdapter extends BaseQuickAdapter<MineBean, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22735a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopMenuAdapter(List<MineBean> list, boolean z) {
        super(R.layout.item_menu_top, list);
        C7261l.m1863e(list, "list");
        this.f22735a = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MineBean mineBean) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(mineBean, "item");
        baseViewHolder.setImageResource(R.id.ivMenu, mineBean.getDrawableRes());
        baseViewHolder.setText(R.id.tvMenu, mineBean.getName());
        baseViewHolder.setGone(R.id.viewDotMsg, mineBean.getType() == 20 && this.f22735a);
    }

    /* renamed from: b */
    public final void m7718b(boolean z) {
        this.f22735a = z;
        notifyDataSetChanged();
    }
}
