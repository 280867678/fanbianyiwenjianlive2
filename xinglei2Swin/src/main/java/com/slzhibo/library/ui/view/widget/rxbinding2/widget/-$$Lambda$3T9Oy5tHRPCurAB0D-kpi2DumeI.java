package com.slzhibo.library.ui.view.widget.rxbinding2.widget;

import android.widget.TextView;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$3T9Oy5tHRPCurAB0D-kpi2DumeI implements Consumer {
    private final /* synthetic */ TextView f$0;

    public /* synthetic */ -$$Lambda$3T9Oy5tHRPCurAB0D-kpi2DumeI(TextView textView) {
        this.f$0 = textView;
    }

    public final void accept(Object obj) {
        this.f$0.setText(((Integer) obj).intValue());
    }
}
