package com.one.tomato.thirdpart.recyclerview;

import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.SectionEntity;

public abstract class BaseRecyclerSectionAdapter<T extends SectionEntity> extends BaseQuickAdapter<T, BaseViewHolder> {
    protected int mSectionHeadResId;

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, T t) {
    }

    /* access modifiers changed from: protected */
    public void convertHead(BaseViewHolder baseViewHolder, T t) {
    }

    /* access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public int getDefItemViewType(int i) {
        return this.mData.get(i).isHeader ? 1092 : 0;
    }

    /* access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public BaseViewHolder onCreateDefViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1092) {
            return createBaseViewHolder(getItemView(this.mSectionHeadResId, viewGroup));
        }
        return super.onCreateDefViewHolder(viewGroup, i);
    }

    /* access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public boolean isFixedViewType(int i) {
        return super.isFixedViewType(i) || i == 1092;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.one.tomato.thirdpart.recyclerview.BaseRecyclerSectionAdapter<T extends com.chad.library.adapter.base.entity.SectionEntity> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void onBindViewHolder(BaseViewHolder baseViewHolder, int i) {
        if (baseViewHolder.getItemViewType() != 1092) {
            super.onBindViewHolder(baseViewHolder, i);
            return;
        }
        setFullSpan(baseViewHolder);
        convertHead(baseViewHolder, (SectionEntity) getItem(i - getHeaderLayoutCount()));
    }
}
