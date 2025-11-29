package com.niming.weipa.ui.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.p0;
import com.niming.framework.net.Result;
import com.niming.framework.widget.ClearAbleEditText;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.ChatMessageBean;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LoginActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u0012\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0015H\u0016J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\u0006\u0010\u001f\u001a\u00020\u0015J\b\u0010 \u001a\u00020\u0015H\u0002J\b\u0010!\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/niming/weipa/ui/login/LoginActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "cnt", "", "getCodeCd", "", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "setHandler", "(Landroid/os/Handler;)V", "loginFrom", "textWatcher", "Landroid/text/TextWatcher;", "getTextWatcher", "()Landroid/text/TextWatcher;", "setTextWatcher", "(Landroid/text/TextWatcher;)V", "gameImageCodeCreate", "", "getViewRes", "init", "initLoginBtn", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "setTvRetry", "submit", "validateCode", "validateGetCodeBtn", "validateLoginBtn", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class LoginActivity extends BaseActivity {
    public static final int u0 = 1;
    public static final int v0 = 2;
    public static final int w0 = 3;
    public static final int x0 = 4;
    public static final a y0 = new a(null);
    private boolean q0;
    @NotNull
    public Handler s0;
    private HashMap t0;
    private int o0 = 1;
    @NotNull
    private TextWatcher p0 = new j();
    private int r0 = 60;

    /* compiled from: LoginActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, LoginActivity.class);
            intent.putExtra("loginFrom", i);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: LoginActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            ProgressBar progressBar = (ProgressBar) LoginActivity.this.a(R.id.progressBar);
            Intrinsics.checkExpressionValueIsNotNull(progressBar, "progressBar");
            progressBar.setVisibility(8);
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                Intrinsics.checkExpressionValueIsNotNull(com.niming.framework.image.a.a(((com.niming.framework.base.BaseActivity) LoginActivity.this).activity).b(Base64.decode(result.getDataStr(ChatMessageBean.TYPE_IMG), 0)).a((ImageView) LoginActivity.this.a(R.id.ivVerificationCode)), "GlideApp.with(activity).….into(ivVerificationCode)");
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* compiled from: LoginActivity.kt */
    /* loaded from: classes2.dex */
    static final class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what == 1) {
                LoginActivity.this.i();
                LoginActivity loginActivity = LoginActivity.this;
                loginActivity.r0--;
                if (LoginActivity.this.r0 >= 0) {
                    LoginActivity.this.c().sendEmptyMessageDelayed(1, 1000L);
                }
            }
            return true;
        }
    }

    /* compiled from: LoginActivity.kt */
    /* loaded from: classes2.dex */
    static final class d extends Lambda implements Function1<TextView, Unit> {
        d() {
            super(1);
        }

        public final void a(TextView textView) {
            LoginActivity.this.g();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: LoginActivity.kt */
    /* loaded from: classes2.dex */
    static final class e extends Lambda implements Function1<TextView, Unit> {
        e() {
            super(1);
        }

        public final void a(TextView textView) {
            LoginActivity.this.j();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: LoginActivity.kt */
    /* loaded from: classes2.dex */
    static final class f extends Lambda implements Function1<ImageView, Unit> {
        f() {
            super(1);
        }

        public final void a(ImageView imageView) {
            LoginActivity.this.h();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: LoginActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g extends com.niming.weipa.e.a {
        g() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ToastUtils.c("操作成功", new Object[0]);
                com.niming.framework.b.d.b(new RefreshEvent(32));
                LoginActivity.this.finish();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: LoginActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h extends com.niming.weipa.e.a {
        h() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ToastUtils.c("解除绑定成功", new Object[0]);
                com.niming.framework.b.d.b(new RefreshEvent(28));
                LoginActivity.this.finish();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: LoginActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i extends com.niming.weipa.e.a {
        i() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ToastUtils.c("操作成功", new Object[0]);
                com.niming.framework.b.d.b(new RefreshEvent(8));
                LoginActivity.this.finish();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: LoginActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j implements TextWatcher {
        j() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            LoginActivity.this.l();
            LoginActivity.this.k();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }
    }

    /* compiled from: LoginActivity.kt */
    /* loaded from: classes2.dex */
    public static final class k extends com.niming.weipa.e.a {
        k() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                LoginActivity.this.r0 = 60;
                LoginActivity.this.c().sendEmptyMessage(1);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: LoginActivity.kt */
    /* loaded from: classes2.dex */
    public static final class l extends com.niming.weipa.e.a {
        l() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                LoginActivity.this.r0 = 60;
                LoginActivity.this.c().sendEmptyMessage(1);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context, int i2) {
        y0.a(context, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        ProgressBar progressBar = (ProgressBar) a(R.id.progressBar);
        Intrinsics.checkExpressionValueIsNotNull(progressBar, "progressBar");
        progressBar.setVisibility(0);
        com.niming.weipa.e.c.b().e(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        String str;
        if (((TextView) a(R.id.tv_get_code)) != null) {
            TextView textView = (TextView) a(R.id.tv_get_code);
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(com.wechat.zeroone_twenty_five_0125.R.string.login_verification_code_retry);
            Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.login_verification_code_retry)");
            Object[] objArr = new Object[1];
            if (this.r0 > 0) {
                str = String.valueOf(this.r0) + "s";
            } else {
                str = "";
            }
            objArr[0] = str;
            String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkExpressionValueIsNotNull(format, "java.lang.String.format(format, *args)");
            textView.setText(format);
            if (this.r0 <= 0) {
                this.q0 = false;
                TextView textView2 = (TextView) a(R.id.tv_get_code);
                if (textView2 == null) {
                    Intrinsics.throwNpe();
                }
                textView2.setEnabled(true);
                return;
            }
            this.q0 = true;
            TextView textView3 = (TextView) a(R.id.tv_get_code);
            if (textView3 == null) {
                Intrinsics.throwNpe();
            }
            textView3.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        ClearAbleEditText clearAbleEditText = (ClearAbleEditText) a(R.id.et_account);
        Editable editable = null;
        String valueOf = String.valueOf(clearAbleEditText != null ? clearAbleEditText.getText() : null);
        ClearAbleEditText clearAbleEditText2 = (ClearAbleEditText) a(R.id.et_validate);
        if (clearAbleEditText2 != null) {
            editable = clearAbleEditText2.getText();
        }
        String valueOf2 = String.valueOf(editable);
        if (TextUtils.isEmpty(valueOf)) {
            ToastUtils.c("请填写手机号码", new Object[0]);
        } else if (TextUtils.isEmpty(valueOf2)) {
            ToastUtils.c("请填写验证码", new Object[0]);
        } else {
            int i2 = this.o0;
            if (i2 == 4) {
                com.niming.weipa.e.c.b().c(valueOf, valueOf2, new g().setLoadingListener(this, "注册中"));
            } else if (i2 == 3) {
                com.niming.weipa.e.c.b().i(valueOf, valueOf2, new h().setLoadingListener(this, "解除绑定中"));
            } else {
                com.niming.weipa.e.c.b().h(valueOf, valueOf2, new i().setLoadingListener(this, i2 == 1 ? "绑定中" : "找回中"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        ClearAbleEditText clearAbleEditText = (ClearAbleEditText) a(R.id.et_account);
        Editable editable = null;
        String valueOf = String.valueOf(clearAbleEditText != null ? clearAbleEditText.getText() : null);
        ClearAbleEditText clearAbleEditText2 = (ClearAbleEditText) a(R.id.et_validate);
        if (clearAbleEditText2 != null) {
            editable = clearAbleEditText2.getText();
        }
        String.valueOf(editable);
        if (this.q0) {
            return;
        }
        if (TextUtils.isEmpty(valueOf)) {
            TextView textView = (TextView) a(R.id.tv_get_code);
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            textView.setEnabled(false);
            return;
        }
        TextView textView2 = (TextView) a(R.id.tv_get_code);
        if (textView2 == null) {
            Intrinsics.throwNpe();
        }
        textView2.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        ClearAbleEditText clearAbleEditText = (ClearAbleEditText) a(R.id.et_account);
        Editable editable = null;
        String valueOf = String.valueOf(clearAbleEditText != null ? clearAbleEditText.getText() : null);
        ClearAbleEditText clearAbleEditText2 = (ClearAbleEditText) a(R.id.et_validate);
        if (clearAbleEditText2 != null) {
            editable = clearAbleEditText2.getText();
        }
        String valueOf2 = String.valueOf(editable);
        if (TextUtils.isEmpty(valueOf) || TextUtils.isEmpty(valueOf2)) {
            TextView textView = (TextView) a(R.id.tv_login);
            if (textView != null) {
                textView.setEnabled(false);
            }
            TextView textView2 = (TextView) a(R.id.tv_login);
            if (textView2 != null) {
                textView2.setTextColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_text_gray));
                return;
            }
            return;
        }
        TextView textView3 = (TextView) a(R.id.tv_login);
        if (textView3 != null) {
            textView3.setEnabled(true);
        }
        TextView textView4 = (TextView) a(R.id.tv_login);
        if (textView4 != null) {
            textView4.setTextColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.white));
        }
    }

    public View a(int i2) {
        if (this.t0 == null) {
            this.t0 = new HashMap();
        }
        View view = (View) this.t0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.t0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.t0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_login;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
        this.o0 = getIntent().getIntExtra("loginFrom", this.o0);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) a(R.id.title_view));
        TitleView titleView = (TitleView) a(R.id.title_view);
        if (titleView != null) {
            titleView.setBackgroundColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.main_color));
        }
        TitleView titleView2 = (TitleView) a(R.id.title_view);
        if (titleView2 != null) {
            titleView2.a();
        }
        b(this.o0);
        h();
        ClearAbleEditText clearAbleEditText = (ClearAbleEditText) a(R.id.et_account);
        if (clearAbleEditText != null) {
            clearAbleEditText.addTextChangedListener(this.p0);
        }
        ClearAbleEditText clearAbleEditText2 = (ClearAbleEditText) a(R.id.et_validate);
        if (clearAbleEditText2 != null) {
            clearAbleEditText2.addTextChangedListener(this.p0);
        }
        int i2 = this.o0;
        if (i2 == 3) {
            UserInfo2 userInfo2 = getUserInfo2();
            TextView textView = (TextView) a(R.id.ivTitle);
            if (textView != null) {
                textView.setText("解除绑定");
            }
            ClearAbleEditText clearAbleEditText3 = (ClearAbleEditText) a(R.id.et_account);
            if (clearAbleEditText3 != null) {
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                clearAbleEditText3.setText(userInfo2.getBind_mobile());
            }
            ClearAbleEditText clearAbleEditText4 = (ClearAbleEditText) a(R.id.et_account);
            if (clearAbleEditText4 != null) {
                clearAbleEditText4.setTextColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_text_gray));
            }
            ClearAbleEditText clearAbleEditText5 = (ClearAbleEditText) a(R.id.et_account);
            if (clearAbleEditText5 != null) {
                clearAbleEditText5.setEnabled(false);
            }
        } else if (i2 == 4) {
            TextView textView2 = (TextView) a(R.id.ivTitle);
            if (textView2 != null) {
                textView2.setText("绑定手机号");
            }
            RelativeLayout relativeLayout = (RelativeLayout) a(R.id.rlVerificationCode);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            TextView tvTips = (TextView) a(R.id.tvTips);
            Intrinsics.checkExpressionValueIsNotNull(tvTips, "tvTips");
            tvTips.setText("手机号注册，可防止账号/资金等丢失，方便找回");
        }
        this.s0 = new Handler(new c());
        com.niming.weipa.utils.i.a((TextView) a(R.id.tv_get_code), 0L, new d(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tv_login), 0L, new e(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(R.id.ivVerificationCode), 0L, new f(), 1, null);
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.s0;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
        }
        handler.removeMessages(1);
    }

    private final void b(int i2) {
        TextView textView;
        if (i2 == 1) {
            TextView textView2 = (TextView) a(R.id.tv_login);
            if (textView2 != null) {
                textView2.setText("手机号码登录");
            }
        } else if (i2 == 2) {
            TextView textView3 = (TextView) a(R.id.tv_login);
            if (textView3 != null) {
                textView3.setText("绑定手机号码");
            }
        } else if (i2 == 3) {
            TextView textView4 = (TextView) a(R.id.tv_login);
            if (textView4 != null) {
                textView4.setText("解除绑定");
            }
        } else if (i2 == 4 && (textView = (TextView) a(R.id.tv_login)) != null) {
            textView.setText("绑定手机号码");
        }
    }

    @NotNull
    public final Handler c() {
        Handler handler = this.s0;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
        }
        return handler;
    }

    @NotNull
    public final TextWatcher d() {
        return this.p0;
    }

    public final void g() {
        ClearAbleEditText clearAbleEditText = (ClearAbleEditText) a(R.id.et_account);
        Editable editable = null;
        String valueOf = String.valueOf(clearAbleEditText != null ? clearAbleEditText.getText() : null);
        if (TextUtils.isEmpty(valueOf)) {
            ToastUtils.c("请填写手机号码", new Object[0]);
        } else if (!p0.h(valueOf)) {
            ToastUtils.c("请输入正确的手机号", new Object[0]);
        } else if (this.o0 != 4) {
            com.niming.weipa.e.c.b().n(valueOf, new l().setLoadingListener(this, "请求验证码"));
        } else if (TextUtils.isEmpty(valueOf)) {
            ToastUtils.c("请填写手机号码", new Object[0]);
        } else {
            ClearAbleEditText clearAbleEditText2 = (ClearAbleEditText) a(R.id.etVerificationCode);
            if (clearAbleEditText2 != null) {
                editable = clearAbleEditText2.getText();
            }
            String valueOf2 = String.valueOf(editable);
            if (valueOf2.length() == 0) {
                ToastUtils.c("请填写图像验证码呢", new Object[0]);
            } else {
                com.niming.weipa.e.c.b().e(valueOf, valueOf2, new k());
            }
        }
    }

    public final void a(@NotNull TextWatcher textWatcher) {
        Intrinsics.checkParameterIsNotNull(textWatcher, "<set-?>");
        this.p0 = textWatcher;
    }

    public final void a(@NotNull Handler handler) {
        Intrinsics.checkParameterIsNotNull(handler, "<set-?>");
        this.s0 = handler;
    }
}
