package com.seven.movie.user.mvp.p113ui.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.TimeManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.MyCustomerServiceContract;
import com.seven.movie.user.mvp.presenter.MyCustomerServicePresenter;
import com.seven.movie.user.p112di.component.DaggerMyCustomerServiceComponent;
import com.seven.movie.user.p112di.module.MyCustomerServiceModule;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.UserComponent.USER_MY_CUSTOMER_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0014J\b\u0010\u0010\u001a\u00020\u0011H\u0014J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0002J\b\u0010\u001b\u001a\u00020\u0011H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0016J\b\u0010\u001d\u001a\u00020\u0011H\u0014J\b\u0010\u001e\u001a\u00020\u0011H\u0014J\b\u0010\u001f\u001a\u00020 H\u0014J\u0012\u0010!\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u0011H\u0002J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0011H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/fragment/MyCustomerServiceFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/user/mvp/presenter/MyCustomerServicePresenter;", "Lcom/seven/movie/user/mvp/contract/MyCustomerServiceContract$View;", "()V", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "setHandler", "(Landroid/os/Handler;)V", "runnable", "Ljava/lang/Runnable;", "asActivity", "", "hasCreateAnim", "initTitleBarView", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initViewHeight", "initWidget", "onDestroy", "onLoadRetry", "onRightTitleClick", "providerPageId", "", "setData", "data", "", "setServiceTime", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showErrorView", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.fragment.MyCustomerServiceFragment */
/* loaded from: classes6.dex */
public final class MyCustomerServiceFragment extends HLWBaseFragment<MyCustomerServicePresenter> implements MyCustomerServiceContract.View {
    private HashMap _$_findViewCache;
    @NotNull
    private Handler handler = new Handler();
    private Runnable runnable = new Runnable() { // from class: com.seven.movie.user.mvp.ui.fragment.MyCustomerServiceFragment$runnable$1
        @Override // java.lang.Runnable
        public final void run() {
            LinearLayout ll_data = (LinearLayout) MyCustomerServiceFragment.this._$_findCachedViewById(C5753R.C5758id.ll_data);
            Intrinsics.checkNotNullExpressionValue(ll_data, "ll_data");
            ll_data.setVisibility(0);
            MyCustomerServiceFragment.this.initWidget();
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
    protected boolean asActivity() {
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public int providerPageId() {
        return 15;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @NotNull
    public final Handler getHandler() {
        return this.handler;
    }

    public final void setHandler(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.handler = handler;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerMyCustomerServiceComponent.builder().appComponent(appComponent).myCustomerServiceModule(new MyCustomerServiceModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C5753R.C5760layout.fragment_my_customer, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…stomer, container, false)");
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        Bundle arguments = getArguments();
        if (arguments != null ? arguments.getBoolean(ApiConstant.IS_ACTIVITY) : false) {
            this.mTitleBarView.hasBackAndTitleAndRTxt("我的客服", "历史工单");
        } else {
            this.mTitleBarView.hasTitleAndRTxt("我的客服", "历史工单");
        }
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        StartActivityUtils.feedbackDetail();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "SessionManager.getDefault()");
        if (!sessionManager.isSystemStartup()) {
            showErrorView();
            return;
        }
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
        if (channelInfo.isShowDedicatedService()) {
            FrameLayout fl_dedicated_service = (FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_dedicated_service);
            Intrinsics.checkNotNullExpressionValue(fl_dedicated_service, "fl_dedicated_service");
            fl_dedicated_service.setVisibility(0);
            FrameLayout fl_pt = (FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_pt);
            Intrinsics.checkNotNullExpressionValue(fl_pt, "fl_pt");
            fl_pt.setVisibility(0);
        } else {
            FrameLayout fl_dedicated_service2 = (FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_dedicated_service);
            Intrinsics.checkNotNullExpressionValue(fl_dedicated_service2, "fl_dedicated_service");
            fl_dedicated_service2.setVisibility(8);
            FrameLayout fl_pt2 = (FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_pt);
            Intrinsics.checkNotNullExpressionValue(fl_pt2, "fl_pt");
            fl_pt2.setVisibility(8);
        }
        setServiceTime();
        initViewHeight();
        ((FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_dedicated_service)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.MyCustomerServiceFragment$initWidget$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                ChatUitls.setDedicatedServiceChat(1, null);
            }
        });
        ((FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_normal_service)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.MyCustomerServiceFragment$initWidget$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                ChatUitls.setServiceChat(1, true);
            }
        });
        ((FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_pt)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.MyCustomerServiceFragment$initWidget$3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                ChannelInfop channelInfo2 = ChannelInfoMgr.getChannelInfo();
                Intrinsics.checkNotNullExpressionValue(channelInfo2, "ChannelInfoMgr.getChannelInfo()");
                ChatUitls.setServiceShowPt(channelInfo2.getRandomPrivilegePT(), 1, null);
            }
        });
    }

    private final void initViewHeight() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (((int) (DeviceUtils.getScreenWidth(getActivity()) - (2 * DeviceUtils.dpToPixel(getActivity(), 4.0f)))) * TbsListener.ErrorCode.INCR_ERROR_DETAIL) / 367);
        FrameLayout fl_dedicated_service = (FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_dedicated_service);
        Intrinsics.checkNotNullExpressionValue(fl_dedicated_service, "fl_dedicated_service");
        fl_dedicated_service.setLayoutParams(layoutParams);
        FrameLayout fl_normal_service = (FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_normal_service);
        Intrinsics.checkNotNullExpressionValue(fl_normal_service, "fl_normal_service");
        fl_normal_service.setLayoutParams(layoutParams);
        FrameLayout fl_pt = (FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_pt);
        Intrinsics.checkNotNullExpressionValue(fl_pt, "fl_pt");
        fl_pt.setLayoutParams(layoutParams);
    }

    private final void setServiceTime() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        String[] startAnaEndBigCustomerTime = sessionUser != null ? sessionUser.getStartAnaEndBigCustomerTime() : null;
        TextView tv_dedicated_time = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_dedicated_time);
        Intrinsics.checkNotNullExpressionValue(tv_dedicated_time, "tv_dedicated_time");
        TimeManager timeManager = TimeManager.INSTANCE;
        Intrinsics.checkNotNull(startAnaEndBigCustomerTime);
        tv_dedicated_time.setText(timeManager.getServiceTime(startAnaEndBigCustomerTime));
        TextView tv_pt_time = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_pt_time);
        Intrinsics.checkNotNullExpressionValue(tv_pt_time, "tv_pt_time");
        tv_pt_time.setText(TimeManager.INSTANCE.getServiceTime(startAnaEndBigCustomerTime));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        super.onLoadRetry();
        showLoadingView();
        this.handler.postDelayed(this.runnable, 1000L);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        LinearLayout ll_data = (LinearLayout) _$_findCachedViewById(C5753R.C5758id.ll_data);
        Intrinsics.checkNotNullExpressionValue(ll_data, "ll_data");
        ll_data.setVisibility(8);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Runnable runnable;
        super.onDestroy();
        Handler handler = this.handler;
        if (handler != null && (runnable = this.runnable) != null) {
            handler.removeCallbacks(runnable);
        }
    }
}
