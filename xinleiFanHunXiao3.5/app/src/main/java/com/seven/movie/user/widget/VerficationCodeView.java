package com.seven.movie.user.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.model.entity.rep.PhoneCheckp;

/* loaded from: classes6.dex */
public class VerficationCodeView extends FrameLayout {
    private String country;
    private String countryCode;
    private EditText editInvitationCode;
    private EditText editUserMobile;
    private EditText editUserPassword;
    private ImageView imgUserEye;
    private boolean isMobile;
    private boolean isPassword;
    private ImageView ivInvitationCodeClose;
    private ImageView ivPasswordClose;
    private ImageView ivVercodeClose;
    private LinearLayout llInvitationCode;
    private View.OnClickListener onCodeListener;
    private View.OnClickListener onRegisterListener;
    private RelativeLayout rlEyes;
    private TextView tvInvitationCodeTips;
    private TextView tvInvitationCodeTitle;
    private TextView tvUserCode;
    private TextView tvUserCodeText;
    private TextView tvUserCountry;
    private TextView tvUserRegister;

    public VerficationCodeView(@NonNull Context context) {
        this(context, null);
    }

    public VerficationCodeView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VerficationCodeView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.country = "中国大陆";
        this.countryCode = "86";
        this.isMobile = false;
        this.isPassword = false;
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.view_verfication_code, (ViewGroup) null, false);
        addView(inflate);
        this.tvUserCountry = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_country);
        this.tvUserCode = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_code);
        this.editUserMobile = (EditText) inflate.findViewById(C5753R.C5758id.edit_user_mobile);
        this.ivVercodeClose = (ImageView) inflate.findViewById(C5753R.C5758id.iv_vercode_close);
        this.tvUserCodeText = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_code_text);
        this.editUserPassword = (EditText) inflate.findViewById(C5753R.C5758id.edit_user_password);
        this.ivPasswordClose = (ImageView) inflate.findViewById(C5753R.C5758id.iv_password_close);
        this.imgUserEye = (ImageView) inflate.findViewById(C5753R.C5758id.img_user_eye);
        this.tvUserRegister = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_register);
        this.rlEyes = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_eyes);
        this.tvInvitationCodeTitle = (TextView) inflate.findViewById(C5753R.C5758id.tv_invitation_code_title);
        this.editInvitationCode = (EditText) inflate.findViewById(C5753R.C5758id.edit_invitation_code);
        this.ivInvitationCodeClose = (ImageView) inflate.findViewById(C5753R.C5758id.iv_invitationCode_close);
        this.tvInvitationCodeTips = (TextView) inflate.findViewById(C5753R.C5758id.tv_invitation_code_tips);
        this.llInvitationCode = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_invitation_code);
        setCountry(this.country);
        setCountryCode(this.countryCode);
        this.editUserMobile.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.widget.VerficationCodeView.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                boolean z = editable.toString() != null && editable.toString().trim().length() > 0;
                if (z) {
                    VerficationCodeView.this.isMobile = true;
                } else {
                    VerficationCodeView.this.isMobile = false;
                }
                VerficationCodeView.this.isMobileClose(z);
                VerficationCodeView.this.setBtnBg();
            }
        });
        this.editUserPassword.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.widget.VerficationCodeView.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                boolean z = editable.toString() != null && editable.toString().trim().length() > 0;
                if (z) {
                    VerficationCodeView.this.isPassword = true;
                } else {
                    VerficationCodeView.this.isPassword = false;
                }
                VerficationCodeView.this.isPasswordClose(z);
                VerficationCodeView.this.setBtnBg();
            }
        });
        this.ivVercodeClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$VerficationCodeView$159P8g6fWM9c0rVN29Bc9HltgA0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerficationCodeView.this.lambda$initView$0$VerficationCodeView(view);
            }
        });
        this.ivPasswordClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$VerficationCodeView$dqSZTbyh3QaVXR54GtFuV7T1LbE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerficationCodeView.this.lambda$initView$1$VerficationCodeView(view);
            }
        });
        this.tvUserCodeText.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$VerficationCodeView$4gbBiK-7UJH0uLGcut1SwVJqehM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerficationCodeView.this.lambda$initView$2$VerficationCodeView(view);
            }
        });
        this.tvUserRegister.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$VerficationCodeView$sX75qiJG2nm0brpuXB3z1b4hK-Q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerficationCodeView.this.lambda$initView$3$VerficationCodeView(view);
            }
        });
        this.rlEyes.setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.user.widget.-$$Lambda$VerficationCodeView$57AuBxvKcFkMggRW95kyolJdFOs
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return VerficationCodeView.this.lambda$initView$4$VerficationCodeView(view, motionEvent);
            }
        });
        setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.VerficationCodeView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$VerficationCodeView(View view) {
        this.editUserMobile.setText("");
    }

    public /* synthetic */ void lambda$initView$1$VerficationCodeView(View view) {
        this.editUserPassword.setText("");
    }

    public /* synthetic */ void lambda$initView$2$VerficationCodeView(View view) {
        View.OnClickListener onClickListener = this.onCodeListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$3$VerficationCodeView(View view) {
        View.OnClickListener onClickListener = this.onRegisterListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ boolean lambda$initView$4$VerficationCodeView(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.imgUserEye.setImageResource(C5753R.mipmap.reg_password_ic_display);
            this.editUserPassword.setInputType(1);
        } else if (action == 1) {
            this.imgUserEye.setImageResource(C5753R.mipmap.reg_password_ic_hide);
            this.editUserPassword.setInputType(129);
        }
        return true;
    }

    public void setTextColor(boolean z) {
        if (z) {
            this.tvUserCodeText.setTextColor(getResources().getColor(C5753R.C5756color.theme));
        } else {
            this.tvUserCodeText.setTextColor(getResources().getColor(C5753R.C5756color.text_9f));
        }
    }

    public void setUserCodeText(String str) {
        this.tvUserCodeText.setText(StringUtils.emptyString(str));
    }

    public void isUserCodeEnable(boolean z) {
        setTextColor(z);
        this.tvUserCodeText.setEnabled(z);
    }

    public void setOnRegisterListener(View.OnClickListener onClickListener) {
        this.onRegisterListener = onClickListener;
    }

    public void setOnCodeListener(View.OnClickListener onClickListener) {
        this.onCodeListener = onClickListener;
    }

    public void setBtnBg() {
        if (!this.isMobile || !this.isPassword) {
            setNomalButton();
        } else {
            setEnableButton();
        }
    }

    public void setCountry(String str) {
        this.country = str;
        this.tvUserCountry.setText(StringUtils.emptyString(str));
    }

    public void setCountryCodeValue(String str) {
        this.countryCode = str;
    }

    public void setCountryCode(String str) {
        this.tvUserCode.setText(StringUtils.emptyString(str));
    }

    public void setEnableButton() {
        this.tvUserRegister.setBackgroundResource(C5753R.C5757drawable.btn_white_nomal);
        this.tvUserRegister.setEnabled(true);
    }

    public void setNomalButton() {
        this.tvUserRegister.setBackgroundResource(C5753R.C5757drawable.btn_white_enable);
        this.tvUserRegister.setEnabled(false);
    }

    public void isPasswordClose(boolean z) {
        this.ivPasswordClose.setVisibility(z ? 0 : 8);
    }

    public void isMobileClose(boolean z) {
        this.ivVercodeClose.setVisibility(z ? 0 : 8);
    }

    public String getContry() {
        return StringUtils.emptyString(this.country);
    }

    public String getContryCode() {
        return StringUtils.emptyString(this.countryCode);
    }

    public String getPassword() {
        return this.editUserPassword.getText().toString().trim();
    }

    public String getCode() {
        return this.editUserMobile.getText().toString().trim();
    }

    public void setData(PhoneCheckp phoneCheckp) {
        showInvitationView(phoneCheckp.isInvitationSwitch());
        String exInvitationCode = (!phoneCheckp.isInvitationSwitch() || phoneCheckp == null || TextUtils.isEmpty(phoneCheckp.getExInvitationCode()) || StringUtils.emptyString(SessionManager.getDefault().getSessionUser().getInvitationCode()).equals(phoneCheckp.getExInvitationCode())) ? "" : phoneCheckp.getExInvitationCode();
        boolean isEmpty = TextUtils.isEmpty(exInvitationCode);
        this.tvInvitationCodeTitle.setText("邀请码");
        this.editInvitationCode.setHint(isEmpty ? "请输入邀请码（非必填）" : "请输入邀请码");
        this.editInvitationCode.setText(StringUtils.emptyString(exInvitationCode));
        if (phoneCheckp.getDays() == 0 || !phoneCheckp.isInvitationSwitch()) {
            this.tvInvitationCodeTips.setVisibility(8);
        } else {
            this.tvInvitationCodeTips.setVisibility(0);
            this.tvInvitationCodeTips.setText(String.format(getContext().getResources().getString(isEmpty ? C5753R.string.register_invitation_tips_two : C5753R.string.register_invitation_tips_one), Integer.valueOf(phoneCheckp.getDays())));
        }
        setEditTextEnable(isEmpty);
    }

    public void showInvitationView(boolean z) {
        int i = 0;
        this.tvInvitationCodeTitle.setVisibility(z ? 0 : 8);
        this.llInvitationCode.setVisibility(z ? 0 : 8);
        TextView textView = this.tvInvitationCodeTips;
        if (!z) {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void clearData() {
        this.editUserMobile.setText("");
        this.editUserPassword.setText("");
        this.tvUserCodeText.setText(getContext().getResources().getString(C5753R.string.user_get_vercode));
        isUserCodeEnable(true);
        this.editInvitationCode.setText("");
    }

    public String getInvitationCode() {
        return this.editInvitationCode.getText().toString();
    }

    public void setEditTextEnable(boolean z) {
        this.editInvitationCode.setFocusable(z);
        this.editInvitationCode.setFocusableInTouchMode(z);
        this.editInvitationCode.setLongClickable(z);
        this.editInvitationCode.setInputType(z ? 1 : 0);
    }
}
