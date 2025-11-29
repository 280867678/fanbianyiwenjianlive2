package com.slzhibo.library.ui.view.custom;

import io.reactivex.functions.Function;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$GiftBoxView$QTRCPGqEQwOHvaaCSZR2rYACbqU implements Function {
    private final /* synthetic */ long f$0;
    private final /* synthetic */ long f$1;

    public /* synthetic */ -$$Lambda$GiftBoxView$QTRCPGqEQwOHvaaCSZR2rYACbqU(long j, long j2) {
        this.f$0 = j;
        this.f$1 = j2;
    }

    public final Object apply(Object obj) {
        return Long.valueOf(((this.f$0 - this.f$1) - 1) - ((Long) obj).longValue());
    }
}
