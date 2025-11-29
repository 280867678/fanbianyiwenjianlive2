package com.gen.mh.webapp_extensions.views;

import com.gen.mh.webapp_extensions.task.Task.StateListener;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodCallback;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$WAEFGCanvas$7g-8CfJzk5V_-CvWT56FW4DEf8o implements StateListener {
    private final /* synthetic */ String f$0;
    private final /* synthetic */ String f$1;
    private final /* synthetic */ NativeViewPlugin$NativeView$MethodCallback f$2;

    public /* synthetic */ -$$Lambda$WAEFGCanvas$7g-8CfJzk5V_-CvWT56FW4DEf8o(String str, String str2, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
        this.f$0 = str;
        this.f$1 = str2;
        this.f$2 = nativeViewPlugin$NativeView$MethodCallback;
    }

    public final void onComplete(int i, int i2) {
        WAEFGCanvas.lambda$loadImage$1(this.f$0, this.f$1, this.f$2, i, i2);
    }
}
