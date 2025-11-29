package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.View;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$uaXr2Liy6tHu8F4PUEq82PN4yuU implements Consumer {
    private final /* synthetic */ View f$0;

    public /* synthetic */ -$$Lambda$uaXr2Liy6tHu8F4PUEq82PN4yuU(View view) {
        this.f$0 = view;
    }

    public final void accept(Object obj) {
        this.f$0.setClickable(((Boolean) obj).booleanValue());
    }
}
