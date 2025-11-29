package com.one.tomato.mvp.p080ui.vip.p081ui;

import com.one.tomato.entity.VipPackage;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$requestVipPackage$1 */
/* compiled from: VipActivity.kt */
public final class VipActivity$requestVipPackage$1 extends ApiDisposableObserver<ArrayList<VipPackage>> {
    final /* synthetic */ VipActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    VipActivity$requestVipPackage$1(VipActivity vipActivity) {
        this.this$0 = vipActivity;
    }

    public void onResult(ArrayList<VipPackage> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "t");
        this.this$0.initVipPackage(arrayList, true);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.initVipPackage(null, false);
    }
}
