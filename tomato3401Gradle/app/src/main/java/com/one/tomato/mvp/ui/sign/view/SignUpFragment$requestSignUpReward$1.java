package com.one.tomato.mvp.ui.sign.view;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.AppUtil;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Marker;

/* compiled from: SignUpFragment.kt */
/* loaded from: classes3.dex */
public final class SignUpFragment$requestSignUpReward$1 extends ApiDisposableObserver<Object> {
    final /* synthetic */ SignUpFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SignUpFragment$requestSignUpReward$1(SignUpFragment signUpFragment) {
        this.this$0 = signUpFragment;
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResult(Object obj) {
        Context mContext;
        Context mContext2;
        String str;
        this.this$0.hideWaitingDialog();
        mContext = this.this$0.getMContext();
        CustomAlertDialog customAlertDialog = new CustomAlertDialog(mContext);
        customAlertDialog.setTitle(R.string.sign_up_receive_reward_action);
        customAlertDialog.bottomButtonVisiblity(2);
        mContext2 = this.this$0.getMContext();
        View inflate = LayoutInflater.from(mContext2).inflate(R.layout.dialog_sign_up_receive, (ViewGroup) null);
        customAlertDialog.setContentView(inflate);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_experience);
        if (SignUpFragment.access$getSignUpConfig$p(this.this$0).rewardType == 1) {
            str = AppUtil.getString(R.string.common_potato_expire);
            Intrinsics.checkExpressionValueIsNotNull(str, "AppUtil.getString(R.string.common_potato_expire)");
        } else if (SignUpFragment.access$getSignUpConfig$p(this.this$0).rewardType == 2) {
            str = AppUtil.getString(R.string.common_potato_vip);
            Intrinsics.checkExpressionValueIsNotNull(str, "AppUtil.getString(R.string.common_potato_vip)");
        } else if (SignUpFragment.access$getSignUpConfig$p(this.this$0).rewardType == 3) {
            str = AppUtil.getString(R.string.common_potato_balance);
            Intrinsics.checkExpressionValueIsNotNull(str, "AppUtil.getString(R.string.common_potato_balance)");
        } else {
            str = "";
        }
        textView.setText(Marker.ANY_NON_NULL_MARKER + SignUpFragment.access$getSignUpConfig$p(this.this$0).rewardCount + str);
        customAlertDialog.setConfirmButtonListener();
        customAlertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.one.tomato.mvp.ui.sign.view.SignUpFragment$requestSignUpReward$1$onResult$1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SignUpFragment$requestSignUpReward$1.this.this$0.status = 3;
                SignUpFragment$requestSignUpReward$1.this.this$0.updateSignView();
            }
        });
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable e) {
        Intrinsics.checkParameterIsNotNull(e, "e");
        this.this$0.hideWaitingDialog();
    }
}
