package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.widget.EditText;
import android.widget.TextView;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.b */
/* loaded from: classes2.dex */
public class ChangeText extends Transition {

    /* renamed from: P */
    private static final String f30993P = "android:textchange:textColor";

    /* renamed from: a */
    public static final int f30995a = 0;

    /* renamed from: b */
    public static final int f30996b = 1;

    /* renamed from: c */
    public static final int f30997c = 2;

    /* renamed from: d */
    public static final int f30998d = 3;

    /* renamed from: e */
    private static final String f30999e = "TextChange";

    /* renamed from: Q */
    private int f31000Q = 0;

    /* renamed from: M */
    private static final String f30990M = "android:textchange:text";

    /* renamed from: N */
    private static final String f30991N = "android:textchange:textSelectionStart";

    /* renamed from: O */
    private static final String f30992O = "android:textchange:textSelectionEnd";

    /* renamed from: R */
    private static final String[] f30994R = {f30990M, f30991N, f30992O};

    /* renamed from: a */
    public ChangeText m4677a(int i) {
        if (i >= 0 && i <= 3) {
            this.f31000Q = i;
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo4678a() {
        return f30994R;
    }

    /* renamed from: b */
    public int m4673b() {
        return this.f31000Q;
    }

    /* renamed from: d */
    private void m4672d(C5811n nVar) {
        if (nVar.f31093a instanceof TextView) {
            TextView textView = (TextView) nVar.f31093a;
            nVar.f31094b.put(f30990M, textView.getText());
            if (textView instanceof EditText) {
                nVar.f31094b.put(f30991N, Integer.valueOf(textView.getSelectionStart()));
                nVar.f31094b.put(f30992O, Integer.valueOf(textView.getSelectionEnd()));
            }
            if (this.f31000Q > 0) {
                nVar.f31094b.put(f30993P, Integer.valueOf(textView.getCurrentTextColor()));
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        m4672d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4637b(C5811n nVar) {
        m4672d(nVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018e  */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator mo4639a(android.view.ViewGroup r21, com.transitionseverywhere.C5811n r22, com.transitionseverywhere.C5811n r23) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.ChangeText.mo4639a(android.view.ViewGroup, com.transitionseverywhere.n, com.transitionseverywhere.n):android.animation.Animator");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4676a(EditText editText, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            editText.setSelection(i, i2);
        }
    }
}
