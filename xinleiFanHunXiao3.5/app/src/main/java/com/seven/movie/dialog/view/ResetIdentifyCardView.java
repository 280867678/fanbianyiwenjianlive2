package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.util.TimerHandler;
import com.common.use.util.ToastUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.user.bean.PhoneCheckq;
import com.seven.movie.commonservice.user.bean.SendCodeq;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\"\u001a\u00020\u0005H\u0014J\b\u0010#\u001a\u00020$H\u0014J\u0006\u0010%\u001a\u00020$J\u0006\u0010&\u001a\u00020$J\u0006\u0010'\u001a\u00020$J\u0006\u0010(\u001a\u00020$J\b\u0010)\u001a\u00020$H\u0016J\u0006\u0010 \u001a\u00020$J\u0006\u0010*\u001a\u00020$J\u0006\u0010+\u001a\u00020$J\u0006\u0010,\u001a\u00020$J\u000e\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020\tJ\u000e\u0010/\u001a\u00020$2\u0006\u0010.\u001a\u00020\tJ\u0006\u00100\u001a\u00020$R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, m104d2 = {"Lcom/seven/movie/dialog/view/ResetIdentifyCardView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "type", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "logoutType", "", "mLoadingDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "mNetModelService", "Lcom/seven/movie/commonservice/net/service/NetModelService;", "getMNetModelService", "()Lcom/seven/movie/commonservice/net/service/NetModelService;", "mNetModelService$delegate", "Lkotlin/Lazy;", "mUserModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getMUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "mUserModelService$delegate", "onSuccessOnClickListener", "Landroid/view/View$OnClickListener;", "getOnSuccessOnClickListener", "()Landroid/view/View$OnClickListener;", "setOnSuccessOnClickListener", "(Landroid/view/View$OnClickListener;)V", "onVerificationOnClickListener", "getOnVerificationOnClickListener", "setOnVerificationOnClickListener", "oneMinuteTimerHandler", "Lcom/common/use/util/TimerHandler;", "getImplLayoutId", "init", "", "initTitle", "initView", "insistLogout", "logoutPhone", "onDestroy", "phoneCaptchaSend", "resetIdentifyCard", "rightTextClick", "setRightBtnEnable", "enable", "setRightTextEnable", "startTimer", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class ResetIdentifyCardView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private boolean logoutType;
    private LoadingDialog mLoadingDialog;
    private final Lazy mNetModelService$delegate;
    private final Lazy mUserModelService$delegate;
    @Nullable
    private View.OnClickListener onSuccessOnClickListener;
    @Nullable
    private View.OnClickListener onVerificationOnClickListener;
    private TimerHandler oneMinuteTimerHandler;
    private int type;

    private final NetModelService getMNetModelService() {
        return (NetModelService) this.mNetModelService$delegate.getValue();
    }

    private final UserModelService getMUserModelService() {
        return (UserModelService) this.mUserModelService$delegate.getValue();
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResetIdentifyCardView(@NotNull Context context) {
        super(context);
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.type = 9;
        lazy = LazyKt__LazyJVMKt.lazy(ResetIdentifyCardView$mUserModelService$2.INSTANCE);
        this.mUserModelService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(ResetIdentifyCardView$mNetModelService$2.INSTANCE);
        this.mNetModelService$delegate = lazy2;
    }

    @Nullable
    public final View.OnClickListener getOnSuccessOnClickListener() {
        return this.onSuccessOnClickListener;
    }

    public final void setOnSuccessOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.onSuccessOnClickListener = onClickListener;
    }

    @Nullable
    public final View.OnClickListener getOnVerificationOnClickListener() {
        return this.onVerificationOnClickListener;
    }

    public final void setOnVerificationOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.onVerificationOnClickListener = onClickListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResetIdentifyCardView(@NotNull Context context, int i) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.type = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_reset_identify_card_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initTitle();
        oneMinuteTimerHandler();
        initView();
    }

    public final void initView() {
        this.mLoadingDialog = new LoadingDialog(getContext());
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_verification_code)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.ResetIdentifyCardView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ResetIdentifyCardView.this.phoneCaptchaSend();
            }
        });
        ((ImageView) _$_findCachedViewById(C4417R.C4422id.iv_clear)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.ResetIdentifyCardView$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((EditText) ResetIdentifyCardView.this._$_findCachedViewById(C4417R.C4422id.edt_verification_code)).setText("");
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_left)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.ResetIdentifyCardView$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ResetIdentifyCardView.this.dismiss();
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_right)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.ResetIdentifyCardView$initView$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ResetIdentifyCardView.this.rightTextClick();
            }
        });
        ((EditText) _$_findCachedViewById(C4417R.C4422id.edt_verification_code)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.dialog.view.ResetIdentifyCardView$initView$5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    boolean z = true;
                    int i = 0;
                    ResetIdentifyCardView.this.setRightBtnEnable(editable.length() > 0);
                    ImageView iv_clear = (ImageView) ResetIdentifyCardView.this._$_findCachedViewById(C4417R.C4422id.iv_clear);
                    Intrinsics.checkNotNullExpressionValue(iv_clear, "iv_clear");
                    if (editable.length() <= 0) {
                        z = false;
                    }
                    if (!z) {
                        i = 8;
                    }
                    iv_clear.setVisibility(i);
                }
            }
        });
    }

    public final void initTitle() {
        int i = this.type;
        if (i == 8) {
            TextView tv_title = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_title);
            Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
            tv_title.setText("重置身份卡");
            TextView tv_tips = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_tips);
            Intrinsics.checkNotNullExpressionValue(tv_tips, "tv_tips");
            tv_tips.setText("重置完成后，旧卡作废，请重新保存新卡");
            TextView tv_right = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_right);
            Intrinsics.checkNotNullExpressionValue(tv_right, "tv_right");
            tv_right.setText("重置");
        } else if (i == 9) {
            insistLogout();
        }
    }

    public final void setRightTextEnable(boolean z) {
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_verification_code)).setTextColor(ContextCompat.getColor(getContext(), z ? C4417R.C4420color.color_theme1 : C4417R.C4420color.text_99));
        TextView tv_verification_code = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_verification_code);
        Intrinsics.checkNotNullExpressionValue(tv_verification_code, "tv_verification_code");
        tv_verification_code.setEnabled(z);
    }

    public final void setRightBtnEnable(boolean z) {
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_right)).setBackgroundResource(z ? C4417R.C4421drawable.btn_white_nomal : C4417R.C4421drawable.btn_white_enable_nomal);
        TextView tv_right = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_right);
        Intrinsics.checkNotNullExpressionValue(tv_right, "tv_right");
        tv_right.setEnabled(z);
    }

    public final void startTimer() {
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.startTime();
        }
    }

    public final void rightTextClick() {
        int i = this.type;
        if (i == 8) {
            resetIdentifyCard();
        } else if (i == 9) {
            if (!this.logoutType) {
                this.logoutType = true;
                TextView tv_title = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_title);
                Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
                tv_title.setText("注销手机号");
                TextView tv_tips = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_tips);
                Intrinsics.checkNotNullExpressionValue(tv_tips, "tv_tips");
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                tv_tips.setText(context.getResources().getText(C4417R.string.logout_mobile_tips));
                TextView tv_right = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_right);
                Intrinsics.checkNotNullExpressionValue(tv_right, "tv_right");
                tv_right.setText("提交");
                LinearLayout ll_verification_code = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_verification_code);
                Intrinsics.checkNotNullExpressionValue(ll_verification_code, "ll_verification_code");
                ll_verification_code.setVisibility(0);
                TextView tv_logout_tips = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_logout_tips);
                Intrinsics.checkNotNullExpressionValue(tv_logout_tips, "tv_logout_tips");
                tv_logout_tips.setVisibility(8);
                setRightBtnEnable(false);
                return;
            }
            logoutPhone();
        }
    }

    public final void insistLogout() {
        TextView tv_logout_tips = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_logout_tips);
        Intrinsics.checkNotNullExpressionValue(tv_logout_tips, "tv_logout_tips");
        tv_logout_tips.setVisibility(0);
        TextView tv_tips = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_tips);
        Intrinsics.checkNotNullExpressionValue(tv_tips, "tv_tips");
        tv_tips.setVisibility(8);
        LinearLayout ll_verification_code = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.ll_verification_code);
        Intrinsics.checkNotNullExpressionValue(ll_verification_code, "ll_verification_code");
        ll_verification_code.setVisibility(8);
        TextView tv_right = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_right);
        Intrinsics.checkNotNullExpressionValue(tv_right, "tv_right");
        tv_right.setText("坚持注销");
        setRightBtnEnable(true);
    }

    public final void oneMinuteTimerHandler() {
        this.oneMinuteTimerHandler = new TimerHandler(60, 1000L);
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.dialog.view.ResetIdentifyCardView$oneMinuteTimerHandler$1
                @Override // com.common.use.util.TimerHandler.ExecTimerListener
                public void execInterval(int i) {
                    TextView tv_verification_code = (TextView) ResetIdentifyCardView.this._$_findCachedViewById(C4417R.C4422id.tv_verification_code);
                    Intrinsics.checkNotNullExpressionValue(tv_verification_code, "tv_verification_code");
                    StringBuilder sb = new StringBuilder();
                    sb.append(60 - i);
                    sb.append((char) 31186);
                    tv_verification_code.setText(sb.toString());
                    ResetIdentifyCardView.this.setRightTextEnable(false);
                }

                @Override // com.common.use.util.TimerHandler.ExecTimerListener
                public void autoFinish() {
                    TextView tv_verification_code = (TextView) ResetIdentifyCardView.this._$_findCachedViewById(C4417R.C4422id.tv_verification_code);
                    Intrinsics.checkNotNullExpressionValue(tv_verification_code, "tv_verification_code");
                    tv_verification_code.setText("重新发送");
                    ResetIdentifyCardView.this.setRightTextEnable(true);
                }
            });
        }
    }

    public final void phoneCaptchaSend() {
        LoadingDialog loadingDialog = this.mLoadingDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        SendCodeq sendCodeq = new SendCodeq();
        String str = null;
        sendCodeq.setAccount(sessionUser != null ? sessionUser.getCellphone() : null);
        if (sessionUser != null) {
            str = sessionUser.getCountryCode();
        }
        sendCodeq.setCountry(str);
        sendCodeq.setType(this.type);
        getMUserModelService().phoneCaptchaSend(Transformer.getInstance().composeNoLoading(), new NetModelCallback<Double>() { // from class: com.seven.movie.dialog.view.ResetIdentifyCardView$phoneCaptchaSend$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            public void onSuccess(@Nullable Double d) {
                TimerHandler timerHandler;
                LoadingDialog loadingDialog2;
                ToastUtils.showShort("验证码发送成功");
                timerHandler = ResetIdentifyCardView.this.oneMinuteTimerHandler;
                if (timerHandler != null) {
                    timerHandler.startTime();
                }
                loadingDialog2 = ResetIdentifyCardView.this.mLoadingDialog;
                if (loadingDialog2 != null) {
                    loadingDialog2.hiddenDialog();
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str2) {
                LoadingDialog loadingDialog2;
                loadingDialog2 = ResetIdentifyCardView.this.mLoadingDialog;
                if (loadingDialog2 != null) {
                    loadingDialog2.hiddenDialog();
                }
            }
        }, sendCodeq);
    }

    public final void resetIdentifyCard() {
        LoadingDialog loadingDialog = this.mLoadingDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        PhoneCheckq phoneCheckq = new PhoneCheckq();
        String str = null;
        phoneCheckq.setAccount(sessionUser != null ? sessionUser.getCellphone() : null);
        phoneCheckq.setCountry(sessionUser != null ? sessionUser.getCountryCode() : null);
        if (sessionUser != null) {
            str = sessionUser.getInvitationCode();
        }
        phoneCheckq.setCode(str);
        EditText edt_verification_code = (EditText) _$_findCachedViewById(C4417R.C4422id.edt_verification_code);
        Intrinsics.checkNotNullExpressionValue(edt_verification_code, "edt_verification_code");
        phoneCheckq.setCaptcha(edt_verification_code.getText().toString());
        getMUserModelService().resetIdentifyCard(Transformer.getInstance().composeNoLoading(), new NetModelCallback<Double>() { // from class: com.seven.movie.dialog.view.ResetIdentifyCardView$resetIdentifyCard$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            public void onSuccess(@Nullable Double d) {
                ToastUtils.showShort("重置成功");
                View.OnClickListener onVerificationOnClickListener = ResetIdentifyCardView.this.getOnVerificationOnClickListener();
                if (onVerificationOnClickListener != null) {
                    onVerificationOnClickListener.onClick(new View(ResetIdentifyCardView.this.getContext()));
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str2) {
                LoadingDialog loadingDialog2;
                loadingDialog2 = ResetIdentifyCardView.this.mLoadingDialog;
                if (loadingDialog2 != null) {
                    loadingDialog2.hiddenDialog();
                }
            }
        }, phoneCheckq);
    }

    public final void logoutPhone() {
        LoadingDialog loadingDialog = this.mLoadingDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        PhoneCheckq phoneCheckq = new PhoneCheckq();
        String str = null;
        phoneCheckq.setAccount(sessionUser != null ? sessionUser.getCellphone() : null);
        phoneCheckq.setCountry(sessionUser != null ? sessionUser.getCountryCode() : null);
        if (sessionUser != null) {
            str = sessionUser.getInvitationCode();
        }
        phoneCheckq.setCode(str);
        EditText edt_verification_code = (EditText) _$_findCachedViewById(C4417R.C4422id.edt_verification_code);
        Intrinsics.checkNotNullExpressionValue(edt_verification_code, "edt_verification_code");
        phoneCheckq.setCaptcha(edt_verification_code.getText().toString());
        getMUserModelService().logoutPhone(Transformer.getInstance().composeNoLoading(), new NetModelCallback<Double>() { // from class: com.seven.movie.dialog.view.ResetIdentifyCardView$logoutPhone$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            public void onSuccess(@Nullable Double d) {
                SessionManager.getDefault().clearToken();
                ToastUtils.showShort("注销手机号成功");
                View.OnClickListener onVerificationOnClickListener = ResetIdentifyCardView.this.getOnVerificationOnClickListener();
                if (onVerificationOnClickListener != null) {
                    onVerificationOnClickListener.onClick(new View(ResetIdentifyCardView.this.getContext()));
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str2) {
                LoadingDialog loadingDialog2;
                loadingDialog2 = ResetIdentifyCardView.this.mLoadingDialog;
                if (loadingDialog2 != null) {
                    loadingDialog2.hiddenDialog();
                }
            }
        }, phoneCheckq);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
        LoadingDialog loadingDialog = this.mLoadingDialog;
        if (loadingDialog != null) {
            loadingDialog.hiddenDialog();
        }
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
    }
}
