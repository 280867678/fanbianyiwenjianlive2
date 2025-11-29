package com.slzhibo.library.utils.adapter;

import android.util.SparseIntArray;
import android.view.ViewGroup;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import com.slzhibo.library.utils.adapter.entity.IExpandable;
import com.slzhibo.library.utils.adapter.entity.MultiItemEntity;
import java.util.List;

public abstract class BaseMultiItemQuickAdapter<T extends MultiItemEntity, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {
    private static final int DEFAULT_VIEW_TYPE = -255;
    public static final int TYPE_NOT_FOUND = -404;
    private SparseIntArray layouts;

    public BaseMultiItemQuickAdapter(List<T> list) {
        super((List) list);
    }

    protected int getDefItemViewType(int i) {
        MultiItemEntity multiItemEntity = (MultiItemEntity) this.mData.get(i);
        return multiItemEntity != null ? multiItemEntity.getItemType() : DEFAULT_VIEW_TYPE;
    }

    protected void setDefaultViewTypeLayout(@LayoutRes int i) {
        addItemType(DEFAULT_VIEW_TYPE, i);
    }

    protected K onCreateDefViewHolder(ViewGroup viewGroup, int i) {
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

    public void remove(@IntRange(from = 0) int i) {
        List list = this.mData;
        if (list != null && i >= 0) {
            if (i < list.size()) {
                MultiItemEntity multiItemEntity = (MultiItemEntity) this.mData.get(i);
                if (multiItemEntity instanceof IExpandable) {
                    removeAllChild((IExpandable) multiItemEntity, i);
                }
                removeDataFromParent(multiItemEntity);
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
            T t2 = (IExpandable) this.mData.get(parentPosition);
            if (t2 != t) {
                t2.getSubItems().remove(t);
            }
        }
    }

    public int getParentPositionInAll(int i) {
        List data = getData();
        MultiItemEntity multiItemEntity = (MultiItemEntity) getItem(i);
        if (isExpandable(multiItemEntity)) {
            IExpandable iExpandable = (IExpandable) multiItemEntity;
            for (i--; i >= 0; i--) {
                MultiItemEntity multiItemEntity2 = (MultiItemEntity) data.get(i);
                if (isExpandable(multiItemEntity2) && iExpandable.getLevel() > ((IExpandable) multiItemEntity2).getLevel()) {
                    return i;
                }
            }
        } else {
            for (i--; i >= 0; i--) {
                if (isExpandable((MultiItemEntity) data.get(i))) {
                    return i;
                }
            }
        }
        return -1;
    }

    public boolean isExpandable(MultiItemEntity multiItemEntity) {
        return (multiItemEntity == null || (multiItemEntity instanceof IExpandable) == null) ? null : true;
    }
}
