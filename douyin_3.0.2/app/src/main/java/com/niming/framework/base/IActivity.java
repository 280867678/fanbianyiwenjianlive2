package com.niming.framework.base;

import android.os.Bundle;

/* renamed from: com.niming.framework.base.d */
/* loaded from: classes2.dex */
public interface IActivity {
    int getViewRes();

    void init();

    void initView(Bundle bundle);

    boolean useEventBus();
}
