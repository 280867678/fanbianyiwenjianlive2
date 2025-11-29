package com.seven.movie.dialog.view;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
public class CenterPopupDialog extends CenterPopupView {
    private int cancelBgResId;
    private String cancelText;
    private int cancelTextcolor;
    private int confirmBgResId;
    private OnConfirm confirmListener;
    private String confirmText;
    private int confirmTextcolor;
    private String content;
    private boolean highLight;
    private boolean isCancelBold;
    private boolean isConfirmBold;
    private OnConfirm leftConfirmListener;
    private boolean oneButton;
    private TextView textContent;
    private TextView tvCancel;
    private TextView tvConfirm;
    private View viewExtra;

    public CenterPopupDialog(@NonNull Context context) {
        super(context);
    }

    public CenterPopupDialog setConfirmListener(OnConfirm onConfirm) {
        this.confirmListener = onConfirm;
        return this;
    }

    public CenterPopupDialog setLeftConfirmListener(OnConfirm onConfirm) {
        this.leftConfirmListener = onConfirm;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_comment_report;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.textContent = (TextView) findViewById(C4417R.C4422id.text_content);
        this.tvCancel = (TextView) findViewById(C4417R.C4422id.tv_cancel);
        this.tvConfirm = (TextView) findViewById(C4417R.C4422id.tv_confirm);
        this.viewExtra = findViewById(C4417R.C4422id.view_extra);
        this.tvCancel.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.CenterPopupDialog.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (CenterPopupDialog.this.leftConfirmListener != null) {
                    CenterPopupDialog.this.leftConfirmListener.onConfirm();
                }
                CenterPopupDialog.this.dismiss();
            }
        });
        this.tvConfirm.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.CenterPopupDialog.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (CenterPopupDialog.this.confirmListener != null) {
                    CenterPopupDialog.this.confirmListener.onConfirm();
                }
                CenterPopupDialog.this.dismiss();
            }
        });
        String str = this.cancelText;
        if (str != null) {
            this.tvCancel.setText(str);
        }
        String str2 = this.confirmText;
        if (str2 != null) {
            this.tvConfirm.setText(str2);
        }
        String str3 = this.content;
        if (str3 != null) {
            this.textContent.setText(str3);
        }
        if (this.highLight) {
            this.tvConfirm.setBackgroundResource(C4417R.C4421drawable.btn_white_nomal);
            this.tvConfirm.setTypeface(Typeface.DEFAULT_BOLD);
            this.tvConfirm.setTextColor(ContextCompat.getColor(getContext(), C4417R.C4420color.text_button_change));
        }
        if (this.oneButton) {
            this.viewExtra.setVisibility(8);
            this.tvCancel.setVisibility(8);
        }
        int i = this.confirmBgResId;
        if (i != 0) {
            this.tvConfirm.setBackgroundResource(i);
        }
        int i2 = this.cancelBgResId;
        if (i2 != 0) {
            this.tvCancel.setBackgroundResource(i2);
        }
        if (this.confirmTextcolor != 0) {
            this.tvConfirm.setTextColor(ContextCompat.getColor(getContext(), this.confirmTextcolor));
        }
        if (this.cancelTextcolor != 0) {
            this.tvCancel.setTextColor(ContextCompat.getColor(getContext(), this.cancelTextcolor));
        }
        if (this.isConfirmBold) {
            this.tvConfirm.setTypeface(Typeface.DEFAULT_BOLD);
        }
        if (this.isCancelBold) {
            this.tvCancel.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    public void showOneButton() {
        this.oneButton = true;
    }

    public void setTextContent(String str) {
        this.content = str;
    }

    public void setCancelText(String str) {
        this.cancelText = str;
    }

    public void setConfirmText(String str) {
        this.confirmText = str;
    }

    public void setConfirmLight() {
        this.highLight = true;
    }

    public void setConfirmBg(int i) {
        this.confirmBgResId = i;
    }

    public void setConfirmTextColor(int i) {
        this.confirmTextcolor = i;
    }

    public void setCancelBg(int i) {
        this.cancelBgResId = i;
    }

    public void setCancelTextColor(int i) {
        this.cancelTextcolor = i;
    }

    public void setConfirmBold(boolean z) {
        this.isConfirmBold = z;
    }

    public void setCancelBold(boolean z) {
        this.isCancelBold = z;
    }
}
