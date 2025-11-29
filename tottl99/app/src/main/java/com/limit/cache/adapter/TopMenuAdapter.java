package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MineBean;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class TopMenuAdapter extends BaseQuickAdapter<MineBean, BaseViewHolder> {

    /* renamed from: a */
    private boolean f20582a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopMenuAdapter(List<MineBean> list, boolean z) {
        super(R.layout.item_menu_top, list);
        C7234l.m30617e(list, "list");
        this.f20582a = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MineBean mineBean) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(mineBean, "item");
        baseViewHolder.setImageResource(R.id.ivMenu, mineBean.getDrawableRes());
        baseViewHolder.setText(R.id.tvMenu, mineBean.getName());
        baseViewHolder.setGone(R.id.viewDotMsg, mineBean.getType() == 20 && this.f20582a);
    }

    /* renamed from: b */
    public final void mo19321b(boolean z) {
        this.f20582a = z;
        notifyDataSetChanged();
    }
}
