package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.widget.EditText;
import android.widget.TextView;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.b */
/* loaded from: classes2.dex */
public class ChangeText extends Transition {

    /* renamed from: P */
    private static final String f34626P = "android:textchange:textColor";

    /* renamed from: a */
    public static final int f34628a = 0;

    /* renamed from: b */
    public static final int f34629b = 1;

    /* renamed from: c */
    public static final int f34630c = 2;

    /* renamed from: d */
    public static final int f34631d = 3;

    /* renamed from: e */
    private static final String f34632e = "TextChange";

    /* renamed from: Q */
    private int f34633Q = 0;

    /* renamed from: M */
    private static final String f34623M = "android:textchange:text";

    /* renamed from: N */
    private static final String f34624N = "android:textchange:textSelectionStart";

    /* renamed from: O */
    private static final String f34625O = "android:textchange:textSelectionEnd";

    /* renamed from: R */
    private static final String[] f34627R = {f34623M, f34624N, f34625O};

    /* renamed from: a */
    public ChangeText m4593a(int i) {
        if (i >= 0 && i <= 3) {
            this.f34633Q = i;
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo4594a() {
        return f34627R;
    }

    /* renamed from: b */
    public int m4589b() {
        return this.f34633Q;
    }

    /* renamed from: d */
    private void m4588d(C6883n nVar) {
        if (nVar.f34726a instanceof TextView) {
            TextView textView = (TextView) nVar.f34726a;
            nVar.f34727b.put(f34623M, textView.getText());
            if (textView instanceof EditText) {
                nVar.f34727b.put(f34624N, Integer.valueOf(textView.getSelectionStart()));
                nVar.f34727b.put(f34625O, Integer.valueOf(textView.getSelectionEnd()));
            }
            if (this.f34633Q > 0) {
                nVar.f34727b.put(f34626P, Integer.valueOf(textView.getCurrentTextColor()));
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4554a(C6883n nVar) {
        m4588d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4553b(C6883n nVar) {
        m4588d(nVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018e  */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator mo4555a(android.view.ViewGroup r21, com.transitionseverywhere.C6883n r22, com.transitionseverywhere.C6883n r23) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.ChangeText.mo4555a(android.view.ViewGroup, com.transitionseverywhere.n, com.transitionseverywhere.n):android.animation.Animator");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4592a(EditText editText, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            editText.setSelection(i, i2);
        }
    }
}
