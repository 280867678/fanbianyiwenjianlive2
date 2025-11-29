package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0180m;
import android.databinding.AbstractC0181n;
import android.databinding.AbstractC0182o;
import android.support.annotation.RestrictTo;
import android.widget.RadioGroup;

@AbstractC0182o(m72272a = {@AbstractC0181n(m72276a = RadioGroup.class, m72275b = "android:checkedButton", m72273d = "getCheckedRadioButtonId")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.v */
/* loaded from: classes3.dex */
public class C0150v {
    @AbstractC0170d(m72314a = {"android:checkedButton"})
    /* renamed from: a */
    public static void m72330a(RadioGroup radioGroup, int i) {
        if (i != radioGroup.getCheckedRadioButtonId()) {
            radioGroup.check(i);
        }
    }

    @AbstractC0170d(m72314a = {"android:onCheckedChanged", "android:checkedButtonAttrChanged"}, m72313b = false)
    /* renamed from: a */
    public static void m72329a(RadioGroup radioGroup, final RadioGroup.OnCheckedChangeListener onCheckedChangeListener, final AbstractC0180m mVar) {
        if (mVar == null) {
            radioGroup.setOnCheckedChangeListener(onCheckedChangeListener);
        } else {
            radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: android.databinding.a.v.1
                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public void onCheckedChanged(RadioGroup radioGroup2, int i) {
                    RadioGroup.OnCheckedChangeListener onCheckedChangeListener2 = onCheckedChangeListener;
                    if (onCheckedChangeListener2 != null) {
                        onCheckedChangeListener2.onCheckedChanged(radioGroup2, i);
                    }
                    mVar.m72277a();
                }
            });
        }
    }
}
