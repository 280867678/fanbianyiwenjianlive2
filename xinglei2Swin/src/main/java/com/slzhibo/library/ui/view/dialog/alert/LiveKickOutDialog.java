package com.slzhibo.library.ui.view.dialog.alert;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;

public class LiveKickOutDialog extends BaseDialogFragment {
    private String tips;
    private TextView tvContent;

    public boolean getCancelOutside() {
        return false;
    }

    public static LiveKickOutDialog newInstance(String str) {
        Bundle bundle = new Bundle();
        Fragment liveKickOutDialog = new LiveKickOutDialog();
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        liveKickOutDialog.setArguments(bundle);
        return liveKickOutDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.tips = bundle.getString(ConstantUtils.RESULT_ITEM);
    }

    public int getLayoutRes() {
        return R.layout.fq_chat_tip_dialog;
    }

    public void initView(View view) {
        this.tvContent = (TextView) view.findViewById(R.id.tv_tips);
        view.findViewById(R.id.ll_button).setOnClickListener(new -$$Lambda$LiveKickOutDialog$k7NmhMomNgPXU4nW8A50W5FHBjc());
    }

    public /* synthetic */ void lambda$initView$0$LiveKickOutDialog(View view) {
        dismiss();
    }

    public void onResume() {
        super.onResume();
        if (TextUtils.isEmpty(this.tips)) {
            this.tvContent.setText(R.string.fq_text_kick_out_live);
        } else {
            this.tvContent.setText(this.tips);
        }
    }
}
