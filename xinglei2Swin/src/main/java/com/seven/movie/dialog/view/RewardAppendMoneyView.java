package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import com.common.use.util.ToastUtils;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.integration.AppManager;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonres.R$string;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.RewardAppendMoviep;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.dialog.R;
import io.reactivex.ObservableTransformer;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u0015\u001a\u00020\u0005H\u0014J\b\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0014J\u0006\u0010\u001d\u001a\u00020\u0017R\u001b\u0010\b\u001a\u00020\t8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/seven/movie/dialog/view/RewardAppendMoneyView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "id", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "communityService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityService$delegate", "Lkotlin/Lazy;", "loadingNetDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "maxValue", "minValue", "postId", "rewardListener", "Lcom/seven/movie/commonservice/community/listener/RewardListener;", "getImplLayoutId", "init", "", "initDialog", "initListener", "requestReward", "setRewardListener", "mRewardListener", "showVipDialog", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public RewardAppendMoneyView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        this.maxValue = 6;
        this.minValue = 2;
        this.communityService$delegate = LazyKt.lazy(RewardAppendMoneyView$communityService$2.INSTANCE);
    }

    public RewardAppendMoneyView(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this(context);
        this.postId = i;
    }

    protected int getImplLayoutId() {
        return R.layout.m_reward_append_money;
    }

    protected void init() {
        super.init();
        initListener();
        initDialog();
        int i = 0;
        setKeyboardUp(false);
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        this.minValue = sessionBrand != null ? sessionBrand.getAskVideoMinPrice() : 0;
        if (sessionBrand != null) {
            i = sessionBrand.getAskVideoMaxPrice();
        }
        this.maxValue = i;
        EditText editText = (EditText) _$_findCachedViewById(R.id.tvInput);
        Intrinsics.checkNotNullExpressionValue(editText, "tvInput");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("请输入追加金额 (");
        stringBuilder.append(this.minValue);
        stringBuilder.append('-');
        stringBuilder.append(this.maxValue);
        stringBuilder.append("元)");
        editText.setHint(stringBuilder.toString());
    }

    private final void initListener() {
        ((EditText) _$_findCachedViewById(R.id.tvInput)).addTextChangedListener(new RewardAppendMoneyView$initListener$1(this));
        ((RoundTextView) _$_findCachedViewById(R.id.tvRight)).setOnClickListener(new RewardAppendMoneyView$initListener$2(this));
        ((RoundTextView) _$_findCachedViewById(R.id.tvLeft)).setOnClickListener(new RewardAppendMoneyView$initListener$3(this));
    }

    private final void initDialog() {
        this.loadingNetDialog = new LoadingDialog(getContext(), 1);
    }

    private final void requestReward() {
        EditText editText = (EditText) _$_findCachedViewById(R.id.tvInput);
        String str = "tvInput";
        Intrinsics.checkNotNullExpressionValue(editText, str);
        if ((editText.getText().toString().length() == 0 ? 1 : null) != null) {
            ToastUtils.showShort("请输入打赏金额");
            return;
        }
        IntRef intRef = new IntRef();
        EditText editText2 = (EditText) _$_findCachedViewById(R.id.tvInput);
        Intrinsics.checkNotNullExpressionValue(editText2, str);
        intRef.element = MoneyUtils.getRealMoney(editText2.getText().toString()) * 100;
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
        ObservableTransformer composeNoLoading = Transformer.getInstance().composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance().composeNoLoading()");
        communityService.payAskVideo(composeNoLoading, new RewardAppendMoneyView$requestReward$1(this, intRef), rewardAppendMoviep);
    }

    public final void showVipDialog() {
        ObjectRef objectRef = new ObjectRef();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Context topActivity = appManager.getTopActivity();
        objectRef.element = topActivity != null ? new JumpDialog(topActivity) : null;
        JumpDialog jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            jumpDialog.setTtitle("余额不足");
        }
        jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            jumpDialog.setContent("余额不足，请先充值后回来打赏！");
        }
        jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            jumpDialog.setRightText("去充值");
        }
        jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            jumpDialog.setLeftText(context.getResources().getString(R$string.cancel));
        }
        jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            jumpDialog.show();
        }
        jumpDialog = (JumpDialog) objectRef.element;
        if (jumpDialog != null) {
            jumpDialog.onConfirmClickListener(new RewardAppendMoneyView$showVipDialog$1(objectRef));
        }
    }

    public final void setRewardListener(@NotNull RewardListener rewardListener) {
        Intrinsics.checkNotNullParameter(rewardListener, "mRewardListener");
        this.rewardListener = rewardListener;
    }
}
