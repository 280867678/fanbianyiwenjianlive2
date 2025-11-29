package com.one.tomato.mvp.p080ui.cinema.view;

import com.one.tomato.entity.PostList;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import java.util.ArrayList;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.MyCinnemaCollectActivity$requestData$1 */
/* compiled from: MyCinnemaCollectActivity.kt */
public final class MyCinnemaCollectActivity$requestData$1 extends ApiDisposableObserver<ArrayList<PostList>> {
    final /* synthetic */ MyCinnemaCollectActivity this$0;

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    MyCinnemaCollectActivity$requestData$1(MyCinnemaCollectActivity myCinnemaCollectActivity) {
        this.this$0 = myCinnemaCollectActivity;
    }

    public void onResult(ArrayList<PostList> arrayList) {
        MyCinnemaCollectActivity myCinnemaCollectActivity = this.this$0;
        MyCinnemaCollectActivity.access$updateData(myCinnemaCollectActivity, MyCinnemaCollectActivity.access$getState$p(myCinnemaCollectActivity), arrayList);
    }
}
