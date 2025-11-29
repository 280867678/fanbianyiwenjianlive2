package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.View;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$7sli7apx3NyCWzGvWKC5phvd_II implements Consumer {
    private final /* synthetic */ View f$0;

    public /* synthetic */ -$$Lambda$7sli7apx3NyCWzGvWKC5phvd_II(View view) {
        this.f$0 = view;
    }

    public final void accept(Object obj) {
        this.f$0.setEnabled(((Boolean) obj).booleanValue());
    }
}
