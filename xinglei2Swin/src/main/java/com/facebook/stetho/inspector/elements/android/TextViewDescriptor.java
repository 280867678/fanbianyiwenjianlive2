package com.facebook.stetho.inspector.elements.android;

import android.widget.TextView;
import com.facebook.stetho.inspector.elements.AbstractChainedDescriptor;
import com.facebook.stetho.inspector.elements.AttributeAccumulator;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;

final class TextViewDescriptor extends AbstractChainedDescriptor<TextView> {
    private static final String TEXT_ATTRIBUTE_NAME = "text";
    private final Map<TextView, TextViewDescriptor$ElementContext> mElementToContextMap = Collections.synchronizedMap(new IdentityHashMap());

    TextViewDescriptor() {
    }

    protected void onHook(TextView textView) {
        TextViewDescriptor$ElementContext textViewDescriptor$ElementContext = new TextViewDescriptor$ElementContext(this, null);
        textViewDescriptor$ElementContext.hook(textView);
        this.mElementToContextMap.put(textView, textViewDescriptor$ElementContext);
    }

    protected void onUnhook(TextView textView) {
        ((TextViewDescriptor$ElementContext) this.mElementToContextMap.remove(textView)).unhook();
    }

    protected void onGetAttributes(TextView textView, AttributeAccumulator attributeAccumulator) {
        textView = textView.getText();
        if (textView != null && textView.length() != 0) {
            attributeAccumulator.store("text", textView.toString());
        }
    }
}
