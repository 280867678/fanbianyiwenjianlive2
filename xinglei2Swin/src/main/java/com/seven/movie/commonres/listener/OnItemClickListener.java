package com.seven.movie.commonres.listener;

import android.view.View;

public interface OnItemClickListener<T> {
    void onItemClick(View view, int i, T t);
}
