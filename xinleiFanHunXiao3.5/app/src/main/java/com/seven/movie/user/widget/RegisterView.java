package com.seven.movie.user.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.common.use.util.StringUtils;
import com.seven.movie.user.C5753R;
import org.slf4j.Marker;

/* loaded from: classes6.dex */
public class RegisterView extends FrameLayout {
    private String country;
    private String countryCode;
    private EditText editUserCode;
    private EditText editUserMobile;
    private FrameLayout flAgreement;
    private ImageView imgUserAgreement;
    private boolean isAgree;
    private boolean isEnable;
    private ImageView ivCodeClose;
    private ImageView ivMobileclose;
    private View.OnClickListener onClickListener;
    private View.OnClickListener onNextClickListener;
    private View.OnClickListener onProtocolListener;
    private TextView tvContry;
    private TextView tvUserCode;
    private TextView tvUserNext;
    private TextView tvUserProtocol;

    public RegisterView(Context context) {
        this(context, null);
    }

    public RegisterView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RegisterView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isAgree = true;
        this.isEnable = false;
        this.country = "中国大陆";
        this.countryCode = "86";
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.view_register, (ViewGroup) null, false);
        addView(inflate);
        this.tvContry = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_country);
        this.tvUserCode = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_code);
        this.editUserMobile = (EditText) inflate.findViewById(C5753R.C5758id.edit_user_mobile);
        this.ivMobileclose = (ImageView) inflate.findViewById(C5753R.C5758id.iv_mobile_close);
        this.editUserCode = (EditText) inflate.findViewById(C5753R.C5758id.edit_user_code);
        this.ivCodeClose = (ImageView) inflate.findViewById(C5753R.C5758id.iv_code_close);
        this.imgUserAgreement = (ImageView) inflate.findViewById(C5753R.C5758id.img_user_agreement);
        this.tvUserProtocol = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_protocol);
        this.tvUserNext = (TextView) inflate.findViewById(C5753R.C5758id.tv_user_next);
        this.flAgreement = (FrameLayout) inflate.findViewById(C5753R.C5758id.fl_agreement);
        this.ivMobileclose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$RegisterView$Kg3nohBxdXcSGqIqd334fo3zUiw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterView.this.lambda$initView$0$RegisterView(view);
            }
        });
        this.ivCodeClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$RegisterView$NhG8W6sKvlj1gpkghVDlR0KItiQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterView.this.lambda$initView$1$RegisterView(view);
            }
        });
        this.tvContry.setText(this.country);
        TextView textView = this.tvUserCode;
        textView.setText(Marker.ANY_NON_NULL_MARKER + this.countryCode);
        this.editUserMobile.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.widget.RegisterView.1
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
                    RegisterView.this.isEnable = true;
                    RegisterView.this.ivMobileclose.setVisibility(0);
                } else {
                    RegisterView.this.isEnable = false;
                    RegisterView.this.ivMobileclose.setVisibility(8);
                }
                if (!z || !RegisterView.this.isAgree) {
                    RegisterView.this.setNomalButton();
                } else {
                    RegisterView.this.setEnableButton();
                }
            }
        });
        this.editUserCode.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.widget.RegisterView.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable.toString().trim().length() > 0) {
                    RegisterView.this.ivCodeClose.setVisibility(0);
                } else {
                    RegisterView.this.ivCodeClose.setVisibility(8);
                }
            }
        });
        this.tvUserCode.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$RegisterView$sVgA56fHXYBpQ_C18hgCK1rnm9c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterView.this.lambda$initView$2$RegisterView(view);
            }
        });
        this.tvUserNext.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$RegisterView$MiT2ZgvLEoVMuTiBqRIuY362tWE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterView.this.lambda$initView$3$RegisterView(view);
            }
        });
        setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.RegisterView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.tvUserProtocol.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.-$$Lambda$RegisterView$Yp4B0OlTEDGDj5M4UHGxhwzzrJA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterView.this.lambda$initView$4$RegisterView(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$RegisterView(View view) {
        this.editUserMobile.setText("");
    }

    public /* synthetic */ void lambda$initView$1$RegisterView(View view) {
        this.editUserCode.setText("");
    }

    public /* synthetic */ void lambda$initView$2$RegisterView(View view) {
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$3$RegisterView(View view) {
        View.OnClickListener onClickListener = this.onNextClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$4$RegisterView(View view) {
        View.OnClickListener onClickListener = this.onProtocolListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setProtocolListener(View.OnClickListener onClickListener) {
        this.onProtocolListener = onClickListener;
    }

    public void setNextOnclickListener(View.OnClickListener onClickListener) {
        this.onNextClickListener = onClickListener;
    }

    public void setUserCodeListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setEnableButton() {
        this.tvUserNext.setBackgroundResource(C5753R.C5757drawable.btn_white_nomal);
        this.tvUserNext.setEnabled(true);
    }

    public void setNomalButton() {
        this.tvUserNext.setBackgroundResource(C5753R.C5757drawable.btn_white_enable);
        this.tvUserNext.setEnabled(false);
    }

    public void setCountry(String str) {
        this.country = str;
        this.tvContry.setText(StringUtils.emptyString(str));
    }

    public String getMobileText() {
        return this.editUserMobile.getText().toString().trim();
    }

    public String getInvitationCode() {
        return this.editUserCode.getText().toString().trim();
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

    public void clearData() {
        this.isAgree = true;
        this.imgUserAgreement.setImageResource(!this.isAgree ? C5753R.mipmap.common_rb_nor_main : C5753R.mipmap.common_rb_pre_main);
        this.editUserMobile.setText("");
        this.editUserCode.setText("");
        this.country = "中国大陆";
        this.countryCode = "86";
        setCountry(this.country);
        setCountryCode(this.countryCode);
    }
}
