package com.seven.movie.svideo.mvp.p109ui.activity;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.jess.arms.p047di.component.AppComponent;
import com.ogaclejapan.smarttablayout.utils.p052v4.FragmentPagerItemAdapter;
import com.ogaclejapan.smarttablayout.utils.p052v4.FragmentPagerItems;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.svideo.C5614R;
import com.seven.movie.svideo.mvp.contract.SVideoClassifyListContract;
import com.seven.movie.svideo.mvp.p109ui.fragment.SVideoSingleClassifyListFragment;
import com.seven.movie.svideo.mvp.presenter.SVideoClassifyListPresenter;
import com.seven.movie.svideo.p108di.component.DaggerSVideoClassifyListComponent;
import com.seven.movie.svideo.p108di.module.SVideoClassifyListModule;

/* renamed from: com.seven.movie.svideo.mvp.ui.activity.SVideoClassifyListActivity */
/* loaded from: classes4.dex */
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
        return C5614R.C5621layout.activity_svideo_classify_list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        FragmentPagerItemAdapter fragmentPagerItemAdapter = new FragmentPagerItemAdapter(getSupportFragmentManager(), FragmentPagerItems.with(getApplicationContext()).add(getResources().getString(C5614R.string.common_newest), SVideoSingleClassifyListFragment.class).add(getResources().getString(C5614R.string.common_hottest), SVideoSingleClassifyListFragment.class).create());
        ViewPager viewPager = (ViewPager) findViewById(C5614R.C5619id.viewpager);
        viewPager.setAdapter(fragmentPagerItemAdapter);
        ((SmartTabLayout) findViewById(C5614R.C5619id.viewpagertab)).setViewPager(viewPager);
    }
}
