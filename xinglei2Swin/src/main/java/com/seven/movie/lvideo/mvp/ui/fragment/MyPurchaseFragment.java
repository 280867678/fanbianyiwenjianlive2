package com.seven.movie.lvideo.mvp.ui.fragment;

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
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerMyPurchaseComponent;
import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract$View;
import com.seven.movie.lvideo.mvp.presenter.MyPurchasePresenter;
import java.util.List;

@Route(path = "/little_video/MyPurchaseFragment")
public class MyPurchaseFragment extends HLWBaseFragment<MyPurchasePresenter> implements MyPurchaseContract$View {
    NormalFragmentAdapter adapter;
    @BindView(2131427879)
    LinearLayout llFragment;
    @BindView(2131427895)
    LinearLayout llLayout;
    @BindView(2131428260)
    SmartTabLayout stWorks;
    @BindView(2131428744)
    ViewPager vpWorks;

    protected boolean asActivity() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("我的购买");
        this.mTitleBarView.chooseWhiteTheme();
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyPurchaseComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.activity_my_purchase, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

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

    public void setFragment(Fragment fragment) {
        this.llLayout.setVisibility(8);
        this.llFragment.setVisibility(0);
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        beginTransaction.add(R.id.ll_fragment, fragment);
        beginTransaction.show(fragment);
        beginTransaction.commitAllowingStateLoss();
    }
}
