package com.slzhibo.library.ui.view.widget.rxbinding2.widget;

import android.widget.TextView;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$qB7FLs68jbv-Zbpr1mncsyqu76o implements Consumer {
    private final /* synthetic */ TextView f$0;

    public /* synthetic */ -$$Lambda$qB7FLs68jbv-Zbpr1mncsyqu76o(TextView textView) {
        this.f$0 = textView;
    }

    public final void accept(Object obj) {
        this.f$0.setTextColor(((Integer) obj).intValue());
    }
}
