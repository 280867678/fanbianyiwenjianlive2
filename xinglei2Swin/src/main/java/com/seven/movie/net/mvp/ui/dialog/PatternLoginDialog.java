package com.seven.movie.net.mvp.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$drawable;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonres.entity.LoginPasswordReq;
import com.seven.movie.commonres.utils.HideUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.net.mvp.model.api.Api;
import com.slzhibo.library.utils.ConstantUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class PatternLoginDialog extends Dialog {
    PatternLoginCallBack callBack;
    EditText editText;
    ImageView imageClear;
    ImageView imgClose;
    protected LoadingDialog loadingDialog;
    TextView textOk;
    TextView textPhone;
    TextView textState;
    TextView tvOfficialLink;

    public interface PatternLoginCallBack {
        void onConfirm();
    }

    public PatternLoginDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    public void setCallBack(PatternLoginCallBack patternLoginCallBack) {
        this.callBack = patternLoginCallBack;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_pattern_login);
        getWindow().setLayout(-1, -1);
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
        initView();
    }

    public void initView() {
        this.textPhone = (TextView) findViewById(R$id.text_phone);
        this.editText = (EditText) findViewById(R$id.edt_password);
        this.editText.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void afterTextChanged(Editable editable) {
                PatternLoginDialog.this.checkState();
            }
        });
        this.tvOfficialLink = (TextView) findViewById(R$id.tv_official_link);
        setTvOfficialLink();
        this.imageClear = (ImageView) findViewById(R$id.img_clear);
        this.imgClose = (ImageView) findViewById(R$id.img_close);
        this.imgClose.setOnClickListener(new -$$Lambda$PatternLoginDialog$KQLG8nxIMP1Cao90cKGR5rYzt6I());
        this.textState = (TextView) findViewById(R$id.text_state);
        this.textOk = (TextView) findViewById(R$id.text_ok);
        TextView textView = this.textPhone;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("帐号：");
        stringBuilder.append(SessionManager.getDefault().getSessionUser().getCountryCode());
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(HideUtils.hidePhoneNo(SessionManager.getDefault().getSessionUser().getCellphone()));
        textView.setText(stringBuilder.toString());
        this.imageClear.setOnClickListener(new -$$Lambda$PatternLoginDialog$Nj9u4NbjwJdxStwAEB2Xj2A1WMI());
        this.textOk.setOnClickListener(new -$$Lambda$PatternLoginDialog$xbuah5PNJS-2nq_FMYhi6ru21Q0());
        checkState();
    }

    public /* synthetic */ void lambda$initView$0$PatternLoginDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$PatternLoginDialog(View view) {
        this.editText.setText("");
    }

    public /* synthetic */ void lambda$initView$2$PatternLoginDialog(View view) {
        if (StringUtils.isEmpty(this.editText.getText().toString()) == null) {
            confirmPassword();
        }
    }

    public void checkState() {
        if (StringUtils.isNotEmpty(this.editText.getText().toString())) {
            this.imageClear.setVisibility(0);
            this.textOk.setBackgroundResource(R$drawable.btn_modify_pressed);
            return;
        }
        this.imageClear.setVisibility(8);
        this.textOk.setBackgroundResource(R$drawable.btn_modify_nomal);
    }

    public void confirmPassword() {
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(AppManager.getAppManager().getTopActivity());
        }
        this.loadingDialog.showDialog();
        BaseReq baseReq = new BaseReq();
        LoginPasswordReq loginPasswordReq = new LoginPasswordReq();
        loginPasswordReq.setAccount(SessionManager.getDefault().getSessionUser().getCountryCode());
        loginPasswordReq.setAccount(SessionManager.getDefault().getSessionUser().getCellphone());
        loginPasswordReq.setPassword(this.editText.getText().toString());
        baseReq.setData(loginPasswordReq);
        ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).checkUserInfo(baseReq).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new ResultHandleSubscriber<Boolean>() {
            public void onSuccessHandler(Boolean bool) {
                PatternLoginDialog.this.closeLoading();
                if (bool.booleanValue() != null) {
                    SessionManager.getDefault().clearCommonKey("patternLock");
                    bool = PatternLoginDialog.this.callBack;
                    if (bool != null) {
                        bool.onConfirm();
                    }
                    PatternLoginDialog.this.dismiss();
                    return;
                }
                ToastUtils.showShort("密码错误");
                PatternLoginDialog.this.textState.setVisibility(0);
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                PatternLoginDialog.this.closeLoading();
            }
        });
    }

    public void setTvOfficialLink() {
        final String h5Url = SessionManager.getDefault().getSessionBrand().getH5Url();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("官网：");
        stringBuilder.append(h5Url);
        String stringBuilder2 = stringBuilder.toString();
        CharSequence spannableString = new SpannableString(stringBuilder2);
        spannableString.setSpan(new ClickableSpan() {
            public void onClick(@NonNull View view) {
                WebViewUtils.startWebViewActivity(PatternLoginDialog.this.getContext(), h5Url, "官网地址错误或者不存在,请重进再试");
            }

            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.clearShadowLayer();
            }
        }, 3, stringBuilder2.length(), 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R$color.theme)), 3, stringBuilder2.length(), 34);
        this.tvOfficialLink.setText(spannableString);
        this.tvOfficialLink.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public void closeLoading() {
        LoadingDialog loadingDialog = this.loadingDialog;
        if (loadingDialog != null) {
            loadingDialog.hiddenDialog();
        }
    }
}
