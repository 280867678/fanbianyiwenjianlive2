package com.one.tomato.mvp.p080ui.vip.p081ui;

import com.one.tomato.dialog.VipFixDialog;
import com.one.tomato.entity.VipPackage;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$showRechargeFixDialog$1 */
/* compiled from: VipActivity.kt */
public final class VipActivity$showRechargeFixDialog$1 implements VipFixDialog.VipFixDialogListener {
    final /* synthetic */ VipPackage.PayType $type;
    final /* synthetic */ VipActivity this$0;

    VipActivity$showRechargeFixDialog$1(VipActivity vipActivity, VipPackage.PayType payType) {
        this.this$0 = vipActivity;
        this.$type = payType;
    }

    @Override // com.one.tomato.dialog.VipFixDialog.VipFixDialogListener
    public void change() {
        this.this$0.showRechargeTypeDialog();
    }

    @Override // com.one.tomato.dialog.VipFixDialog.VipFixDialogListener
    public void confirm() {
        this.this$0.requestRechargeOnline(this.$type);
    }
}
