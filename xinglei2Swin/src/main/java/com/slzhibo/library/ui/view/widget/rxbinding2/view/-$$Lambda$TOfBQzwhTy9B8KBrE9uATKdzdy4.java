package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.View;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$TOfBQzwhTy9B8KBrE9uATKdzdy4 implements Consumer {
    private final /* synthetic */ View f$0;

    public /* synthetic */ -$$Lambda$TOfBQzwhTy9B8KBrE9uATKdzdy4(View view) {
        this.f$0 = view;
    }

    public final void accept(Object obj) {
        this.f$0.setSelected(((Boolean) obj).booleanValue());
    }
}
