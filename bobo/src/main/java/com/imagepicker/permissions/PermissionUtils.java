package com.imagepicker.permissions;

import android.app.Activity;
import android.content.DialogInterface;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.app.AlertDialog;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableNativeMap;
import com.imagepicker.ImagePickerModule;
import java.lang.ref.WeakReference;

public class PermissionUtils {

    public interface OnExplainingPermissionCallback {
        void onCancel(WeakReference<ImagePickerModule> weakReference, DialogInterface dialogInterface);

        void onReTry(WeakReference<ImagePickerModule> weakReference, DialogInterface dialogInterface);
    }

    @Nullable
    public static AlertDialog explainingDialog(@NonNull ImagePickerModule imagePickerModule, @NonNull ReadableMap readableMap, @NonNull final OnExplainingPermissionCallback onExplainingPermissionCallback) {
        if (imagePickerModule.getContext() == null || !readableMap.hasKey("permissionDenied")) {
            return null;
        }
        ReadableMap map = readableMap.getMap("permissionDenied");
        if (((ReadableNativeMap) map).toHashMap().size() == 0) {
            return null;
        }
        String string = map.getString("title");
        String string2 = map.getString("text");
        String string3 = map.getString("reTryTitle");
        String string4 = map.getString("okTitle");
        final WeakReference weakReference = new WeakReference(imagePickerModule);
        Activity activity = imagePickerModule.getActivity();
        if (activity == null) {
            return null;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, imagePickerModule.getDialogThemeId());
        builder.setTitle(string).setMessage(string2).setCancelable(false).setNegativeButton(string4, new DialogInterface.OnClickListener() {
            /* class com.imagepicker.permissions.PermissionUtils.AnonymousClass2 */

            public void onClick(DialogInterface dialogInterface, int i) {
                onExplainingPermissionCallback.onCancel(weakReference, dialogInterface);
            }
        }).setPositiveButton(string3, new DialogInterface.OnClickListener() {
            /* class com.imagepicker.permissions.PermissionUtils.AnonymousClass1 */

            public void onClick(DialogInterface dialogInterface, int i) {
                onExplainingPermissionCallback.onReTry(weakReference, dialogInterface);
            }
        });
        return builder.create();
    }
}
