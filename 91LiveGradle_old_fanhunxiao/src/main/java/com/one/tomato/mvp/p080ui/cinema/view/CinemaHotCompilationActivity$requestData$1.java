package com.one.tomato.mvp.p080ui.cinema.view;

import com.one.tomato.entity.CinemaBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import java.util.ArrayList;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationActivity$requestData$1 */
/* compiled from: CinemaHotCompilationActivity.kt */
public final class CinemaHotCompilationActivity$requestData$1 extends ApiDisposableObserver<ArrayList<CinemaBean>> {
    final /* synthetic */ CinemaHotCompilationActivity this$0;

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    CinemaHotCompilationActivity$requestData$1(CinemaHotCompilationActivity cinemaHotCompilationActivity) {
        this.this$0 = cinemaHotCompilationActivity;
    }

    public void onResult(ArrayList<CinemaBean> arrayList) {
        CinemaHotCompilationActivity cinemaHotCompilationActivity = this.this$0;
        cinemaHotCompilationActivity.updateData(cinemaHotCompilationActivity.getState(), arrayList);
    }
}
