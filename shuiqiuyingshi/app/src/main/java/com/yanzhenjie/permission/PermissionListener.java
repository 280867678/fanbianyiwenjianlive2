package com.yanzhenjie.permission;

import java.util.List;

/* loaded from: classes6.dex */
public interface PermissionListener {
    void onFailed(int i, List<String> list);

    void onSucceed(int i, List<String> list);
}
