package com.seven.movie.user.mvp.p113ui.fragment;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.PromotionVipNew1Contract;
import com.seven.movie.user.mvp.presenter.MypromotionPresenter;
import com.seven.movie.user.mvp.presenter.PromotionVipNew1Presenter;
import com.seven.movie.user.p112di.component.DaggerPromotionVipNew1Component;
import com.seven.movie.user.p112di.module.PromotionVipNew1Module;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.USER_PROMOTION_VIP_FRAGMENT)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0014J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0014J$\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\u001aH\u0016J&\u0010&\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010'\u001a\u00020\u001aH\u0016J\b\u0010(\u001a\u00020\u001aH\u0014J\b\u0010)\u001a\u00020\u001aH\u0014J\b\u0010*\u001a\u00020\u001aH\u0014J\u0012\u0010+\u001a\u00020\u001a2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010.\u001a\u00020\u001aH\u0002J\b\u0010/\u001a\u00020\u001aH\u0002J\u0010\u00100\u001a\u00020\u001a2\u0006\u00101\u001a\u000202H\u0016J\u0006\u00103\u001a\u00020\u001aJ\b\u00104\u001a\u00020\u001aH\u0016J\u0010\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u000207H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u00068"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/fragment/PromotionVipNew1Fragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/user/mvp/presenter/PromotionVipNew1Presenter;", "Lcom/seven/movie/user/mvp/contract/PromotionVipNew1Contract$View;", "()V", "isActivity", "", "mHandler", "Landroid/os/Handler;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mRunnable", "Ljava/lang/Runnable;", "getMRunnable", "()Ljava/lang/Runnable;", "setMRunnable", "(Ljava/lang/Runnable;)V", "mSessionUser", "Lcom/seven/movie/commonservice/cache/entity/SessionUser;", "getMSessionUser", "()Lcom/seven/movie/commonservice/cache/entity/SessionUser;", "setMSessionUser", "(Lcom/seven/movie/commonservice/cache/entity/SessionUser;)V", "asActivity", "hasCreateAnim", "hiddenDialog", "", "initClick", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onCreateView", "onDestroy", "onLeftTitleClick", "onLoadRetry", "onRightTitleClick", "setData", "data", "", "setPromotionPerson", "setPromotionText", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showLivePromotion", "showLoadingDialog", "showQrCode", "qrocdeBitmap", "Landroid/graphics/Bitmap;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.fragment.PromotionVipNew1Fragment */
/* loaded from: classes6.dex */
public final class PromotionVipNew1Fragment extends HLWBaseFragment<PromotionVipNew1Presenter> implements PromotionVipNew1Contract.View {
    private HashMap _$_findViewCache;
    private boolean isActivity;
    private PopupWindowService mPopupWindowService;
    @Nullable
    private SessionUser mSessionUser;
    private final Handler mHandler = new Handler();
    @Nullable
    private Runnable mRunnable = new Runnable() { // from class: com.seven.movie.user.mvp.ui.fragment.PromotionVipNew1Fragment$mRunnable$1
        @Override // java.lang.Runnable
        public final void run() {
            View contentLayout;
            contentLayout = ((HLWBaseFragment) PromotionVipNew1Fragment.this).contentLayout;
            Intrinsics.checkNotNullExpressionValue(contentLayout, "contentLayout");
            contentLayout.setVisibility(0);
            PromotionVipNew1Presenter access$getMPresenter$p = PromotionVipNew1Fragment.access$getMPresenter$p(PromotionVipNew1Fragment.this);
            Intrinsics.checkNotNull(access$getMPresenter$p);
            access$getMPresenter$p.init(PromotionVipNew1Fragment.this.getArguments());
        }
    };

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
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    public boolean asActivity() {
        return true;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean hasCreateAnim() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static final /* synthetic */ PromotionVipNew1Presenter access$getMPresenter$p(PromotionVipNew1Fragment promotionVipNew1Fragment) {
        return (PromotionVipNew1Presenter) promotionVipNew1Fragment.mPresenter;
    }

    @Nullable
    public final SessionUser getMSessionUser() {
        return this.mSessionUser;
    }

    public final void setMSessionUser(@Nullable SessionUser sessionUser) {
        this.mSessionUser = sessionUser;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerPromotionVipNew1Component.builder().appComponent(appComponent).promotionVipNew1Module(new PromotionVipNew1Module(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C5753R.C5760layout.fragment_promotion_vip_new1, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…p_new1, container, false)");
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        super.initTitleBarView();
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Intrinsics.checkNotNull(arguments);
            if (arguments.containsKey(ApiConstant.IS_ACTIVITY)) {
                Bundle arguments2 = getArguments();
                Intrinsics.checkNotNull(arguments2);
                this.isActivity = arguments2.getBoolean(ApiConstant.IS_ACTIVITY);
            }
        }
        if (this.isActivity) {
            this.mTitleBarView.hasBackAndTitleAndRTxt("推广送VIP", "我的推广");
        } else {
            this.mTitleBarView.hasTitleAndRTxt("推广送VIP", "我的推广");
        }
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View onCreateView = super.onCreateView(inflater, viewGroup, bundle);
        View view = this.contentLayout;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        view.setBackgroundColor(ContextCompat.getColor(activity, C5753R.C5756color.color_main));
        return onCreateView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        super.onRightTitleClick();
        MypromotionPresenter.startActivity(getActivity());
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        this.mSessionUser = sessionManager.getSessionUser();
        initClick();
        setPromotionPerson();
        setPromotionText();
        showLivePromotion();
    }

    public final void showLivePromotion() {
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
        if (channelInfo.getIsLiveToll() == 1) {
            RelativeLayout rl_live = (RelativeLayout) _$_findCachedViewById(C5753R.C5758id.rl_live);
            Intrinsics.checkNotNullExpressionValue(rl_live, "rl_live");
            rl_live.setVisibility(0);
            return;
        }
        RelativeLayout rl_live2 = (RelativeLayout) _$_findCachedViewById(C5753R.C5758id.rl_live);
        Intrinsics.checkNotNullExpressionValue(rl_live2, "rl_live");
        rl_live2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLeftTitleClick() {
        if (this.isActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            activity.finish();
            return;
        }
        super.onLeftTitleClick();
    }

    private final void setPromotionText() {
        TextView tv_invitation_code = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_invitation_code);
        Intrinsics.checkNotNullExpressionValue(tv_invitation_code, "tv_invitation_code");
        SessionUser sessionUser = this.mSessionUser;
        Integer num = null;
        tv_invitation_code.setText(sessionUser != null ? sessionUser.getInvitationCode() : null);
        SessionUser sessionUser2 = this.mSessionUser;
        Integer valueOf = sessionUser2 != null ? Integer.valueOf(sessionUser2.getPromoteNum1()) : null;
        SessionUser sessionUser3 = this.mSessionUser;
        Intrinsics.checkNotNull(sessionUser3);
        int promoteNum1 = sessionUser3.getPromoteNum1();
        SessionUser sessionUser4 = this.mSessionUser;
        Intrinsics.checkNotNull(sessionUser4);
        int promoteNum2 = promoteNum1 * sessionUser4.getPromoteNum2();
        SessionUser sessionUser5 = this.mSessionUser;
        Intrinsics.checkNotNull(sessionUser5);
        int promoteNum3 = promoteNum2 + sessionUser5.getPromoteNum3();
        SessionUser sessionUser6 = this.mSessionUser;
        if (sessionUser6 != null) {
            num = Integer.valueOf(sessionUser6.getPromoteNum2());
        }
        TextView tv_promotion_info = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_promotion_info);
        Intrinsics.checkNotNullExpressionValue(tv_promotion_info, "tv_promotion_info");
        tv_promotion_info.setText("");
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_promotion_info)).append("推广");
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_promotion_info)).append(TextStyleUtils.specifyColorStyle(getActivity(), "1人", C5753R.C5756color.public_white));
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_promotion_info)).append("，立刻送");
        FragmentActivity activity = getActivity();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArr = {valueOf};
        String format = String.format("%d天VIP", Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_promotion_info)).append(TextStyleUtils.specifyColorStyle(activity, format, C5753R.C5756color.public_white));
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_promotion_info)).append("，无限领取\n单日累计推广");
        FragmentActivity activity2 = getActivity();
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        Object[] objArr2 = {num};
        String format2 = String.format("%d人", Arrays.copyOf(objArr2, objArr2.length));
        Intrinsics.checkNotNullExpressionValue(format2, "java.lang.String.format(format, *args)");
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_promotion_info)).append(TextStyleUtils.specifyColorStyle(activity2, format2, C5753R.C5756color.public_white));
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_promotion_info)).append("直接送");
        FragmentActivity activity3 = getActivity();
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        Object[] objArr3 = {Integer.valueOf(promoteNum3)};
        String format3 = String.format("%d天VIP", Arrays.copyOf(objArr3, objArr3.length));
        Intrinsics.checkNotNullExpressionValue(format3, "java.lang.String.format(format, *args)");
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_promotion_info)).append(TextStyleUtils.specifyColorStyle(activity3, format3, C5753R.C5756color.public_white));
    }

    private final void setPromotionPerson() {
        SessionUser sessionUser = this.mSessionUser;
        Integer valueOf = sessionUser != null ? Integer.valueOf(sessionUser.getCarryOutPromoteNum()) : null;
        TextView tv_day_promotion_person = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_day_promotion_person);
        Intrinsics.checkNotNullExpressionValue(tv_day_promotion_person, "tv_day_promotion_person");
        tv_day_promotion_person.setText("");
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_day_promotion_person)).append("今日推广成功人数：");
        FragmentActivity activity = getActivity();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArr = {valueOf};
        String format = String.format("%d", Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_day_promotion_person)).append(TextStyleUtils.specifyColorAndBoldAndSizeStyle(activity, format, C5753R.C5756color.public_white, 22));
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_day_promotion_person)).append(TextStyleUtils.specifyColorAndBoldAndSizeStyle(getActivity(), "人", C5753R.C5756color.color_main, 16));
    }

    private final void initClick() {
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_copy_link)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.PromotionVipNew1Fragment$initClick$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                PromotionVipNew1Presenter access$getMPresenter$p = PromotionVipNew1Fragment.access$getMPresenter$p(PromotionVipNew1Fragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.copyShareAdr();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_save_qr)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.PromotionVipNew1Fragment$initClick$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                PromotionVipNew1Presenter access$getMPresenter$p = PromotionVipNew1Fragment.access$getMPresenter$p(PromotionVipNew1Fragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.saveQrcode();
                }
            }
        });
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipNew1Contract.View
    public void showQrCode(@NotNull Bitmap qrocdeBitmap) {
        Intrinsics.checkNotNullParameter(qrocdeBitmap, "qrocdeBitmap");
        ((ImageView) _$_findCachedViewById(C5753R.C5758id.iv_qr)).setImageBitmap(qrocdeBitmap);
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipNew1Contract.View
    public void showLoadingDialog() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            popupWindowService.showLoading(getActivity());
        }
    }

    @Override // com.seven.movie.user.mvp.contract.PromotionVipNew1Contract.View
    public void hiddenDialog() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            popupWindowService.hiddenLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        super.onLoadRetry();
        showLoadingView();
        this.mHandler.postDelayed(this.mRunnable, 1000L);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Runnable runnable;
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null && (runnable = this.mRunnable) != null) {
            Intrinsics.checkNotNull(runnable);
            handler.removeCallbacks(runnable);
        }
    }

    @Nullable
    public final Runnable getMRunnable() {
        return this.mRunnable;
    }

    public final void setMRunnable(@Nullable Runnable runnable) {
        this.mRunnable = runnable;
    }
}
