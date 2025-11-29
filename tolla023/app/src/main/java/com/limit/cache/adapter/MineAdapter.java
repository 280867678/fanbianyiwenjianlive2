package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.just.agentweb.DefaultWebClient;
import com.limit.cache.bean.MineBean;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class MineAdapter extends BaseMultiItemQuickAdapter<MineBean, BaseViewHolder> {

    /* renamed from: a */
    private final List<MineBean> f22918a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MineAdapter(List<MineBean> list) {
        super(list);
        C7603l.m1980e(list, "list");
        this.f22918a = list;
        addItemType(DefaultWebClient.DERECT_OPEN_OTHER_PAGE, R.layout.item_mine_menu);
        addItemType(1002, R.layout.item_mine_menu2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MineBean mineBean) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(mineBean, "item");
        baseViewHolder.setImageResource(R.id.ivIcon, mineBean.getDrawableRes());
        baseViewHolder.setText(R.id.tvName, mineBean.getName());
        if (mineBean.getItemType() == 1001) {
            baseViewHolder.getView(R.id.vw_line_item_mine_menu).setVisibility(baseViewHolder.getLayoutPosition() == getData().size() + (-1) ? 4 : 0);
        }
    }
}
