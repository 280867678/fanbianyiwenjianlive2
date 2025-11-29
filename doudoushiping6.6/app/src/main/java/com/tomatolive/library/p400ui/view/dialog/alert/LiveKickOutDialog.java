package com.tomatolive.library.p400ui.view.dialog.alert;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment;
import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: com.tomatolive.library.ui.view.dialog.alert.LiveKickOutDialog */
/* loaded from: classes5.dex */
public class LiveKickOutDialog extends BaseDialogFragment {
    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return false;
    }

    public static LiveKickOutDialog newInstance(String str) {
        Bundle bundle = new Bundle();
        LiveKickOutDialog liveKickOutDialog = new LiveKickOutDialog();
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        liveKickOutDialog.setArguments(bundle);
        return liveKickOutDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return C14375R.C14379layout.fq_chat_tip_dialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(C14375R.C14378id.tv_tips);
        String argumentsString = getArgumentsString(ConstantUtils.RESULT_ITEM);
        if (!TextUtils.isEmpty(argumentsString)) {
            textView.setText(argumentsString);
        } else {
            textView.setText(C14375R.string.fq_text_kick_out_live);
        }
        view.findViewById(C14375R.C14378id.ll_button).setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.alert.-$$Lambda$LiveKickOutDialog$dhLjC-lJVpLpF1lihtTYBzJRGQM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LiveKickOutDialog.this.lambda$initView$0$LiveKickOutDialog(view2);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$LiveKickOutDialog(View view) {
        dismiss();
    }
}
