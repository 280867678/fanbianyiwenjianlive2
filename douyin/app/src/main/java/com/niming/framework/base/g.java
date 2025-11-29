package com.niming.framework.base;

import android.view.View;

/* compiled from: IStatus.java */
/* loaded from: classes2.dex */
public interface g {
    void setStatusComplete();

    void setStatusEmpty();

    void setStatusError();

    void setStatusLoading(View view);

    void setStatusNetworkError();
}
