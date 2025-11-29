package com.seven.movie.user.widget;

import android.content.Context;
import android.os.Bundle;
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
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.user.C5753R;
import org.slf4j.Marker;

/* loaded from: classes6.dex */
public class LoginView extends FrameLayout {
    public static final int LOGIN_CODE = 2;
    public static final int LOGIN_PASSWORD = 1;
    private View.OnClickListener codeListener;
    private String country;
    private String countryCode;
    private EditText editPassword;
    private EditText editUserMobile;
    private EditText editUserVercode;
    private View.OnClickListener fastLoginListener;
    private ImageView imgUserEye;
    private boolean isCode;
    private boolean isMobile;
    private boolean isPassword;
    private ImageView ivMobileclose;
    private ImageView ivPasswordClose;
    private ImageView ivVercodeClose;
    private LinearLayout llUserPassword;
    private LinearLayout llUserVercode;
    private View.OnClickListener onCountryCodeListener;
    private OnFastLoginListener onFastLoginListener;
    private View.OnClickListener passwordListener;
    private View.OnClickListener passwordLoginListener;
    private RelativeLayout rlEyes;
    private TextView tvContry;
    private TextView tvUserCode;
    private TextView tvUserCodeText;
    private TextView tvUserFastLogin;
    private TextView tvUserForgetPassword;
    private TextView tvUserIdentifyCard;
    private TextView tvUserLogin;
    private TextView tvUserPassword;
    private int type;

    /* loaded from: classes6.dex */
    public interface OnFastLoginListener {
        void setOnValues(String str);
    }

    public LoginView(@NonNull Context context) {
        this(context, null);
    }

    public LoginView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoginView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.type = 1;
        this.isMobile = false;
        this.isPassword = false;
        this.isCode = false;
        this.country = "中国大陆";
        this.countryCode = "86";
        initView();
    }

    public void initView() {
        int i = 0;
        View inflate = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.view_login, (ViewGroup) null, false);
        addView(inflate);
        this.tvContry = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_country);
        this.tvUserCode = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_code);
        this.editUserMobile = (EditText) inflate.findViewById(C5753R.C5758id.edit_user_mobile);
        this.ivMobileclose = (ImageView) inflate.findViewById(C5753R.C5758id.iv_mobile_close);
        this.editPassword = (EditText) inflate.findViewById(C5753R.C5758id.edit_user_password);
        this.ivPasswordClose = (ImageView) inflate.findViewById(C5753R.C5758id.iv_password_close);
        this.rlEyes = (RelativeLayout) inflate.findViewById(C5753R.C5758id.rl_eyes);
        this.imgUserEye = (ImageView) inflate.findViewById(C5753R.C5758id.img_user_eye);
        this.editUserVercode = (EditText) inflate.findViewById(C5753R.C5758id.edit_user_vercode);
        this.ivVercodeClose = (ImageView) inflate.findViewById(C5753R.C5758id.iv_vercode_close);
        this.tvUserCodeText = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_code_text);
        this.tvUserLogin = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_login);
        this.tvUserFastLogin = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_fast_login);
        this.tvUserForgetPassword = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_forget_password);
        this.llUserVercode = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_user_vercode);
        this.llUserPassword = (LinearLayout) inflate.findViewById(C5753R.C5758id.ll_user_password);
        this.tvUserPassword = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_password);
        this.tvUserIdentifyCard = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_identify_card);
        setCountry(this.country);
        setCountryCode(this.countryCode);
        initClickListener();
        TextView textView = this.tvUserIdentifyCard;
        if (!SessionManager.getDefault().getSessionUser().isGlobalCanIdentifyCard()) {
            i = 4;
        }
        textView.setVisibility(i);
        this.editUserMobile.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.widget.LoginView.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int i2 = 0;
                if (editable.toString().trim().length() > 0) {
                    LoginView.this.isMobile = true;
                } else {
                    LoginView.this.isMobile = false;
                }
                ImageView imageView = LoginView.this.ivMobileclose;
                if (!LoginView.this.isMobile) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                LoginView.this.setStatus();
            }
        });
        this.editPassword.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.widget.LoginView.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int i2 = 0;
                if (editable.toString().trim().length() > 0) {
                    LoginView.this.isPassword = true;
                } else {
                    LoginView.this.isPassword = false;
                }
                ImageView imageView = LoginView.this.ivPasswordClose;
                if (!LoginView.this.isPassword) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                LoginView.this.setStatus();
            }
        });
        this.editUserVercode.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.widget.LoginView.3
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int i2 = 0;
                if (editable.toString().trim().length() > 0) {
                    LoginView.this.isCode = true;
                } else {
                    LoginView.this.isCode = false;
                }
                ImageView imageView = LoginView.this.ivVercodeClose;
                if (!LoginView.this.isCode) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                LoginView.this.setStatus();
            }
        });
        this.rlEyes.setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.user.widget.-$$Lambda$LoginView$p6_muasdoI_DRivobfBHugSP1_g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LoginView.this.lambda$initView$0$LoginView(view, motionEvent);
            }
        });
    }

    public /* synthetic */ boolean lambda$initView$0$LoginView(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.imgUserEye.setImageResource(C5753R.mipmap.reg_password_ic_display);
            this.editPassword.setInputType(1);
        } else if (action == 1) {
            this.imgUserEye.setImageResource(C5753R.mipmap.reg_password_ic_hide);
            this.editPassword.setInputType(129);
        }
        return true;
    }

    private void initClickListener() {
        this.tvUserFastLogin.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$LoginView$yjFOPHYx3k3AAZo54suCd-0BuJU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginView.this.lambda$initClickListener$1$LoginView(view);
            }
        });
        this.tvUserForgetPassword.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$LoginView$isPtNQvTAYBN80yVMVo8wNkAEp4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginView.this.lambda$initClickListener$2$LoginView(view);
            }
        });
        this.tvUserCodeText.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$LoginView$O7DgB_YB8DcD1IoJQeKr6z41cdY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginView.this.lambda$initClickListener$3$LoginView(view);
            }
        });
        this.tvUserLogin.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$LoginView$8n-GeRD-qLdr7GGdSjMeo-NB6P4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginView.this.lambda$initClickListener$4$LoginView(view);
            }
        });
        this.ivMobileclose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$LoginView$2J8PD-AKGZAReyYvZPxrx6NcRU0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginView.this.lambda$initClickListener$5$LoginView(view);
            }
        });
        this.ivPasswordClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$LoginView$ej8A0wYR1Bn1aNG9wsjVxX9mwB8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginView.this.lambda$initClickListener$6$LoginView(view);
            }
        });
        this.ivVercodeClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$LoginView$QuPI7imeLv8FYdwp3u7-wHNSbC0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginView.this.lambda$initClickListener$7$LoginView(view);
            }
        });
        this.tvUserCode.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$LoginView$qEFrhkLLGkvRSQsxat1eF-gAgBE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginView.this.lambda$initClickListener$8$LoginView(view);
            }
        });
        this.tvUserIdentifyCard.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.LoginView.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putBoolean(ApiConstant.IS_IDENTIFY_CARD_LOGIN, true);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_SCAN_IDENTIFY_CARD, bundle, PermissionUtil.CAMERA);
            }
        });
    }

    public /* synthetic */ void lambda$initClickListener$1$LoginView(View view) {
        if (this.onFastLoginListener != null) {
            setOnClickLogin();
            this.onFastLoginListener.setOnValues(this.type == 1 ? "密码登录" : "快速登录");
        }
    }

    public /* synthetic */ void lambda$initClickListener$2$LoginView(View view) {
        if (this.passwordListener == null) {
            return;
        }
        if (TextUtils.isEmpty(this.editUserMobile.getText().toString().trim())) {
            ToastUtils.showShort("提示手机号不能为空");
        } else {
            this.passwordListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initClickListener$3$LoginView(View view) {
        View.OnClickListener onClickListener = this.codeListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initClickListener$4$LoginView(View view) {
        if (this.type == 2) {
            View.OnClickListener onClickListener = this.fastLoginListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return;
            }
            return;
        }
        View.OnClickListener onClickListener2 = this.passwordLoginListener;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initClickListener$5$LoginView(View view) {
        this.editUserMobile.setText("");
    }

    public /* synthetic */ void lambda$initClickListener$6$LoginView(View view) {
        this.editPassword.setText("");
    }

    public /* synthetic */ void lambda$initClickListener$7$LoginView(View view) {
        this.editUserVercode.setText("");
    }

    public /* synthetic */ void lambda$initClickListener$8$LoginView(View view) {
        View.OnClickListener onClickListener = this.onCountryCodeListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setCountryCodeListener(View.OnClickListener onClickListener) {
        this.onCountryCodeListener = onClickListener;
    }

    public void setFastToPasswordLoginListener(OnFastLoginListener onFastLoginListener) {
        this.onFastLoginListener = onFastLoginListener;
    }

    public void setFastLoginListener(View.OnClickListener onClickListener) {
        this.fastLoginListener = onClickListener;
    }

    public void setPasswordListener(View.OnClickListener onClickListener) {
        this.passwordLoginListener = onClickListener;
    }

    public void setForgetPasswordListener(View.OnClickListener onClickListener) {
        this.passwordListener = onClickListener;
    }

    public void setCodeListener(View.OnClickListener onClickListener) {
        this.codeListener = onClickListener;
    }

    private void setOnClickLogin() {
        if (this.type == 1) {
            this.type = 2;
            initCodeStatus();
        } else {
            this.type = 1;
            initPasswordStatus();
        }
        setStatus();
    }

    public void initCodeStatus() {
        this.llUserPassword.setVisibility(8);
        this.llUserVercode.setVisibility(0);
        this.tvUserPassword.setText("验证码");
        this.tvUserFastLogin.setText("密码登录");
        this.tvUserForgetPassword.setVisibility(8);
        this.tvUserIdentifyCard.setGravity(5);
    }

    public void initPasswordStatus() {
        this.llUserPassword.setVisibility(0);
        this.llUserVercode.setVisibility(8);
        this.tvUserPassword.setText("密码");
        this.tvUserFastLogin.setText("快速登录");
        this.tvUserForgetPassword.setVisibility(0);
        this.tvUserIdentifyCard.setGravity(17);
    }

    public void setStatus() {
        if (this.type == 1) {
            if (!this.isMobile || !this.isPassword) {
                setNomalButton();
            } else {
                setEnableButton();
            }
        } else if (!this.isMobile || !this.isCode) {
            setNomalButton();
        } else {
            setEnableButton();
        }
    }

    public void setEnableButton() {
        this.tvUserLogin.setBackgroundResource(C5753R.C5757drawable.btn_white_nomal);
        this.tvUserLogin.setEnabled(true);
    }

    public void setNomalButton() {
        this.tvUserLogin.setBackgroundResource(C5753R.C5757drawable.btn_white_enable);
        this.tvUserLogin.setEnabled(false);
    }

    public void setCountry(String str) {
        this.country = str;
        this.tvContry.setText(StringUtils.emptyString(str));
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
        TextView textView = this.tvUserCode;
        textView.setText(Marker.ANY_NON_NULL_MARKER + StringUtils.emptyString(str));
    }

    public String getContry() {
        return StringUtils.emptyString(this.country);
    }

    public String getContryCode() {
        return StringUtils.emptyString(this.countryCode);
    }

    public String getMobileNum() {
        return StringUtils.emptyString(this.editUserMobile.getText().toString().trim());
    }

    public String getCode() {
        return StringUtils.emptyString(this.editUserVercode.getText().toString().trim());
    }

    public String getPassword() {
        return StringUtils.emptyString(this.editPassword.getText().toString().trim());
    }

    public void setUserCodeText(String str) {
        this.tvUserCodeText.setText(StringUtils.emptyString(str));
    }

    public void isUserCodeEnable(boolean z) {
        setTextColor(z);
        this.tvUserCodeText.setEnabled(z);
    }

    public void setTextColor(boolean z) {
        if (z) {
            this.tvUserCodeText.setTextColor(getResources().getColor(C5753R.C5756color.theme));
        } else {
            this.tvUserCodeText.setTextColor(getResources().getColor(C5753R.C5756color.text_9f));
        }
    }

    public void clearData() {
        this.type = 2;
        setOnClickLogin();
        this.editPassword.setText("");
        this.editUserMobile.setText("");
        this.editUserVercode.setText("");
        this.country = "中国大陆";
        this.countryCode = "86";
        setCountry(this.country);
        setCountryCode(this.countryCode);
        isUserCodeEnable(true);
        this.tvUserCodeText.setText(getContext().getResources().getString(C5753R.string.user_get_vercode));
    }
}
