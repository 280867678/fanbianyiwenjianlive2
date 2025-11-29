package com.chad.library.adapter.base;

import android.view.ViewGroup;
import com.chad.library.adapter.base.entity.SectionEntity;
import java.util.List;

public abstract class BaseSectionQuickAdapter<T extends SectionEntity, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {
    protected static final int SECTION_HEADER_VIEW = 1092;
    protected int mSectionHeadResId;

    public BaseSectionQuickAdapter(int i, int i2, List<T> list) {
        super(i, list);
        this.mSectionHeadResId = i2;
    }

    protected abstract void convertHead(K k, T t);

    protected int getDefItemViewType(int i) {
        return ((SectionEntity) this.mData.get(i)).isHeader ? SECTION_HEADER_VIEW : 0;
    }

    protected boolean isFixedViewType(int i) {
        if (!super.isFixedViewType(i)) {
            if (i != SECTION_HEADER_VIEW) {
                return false;
            }
        }
        return true;
    }

    public void onBindViewHolder(K k, int i) {
        if (k.getItemViewType() != SECTION_HEADER_VIEW) {
            super.onBindViewHolder(k, i);
            return;
        }
        setFullSpan(k);
        convertHead(k, (SectionEntity) getItem(i - getHeaderLayoutCount()));
    }

    protected K onCreateDefViewHolder(ViewGroup viewGroup, int i) {
        return i == SECTION_HEADER_VIEW ? createBaseViewHolder(getItemView(this.mSectionHeadResId, viewGroup)) : super.onCreateDefViewHolder(viewGroup, i);
    }
}
