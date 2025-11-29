package com.seven.movie.commonres.recyclerview;

import androidx.annotation.Nullable;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import java.util.List;

public abstract class HLWBaseMultiAdapter<T, K extends HLWBaseViewHolder> extends MultipleItemRvAdapter<T, K> {
    public HLWBaseMultiAdapter(@Nullable List<T> list) {
        super(list);
    }
}
