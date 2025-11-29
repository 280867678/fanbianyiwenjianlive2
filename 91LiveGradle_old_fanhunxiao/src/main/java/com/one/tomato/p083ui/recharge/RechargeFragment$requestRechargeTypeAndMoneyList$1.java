package com.one.tomato.p083ui.recharge;

import android.support.p002v4.widget.NestedScrollView;
import android.widget.LinearLayout;
import com.one.tomato.R$id;
import com.one.tomato.entity.C2388Ad;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.recharge.RechargeFragment$requestRechargeTypeAndMoneyList$1 */
/* compiled from: RechargeFragment.kt */
public final class RechargeFragment$requestRechargeTypeAndMoneyList$1 extends ApiDisposableObserver<ArrayList<RechargeTypeAndMoney>> {
    final /* synthetic */ RechargeFragment this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RechargeFragment$requestRechargeTypeAndMoneyList$1(RechargeFragment rechargeFragment) {
        this.this$0 = rechargeFragment;
    }

    public void onResult(ArrayList<RechargeTypeAndMoney> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, C2388Ad.TYPE_LIST);
        this.this$0.hideWaitingDialog();
        LinearLayout linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R$id.ll_empty);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout, "ll_empty");
        linearLayout.setVisibility(8);
        NestedScrollView nestedScrollView = (NestedScrollView) this.this$0._$_findCachedViewById(R$id.nestedScrollView);
        Intrinsics.checkExpressionValueIsNotNull(nestedScrollView, "nestedScrollView");
        nestedScrollView.setVisibility(0);
        if (!arrayList.isEmpty()) {
            this.this$0.initRechargeTypeAdapter(arrayList);
            RechargeFragment rechargeFragment = this.this$0;
            RechargeTypeAndMoney rechargeTypeAndMoney = arrayList.get(0);
            Intrinsics.checkExpressionValueIsNotNull(rechargeTypeAndMoney, "list[0]");
            rechargeFragment.initRechargeMoneyAdapter(rechargeTypeAndMoney);
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        this.this$0.hideWaitingDialog();
        LinearLayout linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R$id.ll_empty);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout, "ll_empty");
        linearLayout.setVisibility(0);
        NestedScrollView nestedScrollView = (NestedScrollView) this.this$0._$_findCachedViewById(R$id.nestedScrollView);
        Intrinsics.checkExpressionValueIsNotNull(nestedScrollView, "nestedScrollView");
        nestedScrollView.setVisibility(8);
    }
}
