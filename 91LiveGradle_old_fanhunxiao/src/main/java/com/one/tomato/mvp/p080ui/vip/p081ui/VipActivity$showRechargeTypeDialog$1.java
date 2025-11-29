package com.one.tomato.mvp.p080ui.vip.p081ui;

import com.one.tomato.dialog.VipRechargeDialog;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.one.tomato.entity.VipPackage;
import com.one.tomato.thirdpart.p082jc.JCRechargeUtil;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$showRechargeTypeDialog$1 */
/* compiled from: VipActivity.kt */
public final class VipActivity$showRechargeTypeDialog$1 implements VipRechargeDialog.VipRechargeDialogListener {
    final /* synthetic */ VipActivity this$0;

    VipActivity$showRechargeTypeDialog$1(VipActivity vipActivity) {
        this.this$0 = vipActivity;
    }

    @Override // com.one.tomato.dialog.VipRechargeDialog.VipRechargeDialogListener
    public final void onItemClick(VipPackage.PayType payType) {
        String str = payType.payType;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 107033119) {
                if (hashCode == 316018012 && str.equals(RechargeTypeAndMoney.RECHARGE_AGENT)) {
                    VipActivity vipActivity = this.this$0;
                    VipPackage vipPackage = vipActivity.vipPackage;
                    String str2 = vipPackage != null ? vipPackage.skuId : null;
                    VipPackage vipPackage2 = this.this$0.vipPackage;
                    Integer valueOf = vipPackage2 != null ? Integer.valueOf(vipPackage2.actualPrice) : null;
                    if (valueOf != null) {
                        JCRechargeUtil.createOrder(vipActivity, str2, valueOf.intValue());
                        return;
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                }
            } else if (str.equals(RechargeTypeAndMoney.RECHARGE_PURSE)) {
                this.this$0.requestRechargeByPurse();
                return;
            }
        }
        if (payType.walletAmount > 0) {
            VipActivity vipActivity2 = this.this$0;
            Intrinsics.checkExpressionValueIsNotNull(payType, "it");
            vipActivity2.showRechargeFixDialog(payType);
            return;
        }
        VipActivity vipActivity3 = this.this$0;
        Intrinsics.checkExpressionValueIsNotNull(payType, "it");
        vipActivity3.requestRechargeOnline(payType);
    }
}
