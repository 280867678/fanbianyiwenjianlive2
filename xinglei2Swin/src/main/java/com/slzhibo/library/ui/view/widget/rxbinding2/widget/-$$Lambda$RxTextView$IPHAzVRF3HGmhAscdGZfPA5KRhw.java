package com.slzhibo.library.ui.view.widget.rxbinding2.widget;

import android.widget.TextView;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$RxTextView$IPHAzVRF3HGmhAscdGZfPA5KRhw implements Consumer {
    private final /* synthetic */ TextView f$0;

    public /* synthetic */ -$$Lambda$RxTextView$IPHAzVRF3HGmhAscdGZfPA5KRhw(TextView textView) {
        this.f$0 = textView;
    }

    public final void accept(Object obj) {
        this.f$0.setError(this.f$0.getContext().getResources().getText(((Integer) obj).intValue()));
    }
}
