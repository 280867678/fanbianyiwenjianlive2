package com.seven.movie.commonres.listener;

import android.view.View;

public interface OnItemLongClickListener<T> {
    boolean onItemLongClick(View view, int i, T t);
}
