package com.one.tomato.mvp.p080ui.cinema.controll;

import com.one.tomato.entity.PostList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$showNeedPayView$1 */
/* compiled from: CinemaVideoManger.kt */
public final class CinemaVideoManger$showNeedPayView$1 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ CinemaVideoManger this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CinemaVideoManger$showNeedPayView$1(CinemaVideoManger cinemaVideoManger) {
        super(1);
        this.this$0 = cinemaVideoManger;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke(str);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        CinemaVideoController access$getController$p;
        Intrinsics.checkParameterIsNotNull(str, "it");
        PostVideoLookPayItem access$getShowRewardVideoView$p = CinemaVideoManger.access$getShowRewardVideoView$p(this.this$0);
        if (access$getShowRewardVideoView$p != null) {
            PostList postList = this.this$0.postList;
            String valueOf = postList != null ? String.valueOf(postList.getPrice()) : null;
            PostList postList2 = this.this$0.postList;
            int subscribeSwitch = postList2 != null ? postList2.getSubscribeSwitch() : 0;
            PostList postList3 = this.this$0.postList;
            access$getShowRewardVideoView$p.setNeedPostPay(str, valueOf, subscribeSwitch, postList3 != null ? postList3.getMemberId() : 0);
        }
        if (CinemaVideoManger.access$isVideoResume$p(this.this$0) && (access$getController$p = CinemaVideoManger.access$getController$p(this.this$0)) != null) {
            access$getController$p.addView(CinemaVideoManger.access$getShowRewardVideoView$p(this.this$0));
        }
        CinemaVideoManger.access$setVideoResume$p(this.this$0, false);
    }
}
