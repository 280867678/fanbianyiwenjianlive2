package com.yanzhenjie.permission;

/* loaded from: classes6.dex */
public interface Request {
    Request callback(Object obj);

    Request permission(String... strArr);

    Request permission(String[]... strArr);

    Request rationale(RationaleListener rationaleListener);

    Request requestCode(int i);

    @Deprecated
    void send();

    void start();
}
