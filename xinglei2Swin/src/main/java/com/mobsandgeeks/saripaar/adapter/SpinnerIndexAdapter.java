package com.mobsandgeeks.saripaar.adapter;

import android.widget.Spinner;
import com.mobsandgeeks.saripaar.annotation.Select;
import java.lang.annotation.Annotation;

public class SpinnerIndexAdapter implements ViewDataAdapter<Spinner, Integer> {
    public Integer getData(Spinner spinner) {
        return Integer.valueOf(spinner.getSelectedItemPosition());
    }

    public <T extends Annotation> boolean containsOptionalValue(Spinner spinner, T t) {
        return ((t instanceof Select) && spinner.getSelectedItemPosition() == ((Select) t).defaultSelection()) ? true : null;
    }
}
