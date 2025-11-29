package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import com.common.use.util.ToastUtils;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.integration.AppManager;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.R$string;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.RouterHub.CommunityComponent;
import com.seven.movie.commonservice.community.bean.Rewardp;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.bean.RewardConfigp;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.dialog.R;
import io.reactivex.ObservableTransformer;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0005H\u0014J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\u0006\u0010\u0017\u001a\u00020\u0013R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/seven/movie/dialog/view/RewardView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "userId", "", "cmtPostsId", "rewardListener", "Lcom/seven/movie/commonservice/community/listener/RewardListener;", "(Landroid/content/Context;IILcom/seven/movie/commonservice/community/listener/RewardListener;)V", "(Landroid/content/Context;)V", "communityService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "defualtMaxValue", "loadingNetDialog", "Lcom/seven/movie/commonres/widget/dialog/LoadingDialog;", "maxValue", "getImplLayoutId", "init", "", "initDialog", "initListener", "requestReward", "showVipDialog", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public RewardView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        this.defualtMaxValue = 500000;
    }

    public RewardView(@NotNull Context context, int i, int i2, @NotNull RewardListener rewardListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rewardListener, "rewardListener");
        this(context);
        this.userId = i;
        this.cmtPostsId = i2;
        this.rewardListener = rewardListener;
    }

    protected int getImplLayoutId() {
        return R.layout.m_reward;
    }

    protected void init() {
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
        ((EditText) _$_findCachedViewById(R.id.tvInput)).addTextChangedListener(new RewardView$initListener$1(this));
        ((RoundTextView) _$_findCachedViewById(R.id.tvRight)).setOnClickListener(new RewardView$initListener$2(this));
        ((RoundTextView) _$_findCachedViewById(R.id.tvLeft)).setOnClickListener(new RewardView$initListener$3(this));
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
        Rewardp rewardp = new Rewardp();
        int i = this.cmtPostsId;
        if (i != 0) {
            rewardp.setCmtPostsId(Integer.valueOf(i));
        }
        rewardp.setUserId(this.userId);
        rewardp.setOrderAmount(intRef.element);
        editText2 = (EditText) _$_findCachedViewById(R.id.tvCommentInput);
        Intrinsics.checkNotNullExpressionValue(editText2, "tvCommentInput");
        rewardp.setContent(editText2.getText().toString());
        if (this.communityService == null) {
            this.communityService = (CommunityModelService) ARouterUtils.convertServiceForUri(CommunityComponent.COMMUNITY_MODEL_SERVICE);
        }
        LoadingDialog loadingDialog = this.loadingNetDialog;
        if (loadingDialog != null) {
            loadingDialog.showDialog();
        }
        CommunityModelService communityModelService = this.communityService;
        if (communityModelService != null) {
            ObservableTransformer composeNoLoading = Transformer.getInstance().composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance().composeNoLoading()");
            communityModelService.userReward(composeNoLoading, new RewardView$requestReward$1(this, intRef), rewardp);
        }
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
            jumpDialog.onConfirmClickListener(new RewardView$showVipDialog$1(objectRef));
        }
    }
}
