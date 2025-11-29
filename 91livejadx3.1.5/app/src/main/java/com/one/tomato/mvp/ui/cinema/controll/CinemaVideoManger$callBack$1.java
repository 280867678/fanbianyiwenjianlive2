package com.one.tomato.mvp.ui.cinema.controll;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CinemaVideoManger.kt */
/* loaded from: classes3.dex */
public final class CinemaVideoManger$callBack$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ CinemaVideoManger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaVideoManger$callBack$1(CinemaVideoManger cinemaVideoManger) {
        super(0);
        this.this$0 = cinemaVideoManger;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
        r0 = r4.this$0.controller;
     */
    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void invoke2() {
        PostVideoLookPayItem postVideoLookPayItem;
        CinemaVideoController cinemaVideoController;
        CinemaVideoController cinemaVideoController2;
        PostVideoLookPayItem postVideoLookPayItem2;
        try {
            postVideoLookPayItem = this.this$0.postVideoLookPayItem;
            if (!(postVideoLookPayItem == null || cinemaVideoController2 == null)) {
                postVideoLookPayItem2 = this.this$0.postVideoLookPayItem;
                cinemaVideoController2.removeView(postVideoLookPayItem2);
            }
            cinemaVideoController = this.this$0.controller;
            if (cinemaVideoController != null) {
                cinemaVideoController.postDelayed(new Runnable() { // from class: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$callBack$1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        CinemaVideoController cinemaVideoController3;
                        CinemaVideoController cinemaVideoController4;
                        cinemaVideoController3 = CinemaVideoManger$callBack$1.this.this$0.controller;
                        Boolean bool = null;
                        Boolean valueOf = cinemaVideoController3 != null ? Boolean.valueOf(cinemaVideoController3.isShown()) : null;
                        Rect rect = new Rect();
                        cinemaVideoController4 = CinemaVideoManger$callBack$1.this.this$0.controller;
                        if (cinemaVideoController4 != null) {
                            bool = Boolean.valueOf(cinemaVideoController4.getGlobalVisibleRect(rect));
                        }
                        if (Intrinsics.areEqual(valueOf, true) && Intrinsics.areEqual(bool, true)) {
                            CinemaVideoManger$callBack$1.this.this$0.isVideoResume = true;
                            CinemaVideoManger$callBack$1.this.this$0.resumeVideo();
                        }
                    }
                }, 500L);
            }
        } catch (Exception unused) {
        }
    }
}
