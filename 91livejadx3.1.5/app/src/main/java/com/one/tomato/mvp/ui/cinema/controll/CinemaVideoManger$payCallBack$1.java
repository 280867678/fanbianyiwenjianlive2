package com.one.tomato.mvp.ui.cinema.controll;

import android.graphics.Rect;
import com.one.tomato.entity.PostList;
import com.one.tomato.utils.PostRewardPayUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CinemaVideoManger.kt */
/* loaded from: classes3.dex */
public final class CinemaVideoManger$payCallBack$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ CinemaVideoManger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaVideoManger$payCallBack$1(CinemaVideoManger cinemaVideoManger) {
        super(0);
        this.this$0 = cinemaVideoManger;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
        r0 = r4.this$0.controller;
     */
    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void invoke2() {
        PostList postList;
        PostList postList2;
        PostVideoLookPayItem postVideoLookPayItem;
        CinemaVideoController cinemaVideoController;
        CinemaVideoController cinemaVideoController2;
        PostVideoLookPayItem postVideoLookPayItem2;
        try {
            postList = this.this$0.postList;
            if (postList != null) {
                postList.setAlreadyPaid(true);
            }
            PostRewardPayUtils postRewardPayUtils = PostRewardPayUtils.INSTANCE;
            postList2 = this.this$0.postList;
            if (postList2 != null) {
                postRewardPayUtils.setPayPost(postList2.getId());
                postVideoLookPayItem = this.this$0.showRewardVideoView;
                if (!(postVideoLookPayItem == null || cinemaVideoController2 == null)) {
                    postVideoLookPayItem2 = this.this$0.showRewardVideoView;
                    cinemaVideoController2.removeView(postVideoLookPayItem2);
                }
                cinemaVideoController = this.this$0.controller;
                if (cinemaVideoController != null) {
                    cinemaVideoController.postDelayed(new Runnable() { // from class: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$payCallBack$1.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            CinemaVideoController cinemaVideoController3;
                            CinemaVideoController cinemaVideoController4;
                            cinemaVideoController3 = CinemaVideoManger$payCallBack$1.this.this$0.controller;
                            Boolean bool = null;
                            Boolean valueOf = cinemaVideoController3 != null ? Boolean.valueOf(cinemaVideoController3.isShown()) : null;
                            Rect rect = new Rect();
                            cinemaVideoController4 = CinemaVideoManger$payCallBack$1.this.this$0.controller;
                            if (cinemaVideoController4 != null) {
                                bool = Boolean.valueOf(cinemaVideoController4.getGlobalVisibleRect(rect));
                            }
                            if (Intrinsics.areEqual(valueOf, true) && Intrinsics.areEqual(bool, true)) {
                                CinemaVideoManger$payCallBack$1.this.this$0.isVideoResume = true;
                                CinemaVideoManger$payCallBack$1.this.this$0.resumeVideo();
                            }
                        }
                    }, 500L);
                    return;
                }
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        } catch (Exception unused) {
        }
    }
}
