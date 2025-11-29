package com.niming.framework.base;

import android.view.View;

/* renamed from: com.niming.framework.base.f */
/* loaded from: classes2.dex */
public interface IStatus {
    void setStatusComplete();

    void setStatusEmpty();

    void setStatusError();

    void setStatusLoading(View view);

    void setStatusNetworkError();
}
