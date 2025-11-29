package com.one.tomato.mvp.p080ui.cinema.view;

import android.view.View;
import com.one.tomato.entity.PostList;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ToastUtil;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$addClick$3 */
/* compiled from: CinemaDetailActivity.kt */
public final class CinemaDetailActivity$addClick$3 implements View.OnClickListener {
    final /* synthetic */ CinemaDetailActivity this$0;

    CinemaDetailActivity$addClick$3(CinemaDetailActivity cinemaDetailActivity) {
        this.this$0 = cinemaDetailActivity;
    }

    public final void onClick(View view) {
        if (this.this$0.postList != null) {
            PostList postList = this.this$0.postList;
            if (postList == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (AppUtil.isFastClick(postList.getId(), ConstantUtils.MAX_ITEM_NUM)) {
                ToastUtil.showCenterToast((int) R.string.post_fast_click_tip);
            } else {
                CinemaDetailActivity cinemaDetailActivity = this.this$0;
                cinemaDetailActivity.collect(cinemaDetailActivity.postList);
            }
        }
    }
}
