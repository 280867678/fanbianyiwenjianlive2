package com.tomatolive.library.p400ui.view.dialog.alert;

import android.os.Bundle;
import android.support.p019v4.content.ContextCompat;
import android.view.View;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.model.event.LogoutEvent;
import com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment;
import com.tomatolive.library.utils.UserInfoManager;
import org.greenrobot.eventbus.C21094c;

/* renamed from: com.tomatolive.library.ui.view.dialog.alert.TokenInvalidDialog */
/* loaded from: classes5.dex */
public class TokenInvalidDialog extends BaseDialogFragment {
    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return false;
    }

    public static TokenInvalidDialog newInstance() {
        Bundle bundle = new Bundle();
        TokenInvalidDialog tokenInvalidDialog = new TokenInvalidDialog();
        UserInfoManager.getInstance().clearTokenInfo();
        C21094c.m2907a().m2886d(new LogoutEvent());
        tokenInvalidDialog.setArguments(bundle);
        return tokenInvalidDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return C14375R.C14379layout.fq_chat_tip_dialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(C14375R.C14378id.tv_tips);
        TextView textView2 = (TextView) view.findViewById(C14375R.C14378id.tv_sure);
        ((TextView) view.findViewById(C14375R.C14378id.tv_title)).setText(C14375R.string.fq_tip);
        textView.setText(C14375R.string.fq_token_invalid_tip);
        textView2.setText(C14375R.string.fq_btn_sure);
        textView.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorPrimary));
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.alert.-$$Lambda$TokenInvalidDialog$NsZ1VF6huJhX9TTX_ofYxz2S92I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TokenInvalidDialog.this.lambda$initView$0$TokenInvalidDialog(view2);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$TokenInvalidDialog(View view) {
        if (TomatoLiveSDK.getSingleton().sdkCallbackListener != null) {
            TomatoLiveSDK.getSingleton().sdkCallbackListener.onUserOfflineListener(this.mContext);
        }
        dismiss();
    }
}
