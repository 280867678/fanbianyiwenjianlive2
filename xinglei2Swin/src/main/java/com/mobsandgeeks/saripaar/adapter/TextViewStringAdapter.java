package com.mobsandgeeks.saripaar.adapter;

import android.widget.TextView;
import java.lang.annotation.Annotation;

public class TextViewStringAdapter extends TextViewBaseAdapter<String> {
    public /* bridge */ /* synthetic */ boolean containsOptionalValue(TextView textView, Annotation annotation) {
        return super.containsOptionalValue(textView, annotation);
    }

    public String getData(TextView textView) {
        return textView.getText().toString();
    }
}
