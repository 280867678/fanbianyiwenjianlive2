package com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.api;

import android.content.Context;
import android.support.annotation.NonNull;

/* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.DefaultRefreshFooterCreator */
public interface DefaultRefreshFooterCreator {
    @NonNull
    RefreshFooter createRefreshFooter(@NonNull Context context, @NonNull RefreshLayout refreshLayout);
}
