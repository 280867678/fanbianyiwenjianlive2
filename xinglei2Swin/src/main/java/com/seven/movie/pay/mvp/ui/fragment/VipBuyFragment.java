package com.seven.movie.pay.mvp.ui.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonres.widget.TabLayotViewpagerView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerVipBuyComponent;
import com.seven.movie.pay.mvp.contract.VipBuyContract.View;
import com.seven.movie.pay.mvp.presenter.VipBuyPresenter;
import org.simple.eventbus.EventBus;

@Route(path = "/pay/VipBuyFragment")
public class VipBuyFragment extends HLWBaseFragment<VipBuyPresenter> implements View {
    private boolean isActivity;
    private boolean isFirstRequest = true;
    private Handler mHandler = new Handler();
    Runnable mRunnable = new VipBuyFragment$2(this);
    @BindView(2131428103)
    TextView mTvBtnEmpty;
    @BindView(2131427896)
    RelativeLayout rlBg;
    @BindView(2131427902)
    RelativeLayout rlEmpty;
    @BindView(2131427953)
    StatusBar sbTitle;
    @BindView(2131428325)
    TabLayotViewpagerView tvvTab;

    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerVipBuyComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.activity_vip_buy, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
        initTitle();
    }

    public void initTitle() {
        this.sbTitle.setTitle("充值中心");
        this.sbTitle.setTitleColor(R.color.text_button_change);
        this.sbTitle.setRightTextColor(R.color.text_button_change);
        this.isActivity = getArguments().getBoolean(ApiConstant.IS_ACTIVITY, false);
        this.sbTitle.showBack(this.isActivity);
        this.sbTitle.setLeftOnClickListener(new -$$Lambda$VipBuyFragment$pjXDv_a9JytyFLk145YzMej05As(this));
        this.sbTitle.setRightOnClickListener(new VipBuyFragment$1(this));
    }

    public /* synthetic */ void lambda$initTitle$0$VipBuyFragment(android.view.View view) {
        killMyself();
    }

    public void initTabView() {
        if (((VipBuyPresenter) this.mPresenter).getFragmentList().size() > 0 && ((VipBuyPresenter) this.mPresenter).getTitles() != null && ((VipBuyPresenter) this.mPresenter).getTitles().length > 0) {
            this.tvvTab.initTabView(getChildFragmentManager(), ((VipBuyPresenter) this.mPresenter).getFragmentList(), ((VipBuyPresenter) this.mPresenter).getTitles());
            if (((VipBuyPresenter) this.mPresenter).isJumpLive()) {
                this.tvvTab.setCurrentItem(((VipBuyPresenter) this.mPresenter).getFragmentList().size() - 1);
            }
        }
    }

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

    public void killMyself() {
        getActivity().finish();
    }

    public void onPageResume() {
        super.onPageResume();
        ((VipBuyPresenter) this.mPresenter).reflushUserInfoFromKd();
        if (!this.isActivity) {
            if (this.isFirstRequest) {
                this.isFirstRequest = false;
            } else {
                EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_VIP_BUY_DATA);
            }
        }
    }

    public void showErrorView() {
        super.showErrorView();
        this.rlBg.setVisibility(8);
    }

    protected void onLoadRetry() {
        super.onLoadRetry();
        showLoadingView();
        this.mHandler.postDelayed(this.mRunnable, 1000);
    }

    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null) {
            Runnable runnable = this.mRunnable;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
        }
    }
}
