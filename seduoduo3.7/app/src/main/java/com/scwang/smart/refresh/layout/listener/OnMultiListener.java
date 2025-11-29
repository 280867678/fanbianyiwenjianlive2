package com.scwang.smart.refresh.layout.listener;

import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshHeader;

/* loaded from: classes2.dex */
public interface OnMultiListener extends OnRefreshLoadMoreListener, OnStateChangedListener {
    /* renamed from: a */
    void mo8493a(RefreshFooter refreshFooter, int i, int i2);

    /* renamed from: a */
    void mo8492a(RefreshFooter refreshFooter, boolean z);

    /* renamed from: a */
    void mo8491a(RefreshFooter refreshFooter, boolean z, float f, int i, int i2, int i3);

    /* renamed from: a */
    void mo8490a(RefreshHeader refreshHeader, int i, int i2);

    /* renamed from: a */
    void mo8489a(RefreshHeader refreshHeader, boolean z);

    /* renamed from: a */
    void mo8488a(RefreshHeader refreshHeader, boolean z, float f, int i, int i2, int i3);

    /* renamed from: b */
    void mo8485b(RefreshFooter refreshFooter, int i, int i2);

    /* renamed from: b */
    void mo8484b(RefreshHeader refreshHeader, int i, int i2);
}
