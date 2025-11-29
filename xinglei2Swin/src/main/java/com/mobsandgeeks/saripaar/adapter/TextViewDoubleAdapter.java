package com.mobsandgeeks.saripaar.adapter;

import android.widget.TextView;
import com.mobsandgeeks.saripaar.exception.ConversionException;
import java.lang.annotation.Annotation;

public class TextViewDoubleAdapter extends TextViewBaseAdapter<Double> {
    private static final String REGEX_DECIMAL = "[-+]?[0-9]*\\.?[0-9]+([eE][-+]?[0-9]+)?";

    public /* bridge */ /* synthetic */ boolean containsOptionalValue(TextView textView, Annotation annotation) {
        return super.containsOptionalValue(textView, annotation);
    }

    public Double getData(TextView textView) throws ConversionException {
        textView = textView.getText().toString().trim();
        if (textView.matches(REGEX_DECIMAL)) {
            return Double.valueOf(Double.parseDouble(textView));
        }
        throw new ConversionException(String.format("Expected a floating point number, but was %s", new Object[]{textView}));
    }
}
