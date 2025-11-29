package com.slzhibo.library.utils.permission.request;

import android.app.Dialog;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p002v4.app.Fragment;
import android.util.Log;
import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.ExplainReasonCallbackWithBeforeParam;
import java.util.ArrayList;
import java.util.Set;

public class InvisibleFragment extends Fragment {

    /* renamed from: pb */
    private PermissionBuilder f1991pb;
    private ChainTask task;

    /* access modifiers changed from: package-private */
    public void requestNow(PermissionBuilder permissionBuilder, Set<String> set, ChainTask chainTask) {
        this.f1991pb = permissionBuilder;
        this.task = chainTask;
        requestPermissions((String[]) set.toArray(new String[0]), 1);
    }

    /* access modifiers changed from: package-private */
    public void requestAccessBackgroundLocationNow(PermissionBuilder permissionBuilder, ChainTask chainTask) {
        this.f1991pb = permissionBuilder;
        this.task = chainTask;
        requestPermissions(new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION"}, 2);
    }

    @Override // android.support.p002v4.app.Fragment
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i == 1) {
            onRequestNormalPermissionsResult(strArr, iArr);
        } else if (i == 2) {
            onRequestBackgroundLocationPermissionResult();
        }
    }

    @Override // android.support.p002v4.app.Fragment
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && checkForGC()) {
            this.task.requestAgain(new ArrayList(this.f1991pb.forwardPermissions));
        }
    }

    @Override // android.support.p002v4.app.Fragment
    public void onDestroy() {
        Dialog dialog;
        super.onDestroy();
        if (checkForGC() && (dialog = this.f1991pb.currentDialog) != null && dialog.isShowing()) {
            this.f1991pb.currentDialog.dismiss();
        }
    }

    private void onRequestNormalPermissionsResult(@NonNull String[] strArr, @NonNull int[] iArr) {
        if (checkForGC()) {
            this.f1991pb.grantedPermissions.clear();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < strArr.length; i++) {
                String str = strArr[i];
                if (iArr[i] == 0) {
                    this.f1991pb.grantedPermissions.add(str);
                    this.f1991pb.deniedPermissions.remove(str);
                    this.f1991pb.permanentDeniedPermissions.remove(str);
                } else if (shouldShowRequestPermissionRationale(str)) {
                    arrayList.add(strArr[i]);
                    this.f1991pb.deniedPermissions.add(str);
                } else {
                    arrayList2.add(strArr[i]);
                    this.f1991pb.permanentDeniedPermissions.add(str);
                    this.f1991pb.deniedPermissions.remove(str);
                }
            }
            ArrayList<String> arrayList3 = new ArrayList();
            arrayList3.addAll(this.f1991pb.deniedPermissions);
            arrayList3.addAll(this.f1991pb.permanentDeniedPermissions);
            for (String str2 : arrayList3) {
                if (PermissionX.isGranted(getContext(), str2)) {
                    this.f1991pb.deniedPermissions.remove(str2);
                    this.f1991pb.grantedPermissions.add(str2);
                }
            }
            boolean z = true;
            if (this.f1991pb.grantedPermissions.size() == this.f1991pb.normalPermissions.size()) {
                this.task.finish();
                return;
            }
            PermissionBuilder permissionBuilder = this.f1991pb;
            if (!(permissionBuilder.explainReasonCallback == null && permissionBuilder.explainReasonCallbackWithBeforeParam == null) && !arrayList.isEmpty()) {
                PermissionBuilder permissionBuilder2 = this.f1991pb;
                ExplainReasonCallbackWithBeforeParam explainReasonCallbackWithBeforeParam = permissionBuilder2.explainReasonCallbackWithBeforeParam;
                if (explainReasonCallbackWithBeforeParam != null) {
                    explainReasonCallbackWithBeforeParam.onExplainReason(this.task.getExplainScope(), new ArrayList(this.f1991pb.deniedPermissions), false);
                } else {
                    permissionBuilder2.explainReasonCallback.onExplainReason(this.task.getExplainScope(), new ArrayList(this.f1991pb.deniedPermissions));
                }
                this.f1991pb.tempPermanentDeniedPermissions.addAll(arrayList2);
            } else {
                if (this.f1991pb.forwardToSettingsCallback != null && (!arrayList2.isEmpty() || !this.f1991pb.tempPermanentDeniedPermissions.isEmpty())) {
                    this.f1991pb.tempPermanentDeniedPermissions.clear();
                    this.f1991pb.forwardToSettingsCallback.onForwardToSettings(this.task.getForwardScope(), new ArrayList(this.f1991pb.permanentDeniedPermissions));
                }
                if (z || !this.f1991pb.showDialogCalled) {
                    this.task.finish();
                }
                this.f1991pb.showDialogCalled = false;
            }
            z = false;
            this.task.finish();
            this.f1991pb.showDialogCalled = false;
        }
    }

    private void onRequestBackgroundLocationPermissionResult() {
        if (!checkForGC()) {
            return;
        }
        if (PermissionX.isGranted(getContext(), "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            this.f1991pb.grantedPermissions.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f1991pb.deniedPermissions.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f1991pb.permanentDeniedPermissions.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.task.finish();
            return;
        }
        boolean shouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
        PermissionBuilder permissionBuilder = this.f1991pb;
        boolean z = false;
        if (!(permissionBuilder.explainReasonCallback == null && permissionBuilder.explainReasonCallbackWithBeforeParam == null) && shouldShowRequestPermissionRationale) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            PermissionBuilder permissionBuilder2 = this.f1991pb;
            ExplainReasonCallbackWithBeforeParam explainReasonCallbackWithBeforeParam = permissionBuilder2.explainReasonCallbackWithBeforeParam;
            if (explainReasonCallbackWithBeforeParam != null) {
                explainReasonCallbackWithBeforeParam.onExplainReason(this.task.getExplainScope(), arrayList, false);
            } else {
                permissionBuilder2.explainReasonCallback.onExplainReason(this.task.getExplainScope(), arrayList);
            }
        } else if (this.f1991pb.forwardToSettingsCallback == null || shouldShowRequestPermissionRationale) {
            z = true;
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f1991pb.forwardToSettingsCallback.onForwardToSettings(this.task.getForwardScope(), arrayList2);
        }
        if (z || !this.f1991pb.showDialogCalled) {
            this.task.finish();
        }
    }

    private boolean checkForGC() {
        if (this.f1991pb != null && this.task != null) {
            return true;
        }
        Log.w("PermissionX", "PermissionBuilder and ChainTask should not be null at this time, so we can do nothing in this case.");
        return false;
    }
}
