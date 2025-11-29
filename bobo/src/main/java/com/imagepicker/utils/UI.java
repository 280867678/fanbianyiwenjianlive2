package com.imagepicker.utils;

import android.app.Activity;
import android.content.DialogInterface;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.app.AlertDialog;
import android.widget.ArrayAdapter;
import com.facebook.react.bridge.ReadableMap;
import com.imagepicker.ImagePickerModule;
import com.imagepicker.R;
import java.lang.ref.WeakReference;
import java.util.List;

public class UI {

    public interface OnAction {
        void onCancel(@Nullable ImagePickerModule imagePickerModule);

        void onCustomButton(@Nullable ImagePickerModule imagePickerModule, String str);

        void onTakePhoto(@Nullable ImagePickerModule imagePickerModule);

        void onUseLibrary(@Nullable ImagePickerModule imagePickerModule);
    }

    @NonNull
    public static AlertDialog chooseDialog(@Nullable ImagePickerModule imagePickerModule, @NonNull ReadableMap readableMap, @Nullable final OnAction onAction) {
        Activity activity = imagePickerModule.getActivity();
        if (activity == null) {
            return null;
        }
        final WeakReference weakReference = new WeakReference(imagePickerModule);
        ButtonsHelper newInstance = ButtonsHelper.newInstance(readableMap);
        List<String> titles = newInstance.getTitles();
        final List<String> actions = newInstance.getActions();
        ArrayAdapter arrayAdapter = new ArrayAdapter(activity, R.layout.list_item, titles);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, imagePickerModule.getDialogThemeId());
        if (ReadableMapUtils.hasAndNotEmptyString(readableMap, "title")) {
            builder.setTitle(readableMap.getString("title"));
        }
        builder.setAdapter(arrayAdapter, new DialogInterface.OnClickListener() {
            /* class com.imagepicker.utils.UI.AnonymousClass1 */

            /* JADX WARNING: Removed duplicated region for block: B:17:0x003f  */
            /* JADX WARNING: Removed duplicated region for block: B:22:0x006d  */
            public void onClick(DialogInterface dialogInterface, int i) {
                char c;
                String str = (String) actions.get(i);
                int hashCode = str.hashCode();
                if (hashCode != -1367724422) {
                    if (hashCode != 106642994) {
                        if (hashCode == 166208699 && str.equals("library")) {
                            c = 1;
                            if (c != 0) {
                                onAction.onTakePhoto((ImagePickerModule) weakReference.get());
                                return;
                            } else if (c == 1) {
                                onAction.onUseLibrary((ImagePickerModule) weakReference.get());
                                return;
                            } else if (c != 2) {
                                onAction.onCustomButton((ImagePickerModule) weakReference.get(), str);
                                return;
                            } else {
                                onAction.onCancel((ImagePickerModule) weakReference.get());
                                return;
                            }
                        }
                    } else if (str.equals("photo")) {
                        c = 0;
                        if (c != 0) {
                        }
                    }
                } else if (str.equals("cancel")) {
                    c = 2;
                    if (c != 0) {
                    }
                }
                c = 65535;
                if (c != 0) {
                }
            }
        });
        builder.setNegativeButton(newInstance.btnCancel.title, new DialogInterface.OnClickListener() {
            /* class com.imagepicker.utils.UI.AnonymousClass2 */

            public void onClick(DialogInterface dialogInterface, int i) {
                onAction.onCancel((ImagePickerModule) weakReference.get());
                dialogInterface.dismiss();
            }
        });
        AlertDialog create = builder.create();
        create.setOnCancelListener(new DialogInterface.OnCancelListener() {
            /* class com.imagepicker.utils.UI.AnonymousClass3 */

            public void onCancel(@NonNull DialogInterface dialogInterface) {
                onAction.onCancel((ImagePickerModule) weakReference.get());
                dialogInterface.dismiss();
            }
        });
        return create;
    }
}
