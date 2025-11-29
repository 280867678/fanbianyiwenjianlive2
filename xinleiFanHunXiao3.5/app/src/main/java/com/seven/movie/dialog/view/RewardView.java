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
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.community.bean.Rewardp;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.bean.RewardConfigp;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.dialog.C4417R;
import io.reactivex.ObservableTransformer;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0005H\u0014J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\u0006\u0010\u0017\u001a\u00020\u0013J\u0016\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m104d2 = {"Lcom/seven/movie/dialog/view/RewardView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "userId", "", "cmtPostsId", "rewardListener", "Lcom/seven/movie/commonservice/community/listener/RewardListener;", "(Landroid/content/Context;IILcom/seven/movie/commonservice/community/listener/RewardListener;)V", "(Landroid/content/Context;)V", "communityService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "defualtMaxValue", "loadingNetDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "maxValue", "getImplLayoutId", "init", "", "initDialog", "initListener", "requestReward", "showVipDialog", "userReward", "money", "rewardp", "Lcom/seven/movie/commonservice/community/bean/Rewardp;", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class RewardView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private int cmtPostsId;
    private CommunityModelService communityService;
    private final int defualtMaxValue;
    private LoadingDialog loadingNetDialog;
    private int maxValue;
    private RewardListener rewardListener;
    private int userId;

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
    public RewardView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.defualtMaxValue = 500000;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RewardView(@NotNull Context context, int i, int i2, @NotNull RewardListener rewardListener) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rewardListener, "rewardListener");
        this.userId = i;
        this.cmtPostsId = i2;
        this.rewardListener = rewardListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_reward;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
        RewardConfigp rewardConfigVo = channelInfo.getRewardConfigVo();
        this.maxValue = (rewardConfigVo != null ? rewardConfigVo.getSingleUpperLimit() : this.defualtMaxValue) / 100;
        initListener();
        initDialog();
        setKeyboardUp(false);
    }

    private final void initListener() {
        ((EditText) _$_findCachedViewById(C4417R.C4422id.tvInput)).addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.dialog.view.RewardView$initListener$1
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
                    i = RewardView.this.maxValue;
                    if (realMoney > i) {
                        i2 = RewardView.this.maxValue;
                        ((EditText) RewardView.this._$_findCachedViewById(C4417R.C4422id.tvInput)).setText(String.valueOf(i2));
                        i3 = RewardView.this.maxValue;
                        ((EditText) RewardView.this._$_findCachedViewById(C4417R.C4422id.tvInput)).setSelection(String.valueOf(i3).length());
                    }
                }
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.tvRight)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.RewardView$initListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardView.this.requestReward();
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.tvLeft)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.RewardView$initListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardView.this.dismiss();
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
        EditText tvInput2 = (EditText) _$_findCachedViewById(C4417R.C4422id.tvInput);
        Intrinsics.checkNotNullExpressionValue(tvInput2, "tvInput");
        int realMoney = MoneyUtils.getRealMoney(tvInput2.getText().toString()) * 100;
        if (realMoney == 0) {
            ToastUtils.showShort("打赏金额不能为0");
            return;
        }
        Rewardp rewardp = new Rewardp();
        int i = this.cmtPostsId;
        if (i != 0) {
            rewardp.setCmtPostsId(Integer.valueOf(i));
        }
        rewardp.setUserId(this.userId);
        rewardp.setOrderAmount(realMoney);
        EditText tvCommentInput = (EditText) _$_findCachedViewById(C4417R.C4422id.tvCommentInput);
        Intrinsics.checkNotNullExpressionValue(tvCommentInput, "tvCommentInput");
        rewardp.setContent(tvCommentInput.getText().toString());
        if (this.communityService == null) {
            this.communityService = (CommunityModelService) ARouterUtils.convertServiceForUri(RouterHub.CommunityComponent.COMMUNITY_MODEL_SERVICE);
        }
        userReward(realMoney, rewardp);
    }

    public final void userReward(int i, @NotNull Rewardp rewardp) {
        Intrinsics.checkNotNullParameter(rewardp, "rewardp");
        LoadingDialog loadingDialog = this.loadingNetDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        CommunityModelService communityModelService = this.communityService;
        if (communityModelService != null) {
            ObservableTransformer<BaseRep<String>, BaseRep<String>> composeNoLoading = Transformer.getInstance().composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance().composeNoLoading()");
            communityModelService.userReward(composeNoLoading, new RewardView$userReward$1(this, i), rewardp);
        }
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
            jumpDialog6.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.RewardView$showVipDialog$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StartActivityUtils.promotionWalletBuy();
                    ((JumpDialog) Ref.ObjectRef.this.element).dismiss();
                }
            });
        }
    }
}
