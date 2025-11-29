package com.one.tomato.p083ui.income;

import com.one.tomato.entity.C2388Ad;
import com.one.tomato.entity.InspectRecord;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.income.InspectRecordActivity$requestInspectList$2 */
/* compiled from: InspectRecordActivity.kt */
public final class InspectRecordActivity$requestInspectList$2 extends ApiDisposableObserver<ArrayList<InspectRecord>> {
    final /* synthetic */ InspectRecordActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    InspectRecordActivity$requestInspectList$2(InspectRecordActivity inspectRecordActivity) {
        this.this$0 = inspectRecordActivity;
    }

    public void onResult(ArrayList<InspectRecord> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, C2388Ad.TYPE_LIST);
        this.this$0.hideWaitingDialog();
        this.this$0.initRecordAdapter(arrayList);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        this.this$0.hideWaitingDialog();
    }
}
