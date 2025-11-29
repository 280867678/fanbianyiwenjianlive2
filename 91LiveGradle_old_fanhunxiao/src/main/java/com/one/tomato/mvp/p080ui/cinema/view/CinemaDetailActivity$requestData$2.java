package com.one.tomato.mvp.p080ui.cinema.view;

import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$requestData$2 */
/* compiled from: CinemaDetailActivity.kt */
public final class CinemaDetailActivity$requestData$2 extends ApiDisposableObserver<PostList> {
    final /* synthetic */ CinemaDetailActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    CinemaDetailActivity$requestData$2(CinemaDetailActivity cinemaDetailActivity) {
        this.this$0 = cinemaDetailActivity;
    }

    public void onResult(PostList postList) {
        this.this$0.dismissDialog();
        this.this$0.postList = postList;
        this.this$0.setViewData();
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.dismissDialog();
    }
}
