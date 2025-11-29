package com.one.tomato.mvp.p080ui.cinema.view;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.mvp.p080ui.cinema.controll.CinemaVideoManger;
import com.totfq.liverr.R;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$initVideo$1 */
/* compiled from: CinemaDetailActivity.kt */
public final class CinemaDetailActivity$initVideo$1 implements View.OnClickListener {
    final /* synthetic */ CinemaDetailActivity this$0;

    CinemaDetailActivity$initVideo$1(CinemaDetailActivity cinemaDetailActivity) {
        this.this$0 = cinemaDetailActivity;
    }

    public final void onClick(View view) {
        FrameLayout frameLayout = (FrameLayout) this.this$0._$_findCachedViewById(R$id.fram_ijkplay_view);
        if (frameLayout != null) {
            frameLayout.setTag(R.id.video_list_item_id, this.this$0.postList);
        }
        CinemaVideoManger cinemaVideoManger = this.this$0.videoManager;
        if (cinemaVideoManger != null) {
            cinemaVideoManger.recoverInitPlay(this.this$0);
        }
        CinemaVideoManger cinemaVideoManger2 = this.this$0.videoManager;
        if (cinemaVideoManger2 != null) {
            cinemaVideoManger2.pressPostVideoPlay((ImageView) this.this$0._$_findCachedViewById(R$id.image_video_cove), (FrameLayout) this.this$0._$_findCachedViewById(R$id.fram_ijkplay_view), (ImageView) this.this$0._$_findCachedViewById(R$id.image_video_play), (TextView) this.this$0._$_findCachedViewById(R$id.tv_video_time), "帖子詳情");
        }
    }
}
