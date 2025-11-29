package com.one.tomato.mvp.p080ui.cinema.controll;

import android.graphics.Rect;
import android.view.ViewParent;
import com.one.tomato.entity.event.LoginInfoEvent;
import com.one.tomato.utils.LogUtil;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.functions.Consumer;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$initRxBus$1 */
/* compiled from: CinemaVideoManger.kt */
final class CinemaVideoManger$initRxBus$1<T> implements Consumer<LoginInfoEvent> {
    final /* synthetic */ CinemaVideoManger this$0;

    CinemaVideoManger$initRxBus$1(CinemaVideoManger cinemaVideoManger) {
        this.this$0 = cinemaVideoManger;
    }

    public final void accept(LoginInfoEvent loginInfoEvent) {
        CinemaVideoController access$getController$p;
        CinemaVideoController access$getController$p2;
        CinemaVideoController access$getController$p3;
        CinemaVideoController access$getController$p4;
        if (loginInfoEvent instanceof LoginInfoEvent) {
            int i = loginInfoEvent.loginType;
            ViewParent viewParent = null;
            if (i == 1) {
                try {
                    if (!CinemaVideoManger.access$isVideoResume$p(this.this$0)) {
                        CinemaVideoManger.access$setVideoResume$p(this.this$0, true);
                        PostVideoLookPayItem access$getPostVideoLookPayItem$p = CinemaVideoManger.access$getPostVideoLookPayItem$p(this.this$0);
                        if (!((access$getPostVideoLookPayItem$p != null ? access$getPostVideoLookPayItem$p.getParent() : null) == null || (access$getController$p2 = CinemaVideoManger.access$getController$p(this.this$0)) == null)) {
                            access$getController$p2.removeView(CinemaVideoManger.access$getPostVideoLookPayItem$p(this.this$0));
                        }
                        PostVideoLookPayItem access$getShowRewardVideoView$p = CinemaVideoManger.access$getShowRewardVideoView$p(this.this$0);
                        if (access$getShowRewardVideoView$p != null) {
                            viewParent = access$getShowRewardVideoView$p.getParent();
                        }
                        if (!(viewParent == null || (access$getController$p = CinemaVideoManger.access$getController$p(this.this$0)) == null)) {
                            access$getController$p.removeView(CinemaVideoManger.access$getShowRewardVideoView$p(this.this$0));
                        }
                        CinemaVideoController access$getController$p5 = CinemaVideoManger.access$getController$p(this.this$0);
                        if (access$getController$p5 != null) {
                            access$getController$p5.postDelayed(new Runnable(this) {
                                /* class com.one.tomato.mvp.p080ui.cinema.controll.CinemaVideoManger$initRxBus$1.RunnableC24181 */
                                final /* synthetic */ CinemaVideoManger$initRxBus$1 this$0;

                                {
                                    this.this$0 = r1;
                                }

                                public final void run() {
                                    CinemaVideoController access$getController$p = CinemaVideoManger.access$getController$p(this.this$0.this$0);
                                    Boolean bool = null;
                                    Boolean valueOf = access$getController$p != null ? Boolean.valueOf(access$getController$p.isShown()) : null;
                                    Rect rect = new Rect();
                                    CinemaVideoController access$getController$p2 = CinemaVideoManger.access$getController$p(this.this$0.this$0);
                                    if (access$getController$p2 != null) {
                                        bool = Boolean.valueOf(access$getController$p2.getGlobalVisibleRect(rect));
                                    }
                                    if (Intrinsics.areEqual(valueOf, true) && Intrinsics.areEqual(bool, true)) {
                                        this.this$0.this$0.resumeVideo();
                                    }
                                }
                            }, 1000);
                        }
                    }
                } catch (Exception e) {
                    LogUtil.m2059e("", e);
                }
            } else if (i == 3) {
                try {
                    if (!CinemaVideoManger.access$isVideoResume$p(this.this$0)) {
                        CinemaVideoManger.access$setVideoResume$p(this.this$0, true);
                        PostVideoLookPayItem access$getPostVideoLookPayItem$p2 = CinemaVideoManger.access$getPostVideoLookPayItem$p(this.this$0);
                        if (!((access$getPostVideoLookPayItem$p2 != null ? access$getPostVideoLookPayItem$p2.getParent() : null) == null || (access$getController$p4 = CinemaVideoManger.access$getController$p(this.this$0)) == null)) {
                            access$getController$p4.removeView(CinemaVideoManger.access$getPostVideoLookPayItem$p(this.this$0));
                        }
                        PostVideoLookPayItem access$getShowRewardVideoView$p2 = CinemaVideoManger.access$getShowRewardVideoView$p(this.this$0);
                        if (access$getShowRewardVideoView$p2 != null) {
                            viewParent = access$getShowRewardVideoView$p2.getParent();
                        }
                        if (viewParent != null && (access$getController$p3 = CinemaVideoManger.access$getController$p(this.this$0)) != null) {
                            access$getController$p3.removeView(CinemaVideoManger.access$getShowRewardVideoView$p(this.this$0));
                        }
                    }
                } catch (Exception e2) {
                    LogUtil.m2059e("", e2);
                }
            }
        }
    }
}
