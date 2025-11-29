package com.slzhibo.library.utils;

import io.reactivex.functions.Function;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SvgaUtils$9aimsslqkcf8EMumTdqBiIekCBc implements Function {
    private final /* synthetic */ String f$0;

    public /* synthetic */ -$$Lambda$SvgaUtils$9aimsslqkcf8EMumTdqBiIekCBc(String str) {
        this.f$0 = str;
    }

    public final Object apply(Object obj) {
        return FileUtils.getSVGAFileInputStream(this.f$0);
    }
}
