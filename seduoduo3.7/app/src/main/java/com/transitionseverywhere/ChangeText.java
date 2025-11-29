package com.transitionseverywhere;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.Transition;
import androidx.transition.TransitionValues;

/* loaded from: classes2.dex */
public class ChangeText extends Transition {

    /* renamed from: K */
    public static final String[] f33903K = {"android:textchange:text", "android:textchange:textSelectionStart", "android:textchange:textSelectionEnd"};

    /* renamed from: L */
    public int f33904L = 0;

    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        m7466d(transitionValues);
    }

    /* renamed from: d */
    public final void m7466d(TransitionValues transitionValues) {
        View view = transitionValues.f6136b;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            transitionValues.f6135a.put("android:textchange:text", textView.getText());
            if (textView instanceof EditText) {
                transitionValues.f6135a.put("android:textchange:textSelectionStart", Integer.valueOf(textView.getSelectionStart()));
                transitionValues.f6135a.put("android:textchange:textSelectionEnd", Integer.valueOf(textView.getSelectionEnd()));
            }
            if (this.f33904L > 0) {
                transitionValues.f6135a.put("android:textchange:textColor", Integer.valueOf(textView.getCurrentTextColor()));
            }
        }
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: p */
    public String[] mo7447p() {
        return f33903K;
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        m7466d(transitionValues);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017f  */
    @Override // androidx.transition.Transition
    @androidx.annotation.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator mo7451a(@androidx.annotation.NonNull android.view.ViewGroup r21, @androidx.annotation.Nullable androidx.transition.TransitionValues r22, @androidx.annotation.Nullable androidx.transition.TransitionValues r23) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.ChangeText.mo7451a(android.view.ViewGroup, androidx.transition.TransitionValues, androidx.transition.TransitionValues):android.animation.Animator");
    }

    /* renamed from: a */
    public final void m7469a(@NonNull EditText editText, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            editText.setSelection(i, i2);
        }
    }
}
