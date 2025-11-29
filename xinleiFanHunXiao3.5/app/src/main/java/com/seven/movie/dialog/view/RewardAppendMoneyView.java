package com.seven.movie.dialog.view;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.common.use.util.ToastUtils;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.integration.AppManager;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.RewardAppendMoviep;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.dialog.C4417R;
import io.reactivex.ObservableTransformer;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u0015\u001a\u00020\u0005H\u0014J\b\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0014J\u0006\u0010\u001d\u001a\u00020\u0017R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m104d2 = {"Lcom/seven/movie/dialog/view/RewardAppendMoneyView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "id", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "communityService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityService$delegate", "Lkotlin/Lazy;", "loadingNetDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "maxValue", "minValue", "postId", "rewardListener", "Lcom/seven/movie/commonservice/community/listener/RewardListener;", "getImplLayoutId", "init", "", "initDialog", "initListener", "requestReward", "setRewardListener", "mRewardListener", "showVipDialog", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class RewardAppendMoneyView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private final Lazy communityService$delegate;
    private LoadingDialog loadingNetDialog;
    private int maxValue;
    private int minValue;
    private int postId;
    private RewardListener rewardListener;

    private final CommunityModelService getCommunityService() {
        return (CommunityModelService) this.communityService$delegate.getValue();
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
    public RewardAppendMoneyView(@NotNull Context context) {
        super(context);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(context, "context");
        this.maxValue = 6;
        this.minValue = 2;
        lazy = LazyKt__LazyJVMKt.lazy(RewardAppendMoneyView$communityService$2.INSTANCE);
        this.communityService$delegate = lazy;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RewardAppendMoneyView(@NotNull Context context, int i) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.postId = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_reward_append_money;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initListener();
        initDialog();
        int i = 0;
        setKeyboardUp(false);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        this.minValue = sessionBrand != null ? sessionBrand.getAskVideoMinPrice() : 0;
        if (sessionBrand != null) {
            i = sessionBrand.getAskVideoMaxPrice();
        }
        this.maxValue = i;
        EditText tvInput = (EditText) _$_findCachedViewById(C4417R.C4422id.tvInput);
        Intrinsics.checkNotNullExpressionValue(tvInput, "tvInput");
        tvInput.setHint("请输入追加金额 (" + this.minValue + '-' + this.maxValue + "元)");
    }

    private final void initListener() {
        ((EditText) _$_findCachedViewById(C4417R.C4422id.tvInput)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.dialog.view.RewardAppendMoneyView$initListener$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                int i;
                int i2;
                int i3;
                if (!TextUtils.isEmpty(editable)) {
                    int realMoney = MoneyUtils.getRealMoney(String.valueOf(editable));
                    i = RewardAppendMoneyView.this.maxValue;
                    if (realMoney > i) {
                        i2 = RewardAppendMoneyView.this.maxValue;
                        ((EditText) RewardAppendMoneyView.this._$_findCachedViewById(C4417R.C4422id.tvInput)).setText(String.valueOf(i2));
                        i3 = RewardAppendMoneyView.this.maxValue;
                        ((EditText) RewardAppendMoneyView.this._$_findCachedViewById(C4417R.C4422id.tvInput)).setSelection(String.valueOf(i3).length());
                    }
                }
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.tvRight)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.RewardAppendMoneyView$initListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardAppendMoneyView.this.requestReward();
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.tvLeft)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.RewardAppendMoneyView$initListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardAppendMoneyView.this.dismiss();
            }
        });
    }

    private final void initDialog() {
        this.loadingNetDialog = new LoadingDialog(getContext(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestReward() {
        EditText tvInput = (EditText) _$_findCachedViewById(C4417R.C4422id.tvInput);
        Intrinsics.checkNotNullExpressionValue(tvInput, "tvInput");
        if (tvInput.getText().toString().length() == 0) {
            ToastUtils.showShort("请输入打赏金额");
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        EditText tvInput2 = (EditText) _$_findCachedViewById(C4417R.C4422id.tvInput);
        Intrinsics.checkNotNullExpressionValue(tvInput2, "tvInput");
        intRef.element = MoneyUtils.getRealMoney(tvInput2.getText().toString()) * 100;
        if (intRef.element == 0) {
            ToastUtils.showShort("打赏金额不能为0");
            return;
        }
        RewardAppendMoviep rewardAppendMoviep = new RewardAppendMoviep();
        rewardAppendMoviep.setBounty(Integer.valueOf(intRef.element));
        rewardAppendMoviep.setId(Integer.valueOf(this.postId));
        LoadingDialog loadingDialog = this.loadingNetDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        CommunityModelService communityService = getCommunityService();
        ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNoLoading = Transformer.getInstance().composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance().composeNoLoading()");
        communityService.payAskVideo(composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.dialog.view.RewardAppendMoneyView$requestReward$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable Integer num) {
                RewardListener rewardListener;
                LoadingDialog loadingDialog2;
                rewardListener = RewardAppendMoneyView.this.rewardListener;
                if (rewardListener != null) {
                    rewardListener.rewardSuccess(intRef.element);
                }
                EventBus.getDefault().post(true, EventBusHub.REFRESH_BALANCE);
                loadingDialog2 = RewardAppendMoneyView.this.loadingNetDialog;
                if (loadingDialog2 != null) {
                    loadingDialog2.hiddenDialog();
                }
                ToastUtils.showShort("打赏成功");
                RewardAppendMoneyView.this.dismiss();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                RewardListener rewardListener;
                LoadingDialog loadingDialog2;
                rewardListener = RewardAppendMoneyView.this.rewardListener;
                if (rewardListener != null) {
                    rewardListener.rewardFailed(str != null ? str : "");
                }
                loadingDialog2 = RewardAppendMoneyView.this.loadingNetDialog;
                if (loadingDialog2 != null) {
                    loadingDialog2.hiddenDialog();
                }
                if (str == null) {
                    str = "";
                }
                if (Intrinsics.areEqual(ResultCode.REWARD_NO_BALANCE, str)) {
                    RewardAppendMoneyView.this.dismiss();
                    RewardAppendMoneyView.this.showVipDialog();
                }
            }
        }, rewardAppendMoviep);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showVipDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        objectRef.element = topActivity != null ? new JumpDialog(topActivity) : 0;
        JumpDialog jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            jumpDialog.setTtitle("余额不足");
        }
        JumpDialog jumpDialog2 = (JumpDialog) objectRef.element;
        if (jumpDialog2 != null) {
            jumpDialog2.setContent("余额不足，请先充值后回来打赏！");
        }
        JumpDialog jumpDialog3 = (JumpDialog) objectRef.element;
        if (jumpDialog3 != null) {
            jumpDialog3.setRightText("去充值");
        }
        JumpDialog jumpDialog4 = (JumpDialog) objectRef.element;
        if (jumpDialog4 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            jumpDialog4.setLeftText(context.getResources().getString(C4053R.string.cancel));
        }
        JumpDialog jumpDialog5 = (JumpDialog) objectRef.element;
        if (jumpDialog5 != null) {
            jumpDialog5.show();
        }
        JumpDialog jumpDialog6 = (JumpDialog) objectRef.element;
        if (jumpDialog6 != null) {
            jumpDialog6.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.RewardAppendMoneyView$showVipDialog$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StartActivityUtils.promotionWalletBuy();
                    ((JumpDialog) Ref.ObjectRef.this.element).dismiss();
                }
            });
        }
    }

    public final void setRewardListener(@NotNull RewardListener mRewardListener) {
        Intrinsics.checkNotNullParameter(mRewardListener, "mRewardListener");
        this.rewardListener = mRewardListener;
    }
}
