package com.one.tomato.mvp.ui.cinema.controll;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CinemaVideoManger.kt */
/* loaded from: classes3.dex */
public final class CinemaVideoManger$initVideoCommonManger$3 extends Lambda implements Function2<Long, String, Unit> {
    final /* synthetic */ CinemaVideoManger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaVideoManger$initVideoCommonManger$3(CinemaVideoManger cinemaVideoManger) {
        super(2);
        this.this$0 = cinemaVideoManger;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Long l, String str) {
        invoke(l.longValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(long j, String s) {
        Intrinsics.checkParameterIsNotNull(s, "s");
        this.this$0.exChangeVideoUrl(s);
    }
}
