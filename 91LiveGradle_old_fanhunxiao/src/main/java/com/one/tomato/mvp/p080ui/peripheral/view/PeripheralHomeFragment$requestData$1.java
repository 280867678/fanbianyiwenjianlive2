package com.one.tomato.mvp.p080ui.peripheral.view;

import com.one.tomato.entity.PeripheralBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import java.util.ArrayList;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralHomeFragment$requestData$1 */
/* compiled from: PeripheralHomeFragment.kt */
public final class PeripheralHomeFragment$requestData$1 extends ApiDisposableObserver<ArrayList<PeripheralBean>> {
    final /* synthetic */ PeripheralHomeFragment this$0;

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    PeripheralHomeFragment$requestData$1(PeripheralHomeFragment peripheralHomeFragment) {
        this.this$0 = peripheralHomeFragment;
    }

    public void onResult(ArrayList<PeripheralBean> arrayList) {
        this.this$0.updateData(arrayList);
    }
}
