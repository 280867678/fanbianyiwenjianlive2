package com.slzhibo.library.utils.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.slzhibo.library.utils.adapter.entity.SectionEntity;
import java.util.List;

public abstract class BaseSectionQuickAdapter<T extends SectionEntity, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {
    protected static final int SECTION_HEADER_VIEW = 1092;
    protected int mSectionHeadResId;

    protected abstract void convertHead(K k, T t);

    public BaseSectionQuickAdapter(int i, int i2, List<T> list) {
        super(i, list);
        this.mSectionHeadResId = i2;
    }

    protected int getDefItemViewType(int i) {
        return ((SectionEntity) this.mData.get(i)).isHeader != 0 ? SECTION_HEADER_VIEW : 0;
    }

    protected K onCreateDefViewHolder(ViewGroup viewGroup, int i) {
        if (i == SECTION_HEADER_VIEW) {
            return createBaseViewHolder(getItemView(this.mSectionHeadResId, viewGroup));
        }
        return super.onCreateDefViewHolder(viewGroup, i);
    }

    protected boolean isFixedViewType(int i) {
        if (!super.isFixedViewType(i)) {
            if (i != SECTION_HEADER_VIEW) {
                return false;
            }
        }
        return true;
    }

    public void onBindViewHolder(@NonNull K k, int i) {
        if (k.getItemViewType() != SECTION_HEADER_VIEW) {
            super.onBindViewHolder((BaseViewHolder) k, i);
            return;
        }
        setFullSpan(k);
        convertHead(k, (SectionEntity) getItem(i - getHeaderLayoutCount()));
    }
}
