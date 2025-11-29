package com.seven.movie.pay.mvp.p097ui.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonres.widget.TabLayotViewpagerView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.VipBuyContract;
import com.seven.movie.pay.mvp.presenter.VipBuyPresenter;
import com.seven.movie.pay.p096di.component.DaggerVipBuyComponent;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.PAY_VIP_FRAGMENT)
/* renamed from: com.seven.movie.pay.mvp.ui.fragment.VipBuyFragment */
/* loaded from: classes2.dex */
public class VipBuyFragment extends HLWBaseFragment<VipBuyPresenter> implements VipBuyContract.View {
    private boolean isActivity;
    private boolean isFirstRequest = true;
    private Handler mHandler = new Handler();
    Runnable mRunnable = new Runnable() { // from class: com.seven.movie.pay.mvp.ui.fragment.VipBuyFragment.2
        @Override // java.lang.Runnable
        public void run() {
            VipBuyFragment.this.rlBg.setVisibility(0);
            ((VipBuyPresenter) ((BaseFragment) VipBuyFragment.this).mPresenter).init(VipBuyFragment.this.getArguments());
        }
    };
    @BindView(2131428109)
    TextView mTvBtnEmpty;
    @BindView(2131427901)
    RelativeLayout rlBg;
    @BindView(2131427907)
    RelativeLayout rlEmpty;
    @BindView(2131427959)
    StatusBar sbTitle;
    @BindView(2131428333)
    TabLayotViewpagerView tvvTab;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerVipBuyComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5080R.C5087layout.activity_vip_buy, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initTitle();
    }

    public void initTitle() {
        this.sbTitle.setTitle("充值中心");
        this.sbTitle.setTitleColor(C5080R.C5083color.text_button_change);
        this.sbTitle.setRightTextColor(C5080R.C5083color.text_button_change);
        this.isActivity = getArguments().getBoolean(ApiConstant.IS_ACTIVITY, false);
        this.sbTitle.showBack(this.isActivity);
        this.sbTitle.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.-$$Lambda$VipBuyFragment$pjXDv_a9JytyFLk145YzMej05As
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipBuyFragment.this.lambda$initTitle$0$VipBuyFragment(view);
            }
        });
        this.sbTitle.setRightOnClickListener(new HOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.VipBuyFragment.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                StartActivityUtils.payChargeRecord();
            }
        });
    }

    public /* synthetic */ void lambda$initTitle$0$VipBuyFragment(View view) {
        killMyself();
    }

    @Override // com.seven.movie.pay.mvp.contract.VipBuyContract.View
    public void initTabView() {
        if (((VipBuyPresenter) this.mPresenter).getFragmentList().size() > 0 && ((VipBuyPresenter) this.mPresenter).getTitles() != null && ((VipBuyPresenter) this.mPresenter).getTitles().length > 0) {
            this.tvvTab.initTabView(getChildFragmentManager(), ((VipBuyPresenter) this.mPresenter).getFragmentList(), ((VipBuyPresenter) this.mPresenter).getTitles());
            if (((VipBuyPresenter) this.mPresenter).isJumpLive()) {
                this.tvvTab.setCurrentItem(((VipBuyPresenter) this.mPresenter).getFragmentList().size() - 1);
            }
        }
    }

    @Override // com.seven.movie.pay.mvp.contract.VipBuyContract.View
    public void showNodata(boolean z) {
        int i = 0;
        this.tvvTab.setVisibility(!z ? 0 : 8);
        RelativeLayout relativeLayout = this.rlEmpty;
        if (!z) {
            i = 8;
        }
        relativeLayout.setVisibility(i);
        this.mTvBtnEmpty.setVisibility(8);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void killMyself() {
        getActivity().finish();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
        ((VipBuyPresenter) this.mPresenter).reflushUserInfoFromKd();
        if (!this.isActivity) {
            if (!this.isFirstRequest) {
                EventBus.getDefault().post(true, EventBusHub.REFRESH_VIP_BUY_DATA);
            } else {
                this.isFirstRequest = false;
            }
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        this.rlBg.setVisibility(8);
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
            handler.removeCallbacks(runnable);
        }
    }
}
