package com.one.tomato.mvp.ui.cinema.controll;

import android.widget.RelativeLayout;
import com.dueeeke.videoplayer.controller.BaseVideoController;
import com.dueeeke.videoplayer.controller.MediaPlayerControl;
import com.one.tomato.R$id;
import com.one.tomato.entity.PostList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CinemaVideoController.kt */
/* loaded from: classes3.dex */
final class CinemaVideoController$onClick$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ CinemaVideoController this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaVideoController$onClick$1(CinemaVideoController cinemaVideoController) {
        super(0);
        this.this$0 = cinemaVideoController;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        MediaPlayerControl mediaPlayerControl;
        PostList postList;
        mediaPlayerControl = ((BaseVideoController) this.this$0).mMediaPlayer;
        if (mediaPlayerControl != null) {
            mediaPlayerControl.start();
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.relate_need_pay);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        Function1<PostList, Unit> payComplete = this.this$0.getPayComplete();
        if (payComplete != null) {
            postList = this.this$0.postList;
            if (postList != null) {
                payComplete.invoke(postList);
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
    }
}
