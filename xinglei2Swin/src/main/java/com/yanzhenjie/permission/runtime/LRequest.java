package com.yanzhenjie.permission.runtime;

import android.util.Log;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.Rationale;
import com.yanzhenjie.permission.checker.PermissionChecker;
import com.yanzhenjie.permission.checker.StrictChecker;
import com.yanzhenjie.permission.source.Source;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class LRequest implements PermissionRequest {
    private static final PermissionChecker CHECKER = new StrictChecker();
    private Action<List<String>> mDenied;
    private Action<List<String>> mGranted;
    private String[] mPermissions;
    private Source mSource;

    public PermissionRequest rationale(Rationale<List<String>> rationale) {
        return this;
    }

    LRequest(Source source) {
        this.mSource = source;
    }

    public PermissionRequest permission(String... strArr) {
        this.mPermissions = strArr;
        return this;
    }

    public PermissionRequest onGranted(Action<List<String>> action) {
        this.mGranted = action;
        return this;
    }

    public PermissionRequest onDenied(Action<List<String>> action) {
        this.mDenied = action;
        return this;
    }

    public void start() {
        List deniedPermissions = getDeniedPermissions(this.mSource, this.mPermissions);
        if (deniedPermissions.isEmpty()) {
            callbackSucceed();
        } else {
            callbackFailed(deniedPermissions);
        }
    }

    private void callbackSucceed() {
        if (this.mGranted != null) {
            List asList = Arrays.asList(this.mPermissions);
            try {
                this.mGranted.onAction(asList);
            } catch (Throwable e) {
                Log.e("AndPermission", "Please check the onGranted() method body for bugs.", e);
                Action action = this.mDenied;
                if (action != null) {
                    action.onAction(asList);
                }
            }
        }
    }

    private void callbackFailed(List<String> list) {
        Action action = this.mDenied;
        if (action != null) {
            action.onAction(list);
        }
    }

    private static List<String> getDeniedPermissions(Source source, String... strArr) {
        List<String> arrayList = new ArrayList(1);
        for (Object obj : strArr) {
            if (!CHECKER.hasPermission(source.getContext(), obj)) {
                arrayList.add(strArr[r4]);
            }
        }
        return arrayList;
    }
}
