package com.one.tomato.mvp.p080ui.cinema.controll;

import android.view.View;
import android.widget.RelativeLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dueeeke.videoplayer.controller.MediaPlayerControl;
import com.one.tomato.R$id;
import com.one.tomato.entity.VideoRateBean;
import com.one.tomato.mvp.p080ui.cinema.adapter.VideoRateAdapter;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoController$setVideoRate$1 */
/* compiled from: CinemaVideoController.kt */
final class CinemaVideoController$setVideoRate$1 implements BaseQuickAdapter.OnItemClickListener {
    final /* synthetic */ CinemaVideoController this$0;

    CinemaVideoController$setVideoRate$1(CinemaVideoController cinemaVideoController) {
        this.this$0 = cinemaVideoController;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        Object item = baseQuickAdapter.getItem(i);
        if (item != null) {
            VideoRateBean videoRateBean = (VideoRateBean) item;
            VideoRateAdapter access$getRateAdapter$p = CinemaVideoController.access$getRateAdapter$p(this.this$0);
            List<VideoRateBean> data = access$getRateAdapter$p != null ? access$getRateAdapter$p.getData() : null;
            if (data != null) {
                for (VideoRateBean videoRateBean2 : data) {
                    Intrinsics.checkExpressionValueIsNotNull(videoRateBean2, "it");
                    videoRateBean2.setSelect(Intrinsics.areEqual(videoRateBean2.getVideoUrl(), videoRateBean.getVideoUrl()));
                }
            }
            VideoRateAdapter access$getRateAdapter$p2 = CinemaVideoController.access$getRateAdapter$p(this.this$0);
            if (access$getRateAdapter$p2 != null) {
                access$getRateAdapter$p2.notifyDataSetChanged();
            }
            CinemaVideoController.access$showRate(this.this$0);
            RelativeLayout relativeLayout = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.relate_rate);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            MediaPlayerControl access$getMMediaPlayer$p = CinemaVideoController.access$getMMediaPlayer$p(this.this$0);
            Intrinsics.checkExpressionValueIsNotNull(access$getMMediaPlayer$p, "mMediaPlayer");
            long currentPosition = access$getMMediaPlayer$p.getCurrentPosition();
            CinemaVideoController.access$hideView(this.this$0);
            Function2<Long, String, Unit> onCallBackChooseRate = this.this$0.getOnCallBackChooseRate();
            if (onCallBackChooseRate != null) {
                Long valueOf = Long.valueOf(currentPosition);
                String videoUrl = videoRateBean.getVideoUrl();
                Intrinsics.checkExpressionValueIsNotNull(videoUrl, "item.videoUrl");
                onCallBackChooseRate.invoke(valueOf, videoUrl);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.VideoRateBean");
    }
}
