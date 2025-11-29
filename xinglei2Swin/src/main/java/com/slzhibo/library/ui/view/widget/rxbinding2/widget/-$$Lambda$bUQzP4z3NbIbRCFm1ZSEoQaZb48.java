package com.slzhibo.library.ui.view.widget.rxbinding2.widget;

import android.widget.TextView;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$bUQzP4z3NbIbRCFm1ZSEoQaZb48 implements Consumer {
    private final /* synthetic */ TextView f$0;

    public /* synthetic */ -$$Lambda$bUQzP4z3NbIbRCFm1ZSEoQaZb48(TextView textView) {
        this.f$0 = textView;
    }

    public final void accept(Object obj) {
        this.f$0.setError((CharSequence) obj);
    }
}
