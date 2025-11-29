package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.Nation;
import com.p490wr.p491xf0493707.R;
import java.util.List;

/* loaded from: classes.dex */
public class AreaSelectAdapter extends BaseQuickAdapter<Nation, BaseViewHolder> {
    public AreaSelectAdapter(int i, List<Nation> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Nation nation) {
        baseViewHolder.setText(R.id.tv_name, nation.getTitle());
        baseViewHolder.setVisible(R.id.iv_check, nation.isCheck());
    }
}
