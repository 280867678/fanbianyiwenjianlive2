package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.util.TimerHandler;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.user.bean.PhoneCheckq;
import com.seven.movie.commonservice.user.bean.SendCodeq;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\"\u001a\u00020\u0005H\u0014J\b\u0010#\u001a\u00020$H\u0014J\u0006\u0010%\u001a\u00020$J\u0006\u0010&\u001a\u00020$J\u0006\u0010'\u001a\u00020$J\u0006\u0010(\u001a\u00020$J\b\u0010)\u001a\u00020$H\u0016J\u0006\u0010 \u001a\u00020$J\u0006\u0010*\u001a\u00020$J\u0006\u0010+\u001a\u00020$J\u0006\u0010,\u001a\u00020$J\u000e\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020\tJ\u000e\u0010/\u001a\u00020$2\u0006\u0010.\u001a\u00020\tJ\u0006\u00100\u001a\u00020$R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/seven/movie/dialog/view/ResetIdentifyCardView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "type", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "logoutType", "", "mLoadingDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "mNetModelService", "Lcom/seven/movie/commonservice/net/service/NetModelService;", "getMNetModelService", "()Lcom/seven/movie/commonservice/net/service/NetModelService;", "mNetModelService$delegate", "Lkotlin/Lazy;", "mUserModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getMUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "mUserModelService$delegate", "onSuccessOnClickListener", "Landroid/view/View$OnClickListener;", "getOnSuccessOnClickListener", "()Landroid/view/View$OnClickListener;", "setOnSuccessOnClickListener", "(Landroid/view/View$OnClickListener;)V", "onVerificationOnClickListener", "getOnVerificationOnClickListener", "setOnVerificationOnClickListener", "oneMinuteTimerHandler", "Lcom/common/use/util/TimerHandler;", "getImplLayoutId", "init", "", "initTitle", "initView", "insistLogout", "logoutPhone", "onDestroy", "phoneCaptchaSend", "resetIdentifyCard", "rightTextClick", "setRightBtnEnable", "enable", "setRightTextEnable", "startTimer", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ResetIdentifyCardView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private boolean logoutType;
    private LoadingDialog mLoadingDialog;
    private final Lazy mNetModelService$delegate;
    private final Lazy mUserModelService$delegate;
    @Nullable
    private OnClickListener onSuccessOnClickListener;
    @Nullable
    private OnClickListener onVerificationOnClickListener;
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public ResetIdentifyCardView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        this.type = 9;
        this.mUserModelService$delegate = LazyKt.lazy(ResetIdentifyCardView$mUserModelService$2.INSTANCE);
        this.mNetModelService$delegate = LazyKt.lazy(ResetIdentifyCardView$mNetModelService$2.INSTANCE);
    }

    @Nullable
    public final OnClickListener getOnSuccessOnClickListener() {
        return this.onSuccessOnClickListener;
    }

    public final void setOnSuccessOnClickListener(@Nullable OnClickListener onClickListener) {
        this.onSuccessOnClickListener = onClickListener;
    }

    @Nullable
    public final OnClickListener getOnVerificationOnClickListener() {
        return this.onVerificationOnClickListener;
    }

    public final void setOnVerificationOnClickListener(@Nullable OnClickListener onClickListener) {
        this.onVerificationOnClickListener = onClickListener;
    }

    public ResetIdentifyCardView(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this(context);
        this.type = i;
    }

    protected int getImplLayoutId() {
        return R.layout.m_reset_identify_card_view;
    }

    protected void init() {
        super.init();
        initTitle();
        oneMinuteTimerHandler();
        initView();
    }

    public final void initView() {
        this.mLoadingDialog = new LoadingDialog(getContext());
        ((TextView) _$_findCachedViewById(R.id.tv_verification_code)).setOnClickListener(new ResetIdentifyCardView$initView$1(this));
        ((ImageView) _$_findCachedViewById(R.id.iv_clear)).setOnClickListener(new ResetIdentifyCardView$initView$2(this));
        ((TextView) _$_findCachedViewById(R.id.tv_left)).setOnClickListener(new ResetIdentifyCardView$initView$3(this));
        ((TextView) _$_findCachedViewById(R.id.tv_right)).setOnClickListener(new ResetIdentifyCardView$initView$4(this));
        ((EditText) _$_findCachedViewById(R.id.edt_verification_code)).addTextChangedListener(new ResetIdentifyCardView$initView$5(this));
    }

    public final void initTitle() {
        int i = this.type;
        if (i == 8) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_title");
            textView.setText("重置身份卡");
            textView = (TextView) _$_findCachedViewById(R.id.tv_tips);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_tips");
            textView.setText("重置完成后，旧卡作废，请重新保存新卡");
            textView = (TextView) _$_findCachedViewById(R.id.tv_right);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_right");
            textView.setText("重置");
        } else if (i == 9) {
            insistLogout();
        }
    }

    public final void setRightTextEnable(boolean z) {
        ((TextView) _$_findCachedViewById(R.id.tv_verification_code)).setTextColor(ContextCompat.getColor(getContext(), z ? R.color.color_theme1 : R.color.text_99));
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_verification_code);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_verification_code");
        textView.setEnabled(z);
    }

    public final void setRightBtnEnable(boolean z) {
        ((TextView) _$_findCachedViewById(R.id.tv_right)).setBackgroundResource(z ? R.drawable.btn_white_nomal : R.drawable.btn_white_enable_nomal);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_right);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_right");
        textView.setEnabled(z);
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
            if (this.logoutType) {
                logoutPhone();
                return;
            }
            this.logoutType = true;
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_title");
            textView.setText("注销手机号");
            textView = (TextView) _$_findCachedViewById(R.id.tv_tips);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_tips");
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            textView.setText(context.getResources().getText(R.string.logout_mobile_tips));
            textView = (TextView) _$_findCachedViewById(R.id.tv_right);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_right");
            textView.setText("提交");
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_verification_code);
            Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_verification_code");
            linearLayout.setVisibility(0);
            textView = (TextView) _$_findCachedViewById(R.id.tv_logout_tips);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_logout_tips");
            textView.setVisibility(8);
            setRightBtnEnable(false);
        }
    }

    public final void insistLogout() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_logout_tips);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_logout_tips");
        textView.setVisibility(0);
        textView = (TextView) _$_findCachedViewById(R.id.tv_tips);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_tips");
        textView.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_verification_code);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_verification_code");
        linearLayout.setVisibility(8);
        textView = (TextView) _$_findCachedViewById(R.id.tv_right);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_right");
        textView.setText("坚持注销");
        setRightBtnEnable(true);
    }

    public final void oneMinuteTimerHandler() {
        this.oneMinuteTimerHandler = new TimerHandler(60, 1000);
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.setExecTimerListener(new ResetIdentifyCardView$oneMinuteTimerHandler$1(this));
        }
    }

    public final void phoneCaptchaSend() {
        LoadingDialog loadingDialog = this.mLoadingDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        SendCodeq sendCodeq = new SendCodeq();
        String str = null;
        sendCodeq.setAccount(sessionUser != null ? sessionUser.getCellphone() : null);
        if (sessionUser != null) {
            str = sessionUser.getCountryCode();
        }
        sendCodeq.setCountry(str);
        sendCodeq.setType(this.type);
        getMUserModelService().phoneCaptchaSend(Transformer.getInstance().composeNoLoading(), new ResetIdentifyCardView$phoneCaptchaSend$1(this), sendCodeq);
    }

    public final void resetIdentifyCard() {
        LoadingDialog loadingDialog = this.mLoadingDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        PhoneCheckq phoneCheckq = new PhoneCheckq();
        String str = null;
        phoneCheckq.setAccount(sessionUser != null ? sessionUser.getCellphone() : null);
        phoneCheckq.setCountry(sessionUser != null ? sessionUser.getCountryCode() : null);
        if (sessionUser != null) {
            str = sessionUser.getInvitationCode();
        }
        phoneCheckq.setCode(str);
        EditText editText = (EditText) _$_findCachedViewById(R.id.edt_verification_code);
        Intrinsics.checkNotNullExpressionValue(editText, "edt_verification_code");
        phoneCheckq.setCaptcha(editText.getText().toString());
        getMUserModelService().resetIdentifyCard(Transformer.getInstance().composeNoLoading(), new ResetIdentifyCardView$resetIdentifyCard$1(this), phoneCheckq);
    }

    public final void logoutPhone() {
        LoadingDialog loadingDialog = this.mLoadingDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        PhoneCheckq phoneCheckq = new PhoneCheckq();
        String str = null;
        phoneCheckq.setAccount(sessionUser != null ? sessionUser.getCellphone() : null);
        phoneCheckq.setCountry(sessionUser != null ? sessionUser.getCountryCode() : null);
        if (sessionUser != null) {
            str = sessionUser.getInvitationCode();
        }
        phoneCheckq.setCode(str);
        EditText editText = (EditText) _$_findCachedViewById(R.id.edt_verification_code);
        Intrinsics.checkNotNullExpressionValue(editText, "edt_verification_code");
        phoneCheckq.setCaptcha(editText.getText().toString());
        getMUserModelService().logoutPhone(Transformer.getInstance().composeNoLoading(), new ResetIdentifyCardView$logoutPhone$1(this), phoneCheckq);
    }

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
