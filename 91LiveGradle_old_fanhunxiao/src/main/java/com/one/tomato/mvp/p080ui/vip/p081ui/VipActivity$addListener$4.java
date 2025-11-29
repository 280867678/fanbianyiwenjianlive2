package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.content.Context;
import android.view.View;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.mvp.p080ui.login.view.LoginActivity;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$addListener$4 */
/* compiled from: VipActivity.kt */
public final class VipActivity$addListener$4 implements View.OnClickListener {
    final /* synthetic */ VipActivity this$0;

    VipActivity$addListener$4(VipActivity vipActivity) {
        this.this$0 = vipActivity;
    }

    public final void onClick(View view) {
        if (this.this$0.vipPackage == null) {
            ToastUtil.showCenterToast((int) R.string.vip_open_select);
            return;
        }
        LoginInfo loginInfo = DBUtil.getLoginInfo();
        Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
        if (!loginInfo.isLogin()) {
            final CustomAlertDialog customAlertDialog = new CustomAlertDialog(this.this$0.getMContext());
            customAlertDialog.setCanceledOnTouchOutside(true);
            customAlertDialog.setTitle(R.string.recharge_login_tip_title);
            customAlertDialog.setMessage(R.string.recharge_login_tip_message);
            customAlertDialog.setCancelButton(R.string.recharge_login_tip_cancel_btn, new View.OnClickListener(this) {
                /* class com.one.tomato.mvp.p080ui.vip.p081ui.VipActivity$addListener$4.View$OnClickListenerC24761 */
                final /* synthetic */ VipActivity$addListener$4 this$0;

                {
                    this.this$0 = r1;
                }

                public final void onClick(View view) {
                    customAlertDialog.dismiss();
                    LoginActivity.Companion companion = LoginActivity.Companion;
                    Context context = this.this$0.this$0.getMContext();
                    if (context != null) {
                        companion.startActivity(context);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                }
            });
            customAlertDialog.setConfirmButton(R.string.recharge_login_tip_confirm_btn, new View.OnClickListener(this) {
                /* class com.one.tomato.mvp.p080ui.vip.p081ui.VipActivity$addListener$4.View$OnClickListenerC24772 */
                final /* synthetic */ VipActivity$addListener$4 this$0;

                {
                    this.this$0 = r1;
                }

                public final void onClick(View view) {
                    customAlertDialog.dismiss();
                    this.this$0.this$0.showRechargeTypeDialog();
                }
            });
            return;
        }
        this.this$0.showRechargeTypeDialog();
    }
}
