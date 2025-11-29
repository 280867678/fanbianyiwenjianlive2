package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api;

import android.content.Context;
import androidx.annotation.NonNull;

public interface DefaultRefreshInitializer {
    void initialize(@NonNull Context context, @NonNull RefreshLayout refreshLayout);
}
