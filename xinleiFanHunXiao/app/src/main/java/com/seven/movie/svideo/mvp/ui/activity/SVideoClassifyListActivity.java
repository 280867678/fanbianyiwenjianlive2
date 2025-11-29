package com.seven.movie.svideo.mvp.ui.activity;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.jess.arms.di.component.AppComponent;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItemAdapter;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.svideo.R;
import com.seven.movie.svideo.di.component.DaggerSVideoClassifyListComponent;
import com.seven.movie.svideo.di.module.SVideoClassifyListModule;
import com.seven.movie.svideo.mvp.contract.SVideoClassifyListContract;
import com.seven.movie.svideo.mvp.presenter.SVideoClassifyListPresenter;
import com.seven.movie.svideo.mvp.ui.fragment.SVideoSingleClassifyListFragment;

/* loaded from: classes5.dex */
public class SVideoClassifyListActivity extends HLWBaseActivity<SVideoClassifyListPresenter> implements SVideoClassifyListContract.View {
    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerSVideoClassifyListComponent.builder().appComponent(appComponent).sVideoClassifyListModule(new SVideoClassifyListModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return R.layout.activity_svideo_classify_list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        FragmentPagerItemAdapter fragmentPagerItemAdapter = new FragmentPagerItemAdapter(getSupportFragmentManager(), FragmentPagerItems.with(getApplicationContext()).add(getResources().getString(R.string.common_newest), SVideoSingleClassifyListFragment.class).add(getResources().getString(R.string.common_hottest), SVideoSingleClassifyListFragment.class).create());
        ViewPager viewPager = (ViewPager) findViewById(R.id.viewpager);
        viewPager.setAdapter(fragmentPagerItemAdapter);
        ((SmartTabLayout) findViewById(R.id.viewpagertab)).setViewPager(viewPager);
    }
}
