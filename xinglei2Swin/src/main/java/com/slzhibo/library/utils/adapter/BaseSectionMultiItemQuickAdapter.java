package com.slzhibo.library.utils.adapter;

import android.util.SparseIntArray;
import android.view.ViewGroup;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import com.slzhibo.library.utils.adapter.entity.IExpandable;
import com.slzhibo.library.utils.adapter.entity.SectionMultiEntity;
import java.util.List;

public abstract class BaseSectionMultiItemQuickAdapter<T extends SectionMultiEntity, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {
    private static final int DEFAULT_VIEW_TYPE = -255;
    protected static final int SECTION_HEADER_VIEW = 1092;
    public static final int TYPE_NOT_FOUND = -404;
    private SparseIntArray layouts;
    protected int mSectionHeadResId;

    protected abstract void convertHead(K k, T t);

    public BaseSectionMultiItemQuickAdapter(int i, List<T> list) {
        super((List) list);
        this.mSectionHeadResId = i;
    }

    protected int getDefItemViewType(int i) {
        SectionMultiEntity sectionMultiEntity = (SectionMultiEntity) this.mData.get(i);
        if (sectionMultiEntity == null) {
            return DEFAULT_VIEW_TYPE;
        }
        return sectionMultiEntity.isHeader ? SECTION_HEADER_VIEW : sectionMultiEntity.getItemType();
    }

    protected void setDefaultViewTypeLayout(@LayoutRes int i) {
        addItemType(DEFAULT_VIEW_TYPE, i);
    }

    protected K onCreateDefViewHolder(ViewGroup viewGroup, int i) {
        if (i == SECTION_HEADER_VIEW) {
            return createBaseViewHolder(getItemView(this.mSectionHeadResId, viewGroup));
        }
        return createBaseViewHolder(viewGroup, getLayoutId(i));
    }

    private int getLayoutId(int i) {
        return this.layouts.get(i, -404);
    }

    protected void addItemType(int i, @LayoutRes int i2) {
        if (this.layouts == null) {
            this.layouts = new SparseIntArray();
        }
        this.layouts.put(i, i2);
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
        convertHead(k, (SectionMultiEntity) getItem(i - getHeaderLayoutCount()));
    }

    public void remove(@IntRange(from = 0) int i) {
        List list = this.mData;
        if (list != null && i >= 0) {
            if (i < list.size()) {
                SectionMultiEntity sectionMultiEntity = (SectionMultiEntity) this.mData.get(i);
                if (sectionMultiEntity instanceof IExpandable) {
                    removeAllChild((IExpandable) sectionMultiEntity, i);
                }
                removeDataFromParent(sectionMultiEntity);
                super.remove(i);
            }
        }
    }

    protected void removeAllChild(IExpandable iExpandable, int i) {
        if (iExpandable.isExpanded()) {
            iExpandable = iExpandable.getSubItems();
            if (iExpandable == null) {
                return;
            }
            if (iExpandable.size() != 0) {
                iExpandable = iExpandable.size();
                for (int i2 = 0; i2 < iExpandable; i2++) {
                    remove(i + 1);
                }
            }
        }
    }

    protected void removeDataFromParent(T t) {
        int parentPosition = getParentPosition(t);
        if (parentPosition >= 0) {
            ((IExpandable) this.mData.get(parentPosition)).getSubItems().remove(t);
        }
    }
}
