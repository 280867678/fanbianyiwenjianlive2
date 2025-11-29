package com.scwang.smartrefresh.layout.listener;

import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.api.RefreshLayout;

public interface OnRefreshListener {
    void onRefresh(@NonNull RefreshLayout refreshLayout);
}
