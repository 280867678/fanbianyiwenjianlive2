package com.one.tomato.thirdpart.recyclerview;

import android.support.annotation.IntRange;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.IExpandable;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.util.List;

public abstract class BaseRecyclerMultiItemAdapter<T extends MultiItemEntity> extends BaseQuickAdapter<T, BaseViewHolder> {
    private SparseIntArray layouts;

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, T t) {
    }

    /* access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public int getDefItemViewType(int i) {
        T t = this.mData.get(i);
        if (t != null) {
            return t.getItemType();
        }
        return -255;
    }

    /* access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public BaseViewHolder onCreateDefViewHolder(ViewGroup viewGroup, int i) {
        return createBaseViewHolder(viewGroup, getLayoutId(i));
    }

    private int getLayoutId(int i) {
        return this.layouts.get(i, -404);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.one.tomato.thirdpart.recyclerview.BaseRecyclerMultiItemAdapter<T extends com.chad.library.adapter.base.entity.MultiItemEntity> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void remove(@IntRange(from = 0) int i) {
        List<T> list = this.mData;
        if (list != null && i >= 0 && i < list.size()) {
            T t = this.mData.get(i);
            if (t instanceof IExpandable) {
                removeAllChild(t, i);
            }
            removeDataFromParent(t);
            super.remove(i);
        }
    }

    /* access modifiers changed from: protected */
    public void removeAllChild(IExpandable iExpandable, int i) {
        List subItems;
        if (!(!iExpandable.isExpanded() || (subItems = iExpandable.getSubItems()) == null || subItems.size() == 0)) {
            int size = subItems.size();
            for (int i2 = 0; i2 < size; i2++) {
                remove(i + 1);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void removeDataFromParent(T t) {
        int parentPosition = getParentPosition(t);
        if (parentPosition >= 0) {
            this.mData.get(parentPosition).getSubItems().remove(t);
        }
    }
}
