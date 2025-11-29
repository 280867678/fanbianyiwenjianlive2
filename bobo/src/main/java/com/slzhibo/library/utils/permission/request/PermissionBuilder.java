package com.slzhibo.library.utils.permission.request;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.view.View;
import com.slzhibo.library.utils.permission.callback.ExplainReasonCallback;
import com.slzhibo.library.utils.permission.callback.ExplainReasonCallbackWithBeforeParam;
import com.slzhibo.library.utils.permission.callback.ForwardToSettingsCallback;
import com.slzhibo.library.utils.permission.callback.RequestCallback;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PermissionBuilder {
    private static final String FRAGMENT_TAG = "InvisibleFragment";
    FragmentActivity activity;
    Dialog currentDialog;
    Set<String> deniedPermissions = new HashSet();
    boolean explainReasonBeforeRequest = false;
    ExplainReasonCallback explainReasonCallback;
    ExplainReasonCallbackWithBeforeParam explainReasonCallbackWithBeforeParam;
    Set<String> forwardPermissions = new HashSet();
    ForwardToSettingsCallback forwardToSettingsCallback;
    Fragment fragment;
    Set<String> grantedPermissions = new HashSet();
    Set<String> normalPermissions;
    Set<String> permanentDeniedPermissions = new HashSet();
    Set<String> permissionsWontRequest;
    RequestCallback requestCallback;
    boolean requireBackgroundLocationPermission;
    boolean showDialogCalled = false;
    Set<String> tempPermanentDeniedPermissions = new HashSet();

    public PermissionBuilder(FragmentActivity fragmentActivity, Fragment fragment2, Set<String> set, boolean z, Set<String> set2) {
        this.activity = fragmentActivity;
        this.fragment = fragment2;
        if (fragmentActivity == null && fragment2 != null) {
            this.activity = fragment2.getActivity();
        }
        this.normalPermissions = set;
        this.requireBackgroundLocationPermission = z;
        this.permissionsWontRequest = set2;
    }

    public PermissionBuilder onExplainRequestReason(ExplainReasonCallback explainReasonCallback2) {
        this.explainReasonCallback = explainReasonCallback2;
        return this;
    }

    public PermissionBuilder onExplainRequestReason(ExplainReasonCallbackWithBeforeParam explainReasonCallbackWithBeforeParam2) {
        this.explainReasonCallbackWithBeforeParam = explainReasonCallbackWithBeforeParam2;
        return this;
    }

    public PermissionBuilder onForwardToSettings(ForwardToSettingsCallback forwardToSettingsCallback2) {
        this.forwardToSettingsCallback = forwardToSettingsCallback2;
        return this;
    }

    public PermissionBuilder explainReasonBeforeRequest() {
        this.explainReasonBeforeRequest = true;
        return this;
    }

    public void request(RequestCallback requestCallback2) {
        this.requestCallback = requestCallback2;
        RequestChain requestChain = new RequestChain();
        requestChain.addTaskToChain(new RequestNormalPermissions(this));
        requestChain.addTaskToChain(new RequestBackgroundLocationPermission(this));
        requestChain.runTask();
    }

    /* access modifiers changed from: package-private */
    public void showHandlePermissionDialog(final ChainTask chainTask, final boolean z, final List<String> list, String str, String str2, String str3) {
        this.showDialogCalled = true;
        if (list == null || list.isEmpty()) {
            chainTask.finish();
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.activity);
        builder.setMessage(str);
        builder.setCancelable(false);
        builder.setPositiveButton(str2, new DialogInterface.OnClickListener() {
            /* class com.slzhibo.library.utils.permission.request.PermissionBuilder.AnonymousClass1 */

            public void onClick(DialogInterface dialogInterface, int i) {
                if (z) {
                    chainTask.requestAgain(list);
                } else {
                    PermissionBuilder.this.forwardToSettings(list);
                }
            }
        });
        if (!TextUtils.isEmpty(str3)) {
            builder.setNegativeButton(str3, new DialogInterface.OnClickListener() {
                /* class com.slzhibo.library.utils.permission.request.PermissionBuilder.AnonymousClass2 */

                public void onClick(DialogInterface dialogInterface, int i) {
                    chainTask.finish();
                }
            });
        }
        this.currentDialog = builder.create();
        this.currentDialog.setCanceledOnTouchOutside(false);
        this.currentDialog.show();
        this.currentDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            /* class com.slzhibo.library.utils.permission.request.PermissionBuilder.AnonymousClass3 */

            public void onDismiss(DialogInterface dialogInterface) {
                PermissionBuilder.this.currentDialog = null;
            }
        });
    }

    /* access modifiers changed from: package-private */
    public void showHandlePermissionDialog(final ChainTask chainTask, final boolean z, @NonNull final RationaleDialog rationaleDialog) {
        this.showDialogCalled = true;
        final List<String> permissionsToRequest = rationaleDialog.getPermissionsToRequest();
        if (permissionsToRequest.isEmpty()) {
            chainTask.finish();
            return;
        }
        this.currentDialog = rationaleDialog;
        rationaleDialog.show();
        View positiveButton = rationaleDialog.getPositiveButton();
        View negativeButton = rationaleDialog.getNegativeButton();
        rationaleDialog.setCancelable(false);
        rationaleDialog.setCanceledOnTouchOutside(false);
        positiveButton.setClickable(true);
        positiveButton.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.utils.permission.request.PermissionBuilder.AnonymousClass4 */

            public void onClick(View view) {
                rationaleDialog.dismiss();
                if (z) {
                    chainTask.requestAgain(permissionsToRequest);
                } else {
                    PermissionBuilder.this.forwardToSettings(permissionsToRequest);
                }
            }
        });
        if (negativeButton != null) {
            negativeButton.setClickable(true);
            negativeButton.setOnClickListener(new View.OnClickListener() {
                /* class com.slzhibo.library.utils.permission.request.PermissionBuilder.AnonymousClass5 */

                public void onClick(View view) {
                    rationaleDialog.dismiss();
                    chainTask.finish();
                }
            });
        }
        this.currentDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            /* class com.slzhibo.library.utils.permission.request.PermissionBuilder.AnonymousClass6 */

            public void onDismiss(DialogInterface dialogInterface) {
                PermissionBuilder.this.currentDialog = null;
            }
        });
    }

    /* access modifiers changed from: package-private */
    public void requestNow(Set<String> set, ChainTask chainTask) {
        getInvisibleFragment().requestNow(this, set, chainTask);
    }

    /* access modifiers changed from: package-private */
    public void requestAccessBackgroundLocationNow(ChainTask chainTask) {
        getInvisibleFragment().requestAccessBackgroundLocationNow(this, chainTask);
    }

    private InvisibleFragment getInvisibleFragment() {
        FragmentManager fragmentManager;
        Fragment fragment2 = this.fragment;
        if (fragment2 != null) {
            fragmentManager = fragment2.getChildFragmentManager();
        } else {
            fragmentManager = this.activity.getSupportFragmentManager();
        }
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag(FRAGMENT_TAG);
        if (findFragmentByTag != null) {
            return (InvisibleFragment) findFragmentByTag;
        }
        InvisibleFragment invisibleFragment = new InvisibleFragment();
        fragmentManager.beginTransaction().add(invisibleFragment, FRAGMENT_TAG).commitNowAllowingStateLoss();
        return invisibleFragment;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void forwardToSettings(List<String> list) {
        this.forwardPermissions.clear();
        this.forwardPermissions.addAll(list);
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", this.activity.getPackageName(), null));
        getInvisibleFragment().startActivityForResult(intent, 2);
    }
}
