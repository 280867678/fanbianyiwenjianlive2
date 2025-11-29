package com.mobsandgeeks.saripaar.adapter;

import android.widget.TextView;
import java.lang.annotation.Annotation;

abstract class TextViewBaseAdapter<DATA> implements ViewDataAdapter<TextView, DATA> {
    TextViewBaseAdapter() {
    }

    public <T extends Annotation> boolean containsOptionalValue(TextView textView, T t) {
        return "".equals(textView.getText().toString());
    }
}
