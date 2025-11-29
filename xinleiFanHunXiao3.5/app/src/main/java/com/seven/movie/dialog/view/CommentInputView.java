package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.TextViewCompat;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.interfaces.OnInputCancelListener;
import com.lxj.xpopup.interfaces.OnInputConfirmListener;
import com.seven.movie.commonres.widget.HEditText;
import com.seven.movie.dialog.C4417R;
import org.simple.eventbus.EventBus;

/* loaded from: classes11.dex */
public class CommentInputView extends BottomPopupView {
    private static final int MIN_CLICK_DELAY_TIME = 500;
    OnInputCancelListener cancelListener;
    HEditText commentInput;
    OnInputConfirmListener confirmListener;
    String content;
    private String hintInputText;
    ImageView ivAddFile;
    private long lastClickTime;
    Context mContext;
    OnCommentInput onCommentInput;
    TextView tvSend;
    private boolean isClickSendBtn = false;
    private boolean isAddFile = false;
    private int inputMaxLength = 60;

    /* loaded from: classes11.dex */
    public interface OnCommentInput {
        void onAddFile();
    }

    public CommentInputView(@NonNull Context context) {
        super(context);
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_bottom_comment;
    }

    public CommentInputView setConfirmListener(OnInputConfirmListener onInputConfirmListener) {
        this.confirmListener = onInputConfirmListener;
        return this;
    }

    public CommentInputView setCancelListener(OnInputCancelListener onInputCancelListener) {
        this.cancelListener = onInputCancelListener;
        return this;
    }

    public CommentInputView setOnCommentInput(OnCommentInput onCommentInput) {
        this.onCommentInput = onCommentInput;
        return this;
    }

    public CommentInputView setContent(String str) {
        this.content = str;
        return this;
    }

    public CommentInputView isAddFile(boolean z) {
        this.isAddFile = z;
        return this;
    }

    public CommentInputView setInputMaxLength(int i) {
        this.inputMaxLength = i;
        return this;
    }

    public CommentInputView setHintText(String str) {
        if (StringUtils.isEmpty(str)) {
            return this;
        }
        this.hintInputText = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        EventBus.getDefault().register(this);
        this.commentInput = (HEditText) findViewById(C4417R.C4422id.edit_comment);
        this.commentInput.hasKeyboard();
        this.tvSend = (TextView) findViewById(C4417R.C4422id.tv_send);
        this.ivAddFile = (ImageView) findViewById(C4417R.C4422id.iv_add_file);
        this.commentInput.setInputType(131072);
        this.commentInput.setSingleLine(false);
        if (this.isAddFile) {
            this.ivAddFile.setVisibility(0);
        } else {
            this.ivAddFile.setVisibility(8);
        }
        if (StringUtils.isNotEmpty(this.content)) {
            this.commentInput.setText(this.content);
            this.commentInput.setSelection(this.content.length());
            this.tvSend.setSelected(true);
            sendBtnStyle(true);
        }
        if (StringUtils.isNotEmpty(this.hintInputText)) {
            this.commentInput.setHint(this.hintInputText);
        }
        initInputListener();
        this.ivAddFile.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.CommentInputView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                OnCommentInput onCommentInput = CommentInputView.this.onCommentInput;
                if (onCommentInput != null) {
                    onCommentInput.onAddFile();
                }
            }
        });
        this.tvSend.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.CommentInputView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                String obj = CommentInputView.this.commentInput.getText().toString();
                if (!StringUtils.isEmpty(obj)) {
                    CommentInputView.this.isClickSendBtn = true;
                    OnInputConfirmListener onInputConfirmListener = CommentInputView.this.confirmListener;
                    if (onInputConfirmListener != null) {
                        onInputConfirmListener.onConfirm(obj);
                    }
                    CommentInputView.this.dismiss();
                }
            }
        });
    }

    public void initInputListener() {
        this.commentInput.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.dialog.view.CommentInputView.3
            String oldTextString = "";

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                this.oldTextString = charSequence.toString();
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String obj = editable.toString();
                boolean z = false;
                if (!this.oldTextString.equals(obj) && Character.codePointCount(obj, 0, obj.length()) > CommentInputView.this.inputMaxLength) {
                    String str = this.oldTextString;
                    CommentInputView.this.commentInput.setText(str);
                    CommentInputView.this.commentInput.setSelection(str.length());
                    ToastUtils.showShort("输入最多" + CommentInputView.this.inputMaxLength + "个字");
                }
                if (editable.toString().length() > 0) {
                    z = true;
                }
                CommentInputView.this.tvSend.setSelected(z);
                CommentInputView.this.sendBtnStyle(z);
            }
        });
        this.commentInput.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.seven.movie.dialog.view.CommentInputView.4
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 4) {
                    String obj = CommentInputView.this.commentInput.getText().toString();
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - CommentInputView.this.lastClickTime < 500) {
                        return true;
                    }
                    CommentInputView.this.lastClickTime = currentTimeMillis;
                    if (StringUtils.isEmpty(obj)) {
                        return true;
                    }
                    OnInputConfirmListener onInputConfirmListener = CommentInputView.this.confirmListener;
                    if (onInputConfirmListener != null) {
                        onInputConfirmListener.onConfirm(obj);
                    }
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected void onSoftInputHide() {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        if (!this.isClickSendBtn) {
            String obj = this.commentInput.getText().toString();
            OnInputCancelListener onInputCancelListener = this.cancelListener;
            if (onInputCancelListener != null) {
                onInputCancelListener.onCancel(obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendBtnStyle(boolean z) {
        int i = C4417R.C4425style.text_btn_12_regular;
        if (!z) {
            i = C4417R.C4425style.text_main_12_regular;
        }
        TextViewCompat.setTextAppearance(this.tvSend, i);
    }
}
