package com.slzhibo.library.ui.view.widget.rxbinding2.widget;

import android.widget.TextView;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$7NIEI8IHGttGLhgT1qkxvKBVIN8 implements Consumer {
    private final /* synthetic */ TextView f$0;

    public /* synthetic */ -$$Lambda$7NIEI8IHGttGLhgT1qkxvKBVIN8(TextView textView) {
        this.f$0 = textView;
    }

    public final void accept(Object obj) {
        this.f$0.setHint((CharSequence) obj);
    }
}
