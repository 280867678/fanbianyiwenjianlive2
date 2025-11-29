package com.one.tomato.mvp.p080ui.cinema.view;

import android.view.View;
import com.one.tomato.entity.PostList;
import com.one.tomato.utils.PostUtils;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$addClick$2 */
/* compiled from: CinemaDetailActivity.kt */
public final class CinemaDetailActivity$addClick$2 implements View.OnClickListener {
    final /* synthetic */ CinemaDetailActivity this$0;

    CinemaDetailActivity$addClick$2(CinemaDetailActivity cinemaDetailActivity) {
        this.this$0 = cinemaDetailActivity;
    }

    public final void onClick(View view) {
        PostUtils postUtils = PostUtils.INSTANCE;
        PostList postList = this.this$0.postList;
        postUtils.copyShare(String.valueOf(postList != null ? Integer.valueOf(postList.getId()) : null), 1);
    }
}
