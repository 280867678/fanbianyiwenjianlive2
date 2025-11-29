package com.slzhibo.library.ui.view.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.Html;
import android.text.InputFilter;
import android.text.InputFilter.LengthFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.SPUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.SmoothInputLayout;
import com.slzhibo.library.ui.view.widget.SmoothInputLayout.OnKeyboardChangeListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.EmojiFilter;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SystemUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.util.ArrayList;
import java.util.List;

public class InputTextMsgForAudienceDialog extends Dialog implements OnTouchListener, OnKeyboardChangeListener {
    private int banType = ConstantUtils.NO_BAN_TYPE;
    private EditText etMsg;
    private int gradeSet10CharacterLimit = 15;
    private ImageButton ibGuard;
    private ImageButton ibNobility;
    private ImageButton ibNormal;
    private ImageButton ibTrumpet;
    private List<ImageButton> imageButtons;
    private int inputType = 0;
    private boolean isShowBoard;
    private boolean isShowTrumpet;
    private boolean isTrumpetClick;
    private SmoothInputLayout lytContent;
    private Context mContext;
    private int mNowh = -1;
    private OnTextSendListener mOnTextSendListener;
    private OnClickListener myClickListener = new OnClickListener() {
        public void onClick(View view) {
            if (view.getId() == R.id.ib_nobility) {
                if (InputTextMsgForAudienceDialog.this.mOnTextSendListener != null) {
                    InputTextMsgForAudienceDialog.this.mOnTextSendListener.selectTypeDialog(view, 2);
                }
            } else if (view.getId() == R.id.ib_normal) {
                InputTextMsgForAudienceDialog.this.selectNormal();
            } else if (view.getId() == R.id.ib_guard) {
                if (InputTextMsgForAudienceDialog.this.mOnTextSendListener != null) {
                    InputTextMsgForAudienceDialog.this.mOnTextSendListener.selectTypeDialog(view, 1);
                }
            } else if (view.getId() == R.id.ib_trumpet && InputTextMsgForAudienceDialog.this.mOnTextSendListener != null) {
                InputTextMsgForAudienceDialog.this.mOnTextSendListener.selectTypeDialog(view, 3);
            }
        }
    };
    private int myGuardType;
    private String myRole;
    private int myUserGrade;
    private View outSideView;
    private String tempBanMsg;
    private TextView tvInputType;
    private TextView tvTrumpet;
    private TextView tvTrumpetCount;
    private TextView tvTrumpetRule;

    public interface OnTextSendListener {
        void onTextSend(String str, int i);

        void selectTypeDialog(View view, int i);
    }

    public void onKeyboardChanged(boolean z) {
    }

    public InputTextMsgForAudienceDialog(Context context, OnTextSendListener onTextSendListener) {
        super(context);
        this.mContext = context;
        this.mOnTextSendListener = onTextSendListener;
        setContentView(R.layout.fq_dialog_input_audience_send_msg);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setLayout(-1, -1);
        getWindow().setSoftInputMode(20);
        initView();
        initListener();
        getLastType();
        initGlobalListener();
    }

    private void initGlobalListener() {
        FrameLayout frameLayout = (FrameLayout) ((Activity) this.mContext).findViewById(16908290);
        this.mNowh = SystemUtils.getContentViewInvisibleHeight(this.mNowh, (Activity) this.mContext);
        frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new -$$Lambda$InputTextMsgForAudienceDialog$-ggwPLzy5Z-DE8XKN2qwqjbV0KM());
    }

    public /* synthetic */ void lambda$initGlobalListener$0$InputTextMsgForAudienceDialog() {
        int contentViewInvisibleHeight = SystemUtils.getContentViewInvisibleHeight(this.mNowh, (Activity) this.mContext);
        if (this.mNowh != contentViewInvisibleHeight) {
            this.mNowh = contentViewInvisibleHeight;
            contentViewInvisibleHeight = this.mNowh;
            if (contentViewInvisibleHeight > 0) {
                this.lytContent.updateHeight(contentViewInvisibleHeight);
                keyBoardShow();
                return;
            }
            this.lytContent.setKeyboardBoolean(false);
            keyBoardHide();
        }
    }

    private void getLastType() {
        setTrumpetCount(false, 0);
        this.tvTrumpetRule.setText(Html.fromHtml(this.mContext.getString(R.string.trumpet_count_rule)));
        this.inputType = SPUtils.getInstance().getInt(ConstantUtils.INPUT_TYPE, 0);
        if (this.inputType == 3) {
            this.inputType = 0;
        }
        initSelectTypeNoTrumpet();
    }

    public void setTrumpetCount(boolean z, int i) {
        this.tvTrumpetCount.setText(Html.fromHtml(this.mContext.getString(z ? R.string.trumpet_count_status_normal : R.string.trumpet_count_status_freeze, new Object[]{String.valueOf(i)})));
    }

    private void initSelectTypeNoTrumpet() {
        ImageButton imageButton;
        int i = this.inputType;
        if (i == 0) {
            this.tvInputType.setText(R.string.fq_normal_danmu);
            imageButton = this.ibNormal;
        } else if (i == 1) {
            imageButton = this.ibGuard;
            this.tvInputType.setText(R.string.fq_guard_danmu);
        } else if (i != 2) {
            imageButton = null;
        } else {
            imageButton = this.ibNobility;
            this.tvInputType.setText(R.string.fq_nobility_danmu);
        }
        selectIcon(imageButton);
        i = this.banType;
        if (i != ConstantUtils.SUPER_BAN_TYPE) {
            switch (i) {
                case ConstantUtils.NO_BAN_TYPE /*2311*/:
                    setEditTextHintAndLength();
                    return;
                case ConstantUtils.NORMAL_BAN_TYPE /*2312*/:
                    setBandOnePost(this.tempBanMsg);
                    return;
                case ConstantUtils.ALL_BAN_TYPE /*2313*/:
                    setBanedAllPost();
                    return;
                default:
                    return;
            }
        }
        setBandPostBySuperManager();
    }

    private void initView() {
        this.outSideView = findViewById(R.id.sil_v_list);
        this.outSideView.setOnTouchListener(this);
        this.tvTrumpet = (TextView) findViewById(R.id.tv_trumpet);
        this.lytContent = (SmoothInputLayout) findViewById(R.id.sil_lyt_content);
        this.lytContent.setOutSideView(this.outSideView);
        this.tvTrumpetRule = (TextView) findViewById(R.id.tv_trumpet_rule);
        this.ibTrumpet = (ImageButton) findViewById(R.id.ib_trumpet);
        this.ibGuard = (ImageButton) findViewById(R.id.ib_guard);
        this.ibNormal = (ImageButton) findViewById(R.id.ib_normal);
        this.ibNobility = (ImageButton) findViewById(R.id.ib_nobility);
        this.tvTrumpetCount = (TextView) findViewById(R.id.tv_trumpet_count);
        this.imageButtons = new ArrayList();
        this.imageButtons.add(this.ibNormal);
        this.imageButtons.add(this.ibGuard);
        this.imageButtons.add(this.ibNobility);
        this.imageButtons.add(this.ibTrumpet);
        this.tvInputType = (TextView) findViewById(R.id.tv_input_type);
        this.etMsg = (EditText) findViewById(R.id.et_input_message);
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
        if (i != ConstantUtils.SUPER_BAN_TYPE) {
            switch (i) {
                case ConstantUtils.NO_BAN_TYPE /*2311*/:
                    break;
                case ConstantUtils.NORMAL_BAN_TYPE /*2312*/:
                case ConstantUtils.ALL_BAN_TYPE /*2313*/:
                    this.etMsg.setText("");
                    break;
                default:
                    return;
            }
            this.inputType = 3;
            setEditTextHintAndLength();
        }
        this.tvTrumpet.setVisibility(0);
        this.isTrumpetClick = true;
        this.tvInputType.setText(R.string.fq_trumpet_danmu);
        this.inputType = 3;
        if (!this.isShowTrumpet) {
            this.lytContent.showInputPane(false);
        }
        if (view instanceof ImageButton) {
            selectIcon((ImageButton) view);
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (view.getId() == R.id.sil_v_list) {
            this.lytContent.closeKeyboard(true);
            this.lytContent.closeInputPane();
            dismiss();
        }
        return null;
    }

    public void show() {
        if (this.isShowTrumpet) {
            selectTrumpet(this.ibTrumpet);
            this.isShowTrumpet = false;
            this.isTrumpetClick = true;
            this.inputType = 3;
            this.lytContent.settShowInputPane(true);
            this.lytContent.setNoSaveHeight(true);
            getWindow().setSoftInputMode(2);
        } else {
            int i = this.inputType;
            if (i != 0) {
                if (i == 1) {
                    if (!AppUtils.isGuardUser(this.myGuardType)) {
                        this.inputType = 0;
                    }
                    this.tvTrumpet.setVisibility(8);
                    initSelectTypeNoTrumpet();
                } else if (i == 2) {
                    if (!AppUtils.highThanBoJue(UserInfoManager.getInstance().getNobilityType())) {
                        this.inputType = 0;
                    }
                    this.tvTrumpet.setVisibility(8);
                    initSelectTypeNoTrumpet();
                } else if (i != 3) {
                }
                this.lytContent.settShowInputPane(false);
                this.lytContent.setNoSaveHeight(false);
                getWindow().setSoftInputMode(20);
            }
            this.inputType = 0;
            this.tvTrumpet.setVisibility(8);
            initSelectTypeNoTrumpet();
            this.lytContent.settShowInputPane(false);
            this.lytContent.setNoSaveHeight(false);
            getWindow().setSoftInputMode(20);
        }
        super.show();
    }

    private void selectIcon(ImageButton imageButton) {
        for (ImageButton imageButton2 : this.imageButtons) {
            imageButton2.setSelected(imageButton2 == imageButton);
        }
    }

    private void initListener() {
        this.lytContent.setOnKeyboardChangeListener(this);
        this.ibGuard.setOnClickListener(this.myClickListener);
        this.ibNobility.setOnClickListener(this.myClickListener);
        this.ibNormal.setOnClickListener(this.myClickListener);
        this.ibTrumpet.setOnClickListener(this.myClickListener);
        this.etMsg.setOnEditorActionListener(new -$$Lambda$InputTextMsgForAudienceDialog$tlgZOkgDVVisrG2aoUFye7v1JWk());
        this.etMsg.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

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
            textView = this.etMsg.getText().toString().trim();
            if (TextUtils.isEmpty(textView) != 0) {
                return true;
            }
            i = this.mOnTextSendListener;
            if (i != 0) {
                i.onTextSend(textView, this.inputType);
                this.etMsg.setText("");
                dismiss();
            }
        } else if (i == 4) {
            dismiss();
        }
        return null;
    }

    private void setEditTextHintAndLength() {
        if (this.etMsg != null) {
            int i = 53;
            if (AppUtils.isAudience(this.myRole) && !AppUtils.isNobilityUser() && !AppUtils.isGuardUser(this.myGuardType) && this.myUserGrade < this.gradeSet10CharacterLimit) {
                i = 10;
            }
            int i2 = this.inputType;
            CharSequence charSequence = "";
            if (i2 != 0) {
                String string;
                if (i2 == 1) {
                    string = this.mContext.getString(R.string.fq_send_danmu_tips);
                    this.etMsg.setText(charSequence);
                } else if (i2 == 2) {
                    string = this.mContext.getString(R.string.fq_send_danmu_nobility_tips);
                    this.etMsg.setText(charSequence);
                } else if (i2 == 3) {
                    i = 20;
                }
                charSequence = string;
                i = 15;
            } else {
                this.etMsg.setText(charSequence);
                charSequence = this.mContext.getString(R.string.fq_text_input_hint);
            }
            this.etMsg.setHint(charSequence);
            this.etMsg.setFocusableInTouchMode(true);
            this.etMsg.setFocusable(true);
            this.etMsg.requestFocus();
            this.etMsg.setFilters(new InputFilter[]{new LengthFilter(i)});
            this.etMsg.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_colorBlack));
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

    public void dismiss() {
        if (this.lytContent.isInputPaneOpen()) {
            this.lytContent.closeInputPane();
        }
        this.isShowBoard = false;
        closeSoftKeyBoard();
        SPUtils.getInstance().put(ConstantUtils.INPUT_TYPE, this.inputType);
        super.dismiss();
    }

    public void onDestroy() {
        List list = this.imageButtons;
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
        str = String.format(this.mContext.getString(R.string.fq_banned_time_to), new Object[]{str});
        if (this.inputType != 3) {
            setBanMsgInternal(str);
        }
    }

    public void setBandPostBySuperManager() {
        this.banType = ConstantUtils.SUPER_BAN_TYPE;
        setBanMsgInternal(this.mContext.getString(R.string.fq_super_manager));
    }

    public void setBanedAllPost() {
        this.banType = ConstantUtils.ALL_BAN_TYPE;
        if (this.inputType != 3) {
            setBanMsgInternal(this.mContext.getString(R.string.fq_text_input_banned_hint));
        }
    }

    private void setBanMsgInternal(String str) {
        EditText editText = this.etMsg;
        if (editText != null) {
            editText.setFilters(new InputFilter[]{new LengthFilter(53)});
            this.etMsg.setText(str);
            this.etMsg.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_colorPrimary));
            this.etMsg.setFocusable(false);
            this.etMsg.setFocusableInTouchMode(false);
        }
    }
}
