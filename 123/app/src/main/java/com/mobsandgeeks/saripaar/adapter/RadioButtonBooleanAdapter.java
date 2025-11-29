package com.mobsandgeeks.saripaar.adapter;

import android.widget.RadioButton;
import java.lang.annotation.Annotation;

/* loaded from: classes8.dex */
public class RadioButtonBooleanAdapter implements ViewDataAdapter<RadioButton, Boolean> {
    @Override // com.mobsandgeeks.saripaar.adapter.ViewDataAdapter
    public /* bridge */ /* synthetic */ boolean containsOptionalValue(RadioButton radioButton, Annotation annotation) {
        return containsOptionalValue2(radioButton, (RadioButton) annotation);
    }

    public Boolean getData(RadioButton radioButton) {
        return Boolean.valueOf(radioButton.isChecked());
    }

    /* renamed from: containsOptionalValue  reason: avoid collision after fix types in other method */
    public <T extends Annotation> boolean containsOptionalValue2(RadioButton radioButton, T t) {
        return !radioButton.isChecked();
    }
}
