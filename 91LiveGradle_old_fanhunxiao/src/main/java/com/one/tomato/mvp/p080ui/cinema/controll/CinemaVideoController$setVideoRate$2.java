package com.one.tomato.mvp.p080ui.cinema.controll;

import android.view.View;
import android.widget.RelativeLayout;
import com.one.tomato.R$id;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.CinemaVideoController$setVideoRate$2 */
/* compiled from: CinemaVideoController.kt */
final class CinemaVideoController$setVideoRate$2 implements View.OnClickListener {
    final /* synthetic */ CinemaVideoController this$0;

    CinemaVideoController$setVideoRate$2(CinemaVideoController cinemaVideoController) {
        this.this$0 = cinemaVideoController;
    }

    public final void onClick(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.relate_rate);
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            RelativeLayout relativeLayout2 = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.relate_rate);
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout3 = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.relate_rate);
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(8);
        }
    }
}
