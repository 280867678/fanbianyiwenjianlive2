package com.mobsandgeeks.saripaar.adapter;

import android.widget.TextView;
import java.lang.annotation.Annotation;

/* loaded from: classes8.dex */
public class TextViewStringAdapter extends TextViewBaseAdapter<String> {
    @Override // com.mobsandgeeks.saripaar.adapter.TextViewBaseAdapter
    public /* bridge */ /* synthetic */ boolean containsOptionalValue(TextView textView, Annotation annotation) {
        return super.containsOptionalValue2(textView, (TextView) annotation);
    }

    public String getData(TextView textView) {
        return textView.getText().toString();
    }
}
