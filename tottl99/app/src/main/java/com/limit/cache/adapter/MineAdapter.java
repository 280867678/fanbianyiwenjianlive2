package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.just.agentweb.DefaultWebClient;
import com.limit.cache.bean.MineBean;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class MineAdapter extends BaseMultiItemQuickAdapter<MineBean, BaseViewHolder> {

    /* renamed from: a */
    private final List<MineBean> f20562a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MineAdapter(List<MineBean> list) {
        super(list);
        C7234l.m30617e(list, "list");
        this.f20562a = list;
        addItemType(DefaultWebClient.DERECT_OPEN_OTHER_PAGE, R.layout.item_mine_menu);
        addItemType(1002, R.layout.item_mine_menu2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MineBean mineBean) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(mineBean, "item");
        baseViewHolder.setImageResource(R.id.ivIcon, mineBean.getDrawableRes());
        baseViewHolder.setText(R.id.tvName, mineBean.getName());
        if (mineBean.getItemType() == 1001) {
            baseViewHolder.getView(R.id.vw_line_item_mine_menu).setVisibility(baseViewHolder.getLayoutPosition() == getData().size() + (-1) ? 4 : 0);
        }
    }
}
