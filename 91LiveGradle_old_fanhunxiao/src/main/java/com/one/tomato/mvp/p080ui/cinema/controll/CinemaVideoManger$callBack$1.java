package com.one.tomato.mvp.p080ui.cinema.controll;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$callBack$1 */
/* compiled from: CinemaVideoManger.kt */
final class CinemaVideoManger$callBack$1 extends Lambda implements Functions<Unit> {
    final /* synthetic */ CinemaVideoManger this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CinemaVideoManger$callBack$1(CinemaVideoManger cinemaVideoManger) {
        super(0);
        this.this$0 = cinemaVideoManger;
    }

    @Override // kotlin.jvm.functions.Functions
    public final void invoke() {
        CinemaVideoController access$getController$p;
        try {
            if (!(CinemaVideoManger.access$getPostVideoLookPayItem$p(this.this$0) == null || (access$getController$p = CinemaVideoManger.access$getController$p(this.this$0)) == null)) {
                access$getController$p.removeView(CinemaVideoManger.access$getPostVideoLookPayItem$p(this.this$0));
            }
            CinemaVideoController access$getController$p2 = CinemaVideoManger.access$getController$p(this.this$0);
            if (access$getController$p2 != null) {
                access$getController$p2.postDelayed(new Runnable(this) {
                    /* class com.one.tomato.mvp.p080ui.cinema.controll.CinemaVideoManger$callBack$1.RunnableC24172 */
                    final /* synthetic */ CinemaVideoManger$callBack$1 this$0;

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
                            CinemaVideoManger.access$setVideoResume$p(this.this$0.this$0, true);
                            this.this$0.this$0.resumeVideo();
                        }
                    }
                }, 500);
            }
        } catch (Exception unused) {
        }
    }
}
