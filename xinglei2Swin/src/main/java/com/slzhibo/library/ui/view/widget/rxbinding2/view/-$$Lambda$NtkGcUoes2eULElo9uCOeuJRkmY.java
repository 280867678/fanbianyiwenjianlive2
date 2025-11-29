package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.View;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$NtkGcUoes2eULElo9uCOeuJRkmY implements Consumer {
    private final /* synthetic */ View f$0;

    public /* synthetic */ -$$Lambda$NtkGcUoes2eULElo9uCOeuJRkmY(View view) {
        this.f$0 = view;
    }

    public final void accept(Object obj) {
        this.f$0.setActivated(((Boolean) obj).booleanValue());
    }
}
