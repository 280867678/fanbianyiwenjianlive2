package com.slzhibo.library.utils.permission.request;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.ExplainReasonCallbackWithBeforeParam;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class InvisibleFragment extends Fragment {
    public static final int FORWARD_TO_SETTINGS = 2;
    public static final int REQUEST_BACKGROUND_LOCATION_PERMISSION = 2;
    public static final int REQUEST_NORMAL_PERMISSIONS = 1;
    private PermissionBuilder pb;
    private ChainTask task;

    void requestNow(PermissionBuilder permissionBuilder, Set<String> set, ChainTask chainTask) {
        this.pb = permissionBuilder;
        this.task = chainTask;
        requestPermissions((String[]) set.toArray(new String[null]), 1);
    }

    void requestAccessBackgroundLocationNow(PermissionBuilder permissionBuilder, ChainTask chainTask) {
        this.pb = permissionBuilder;
        this.task = chainTask;
        requestPermissions(new String[]{RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION}, 2);
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i == 1) {
            onRequestNormalPermissionsResult(strArr, iArr);
        } else if (i == 2) {
            onRequestBackgroundLocationPermissionResult();
        }
    }

    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && checkForGC() != 0) {
            this.task.requestAgain(new ArrayList(this.pb.forwardPermissions));
        }
    }

    public void onDestroy() {
        super.onDestroy();
        if (checkForGC()) {
            Dialog dialog = this.pb.currentDialog;
            if (dialog != null && dialog.isShowing()) {
                this.pb.currentDialog.dismiss();
            }
        }
    }

    private void onRequestNormalPermissionsResult(@androidx.annotation.NonNull java.lang.String[] r7, @androidx.annotation.NonNull int[] r8) {
        /* JADX: method processing error */
/*
Error: java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:410)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.fixIterableType(LoopRegionVisitor.java:308)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.checkIterableForEach(LoopRegionVisitor.java:249)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.processLoopRegion(LoopRegionVisitor.java:68)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.enterRegion(LoopRegionVisitor.java:52)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:56)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:18)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:46)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r6 = this;
        r0 = r6.checkForGC();
        if (r0 == 0) goto L_0x0146;
    L_0x0006:
        r0 = r6.pb;
        r0 = r0.grantedPermissions;
        r0.clear();
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = new java.util.ArrayList;
        r1.<init>();
        r2 = 0;
        r3 = 0;
    L_0x0019:
        r4 = r7.length;
        if (r3 >= r4) goto L_0x0061;
    L_0x001c:
        r4 = r7[r3];
        r5 = r8[r3];
        if (r5 != 0) goto L_0x0038;
    L_0x0022:
        r5 = r6.pb;
        r5 = r5.grantedPermissions;
        r5.add(r4);
        r5 = r6.pb;
        r5 = r5.deniedPermissions;
        r5.remove(r4);
        r5 = r6.pb;
        r5 = r5.permanentDeniedPermissions;
        r5.remove(r4);
        goto L_0x005e;
    L_0x0038:
        r5 = r6.shouldShowRequestPermissionRationale(r4);
        if (r5 == 0) goto L_0x004b;
    L_0x003e:
        r5 = r7[r3];
        r0.add(r5);
        r5 = r6.pb;
        r5 = r5.deniedPermissions;
        r5.add(r4);
        goto L_0x005e;
    L_0x004b:
        r5 = r7[r3];
        r1.add(r5);
        r5 = r6.pb;
        r5 = r5.permanentDeniedPermissions;
        r5.add(r4);
        r5 = r6.pb;
        r5 = r5.deniedPermissions;
        r5.remove(r4);
    L_0x005e:
        r3 = r3 + 1;
        goto L_0x0019;
    L_0x0061:
        r7 = new java.util.ArrayList;
        r7.<init>();
        r8 = r6.pb;
        r8 = r8.deniedPermissions;
        r7.addAll(r8);
        r8 = r6.pb;
        r8 = r8.permanentDeniedPermissions;
        r7.addAll(r8);
        r7 = r7.iterator();
    L_0x0078:
        r8 = r7.hasNext();
        if (r8 == 0) goto L_0x009d;
    L_0x007e:
        r8 = r7.next();
        r8 = (java.lang.String) r8;
        r3 = r6.getContext();
        r3 = com.slzhibo.library.utils.permission.PermissionX.isGranted(r3, r8);
        if (r3 == 0) goto L_0x0078;
    L_0x008e:
        r3 = r6.pb;
        r3 = r3.deniedPermissions;
        r3.remove(r8);
        r3 = r6.pb;
        r3 = r3.grantedPermissions;
        r3.add(r8);
        goto L_0x0078;
    L_0x009d:
        r7 = r6.pb;
        r7 = r7.grantedPermissions;
        r7 = r7.size();
        r8 = r6.pb;
        r8 = r8.normalPermissions;
        r8 = r8.size();
        r3 = 1;
        if (r7 != r8) goto L_0x00b2;
    L_0x00b0:
        r7 = 1;
        goto L_0x00b3;
    L_0x00b2:
        r7 = 0;
    L_0x00b3:
        if (r7 == 0) goto L_0x00bc;
    L_0x00b5:
        r7 = r6.task;
        r7.finish();
        goto L_0x0146;
    L_0x00bc:
        r7 = r6.pb;
        r8 = r7.explainReasonCallback;
        if (r8 != 0) goto L_0x00c6;
    L_0x00c2:
        r7 = r7.explainReasonCallbackWithBeforeParam;
        if (r7 == 0) goto L_0x0101;
    L_0x00c6:
        r7 = r0.isEmpty();
        if (r7 != 0) goto L_0x0101;
    L_0x00cc:
        r7 = r6.pb;
        r8 = r7.explainReasonCallbackWithBeforeParam;
        if (r8 == 0) goto L_0x00e5;
    L_0x00d2:
        r7 = r6.task;
        r7 = r7.getExplainScope();
        r0 = new java.util.ArrayList;
        r3 = r6.pb;
        r3 = r3.deniedPermissions;
        r0.<init>(r3);
        r8.onExplainReason(r7, r0, r2);
        goto L_0x00f9;
    L_0x00e5:
        r7 = r7.explainReasonCallback;
        r8 = r6.task;
        r8 = r8.getExplainScope();
        r0 = new java.util.ArrayList;
        r3 = r6.pb;
        r3 = r3.deniedPermissions;
        r0.<init>(r3);
        r7.onExplainReason(r8, r0);
    L_0x00f9:
        r7 = r6.pb;
        r7 = r7.tempPermanentDeniedPermissions;
        r7.addAll(r1);
        goto L_0x0134;
    L_0x0101:
        r7 = r6.pb;
        r7 = r7.forwardToSettingsCallback;
        if (r7 == 0) goto L_0x0135;
    L_0x0107:
        r7 = r1.isEmpty();
        if (r7 == 0) goto L_0x0117;
    L_0x010d:
        r7 = r6.pb;
        r7 = r7.tempPermanentDeniedPermissions;
        r7 = r7.isEmpty();
        if (r7 != 0) goto L_0x0135;
    L_0x0117:
        r7 = r6.pb;
        r7 = r7.tempPermanentDeniedPermissions;
        r7.clear();
        r7 = r6.pb;
        r7 = r7.forwardToSettingsCallback;
        r8 = r6.task;
        r8 = r8.getForwardScope();
        r0 = new java.util.ArrayList;
        r1 = r6.pb;
        r1 = r1.permanentDeniedPermissions;
        r0.<init>(r1);
        r7.onForwardToSettings(r8, r0);
    L_0x0134:
        r3 = 0;
    L_0x0135:
        if (r3 != 0) goto L_0x013d;
    L_0x0137:
        r7 = r6.pb;
        r7 = r7.showDialogCalled;
        if (r7 != 0) goto L_0x0142;
    L_0x013d:
        r7 = r6.task;
        r7.finish();
    L_0x0142:
        r7 = r6.pb;
        r7.showDialogCalled = r2;
    L_0x0146:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.permission.request.InvisibleFragment.onRequestNormalPermissionsResult(java.lang.String[], int[]):void");
    }

    private void onRequestBackgroundLocationPermissionResult() {
        if (checkForGC()) {
            Context context = getContext();
            String str = RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION;
            if (PermissionX.isGranted(context, str)) {
                this.pb.grantedPermissions.add(str);
                this.pb.deniedPermissions.remove(str);
                this.pb.permanentDeniedPermissions.remove(str);
                this.task.finish();
                return;
            }
            boolean shouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale(str);
            PermissionBuilder permissionBuilder = this.pb;
            boolean z = false;
            List arrayList;
            if (!(permissionBuilder.explainReasonCallback == null && permissionBuilder.explainReasonCallbackWithBeforeParam == null) && shouldShowRequestPermissionRationale) {
                arrayList = new ArrayList();
                arrayList.add(str);
                PermissionBuilder permissionBuilder2 = this.pb;
                ExplainReasonCallbackWithBeforeParam explainReasonCallbackWithBeforeParam = permissionBuilder2.explainReasonCallbackWithBeforeParam;
                if (explainReasonCallbackWithBeforeParam != null) {
                    explainReasonCallbackWithBeforeParam.onExplainReason(this.task.getExplainScope(), arrayList, false);
                } else {
                    permissionBuilder2.explainReasonCallback.onExplainReason(this.task.getExplainScope(), arrayList);
                }
            } else if (this.pb.forwardToSettingsCallback == null || shouldShowRequestPermissionRationale) {
                z = true;
            } else {
                arrayList = new ArrayList();
                arrayList.add(str);
                this.pb.forwardToSettingsCallback.onForwardToSettings(this.task.getForwardScope(), arrayList);
            }
            if (z || !this.pb.showDialogCalled) {
                this.task.finish();
            }
        }
    }

    private boolean checkForGC() {
        if (this.pb != null) {
            if (this.task != null) {
                return true;
            }
        }
        Log.w("PermissionX", "PermissionBuilder and ChainTask should not be null at this time, so we can do nothing in this case.");
        return false;
    }
}
