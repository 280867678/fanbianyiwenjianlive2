package com.mobsandgeeks.saripaar.adapter;

import android.widget.RadioGroup;
import com.mobsandgeeks.saripaar.exception.ConversionException;
import java.lang.annotation.Annotation;

public class RadioGroupBooleanAdapter implements ViewDataAdapter<RadioGroup, Boolean> {
    public Boolean getData(RadioGroup radioGroup) throws ConversionException {
        return Boolean.valueOf(radioGroup.getCheckedRadioButtonId() != -1 ? true : null);
    }

    public <T extends Annotation> boolean containsOptionalValue(RadioGroup radioGroup, T t) {
        return radioGroup.getCheckedRadioButtonId() == -1 ? true : null;
    }
}
