package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;

public class LYSendGiftTipsDialog extends BaseDialogFragment {
    private CheckBox cbNotRemind;
    private String content;
    private int modelType;
    private OnClickListener onSureListener;
    private TextView tvContent;

    public static LYSendGiftTipsDialog newInstance(String str, int i, OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        Fragment lYSendGiftTipsDialog = new LYSendGiftTipsDialog();
        lYSendGiftTipsDialog.setArguments(bundle);
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        bundle.putInt(ConstantUtils.RESULT_FLAG, i);
        lYSendGiftTipsDialog.setOnSureListener(onClickListener);
        return lYSendGiftTipsDialog;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_ly_send_gift_tips;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.content = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.modelType = bundle.getInt(ConstantUtils.RESULT_FLAG, 0);
    }

    protected void initView(View view) {
        this.tvContent = (TextView) view.findViewById(R.id.tv_content);
        this.cbNotRemind = (CheckBox) view.findViewById(R.id.cb_not_remind);
    }

    protected void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.tv_cancel).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LYSendGiftTipsDialog.this.dismiss();
            }
        });
        view.findViewById(R.id.tv_sure).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                LYSendGiftTipsDialog.this.dismiss();
                if (LYSendGiftTipsDialog.this.onSureListener != null) {
                    LYSendGiftTipsDialog.this.onSureListener.onClick(view);
                }
            }
        });
        this.cbNotRemind.setOnCheckedChangeListener(new OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SysConfigInfoManager.getInstance().setLYSendGiftPrompt(LYSendGiftTipsDialog.this.modelType, z);
            }
        });
    }

    public void onResume() {
        super.onResume();
        this.tvContent.setText(this.content);
        this.cbNotRemind.setChecked(SysConfigInfoManager.getInstance().isLYSendGiftPrompt(this.modelType));
    }

    public void setOnSureListener(OnClickListener onClickListener) {
        this.onSureListener = onClickListener;
    }
}
