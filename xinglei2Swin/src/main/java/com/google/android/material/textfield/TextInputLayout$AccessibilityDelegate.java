package com.google.android.material.textfield;

import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

public class TextInputLayout$AccessibilityDelegate extends AccessibilityDelegateCompat {
    private final TextInputLayout layout;

    public TextInputLayout$AccessibilityDelegate(@NonNull TextInputLayout textInputLayout) {
        this.layout = textInputLayout;
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        Object obj;
        String str;
        StringBuilder stringBuilder;
        String str2;
        String str3;
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        view = this.layout.getEditText();
        view = view != null ? view.getText() : null;
        CharSequence hint = this.layout.getHint();
        Object helperText = this.layout.getHelperText();
        CharSequence error = this.layout.getError();
        int counterMaxLength = this.layout.getCounterMaxLength();
        CharSequence counterOverflowDescription = this.layout.getCounterOverflowDescription();
        int isEmpty = TextUtils.isEmpty(view) ^ 1;
        int isEmpty2 = TextUtils.isEmpty(hint) ^ 1;
        int isEmpty3 = TextUtils.isEmpty(helperText) ^ 1;
        int isEmpty4 = TextUtils.isEmpty(error) ^ 1;
        if (isEmpty4 == 0) {
            if (TextUtils.isEmpty(counterOverflowDescription)) {
                obj = null;
                str = "";
                hint = isEmpty2 == 0 ? hint.toString() : str;
                stringBuilder = new StringBuilder();
                stringBuilder.append(hint);
                str2 = ", ";
                str3 = ((isEmpty4 == 0 || isEmpty3 != 0) && !TextUtils.isEmpty(hint)) ? str2 : str;
                stringBuilder.append(str3);
                str3 = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                if (isEmpty4 != 0) {
                    helperText = error;
                } else if (isEmpty3 != 0) {
                    helperText = str;
                }
                stringBuilder.append(helperText);
                hint = stringBuilder.toString();
                if (isEmpty != 0) {
                    accessibilityNodeInfoCompat.setText(view);
                } else if (!TextUtils.isEmpty(hint)) {
                    accessibilityNodeInfoCompat.setText(hint);
                }
                if (!TextUtils.isEmpty(hint)) {
                    if (VERSION.SDK_INT < 26) {
                        accessibilityNodeInfoCompat.setHintText(hint);
                    } else {
                        if (isEmpty != 0) {
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(view);
                            stringBuilder2.append(str2);
                            stringBuilder2.append(hint);
                            hint = stringBuilder2.toString();
                        }
                        accessibilityNodeInfoCompat.setText(hint);
                    }
                    accessibilityNodeInfoCompat.setShowingHintText(isEmpty ^ 1);
                }
                if (view != null || view.length() != counterMaxLength) {
                    counterMaxLength = -1;
                }
                accessibilityNodeInfoCompat.setMaxTextLength(counterMaxLength);
                if (obj != null) {
                    if (isEmpty4 != 0) {
                        error = counterOverflowDescription;
                    }
                    accessibilityNodeInfoCompat.setError(error);
                }
            }
        }
        obj = 1;
        str = "";
        if (isEmpty2 == 0) {
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(hint);
        str2 = ", ";
        if (isEmpty4 == 0) {
        }
        stringBuilder.append(str3);
        str3 = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(str3);
        if (isEmpty4 != 0) {
            helperText = error;
        } else if (isEmpty3 != 0) {
            helperText = str;
        }
        stringBuilder.append(helperText);
        hint = stringBuilder.toString();
        if (isEmpty != 0) {
            accessibilityNodeInfoCompat.setText(view);
        } else if (TextUtils.isEmpty(hint)) {
            accessibilityNodeInfoCompat.setText(hint);
        }
        if (TextUtils.isEmpty(hint)) {
            if (VERSION.SDK_INT < 26) {
                if (isEmpty != 0) {
                    StringBuilder stringBuilder22 = new StringBuilder();
                    stringBuilder22.append(view);
                    stringBuilder22.append(str2);
                    stringBuilder22.append(hint);
                    hint = stringBuilder22.toString();
                }
                accessibilityNodeInfoCompat.setText(hint);
            } else {
                accessibilityNodeInfoCompat.setHintText(hint);
            }
            accessibilityNodeInfoCompat.setShowingHintText(isEmpty ^ 1);
        }
        if (view != null) {
        }
        counterMaxLength = -1;
        accessibilityNodeInfoCompat.setMaxTextLength(counterMaxLength);
        if (obj != null) {
            if (isEmpty4 != 0) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfoCompat.setError(error);
        }
    }
}
