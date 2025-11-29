package com.slzhibo.library.ui.view.custom;

import com.slzhibo.library.utils.NumberUtils;
import io.reactivex.functions.Function;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$TaskBoxView$OFfq6qfD1YpyafnVcYDCCzN9bK8 implements Function {
    private final /* synthetic */ String f$0;

    public /* synthetic */ -$$Lambda$TaskBoxView$OFfq6qfD1YpyafnVcYDCCzN9bK8(String str) {
        this.f$0 = str;
    }

    public final Object apply(Object obj) {
        return Long.valueOf(NumberUtils.string2long(this.f$0) - ((Long) obj).longValue());
    }
}
