package com.mobsandgeeks.saripaar.adapter;

import android.widget.CheckBox;
import java.lang.annotation.Annotation;

public class CheckBoxBooleanAdapter implements ViewDataAdapter<CheckBox, Boolean> {
    public Boolean getData(CheckBox checkBox) {
        return Boolean.valueOf(checkBox.isChecked());
    }

    public <T extends Annotation> boolean containsOptionalValue(CheckBox checkBox, T t) {
        return checkBox.isChecked() ^ 1;
    }
}
