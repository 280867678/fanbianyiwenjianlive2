package com.yanzhenjie.permission.runtime;

import androidx.annotation.NonNull;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.Rationale;
import java.util.List;

/* loaded from: classes10.dex */
public interface PermissionRequest {
    PermissionRequest onDenied(@NonNull Action<List<String>> action);

    PermissionRequest onGranted(@NonNull Action<List<String>> action);

    PermissionRequest permission(@NonNull String... strArr);

    PermissionRequest permission(@NonNull String[]... strArr);

    PermissionRequest rationale(@NonNull Rationale<List<String>> rationale);

    void start();
}
