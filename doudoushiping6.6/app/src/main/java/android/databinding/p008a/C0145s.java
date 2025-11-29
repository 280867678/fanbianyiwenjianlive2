package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0173g;
import android.databinding.AbstractC0174h;
import android.databinding.AbstractC0180m;
import android.databinding.AbstractC0181n;
import android.databinding.AbstractC0182o;
import android.support.annotation.RestrictTo;
import android.widget.NumberPicker;

@AbstractC0174h(m72308a = {@AbstractC0173g(m72311a = NumberPicker.class, m72310b = "android:format", m72309c = "setFormatter"), @AbstractC0173g(m72311a = NumberPicker.class, m72310b = "android:onScrollStateChange", m72309c = "setOnScrollListener")})
@AbstractC0182o(m72272a = {@AbstractC0181n(m72276a = NumberPicker.class, m72275b = "android:value")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.s */
/* loaded from: classes3.dex */
public class C0145s {
    @AbstractC0170d(m72314a = {"android:value"})
    /* renamed from: a */
    public static void m72334a(NumberPicker numberPicker, int i) {
        if (numberPicker.getValue() != i) {
            numberPicker.setValue(i);
        }
    }

    @AbstractC0170d(m72314a = {"android:onValueChange", "android:valueAttrChanged"}, m72313b = false)
    /* renamed from: a */
    public static void m72333a(NumberPicker numberPicker, final NumberPicker.OnValueChangeListener onValueChangeListener, final AbstractC0180m mVar) {
        if (mVar == null) {
            numberPicker.setOnValueChangedListener(onValueChangeListener);
        } else {
            numberPicker.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { // from class: android.databinding.a.s.1
                @Override // android.widget.NumberPicker.OnValueChangeListener
                public void onValueChange(NumberPicker numberPicker2, int i, int i2) {
                    NumberPicker.OnValueChangeListener onValueChangeListener2 = onValueChangeListener;
                    if (onValueChangeListener2 != null) {
                        onValueChangeListener2.onValueChange(numberPicker2, i, i2);
                    }
                    mVar.m72277a();
                }
            });
        }
    }
}
