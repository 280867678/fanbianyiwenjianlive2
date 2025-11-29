package com.one.tomato.mvp.p080ui.cinema.controll;

import com.one.tomato.entity.PostList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$initVideoCommonManger$2 */
/* compiled from: CinemaVideoManger.kt */
final class CinemaVideoManger$initVideoCommonManger$2 extends Lambda implements Function1<PostList, Unit> {
    final /* synthetic */ CinemaVideoManger this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CinemaVideoManger$initVideoCommonManger$2(CinemaVideoManger cinemaVideoManger) {
        super(1);
        this.this$0 = cinemaVideoManger;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PostList postList) {
        invoke(postList);
        return Unit.INSTANCE;
    }

    public final void invoke(PostList postList) {
        Intrinsics.checkParameterIsNotNull(postList, "it");
        this.this$0.resumeVideo();
    }
}
