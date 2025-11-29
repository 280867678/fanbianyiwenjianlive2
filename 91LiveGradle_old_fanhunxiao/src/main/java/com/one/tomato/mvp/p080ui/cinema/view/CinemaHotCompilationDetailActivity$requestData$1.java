package com.one.tomato.mvp.p080ui.cinema.view;

import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import java.util.ArrayList;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationDetailActivity$requestData$1 */
/* compiled from: CinemaHotCompilationDetailActivity.kt */
public final class CinemaHotCompilationDetailActivity$requestData$1 extends ApiDisposableObserver<ArrayList<PostList>> {
    final /* synthetic */ CinemaHotCompilationDetailActivity this$0;

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    CinemaHotCompilationDetailActivity$requestData$1(CinemaHotCompilationDetailActivity cinemaHotCompilationDetailActivity) {
        this.this$0 = cinemaHotCompilationDetailActivity;
    }

    public void onResult(ArrayList<PostList> arrayList) {
        CinemaHotCompilationDetailActivity cinemaHotCompilationDetailActivity = this.this$0;
        cinemaHotCompilationDetailActivity.updateData(cinemaHotCompilationDetailActivity.getState(), arrayList);
    }
}
