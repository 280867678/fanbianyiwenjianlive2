package com.tomatolive.library.p400ui.view.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.p019v4.content.ContextCompat;
import android.text.Editable;
import android.text.Html;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import com.blankj.utilcode.util.C3639ar;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.p400ui.view.widget.SmoothInputLayout;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.EmojiFilter;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.SystemUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.view.dialog.InputTextMsgForAudienceDialog */
/* loaded from: classes5.dex */
public class InputTextMsgForAudienceDialog extends Dialog implements View.OnTouchListener, SmoothInputLayout.OnKeyboardChangeListener {
    private EditText etMsg;
    private ImageButton ibGuard;
    private ImageButton ibNobility;
    private ImageButton ibNormal;
    private ImageButton ibTrumpet;
    private List<ImageButton> imageButtons;
    private boolean isShowBoard;
    private boolean isShowTrumpet;
    private boolean isTrumpetClick;
    private SmoothInputLayout lytContent;
    private Context mContext;
    private OnTextSendListener mOnTextSendListener;
    private int myGuardType;
    private String myRole;
    private int myUserGrade;
    private View outSideView;
    private String tempBanMsg;
    private TextView tvInputType;
    private TextView tvTrumpet;
    private TextView tvTrumpetCount;
    private TextView tvTrumpetRule;
    private int inputType = 0;
    private int banType = ConstantUtils.NO_BAN_TYPE;
    private int gradeSet10CharacterLimit = 15;
    private int mNowh = -1;
    private View.OnClickListener myClickListener = new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.InputTextMsgForAudienceDialog.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == C14375R.C14378id.ib_nobility) {
                if (InputTextMsgForAudienceDialog.this.mOnTextSendListener != null) {
                    InputTextMsgForAudienceDialog.this.mOnTextSendListener.selectTypeDialog(view, 2);
                }
            } else if (view.getId() == C14375R.C14378id.ib_normal) {
                InputTextMsgForAudienceDialog.this.selectNormal();
            } else if (view.getId() == C14375R.C14378id.ib_guard) {
                if (InputTextMsgForAudienceDialog.this.mOnTextSendListener != null) {
                    InputTextMsgForAudienceDialog.this.mOnTextSendListener.selectTypeDialog(view, 1);
                }
            } else if (view.getId() == C14375R.C14378id.ib_trumpet && InputTextMsgForAudienceDialog.this.mOnTextSendListener != null) {
                InputTextMsgForAudienceDialog.this.mOnTextSendListener.selectTypeDialog(view, 3);
            }
        }
    };

    /* renamed from: com.tomatolive.library.ui.view.dialog.InputTextMsgForAudienceDialog$OnTextSendListener */
    /* loaded from: classes5.dex */
    public interface OnTextSendListener {
        void onTextSend(String str, int i);

        void selectTypeDialog(View view, int i);
    }

    @Override // com.tomatolive.library.p400ui.view.widget.SmoothInputLayout.OnKeyboardChangeListener
    public void onKeyboardChanged(boolean z) {
    }

    public InputTextMsgForAudienceDialog(Context context, OnTextSendListener onTextSendListener) {
        super(context);
        this.mContext = context;
        this.mOnTextSendListener = onTextSendListener;
        setContentView(C14375R.C14379layout.fq_dialog_input_audience_send_msg);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setLayout(-1, -1);
        getWindow().setSoftInputMode(20);
        initView();
        initListener();
        getLastType();
        initGlobalListener();
    }

    private void initGlobalListener() {
        this.mNowh = SystemUtils.getContentViewInvisibleHeight(this.mNowh, (Activity) this.mContext);
        ((FrameLayout) ((Activity) this.mContext).findViewById(16908290)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$InputTextMsgForAudienceDialog$8-DnmqocBgL1OQfEA1ApD6MXUtw
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                InputTextMsgForAudienceDialog.this.lambda$initGlobalListener$0$InputTextMsgForAudienceDialog();
            }
        });
    }

    public /* synthetic */ void lambda$initGlobalListener$0$InputTextMsgForAudienceDialog() {
        int contentViewInvisibleHeight = SystemUtils.getContentViewInvisibleHeight(this.mNowh, (Activity) this.mContext);
        if (this.mNowh != contentViewInvisibleHeight) {
            this.mNowh = contentViewInvisibleHeight;
            int i = this.mNowh;
            if (i > 0) {
                this.lytContent.updateHeight(i);
                keyBoardShow();
                return;
            }
            this.lytContent.setKeyboardBoolean(false);
            keyBoardHide();
        }
    }

    private void getLastType() {
        setTrumpetCount(false, 0);
        this.tvTrumpetRule.setText(Html.fromHtml(this.mContext.getString(C14375R.string.trumpet_count_rule)));
        this.inputType = C3639ar.m59096a().m59070c(ConstantUtils.INPUT_TYPE, 0);
        if (this.inputType == 3) {
            this.inputType = 0;
        }
        initSelectTypeNoTrumpet();
    }

    public void setTrumpetCount(boolean z, int i) {
        this.tvTrumpetCount.setText(Html.fromHtml(this.mContext.getString(z ? C14375R.string.trumpet_count_status_normal : C14375R.string.trumpet_count_status_freeze, String.valueOf(i))));
    }

    private void initSelectTypeNoTrumpet() {
        ImageButton imageButton;
        int i = this.inputType;
        if (i == 0) {
            this.tvInputType.setText(C14375R.string.fq_normal_danmu);
            imageButton = this.ibNormal;
        } else if (i == 1) {
            imageButton = this.ibGuard;
            this.tvInputType.setText(C14375R.string.fq_guard_danmu);
        } else if (i != 2) {
            imageButton = null;
        } else {
            imageButton = this.ibNobility;
            this.tvInputType.setText(C14375R.string.fq_nobility_danmu);
        }
        selectIcon(imageButton);
        int i2 = this.banType;
        if (i2 != 2320) {
            switch (i2) {
                case ConstantUtils.NO_BAN_TYPE /* 2311 */:
                    setEditTextHintAndLength();
                    return;
                case ConstantUtils.NORMAL_BAN_TYPE /* 2312 */:
                    setBandOnePost(this.tempBanMsg);
                    return;
                case ConstantUtils.ALL_BAN_TYPE /* 2313 */:
                    setBanedAllPost();
                    return;
                default:
                    return;
            }
        } else {
            setBandPostBySuperManager();
        }
    }

    private void initView() {
        this.outSideView = findViewById(C14375R.C14378id.sil_v_list);
        this.outSideView.setOnTouchListener(this);
        this.tvTrumpet = (TextView) findViewById(C14375R.C14378id.tv_trumpet);
        this.lytContent = (SmoothInputLayout) findViewById(C14375R.C14378id.sil_lyt_content);
        this.lytContent.setOutSideView(this.outSideView);
        this.tvTrumpetRule = (TextView) findViewById(C14375R.C14378id.tv_trumpet_rule);
        this.ibTrumpet = (ImageButton) findViewById(C14375R.C14378id.ib_trumpet);
        this.ibGuard = (ImageButton) findViewById(C14375R.C14378id.ib_guard);
        this.ibNormal = (ImageButton) findViewById(C14375R.C14378id.ib_normal);
        this.ibNobility = (ImageButton) findViewById(C14375R.C14378id.ib_nobility);
        this.tvTrumpetCount = (TextView) findViewById(C14375R.C14378id.tv_trumpet_count);
        this.imageButtons = new ArrayList();
        this.imageButtons.add(this.ibNormal);
        this.imageButtons.add(this.ibGuard);
        this.imageButtons.add(this.ibNobility);
        this.imageButtons.add(this.ibTrumpet);
        this.tvInputType = (TextView) findViewById(C14375R.C14378id.tv_input_type);
        this.etMsg = (EditText) findViewById(C14375R.C14378id.et_input_message);
        this.etMsg.setFocusable(true);
        this.etMsg.setFocusableInTouchMode(true);
        this.etMsg.requestFocus();
    }

    private void selectTypeNoTrumpet() {
        this.lytContent.setNoSaveHeight(false);
        this.tvTrumpet.setVisibility(8);
        this.isTrumpetClick = false;
        showSoftKeyBoard();
        initSelectTypeNoTrumpet();
    }

    public void selectNormal() {
        this.inputType = 0;
        selectTypeNoTrumpet();
    }

    public void selectNobility() {
        this.inputType = 2;
        selectTypeNoTrumpet();
    }

    public void selectGuard() {
        this.inputType = 1;
        selectTypeNoTrumpet();
    }

    public void selectTrumpet(View view) {
        int i = this.banType;
        if (i != 2320) {
            switch (i) {
                case ConstantUtils.NO_BAN_TYPE /* 2311 */:
                    break;
                default:
                    return;
                case ConstantUtils.NORMAL_BAN_TYPE /* 2312 */:
                case ConstantUtils.ALL_BAN_TYPE /* 2313 */:
                    this.etMsg.setText("");
                    break;
            }
            this.inputType = 3;
            setEditTextHintAndLength();
        }
        this.tvTrumpet.setVisibility(0);
        this.isTrumpetClick = true;
        this.tvInputType.setText(C14375R.string.fq_trumpet_danmu);
        this.inputType = 3;
        if (!this.isShowTrumpet) {
            this.lytContent.showInputPane(false);
        }
        if (view instanceof ImageButton) {
            selectIcon((ImageButton) view);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (view.getId() != C14375R.C14378id.sil_v_list) {
            return false;
        }
        this.lytContent.closeKeyboard(true);
        this.lytContent.closeInputPane();
        dismiss();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
        if (r0 != 3) goto L19;
     */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void show() {
        /*
            r6 = this;
            boolean r0 = r6.isShowTrumpet
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L25
            android.widget.ImageButton r0 = r6.ibTrumpet
            r6.selectTrumpet(r0)
            r6.isShowTrumpet = r4
            r6.isTrumpetClick = r3
            r6.inputType = r1
            com.tomatolive.library.ui.view.widget.SmoothInputLayout r0 = r6.lytContent
            r0.settShowInputPane(r3)
            com.tomatolive.library.ui.view.widget.SmoothInputLayout r0 = r6.lytContent
            r0.setNoSaveHeight(r3)
            android.view.Window r0 = r6.getWindow()
            r0.setSoftInputMode(r2)
            goto L7b
        L25:
            int r0 = r6.inputType
            r5 = 8
            if (r0 == 0) goto L5e
            if (r0 == r3) goto L4b
            if (r0 == r2) goto L32
            if (r0 == r1) goto L5e
            goto L68
        L32:
            com.tomatolive.library.utils.UserInfoManager r0 = com.tomatolive.library.utils.UserInfoManager.getInstance()
            int r0 = r0.getNobilityType()
            boolean r0 = com.tomatolive.library.utils.AppUtils.highThanBoJue(r0)
            if (r0 != 0) goto L42
            r6.inputType = r4
        L42:
            android.widget.TextView r0 = r6.tvTrumpet
            r0.setVisibility(r5)
            r6.initSelectTypeNoTrumpet()
            goto L68
        L4b:
            int r0 = r6.myGuardType
            boolean r0 = com.tomatolive.library.utils.AppUtils.isGuardUser(r0)
            if (r0 != 0) goto L55
            r6.inputType = r4
        L55:
            android.widget.TextView r0 = r6.tvTrumpet
            r0.setVisibility(r5)
            r6.initSelectTypeNoTrumpet()
            goto L68
        L5e:
            r6.inputType = r4
            android.widget.TextView r0 = r6.tvTrumpet
            r0.setVisibility(r5)
            r6.initSelectTypeNoTrumpet()
        L68:
            com.tomatolive.library.ui.view.widget.SmoothInputLayout r0 = r6.lytContent
            r0.settShowInputPane(r4)
            com.tomatolive.library.ui.view.widget.SmoothInputLayout r0 = r6.lytContent
            r0.setNoSaveHeight(r4)
            android.view.Window r0 = r6.getWindow()
            r1 = 20
            r0.setSoftInputMode(r1)
        L7b:
            super.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tomatolive.library.p400ui.view.dialog.InputTextMsgForAudienceDialog.show():void");
    }

    private void selectIcon(ImageButton imageButton) {
        Iterator<ImageButton> it2 = this.imageButtons.iterator();
        while (it2.hasNext()) {
            ImageButton next = it2.next();
            next.setSelected(next == imageButton);
        }
    }

    private void initListener() {
        this.lytContent.setOnKeyboardChangeListener(this);
        this.ibGuard.setOnClickListener(this.myClickListener);
        this.ibNobility.setOnClickListener(this.myClickListener);
        this.ibNormal.setOnClickListener(this.myClickListener);
        this.ibTrumpet.setOnClickListener(this.myClickListener);
        this.etMsg.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$InputTextMsgForAudienceDialog$llEPTdd5J5MC7P5oj9zv3YcgPv0
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return InputTextMsgForAudienceDialog.this.lambda$initListener$1$InputTextMsgForAudienceDialog(textView, i, keyEvent);
            }
        });
        this.etMsg.addTextChangedListener(new TextWatcher() { // from class: com.tomatolive.library.ui.view.dialog.InputTextMsgForAudienceDialog.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (EmojiFilter.containsEmoji(editable.toString())) {
                    InputTextMsgForAudienceDialog.this.etMsg.setText(EmojiFilter.filterEmoji(editable.toString()));
                    InputTextMsgForAudienceDialog.this.etMsg.setSelection(InputTextMsgForAudienceDialog.this.etMsg.getText().length());
                }
            }
        });
    }

    public /* synthetic */ boolean lambda$initListener$1$InputTextMsgForAudienceDialog(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 4) {
            String trim = this.etMsg.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                return true;
            }
            OnTextSendListener onTextSendListener = this.mOnTextSendListener;
            if (onTextSendListener == null) {
                return false;
            }
            onTextSendListener.onTextSend(trim, this.inputType);
            this.etMsg.setText("");
            dismiss();
            return false;
        } else if (i != 4) {
            return false;
        } else {
            dismiss();
            return false;
        }
    }

    private void setEditTextHintAndLength() {
        String str;
        if (this.etMsg != null) {
            int i = 53;
            if (AppUtils.isAudience(this.myRole) && !AppUtils.isNobilityUser() && !AppUtils.isGuardUser(this.myGuardType) && this.myUserGrade < this.gradeSet10CharacterLimit) {
                i = 10;
            }
            int i2 = this.inputType;
            String str2 = "";
            if (i2 != 0) {
                if (i2 == 1) {
                    str = this.mContext.getString(C14375R.string.fq_send_danmu_tips);
                    this.etMsg.setText(str2);
                } else if (i2 == 2) {
                    str = this.mContext.getString(C14375R.string.fq_send_danmu_nobility_tips);
                    this.etMsg.setText(str2);
                } else if (i2 == 3) {
                    i = 20;
                }
                str2 = str;
                i = 15;
            } else {
                this.etMsg.setText(str2);
                str2 = this.mContext.getString(C14375R.string.fq_text_input_hint);
            }
            this.etMsg.setHint(str2);
            this.etMsg.setFocusableInTouchMode(true);
            this.etMsg.setFocusable(true);
            this.etMsg.requestFocus();
            this.etMsg.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
            this.etMsg.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorBlack));
        }
    }

    private void cancelBanInternal() {
        setEditTextHintAndLength();
    }

    private void closeSoftKeyBoard() {
        this.lytContent.closeKeyboard(true);
    }

    private void showSoftKeyBoard() {
        this.lytContent.showKeyboard();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.lytContent.isInputPaneOpen()) {
            this.lytContent.closeInputPane();
        }
        this.isShowBoard = false;
        closeSoftKeyBoard();
        C3639ar.m59096a().m59077b(ConstantUtils.INPUT_TYPE, this.inputType);
        super.dismiss();
    }

    public void onDestroy() {
        List<ImageButton> list = this.imageButtons;
        if (list != null) {
            list.clear();
            this.imageButtons = null;
        }
        if (this.mOnTextSendListener != null) {
            this.mOnTextSendListener = null;
        }
        EditText editText = this.etMsg;
        if (editText != null) {
            editText.clearFocus();
            this.etMsg.setOnEditorActionListener(null);
        }
    }

    public void setMyGuardType(int i) {
        this.myGuardType = i;
    }

    public void keyBoardHide() {
        if (!this.isTrumpetClick && this.isShowBoard) {
            dismiss();
        }
    }

    public void keyBoardShow() {
        this.isShowBoard = true;
        if (this.inputType == 3) {
            this.isTrumpetClick = false;
        }
    }

    public void show(boolean z) {
        this.isShowTrumpet = z;
        show();
    }

    public void setSpeakWordLimit(int i) {
        this.gradeSet10CharacterLimit = i;
    }

    public void setMyRole(String str) {
        this.myRole = str;
    }

    public void setMyUserGrade(String str) {
        this.myUserGrade = NumberUtils.string2int(str);
    }

    public void cancelBandPost() {
        this.banType = ConstantUtils.NO_BAN_TYPE;
        cancelBanInternal();
    }

    public void setBandOnePost(String str) {
        this.banType = ConstantUtils.NORMAL_BAN_TYPE;
        this.tempBanMsg = str;
        String format = String.format(this.mContext.getString(C14375R.string.fq_banned_time_to), str);
        if (this.inputType != 3) {
            setBanMsgInternal(format);
        }
    }

    public void setBandPostBySuperManager() {
        this.banType = ConstantUtils.SUPER_BAN_TYPE;
        setBanMsgInternal(this.mContext.getString(C14375R.string.fq_super_manager));
    }

    public void setBanedAllPost() {
        this.banType = ConstantUtils.ALL_BAN_TYPE;
        if (this.inputType != 3) {
            setBanMsgInternal(this.mContext.getString(C14375R.string.fq_text_input_banned_hint));
        }
    }

    private void setBanMsgInternal(String str) {
        EditText editText = this.etMsg;
        if (editText != null) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(53)});
            this.etMsg.setText(str);
            this.etMsg.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorPrimary));
            this.etMsg.setFocusable(false);
            this.etMsg.setFocusableInTouchMode(false);
        }
    }
}
