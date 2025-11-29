package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract;
import com.seven.movie.lvideo.mvp.presenter.MyPurchasePresenter;
import com.seven.movie.lvideo.p092di.component.DaggerMyPurchaseComponent;
import java.util.List;

@Route(path = RouterHub.LVideo.LVIDEO_MY_PURCHASE_ACTIVITY)
/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.MyPurchaseFragment */
/* loaded from: classes14.dex */
public class MyPurchaseFragment extends HLWBaseFragment<MyPurchasePresenter> implements MyPurchaseContract.View {
    NormalFragmentAdapter adapter;
    @BindView(2131427884)
    LinearLayout llFragment;
    @BindView(2131427900)
    LinearLayout llLayout;
    @BindView(2131428266)
    SmartTabLayout stWorks;
    @BindView(2131428751)
    ViewPager vpWorks;

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("我的购买");
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyPurchaseComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4717R.C4724layout.activity_my_purchase, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.MyPurchaseContract.View
    public void setViewPager(List<Fragment> list, List<String> list2, int i) {
        this.llLayout.setVisibility(0);
        this.llFragment.setVisibility(8);
        this.adapter = new NormalFragmentAdapter(getChildFragmentManager(), list, list2);
        this.vpWorks.setAdapter(this.adapter);
        this.stWorks.setViewPager(this.vpWorks);
        if (i == 2) {
            this.vpWorks.setCurrentItem(1);
        } else {
            this.vpWorks.setCurrentItem(0);
        }
    }

    @Override // com.seven.movie.lvideo.mvp.contract.MyPurchaseContract.View
    public void setFragment(Fragment fragment) {
        this.llLayout.setVisibility(8);
        this.llFragment.setVisibility(0);
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        beginTransaction.add(C4717R.C4722id.ll_fragment, fragment);
        beginTransaction.show(fragment);
        beginTransaction.commitAllowingStateLoss();
    }
}
