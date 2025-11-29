package com.mobsandgeeks.saripaar.adapter;

import android.view.View;
import com.mobsandgeeks.saripaar.exception.ConversionException;
import java.lang.annotation.Annotation;

/* loaded from: classes8.dex */
public interface ViewDataAdapter<VIEW extends View, DATA> {
    <T extends Annotation> boolean containsOptionalValue(VIEW view, T t);

    DATA getData(VIEW view) throws ConversionException;
}
