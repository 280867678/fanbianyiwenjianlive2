package com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.listener;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;

/* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnStateChangedListener */
/* loaded from: classes11.dex */
public interface OnStateChangedListener {
    @RestrictTo({RestrictTo.Scope.LIBRARY, RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.SUBCLASSES})
    void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2);
}
