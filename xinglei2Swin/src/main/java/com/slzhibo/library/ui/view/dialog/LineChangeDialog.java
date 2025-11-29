package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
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

    public float getDimAmount() {
        return 0.0f;
    }

    public static LineChangeDialog newInstance(OnLineChangeCallback onLineChangeCallback) {
        Bundle bundle = new Bundle();
        Fragment lineChangeDialog = new LineChangeDialog();
        lineChangeDialog.setOnLineChangeCallback(onLineChangeCallback);
        lineChangeDialog.setArguments(bundle);
        return lineChangeDialog;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_line_change;
    }

    protected void initView(View view) {
        this.tvLineH265 = (TextView) view.findViewById(R.id.tv_line_1);
        this.tvLineH264 = (TextView) view.findViewById(R.id.tv_line_2);
        this.tvHardware = (TextView) view.findViewById(R.id.tv_hardware);
        this.tvSoft = (TextView) view.findViewById(R.id.tv_soft);
        this.tvClarity = (TextView) view.findViewById(R.id.tv_clarity);
        view.findViewById(R.id.tv_back).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LineChangeDialog.this.onLineChangeCallback != null) {
                    LineChangeDialog.this.onLineChangeCallback.onBackMoreDialog();
                    LineChangeDialog.this.dismiss();
                }
            }
        });
        this.tvLineH264.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LineChangeDialog.this.tvLineH264.isSelected() == null) {
                    LineChangeDialog.this.lineChange(false);
                }
            }
        });
        this.tvLineH265.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LineChangeDialog.this.tvLineH265.isSelected() == null) {
                    LineChangeDialog.this.lineChange(true);
                }
            }
        });
        this.tvHardware.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LineChangeDialog.this.tvHardware.isSelected() == null) {
                    LineChangeDialog.this.decodingType(true);
                }
            }
        });
        this.tvSoft.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (LineChangeDialog.this.tvSoft.isSelected() == null) {
                    LineChangeDialog.this.decodingType(false);
                }
            }
        });
        view = SysConfigInfoManager.getInstance().isPlayH265Video();
        boolean isDecodingTypeHardware = SysConfigInfoManager.getInstance().isDecodingTypeHardware();
        updateLineViewStatus(view);
        updateLineViewDecoding(isDecodingTypeHardware);
        this.tvClarity.setSelected(true);
        this.tvClarity.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_colorRed));
    }

    private void updateLineViewStatus(boolean z) {
        this.tvLineH264.setSelected(z ^ 1);
        this.tvLineH264.setTextColor(ContextCompat.getColor(this.mContext, !z ? R.color.fq_colorRed : R.color.fq_gray_text_97));
        this.tvLineH265.setSelected(z);
        this.tvLineH265.setTextColor(ContextCompat.getColor(this.mContext, z ? R.color.fq_colorRed : R.color.fq_gray_text_97));
    }

    private void updateLineViewDecoding(boolean z) {
        this.tvSoft.setSelected(z ^ 1);
        this.tvSoft.setTextColor(ContextCompat.getColor(this.mContext, !z ? R.color.fq_colorRed : R.color.fq_gray_text_97));
        this.tvHardware.setSelected(z);
        this.tvHardware.setTextColor(ContextCompat.getColor(this.mContext, z ? R.color.fq_colorRed : R.color.fq_gray_text_97));
    }

    public void setOnLineChangeCallback(OnLineChangeCallback onLineChangeCallback) {
        this.onLineChangeCallback = onLineChangeCallback;
    }

    private void lineChange(boolean z) {
        OnLineChangeCallback onLineChangeCallback = this.onLineChangeCallback;
        if (onLineChangeCallback != null) {
            if (z) {
                onLineChangeCallback.onChangeLineH265();
            } else {
                onLineChangeCallback.onChangeLineH264();
            }
            SysConfigInfoManager.getInstance().setLivePullStreamUrlType(z);
            updateLineViewStatus(z);
            dismiss();
        }
    }

    private void decodingType(boolean z) {
        OnLineChangeCallback onLineChangeCallback = this.onLineChangeCallback;
        if (onLineChangeCallback != null) {
            onLineChangeCallback.onDecodingType(z);
            SysConfigInfoManager.getInstance().setLivePullStreamUrlDecodingType(z);
            updateLineViewDecoding(z);
            dismiss();
        }
    }
}
