package com.slzhibo.library.utils.permission.request;

import android.app.AlertDialog.Builder;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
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

    public PermissionBuilder(FragmentActivity fragmentActivity, Fragment fragment, Set<String> set, boolean z, Set<String> set2) {
        this.activity = fragmentActivity;
        this.fragment = fragment;
        if (fragmentActivity == null && fragment != null) {
            this.activity = fragment.getActivity();
        }
        this.normalPermissions = set;
        this.requireBackgroundLocationPermission = z;
        this.permissionsWontRequest = set2;
    }

    public PermissionBuilder onExplainRequestReason(ExplainReasonCallback explainReasonCallback) {
        this.explainReasonCallback = explainReasonCallback;
        return this;
    }

    public PermissionBuilder onExplainRequestReason(ExplainReasonCallbackWithBeforeParam explainReasonCallbackWithBeforeParam) {
        this.explainReasonCallbackWithBeforeParam = explainReasonCallbackWithBeforeParam;
        return this;
    }

    public PermissionBuilder onForwardToSettings(ForwardToSettingsCallback forwardToSettingsCallback) {
        this.forwardToSettingsCallback = forwardToSettingsCallback;
        return this;
    }

    public PermissionBuilder explainReasonBeforeRequest() {
        this.explainReasonBeforeRequest = true;
        return this;
    }

    public void request(RequestCallback requestCallback) {
        this.requestCallback = requestCallback;
        requestCallback = new RequestChain();
        requestCallback.addTaskToChain(new RequestNormalPermissions(this));
        requestCallback.addTaskToChain(new RequestBackgroundLocationPermission(this));
        requestCallback.runTask();
    }

    void showHandlePermissionDialog(final ChainTask chainTask, final boolean z, final List<String> list, String str, String str2, String str3) {
        this.showDialogCalled = true;
        if (list != null) {
            if (!list.isEmpty()) {
                Builder builder = new Builder(this.activity);
                builder.setMessage(str);
                builder.setCancelable(false);
                builder.setPositiveButton(str2, new OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                        if (z != null) {
                            chainTask.requestAgain(list);
                        } else {
                            PermissionBuilder.this.forwardToSettings(list);
                        }
                    }
                });
                if (!TextUtils.isEmpty(str3)) {
                    builder.setNegativeButton(str3, new OnClickListener() {
                        public void onClick(DialogInterface dialogInterface, int i) {
                            chainTask.finish();
                        }
                    });
                }
                this.currentDialog = builder.create();
                this.currentDialog.setCanceledOnTouchOutside(false);
                this.currentDialog.show();
                this.currentDialog.setOnDismissListener(new OnDismissListener() {
                    public void onDismiss(DialogInterface dialogInterface) {
                        PermissionBuilder.this.currentDialog = null;
                    }
                });
                return;
            }
        }
        chainTask.finish();
    }

    void showHandlePermissionDialog(final ChainTask chainTask, boolean z, @NonNull final RationaleDialog rationaleDialog) {
        this.showDialogCalled = true;
        final List permissionsToRequest = rationaleDialog.getPermissionsToRequest();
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
        final RationaleDialog rationaleDialog2 = rationaleDialog;
        final boolean z2 = z;
        final ChainTask chainTask2 = chainTask;
        positiveButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                rationaleDialog2.dismiss();
                if (z2 != null) {
                    chainTask2.requestAgain(permissionsToRequest);
                } else {
                    PermissionBuilder.this.forwardToSettings(permissionsToRequest);
                }
            }
        });
        if (negativeButton != null) {
            negativeButton.setClickable(true);
            negativeButton.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    rationaleDialog.dismiss();
                    chainTask.finish();
                }
            });
        }
        this.currentDialog.setOnDismissListener(new OnDismissListener() {
            public void onDismiss(DialogInterface dialogInterface) {
                PermissionBuilder.this.currentDialog = null;
            }
        });
    }

    void requestNow(Set<String> set, ChainTask chainTask) {
        getInvisibleFragment().requestNow(this, set, chainTask);
    }

    void requestAccessBackgroundLocationNow(ChainTask chainTask) {
        getInvisibleFragment().requestAccessBackgroundLocationNow(this, chainTask);
    }

    private InvisibleFragment getInvisibleFragment() {
        FragmentManager childFragmentManager;
        Fragment fragment = this.fragment;
        if (fragment != null) {
            childFragmentManager = fragment.getChildFragmentManager();
        } else {
            childFragmentManager = this.activity.getSupportFragmentManager();
        }
        String str = FRAGMENT_TAG;
        Fragment findFragmentByTag = childFragmentManager.findFragmentByTag(str);
        if (findFragmentByTag != null) {
            return (InvisibleFragment) findFragmentByTag;
        }
        findFragmentByTag = new InvisibleFragment();
        childFragmentManager.beginTransaction().add(findFragmentByTag, str).commitNowAllowingStateLoss();
        return findFragmentByTag;
    }

    private void forwardToSettings(List<String> list) {
        this.forwardPermissions.clear();
        this.forwardPermissions.addAll(list);
        list = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        list.setData(Uri.fromParts("package", this.activity.getPackageName(), null));
        getInvisibleFragment().startActivityForResult(list, 2);
    }
}
