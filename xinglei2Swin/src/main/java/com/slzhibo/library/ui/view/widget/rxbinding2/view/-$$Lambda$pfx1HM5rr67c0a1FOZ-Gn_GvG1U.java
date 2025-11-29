package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.View;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$pfx1HM5rr67c0a1FOZ-Gn_GvG1U implements Consumer {
    private final /* synthetic */ View f$0;

    public /* synthetic */ -$$Lambda$pfx1HM5rr67c0a1FOZ-Gn_GvG1U(View view) {
        this.f$0 = view;
    }

    public final void accept(Object obj) {
        this.f$0.setPressed(((Boolean) obj).booleanValue());
    }
}
