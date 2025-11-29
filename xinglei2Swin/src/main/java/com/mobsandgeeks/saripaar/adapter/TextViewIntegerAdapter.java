package com.mobsandgeeks.saripaar.adapter;

import android.widget.TextView;
import com.mobsandgeeks.saripaar.exception.ConversionException;
import java.lang.annotation.Annotation;

public class TextViewIntegerAdapter extends TextViewBaseAdapter<Integer> {
    private static final String REGEX_INTEGER = "\\d+";

    public /* bridge */ /* synthetic */ boolean containsOptionalValue(TextView textView, Annotation annotation) {
        return super.containsOptionalValue(textView, annotation);
    }

    public Integer getData(TextView textView) throws ConversionException {
        textView = textView.getText().toString().trim();
        if (textView.matches(REGEX_INTEGER)) {
            return Integer.valueOf(Integer.parseInt(textView));
        }
        throw new ConversionException(String.format("Expected an integer, but was %s", new Object[]{textView}));
    }
}
