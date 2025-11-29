package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.TextViewCompat;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.interfaces.OnInputCancelListener;
import com.lxj.xpopup.interfaces.OnInputConfirmListener;
import com.seven.movie.commonres.widget.HEditText;
import com.seven.movie.dialog.R;
import org.simple.eventbus.EventBus;

public class CommentInputView extends BottomPopupView {
    private static final int MIN_CLICK_DELAY_TIME = 500;
    OnInputCancelListener cancelListener;
    HEditText commentInput;
    OnInputConfirmListener confirmListener;
    String content;
    private String hintInputText;
    private int inputMaxLength = 60;
    private boolean isAddFile = false;
    private boolean isClickSendBtn = false;
    ImageView ivAddFile;
    private long lastClickTime;
    Context mContext;
    CommentInputView$OnCommentInput onCommentInput;
    TextView tvSend;

    public CommentInputView(@NonNull Context context) {
        super(context);
        this.mContext = context;
    }

    protected int getImplLayoutId() {
        return R.layout.m_bottom_comment;
    }

    public CommentInputView setConfirmListener(OnInputConfirmListener onInputConfirmListener) {
        this.confirmListener = onInputConfirmListener;
        return this;
    }

    public CommentInputView setCancelListener(OnInputCancelListener onInputCancelListener) {
        this.cancelListener = onInputCancelListener;
        return this;
    }

    public CommentInputView setOnCommentInput(CommentInputView$OnCommentInput commentInputView$OnCommentInput) {
        this.onCommentInput = commentInputView$OnCommentInput;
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

    protected void init() {
        super.init();
        EventBus.getDefault().register(this);
        this.commentInput = (HEditText) findViewById(R.id.edit_comment);
        this.commentInput.hasKeyboard();
        this.tvSend = (TextView) findViewById(R.id.tv_send);
        this.ivAddFile = (ImageView) findViewById(R.id.iv_add_file);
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
        this.ivAddFile.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                view = CommentInputView.this.onCommentInput;
                if (view != null) {
                    view.onAddFile();
                }
            }
        });
        this.tvSend.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                view = CommentInputView.this.commentInput.getText().toString();
                if (!StringUtils.isEmpty(view)) {
                    CommentInputView.this.isClickSendBtn = true;
                    OnInputConfirmListener onInputConfirmListener = CommentInputView.this.confirmListener;
                    if (onInputConfirmListener != null) {
                        onInputConfirmListener.onConfirm(view);
                    }
                    CommentInputView.this.dismiss();
                }
            }
        });
    }

    public void initInputListener() {
        this.commentInput.addTextChangedListener(new CommentInputView$3(this));
        this.commentInput.setOnEditorActionListener(new CommentInputView$4(this));
    }

    protected void onShow() {
        super.onShow();
    }

    protected void onSoftInputHide() {
        dismiss();
    }

    protected void onDismiss() {
        super.onDismiss();
        if (!this.isClickSendBtn) {
            String obj = this.commentInput.getText().toString();
            OnInputCancelListener onInputCancelListener = this.cancelListener;
            if (onInputCancelListener != null) {
                onInputCancelListener.onCancel(obj);
            }
        }
    }

    private void sendBtnStyle(boolean z) {
        int i = R.style.text_btn_12_regular;
        if (!z) {
            i = R.style.text_main_12_regular;
        }
        TextViewCompat.setTextAppearance(this.tvSend, i);
    }
}
