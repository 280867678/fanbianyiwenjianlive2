package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.widget.EditText;
import android.widget.TextView;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.b */
/* loaded from: classes5.dex */
public class C15864b extends Transition {

    /* renamed from: P */
    private static final String f49297P = "android:textchange:textColor";

    /* renamed from: a */
    public static final int f49299a = 0;

    /* renamed from: b */
    public static final int f49300b = 1;

    /* renamed from: c */
    public static final int f49301c = 2;

    /* renamed from: d */
    public static final int f49302d = 3;

    /* renamed from: e */
    private static final String f49303e = "TextChange";

    /* renamed from: Q */
    private int f49304Q = 0;

    /* renamed from: M */
    private static final String f49294M = "android:textchange:text";

    /* renamed from: N */
    private static final String f49295N = "android:textchange:textSelectionStart";

    /* renamed from: O */
    private static final String f49296O = "android:textchange:textSelectionEnd";

    /* renamed from: R */
    private static final String[] f49298R = {f49294M, f49295N, f49296O};

    /* renamed from: a */
    public C15864b m24995a(int i) {
        if (i >= 0 && i <= 3) {
            this.f49304Q = i;
        }
        return this;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo24996a() {
        return f49298R;
    }

    /* renamed from: b */
    public int m24991b() {
        return this.f49304Q;
    }

    /* renamed from: d */
    private void m24990d(C15891n nVar) {
        if (nVar.f49397a instanceof TextView) {
            TextView textView = (TextView) nVar.f49397a;
            nVar.f49398b.put(f49294M, textView.getText());
            if (textView instanceof EditText) {
                nVar.f49398b.put(f49295N, Integer.valueOf(textView.getSelectionStart()));
                nVar.f49398b.put(f49296O, Integer.valueOf(textView.getSelectionEnd()));
            }
            if (this.f49304Q > 0) {
                nVar.f49398b.put(f49297P, Integer.valueOf(textView.getCurrentTextColor()));
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        m24990d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo24955b(C15891n nVar) {
        m24990d(nVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017a  */
    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator mo24957a(android.view.ViewGroup r21, com.transitionseverywhere.C15891n r22, com.transitionseverywhere.C15891n r23) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.C15864b.mo24957a(android.view.ViewGroup, com.transitionseverywhere.n, com.transitionseverywhere.n):android.animation.Animator");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24994a(EditText editText, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            editText.setSelection(i, i2);
        }
    }
}
