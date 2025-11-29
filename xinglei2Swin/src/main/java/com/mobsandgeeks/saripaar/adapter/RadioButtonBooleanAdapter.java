package com.mobsandgeeks.saripaar.adapter;

import android.widget.RadioButton;
import java.lang.annotation.Annotation;

public class RadioButtonBooleanAdapter implements ViewDataAdapter<RadioButton, Boolean> {
    public Boolean getData(RadioButton radioButton) {
        return Boolean.valueOf(radioButton.isChecked());
    }

    public <T extends Annotation> boolean containsOptionalValue(RadioButton radioButton, T t) {
        return radioButton.isChecked() ^ 1;
    }
}
