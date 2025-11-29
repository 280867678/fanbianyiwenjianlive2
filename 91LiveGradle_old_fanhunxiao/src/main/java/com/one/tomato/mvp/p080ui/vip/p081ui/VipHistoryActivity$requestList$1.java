package com.one.tomato.mvp.p080ui.vip.p081ui;

import com.one.tomato.entity.VipHistory;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipHistoryActivity$requestList$1 */
/* compiled from: VipHistoryActivity.kt */
public final class VipHistoryActivity$requestList$1 extends ApiDisposableObserver<ArrayList<VipHistory>> {
    final /* synthetic */ VipHistoryActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    VipHistoryActivity$requestList$1(VipHistoryActivity vipHistoryActivity) {
        this.this$0 = vipHistoryActivity;
    }

    public void onResult(ArrayList<VipHistory> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "t");
        VipHistoryActivity vipHistoryActivity = this.this$0;
        vipHistoryActivity.updateData(vipHistoryActivity.getState(), arrayList);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.updateDataFail();
    }
}
