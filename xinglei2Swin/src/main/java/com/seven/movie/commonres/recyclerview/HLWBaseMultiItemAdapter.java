package com.seven.movie.commonres.recyclerview;

import androidx.annotation.Nullable;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.util.List;

public abstract class HLWBaseMultiItemAdapter<T extends MultiItemEntity, K extends HLWBaseViewHolder> extends BaseMultiItemQuickAdapter<T, K> {
    public HLWBaseMultiItemAdapter(@Nullable List<T> list) {
        super(list);
    }
}
