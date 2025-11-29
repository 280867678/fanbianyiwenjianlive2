package com.slzhibo.library.ui.view.dialog.alert;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.model.event.LogoutEvent;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.UserInfoManager;
import org.greenrobot.eventbus.EventBus;

public class TokenInvalidDialog extends BaseDialogFragment {
    public boolean getCancelOutside() {
        return false;
    }

    public static TokenInvalidDialog newInstance() {
        Bundle bundle = new Bundle();
        Fragment tokenInvalidDialog = new TokenInvalidDialog();
        UserInfoManager.getInstance().clearTokenInfo();
        EventBus.getDefault().post(new LogoutEvent());
        tokenInvalidDialog.setArguments(bundle);
        return tokenInvalidDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_chat_tip_dialog;
    }

    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_tips);
        TextView textView3 = (TextView) view.findViewById(R.id.tv_sure);
        textView.setText(R.string.fq_tip);
        textView2.setText(R.string.fq_token_invalid_tip);
        textView3.setText(R.string.fq_btn_sure);
        textView2.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_colorPrimary));
        textView3.setOnClickListener(new -$$Lambda$TokenInvalidDialog$tsDRPCG8SyMprKx8O350PboWa6A());
    }

    public /* synthetic */ void lambda$initView$0$TokenInvalidDialog(View view) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onUserOfflineListener(this.mContext);
        }
        dismiss();
    }
}
