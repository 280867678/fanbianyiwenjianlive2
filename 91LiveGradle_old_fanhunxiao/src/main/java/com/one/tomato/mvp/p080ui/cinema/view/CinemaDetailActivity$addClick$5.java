package com.one.tomato.mvp.p080ui.cinema.view;

import android.view.View;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.one.tomato.R$id;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$addClick$5 */
/* compiled from: CinemaDetailActivity.kt */
public final class CinemaDetailActivity$addClick$5 implements View.OnClickListener {
    final /* synthetic */ CinemaDetailActivity this$0;

    CinemaDetailActivity$addClick$5(CinemaDetailActivity cinemaDetailActivity) {
        this.this$0 = cinemaDetailActivity;
    }

    public final void onClick(View view) {
        PreviewViewPager previewViewPager = (PreviewViewPager) this.this$0._$_findCachedViewById(R$id.viewpager);
        if (previewViewPager != null) {
            previewViewPager.setCurrentItem(1);
        }
    }
}
