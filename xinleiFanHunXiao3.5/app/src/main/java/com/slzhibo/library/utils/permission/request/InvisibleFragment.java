package com.slzhibo.library.utils.permission.request;

import android.app.Dialog;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.ExplainReasonCallbackWithBeforeParam;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes6.dex */
public class InvisibleFragment extends Fragment {
    public static final int FORWARD_TO_SETTINGS = 2;
    public static final int REQUEST_BACKGROUND_LOCATION_PERMISSION = 2;
    public static final int REQUEST_NORMAL_PERMISSIONS = 1;

    /* renamed from: pb */
    private PermissionBuilder f3223pb;
    private ChainTask task;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void requestNow(PermissionBuilder permissionBuilder, Set<String> set, ChainTask chainTask) {
        this.f3223pb = permissionBuilder;
        this.task = chainTask;
        requestPermissions((String[]) set.toArray(new String[0]), 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void requestAccessBackgroundLocationNow(PermissionBuilder permissionBuilder, ChainTask chainTask) {
        this.f3223pb = permissionBuilder;
        this.task = chainTask;
        requestPermissions(new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION"}, 2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i == 1) {
            onRequestNormalPermissionsResult(strArr, iArr);
        } else if (i == 2) {
            onRequestBackgroundLocationPermissionResult();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && checkForGC()) {
            this.task.requestAgain(new ArrayList(this.f3223pb.forwardPermissions));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Dialog dialog;
        super.onDestroy();
        if (checkForGC() && (dialog = this.f3223pb.currentDialog) != null && dialog.isShowing()) {
            this.f3223pb.currentDialog.dismiss();
        }
    }

    private void onRequestNormalPermissionsResult(@NonNull String[] strArr, @NonNull int[] iArr) {
        if (checkForGC()) {
            this.f3223pb.grantedPermissions.clear();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < strArr.length; i++) {
                String str = strArr[i];
                if (iArr[i] == 0) {
                    this.f3223pb.grantedPermissions.add(str);
                    this.f3223pb.deniedPermissions.remove(str);
                    this.f3223pb.permanentDeniedPermissions.remove(str);
                } else if (shouldShowRequestPermissionRationale(str)) {
                    arrayList.add(strArr[i]);
                    this.f3223pb.deniedPermissions.add(str);
                } else {
                    arrayList2.add(strArr[i]);
                    this.f3223pb.permanentDeniedPermissions.add(str);
                    this.f3223pb.deniedPermissions.remove(str);
                }
            }
            ArrayList<String> arrayList3 = new ArrayList();
            arrayList3.addAll(this.f3223pb.deniedPermissions);
            arrayList3.addAll(this.f3223pb.permanentDeniedPermissions);
            for (String str2 : arrayList3) {
                if (PermissionX.isGranted(getContext(), str2)) {
                    this.f3223pb.deniedPermissions.remove(str2);
                    this.f3223pb.grantedPermissions.add(str2);
                }
            }
            boolean z = true;
            if (this.f3223pb.grantedPermissions.size() == this.f3223pb.normalPermissions.size()) {
                this.task.finish();
                return;
            }
            PermissionBuilder permissionBuilder = this.f3223pb;
            if (!(permissionBuilder.explainReasonCallback == null && permissionBuilder.explainReasonCallbackWithBeforeParam == null) && !arrayList.isEmpty()) {
                PermissionBuilder permissionBuilder2 = this.f3223pb;
                ExplainReasonCallbackWithBeforeParam explainReasonCallbackWithBeforeParam = permissionBuilder2.explainReasonCallbackWithBeforeParam;
                if (explainReasonCallbackWithBeforeParam != null) {
                    explainReasonCallbackWithBeforeParam.onExplainReason(this.task.getExplainScope(), new ArrayList(this.f3223pb.deniedPermissions), false);
                } else {
                    permissionBuilder2.explainReasonCallback.onExplainReason(this.task.getExplainScope(), new ArrayList(this.f3223pb.deniedPermissions));
                }
                this.f3223pb.tempPermanentDeniedPermissions.addAll(arrayList2);
            } else {
                if (this.f3223pb.forwardToSettingsCallback != null && (!arrayList2.isEmpty() || !this.f3223pb.tempPermanentDeniedPermissions.isEmpty())) {
                    this.f3223pb.tempPermanentDeniedPermissions.clear();
                    this.f3223pb.forwardToSettingsCallback.onForwardToSettings(this.task.getForwardScope(), new ArrayList(this.f3223pb.permanentDeniedPermissions));
                }
                if (!z || !this.f3223pb.showDialogCalled) {
                    this.task.finish();
                }
                this.f3223pb.showDialogCalled = false;
            }
            z = false;
            if (!z) {
            }
            this.task.finish();
            this.f3223pb.showDialogCalled = false;
        }
    }

    private void onRequestBackgroundLocationPermissionResult() {
        if (!checkForGC()) {
            return;
        }
        if (PermissionX.isGranted(getContext(), "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            this.f3223pb.grantedPermissions.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f3223pb.deniedPermissions.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f3223pb.permanentDeniedPermissions.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.task.finish();
            return;
        }
        boolean shouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
        PermissionBuilder permissionBuilder = this.f3223pb;
        boolean z = false;
        if (!(permissionBuilder.explainReasonCallback == null && permissionBuilder.explainReasonCallbackWithBeforeParam == null) && shouldShowRequestPermissionRationale) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            PermissionBuilder permissionBuilder2 = this.f3223pb;
            ExplainReasonCallbackWithBeforeParam explainReasonCallbackWithBeforeParam = permissionBuilder2.explainReasonCallbackWithBeforeParam;
            if (explainReasonCallbackWithBeforeParam != null) {
                explainReasonCallbackWithBeforeParam.onExplainReason(this.task.getExplainScope(), arrayList, false);
            } else {
                permissionBuilder2.explainReasonCallback.onExplainReason(this.task.getExplainScope(), arrayList);
            }
        } else if (this.f3223pb.forwardToSettingsCallback == null || shouldShowRequestPermissionRationale) {
            z = true;
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f3223pb.forwardToSettingsCallback.onForwardToSettings(this.task.getForwardScope(), arrayList2);
        }
        if (z || !this.f3223pb.showDialogCalled) {
            this.task.finish();
        }
    }

    private boolean checkForGC() {
        if (this.f3223pb != null && this.task != null) {
            return true;
        }
        Log.w("PermissionX", "PermissionBuilder and ChainTask should not be null at this time, so we can do nothing in this case.");
        return false;
    }
}
