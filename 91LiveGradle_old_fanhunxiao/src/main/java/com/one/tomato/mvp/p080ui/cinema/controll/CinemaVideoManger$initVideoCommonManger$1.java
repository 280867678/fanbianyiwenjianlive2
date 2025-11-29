package com.one.tomato.mvp.p080ui.cinema.controll;

import android.content.Context;
import android.support.p002v4.content.ContextCompat;
import com.dueeeke.videoplayer.controller.BaseVideoController;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoManger$initVideoCommonManger$1 */
/* compiled from: CinemaVideoManger.kt */
final class CinemaVideoManger$initVideoCommonManger$1 implements BaseVideoController.FullScreamCallBack {
    final /* synthetic */ Context $context;
    final /* synthetic */ CinemaVideoManger this$0;

    CinemaVideoManger$initVideoCommonManger$1(CinemaVideoManger cinemaVideoManger, Context context) {
        this.this$0 = cinemaVideoManger;
        this.$context = context;
    }

    @Override // com.dueeeke.videoplayer.controller.BaseVideoController.FullScreamCallBack
    public final void fullCallBack(boolean z) {
        if (z) {
            PostVideoIjkPlayView postVideoIjkPlayView = this.this$0.ijkVideoView;
            if (postVideoIjkPlayView != null) {
                postVideoIjkPlayView.setmPlayerContainerBackGraoundColor(ContextCompat.getColor(this.$context, R.color.black));
                return;
            }
            return;
        }
        PostVideoIjkPlayView postVideoIjkPlayView2 = this.this$0.ijkVideoView;
        if (postVideoIjkPlayView2 != null) {
            postVideoIjkPlayView2.setmPlayerContainerBackGraoundColor(ContextCompat.getColor(this.$context, R.color.transparent));
        }
    }
}
