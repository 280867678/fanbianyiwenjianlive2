package com.one.tomato.mvp.p080ui.cinema.controll;

import android.widget.RelativeLayout;
import com.dueeeke.videoplayer.controller.MediaPlayerControl;
import com.one.tomato.R$id;
import com.one.tomato.entity.PostList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoController$onClick$1 */
/* compiled from: CinemaVideoController.kt */
final class CinemaVideoController$onClick$1 extends Lambda implements Functions<Unit> {
    final /* synthetic */ CinemaVideoController this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CinemaVideoController$onClick$1(CinemaVideoController cinemaVideoController) {
        super(0);
        this.this$0 = cinemaVideoController;
    }

    @Override // kotlin.jvm.functions.Functions
    public final void invoke() {
        MediaPlayerControl access$getMMediaPlayer$p = CinemaVideoController.access$getMMediaPlayer$p(this.this$0);
        if (access$getMMediaPlayer$p != null) {
            access$getMMediaPlayer$p.start();
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.relate_need_pay);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        Function1<PostList, Unit> payComplete = this.this$0.getPayComplete();
        if (payComplete != null) {
            PostList access$getPostList$p = CinemaVideoController.access$getPostList$p(this.this$0);
            if (access$getPostList$p != null) {
                payComplete.invoke(access$getPostList$p);
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
    }
}
