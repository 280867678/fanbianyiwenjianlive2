package com.one.tomato.mvp.ui.cinema.controll;

import com.one.tomato.entity.PostList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CinemaVideoManger.kt */
/* loaded from: classes3.dex */
final class CinemaVideoManger$initVideoCommonManger$2 extends Lambda implements Function1<PostList, Unit> {
    final /* synthetic */ CinemaVideoManger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaVideoManger$initVideoCommonManger$2(CinemaVideoManger cinemaVideoManger) {
        super(1);
        this.this$0 = cinemaVideoManger;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PostList postList) {
        invoke2(postList);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(PostList it2) {
        Intrinsics.checkParameterIsNotNull(it2, "it");
        this.this$0.resumeVideo();
    }
}
