package com.one.tomato.widget.mzbanner.holder;

import com.one.tomato.widget.mzbanner.holder.MZViewHolder;

public interface MZHolderCreator<VH extends MZViewHolder> {
    VH createViewHolder();
}
