package com.seven.movie.net.mvp.p095ui.dialog;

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
import com.seven.movie.commonres.C4053R;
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

/* renamed from: com.seven.movie.net.mvp.ui.dialog.PatternLoginDialog */
/* loaded from: classes14.dex */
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

    /* renamed from: com.seven.movie.net.mvp.ui.dialog.PatternLoginDialog$PatternLoginCallBack */
    /* loaded from: classes14.dex */
    public interface PatternLoginCallBack {
        void onConfirm();
    }

    public PatternLoginDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.Dialog_base);
    }

    public void setCallBack(PatternLoginCallBack patternLoginCallBack) {
        this.callBack = patternLoginCallBack;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_pattern_login);
        getWindow().setLayout(-1, -1);
        getWindow().setWindowAnimations(C4053R.C4061style.dialogWindowAnim);
        initView();
    }

    public void initView() {
        this.textPhone = (TextView) findViewById(C4053R.C4058id.text_phone);
        this.editText = (EditText) findViewById(C4053R.C4058id.edt_password);
        this.editText.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.net.mvp.ui.dialog.PatternLoginDialog.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                PatternLoginDialog.this.checkState();
            }
        });
        this.tvOfficialLink = (TextView) findViewById(C4053R.C4058id.tv_official_link);
        setTvOfficialLink();
        this.imageClear = (ImageView) findViewById(C4053R.C4058id.img_clear);
        this.imgClose = (ImageView) findViewById(C4053R.C4058id.img_close);
        this.imgClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.net.mvp.ui.dialog.-$$Lambda$PatternLoginDialog$KQLG8nxIMP1Cao90cKGR5rYzt6I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PatternLoginDialog.this.lambda$initView$0$PatternLoginDialog(view);
            }
        });
        this.textState = (TextView) findViewById(C4053R.C4058id.text_state);
        this.textOk = (TextView) findViewById(C4053R.C4058id.text_ok);
        TextView textView = this.textPhone;
        textView.setText("帐号：" + SessionManager.getDefault().getSessionUser().getCountryCode() + ConstantUtils.PLACEHOLDER_STR_ONE + HideUtils.hidePhoneNo(SessionManager.getDefault().getSessionUser().getCellphone()));
        this.imageClear.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.net.mvp.ui.dialog.-$$Lambda$PatternLoginDialog$Nj9u4NbjwJdxStwAEB2Xj2A1WMI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PatternLoginDialog.this.lambda$initView$1$PatternLoginDialog(view);
            }
        });
        this.textOk.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.net.mvp.ui.dialog.-$$Lambda$PatternLoginDialog$xbuah5PNJS-2nq_FMYhi6ru21Q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PatternLoginDialog.this.lambda$initView$2$PatternLoginDialog(view);
            }
        });
        checkState();
    }

    public /* synthetic */ void lambda$initView$0$PatternLoginDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$PatternLoginDialog(View view) {
        this.editText.setText("");
    }

    public /* synthetic */ void lambda$initView$2$PatternLoginDialog(View view) {
        if (!StringUtils.isEmpty(this.editText.getText().toString())) {
            confirmPassword();
        }
    }

    public void checkState() {
        if (StringUtils.isNotEmpty(this.editText.getText().toString())) {
            this.imageClear.setVisibility(0);
            this.textOk.setBackgroundResource(C4053R.C4057drawable.btn_modify_pressed);
            return;
        }
        this.imageClear.setVisibility(8);
        this.textOk.setBackgroundResource(C4053R.C4057drawable.btn_modify_nomal);
    }

    public void confirmPassword() {
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(AppManager.getAppManager().getTopActivity());
        }
        this.loadingDialog.showDialog();
        BaseReq<LoginPasswordReq> baseReq = new BaseReq<>();
        LoginPasswordReq loginPasswordReq = new LoginPasswordReq();
        loginPasswordReq.setCountry(SessionManager.getDefault().getSessionUser().getCountryCode());
        loginPasswordReq.setAccount(SessionManager.getDefault().getSessionUser().getCellphone());
        loginPasswordReq.setPassword(this.editText.getText().toString());
        baseReq.setData(loginPasswordReq);
        ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).checkUserInfo(baseReq).subscribeOn(Schedulers.m107io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new ResultHandleSubscriber<Boolean>() { // from class: com.seven.movie.net.mvp.ui.dialog.PatternLoginDialog.2
            public void onSuccessHandler(Boolean bool) {
                PatternLoginDialog.this.closeLoading();
                if (bool.booleanValue()) {
                    SessionManager.getDefault().clearCommonKey("patternLock");
                    PatternLoginCallBack patternLoginCallBack = PatternLoginDialog.this.callBack;
                    if (patternLoginCallBack != null) {
                        patternLoginCallBack.onConfirm();
                    }
                    PatternLoginDialog.this.dismiss();
                    return;
                }
                ToastUtils.showShort("密码错误");
                PatternLoginDialog.this.textState.setVisibility(0);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                PatternLoginDialog.this.closeLoading();
            }
        });
    }

    public void setTvOfficialLink() {
        final String h5Url = SessionManager.getDefault().getSessionBrand().getH5Url();
        String str = "官网：" + h5Url;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ClickableSpan() { // from class: com.seven.movie.net.mvp.ui.dialog.PatternLoginDialog.3
            @Override // android.text.style.ClickableSpan
            public void onClick(@NonNull View view) {
                WebViewUtils.startWebViewActivity(PatternLoginDialog.this.getContext(), h5Url, "官网地址错误或者不存在,请重进再试");
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.clearShadowLayer();
            }
        }, 3, str.length(), 34);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), C4053R.C4056color.theme)), 3, str.length(), 34);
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
