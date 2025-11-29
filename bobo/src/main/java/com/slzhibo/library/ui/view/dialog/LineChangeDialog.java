package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.interfaces.OnLineChangeCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.utils.SysConfigInfoManager;

public class LineChangeDialog extends BaseBottomDialogFragment {
    private OnLineChangeCallback onLineChangeCallback;
    private TextView tvClarity;
    private TextView tvHardware;
    private TextView tvLineH264;
    private TextView tvLineH265;
    private TextView tvSoft;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    public static LineChangeDialog newInstance(OnLineChangeCallback onLineChangeCallback2) {
        Bundle bundle = new Bundle();
        LineChangeDialog lineChangeDialog = new LineChangeDialog();
        lineChangeDialog.setOnLineChangeCallback(onLineChangeCallback2);
        lineChangeDialog.setArguments(bundle);
        return lineChangeDialog;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_line_change;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.tvLineH265 = (TextView) view.findViewById(R.id.tv_line_1);
        this.tvLineH264 = (TextView) view.findViewById(R.id.tv_line_2);
        this.tvHardware = (TextView) view.findViewById(R.id.tv_hardware);
        this.tvSoft = (TextView) view.findViewById(R.id.tv_soft);
        this.tvClarity = (TextView) view.findViewById(R.id.tv_clarity);
        view.findViewById(R.id.tv_back).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LineChangeDialog.AnonymousClass1 */

            public void onClick(View view) {
                if (LineChangeDialog.this.onLineChangeCallback != null) {
                    LineChangeDialog.this.onLineChangeCallback.onBackMoreDialog();
                    LineChangeDialog.this.dismiss();
                }
            }
        });
        this.tvLineH264.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LineChangeDialog.AnonymousClass2 */

            public void onClick(View view) {
                if (!LineChangeDialog.this.tvLineH264.isSelected()) {
                    LineChangeDialog.this.lineChange(false);
                }
            }
        });
        this.tvLineH265.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LineChangeDialog.AnonymousClass3 */

            public void onClick(View view) {
                if (!LineChangeDialog.this.tvLineH265.isSelected()) {
                    LineChangeDialog.this.lineChange(true);
                }
            }
        });
        this.tvHardware.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LineChangeDialog.AnonymousClass4 */

            public void onClick(View view) {
                if (!LineChangeDialog.this.tvHardware.isSelected()) {
                    LineChangeDialog.this.decodingType(true);
                }
            }
        });
        this.tvSoft.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LineChangeDialog.AnonymousClass5 */

            public void onClick(View view) {
                if (!LineChangeDialog.this.tvSoft.isSelected()) {
                    LineChangeDialog.this.decodingType(false);
                }
            }
        });
        boolean isPlayH265Video = SysConfigInfoManager.getInstance().isPlayH265Video();
        boolean isDecodingTypeHardware = SysConfigInfoManager.getInstance().isDecodingTypeHardware();
        updateLineViewStatus(isPlayH265Video);
        updateLineViewDecoding(isDecodingTypeHardware);
        this.tvClarity.setSelected(true);
        this.tvClarity.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_colorRed));
    }

    private void updateLineViewStatus(boolean z) {
        this.tvLineH264.setSelected(!z);
        this.tvLineH264.setTextColor(ContextCompat.getColor(this.mContext, !z ? R.color.fq_colorRed : R.color.fq_gray_text_97));
        this.tvLineH265.setSelected(z);
        this.tvLineH265.setTextColor(ContextCompat.getColor(this.mContext, z ? R.color.fq_colorRed : R.color.fq_gray_text_97));
    }

    private void updateLineViewDecoding(boolean z) {
        this.tvSoft.setSelected(!z);
        this.tvSoft.setTextColor(ContextCompat.getColor(this.mContext, !z ? R.color.fq_colorRed : R.color.fq_gray_text_97));
        this.tvHardware.setSelected(z);
        this.tvHardware.setTextColor(ContextCompat.getColor(this.mContext, z ? R.color.fq_colorRed : R.color.fq_gray_text_97));
    }

    public void setOnLineChangeCallback(OnLineChangeCallback onLineChangeCallback2) {
        this.onLineChangeCallback = onLineChangeCallback2;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void lineChange(boolean z) {
        OnLineChangeCallback onLineChangeCallback2 = this.onLineChangeCallback;
        if (onLineChangeCallback2 != null) {
            if (z) {
                onLineChangeCallback2.onChangeLineH265();
            } else {
                onLineChangeCallback2.onChangeLineH264();
            }
            SysConfigInfoManager.getInstance().setLivePullStreamUrlType(z);
            updateLineViewStatus(z);
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void decodingType(boolean z) {
        OnLineChangeCallback onLineChangeCallback2 = this.onLineChangeCallback;
        if (onLineChangeCallback2 != null) {
            onLineChangeCallback2.onDecodingType(z);
            SysConfigInfoManager.getInstance().setLivePullStreamUrlDecodingType(z);
            updateLineViewDecoding(z);
            dismiss();
        }
    }
}
