package com.seven.movie.commonres.recyclerview;

import androidx.annotation.Nullable;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class HLWBaseMultiAdapter<T, K extends HLWBaseViewHolder> extends MultipleItemRvAdapter<T, K> {
    public HLWBaseMultiAdapter(@Nullable List<T> list) {
        super(list);
    }
}
