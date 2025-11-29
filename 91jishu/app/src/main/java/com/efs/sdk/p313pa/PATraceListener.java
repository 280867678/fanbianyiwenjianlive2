package com.efs.sdk.p313pa;

/* renamed from: com.efs.sdk.pa.PATraceListener */
/* loaded from: classes.dex */
public interface PATraceListener {
    void onAnrTrace();

    void onCheck(boolean z);

    void onUnexcept(Object obj);
}
