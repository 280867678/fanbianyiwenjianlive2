package com.one.tomato.mvp.p080ui.cinema.controll;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$initVideoCommonManger$3 */
/* compiled from: CinemaVideoManger.kt */
final class CinemaVideoManger$initVideoCommonManger$3 extends Lambda implements Function2<Long, String, Unit> {
    final /* synthetic */ CinemaVideoManger this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CinemaVideoManger$initVideoCommonManger$3(CinemaVideoManger cinemaVideoManger) {
        super(2);
        this.this$0 = cinemaVideoManger;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Long l, String str) {
        invoke(l.longValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(long j, String str) {
        Intrinsics.checkParameterIsNotNull(str, "s");
        this.this$0.exChangeVideoUrl(str);
    }
}
