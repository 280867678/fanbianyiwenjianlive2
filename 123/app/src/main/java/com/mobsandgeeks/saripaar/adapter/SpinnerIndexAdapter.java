package com.mobsandgeeks.saripaar.adapter;

import android.widget.Spinner;
import com.mobsandgeeks.saripaar.annotation.Select;
import java.lang.annotation.Annotation;

/* loaded from: classes8.dex */
public class SpinnerIndexAdapter implements ViewDataAdapter<Spinner, Integer> {
    @Override // com.mobsandgeeks.saripaar.adapter.ViewDataAdapter
    public /* bridge */ /* synthetic */ boolean containsOptionalValue(Spinner spinner, Annotation annotation) {
        return containsOptionalValue2(spinner, (Spinner) annotation);
    }

    public Integer getData(Spinner spinner) {
        return Integer.valueOf(spinner.getSelectedItemPosition());
    }

    /* renamed from: containsOptionalValue  reason: avoid collision after fix types in other method */
    public <T extends Annotation> boolean containsOptionalValue2(Spinner spinner, T t) {
        return (t instanceof Select) && spinner.getSelectedItemPosition() == ((Select) t).defaultSelection();
    }
}
