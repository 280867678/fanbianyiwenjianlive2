package com.seven.movie.cachemovie.mvp.p065ui.activity;

import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.cachemovie.C3850R;
import com.seven.movie.cachemovie.mvp.contract.MyCacheContract;
import com.seven.movie.cachemovie.mvp.p065ui.adapter.MyCacheFragmentAdapter;
import com.seven.movie.cachemovie.mvp.p065ui.fragment.DownloadedFragment;
import com.seven.movie.cachemovie.mvp.p065ui.fragment.DownloadingFragment;
import com.seven.movie.cachemovie.mvp.presenter.MyCachePresenter;
import com.seven.movie.cachemovie.p064di.component.DaggerMyCacheComponent;
import com.seven.movie.cachemovie.p064di.module.MyCacheModule;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.ShowToast;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import java.util.ArrayList;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.CacheComponent.CACHE_MY_CACHE)
/* renamed from: com.seven.movie.cachemovie.mvp.ui.activity.MyCacheActivity */
/* loaded from: classes.dex */
public class MyCacheActivity extends HLWBaseActivity<MyCachePresenter> implements MyCacheContract.View {
    private DownloadedFragment downloadedFragment;
    private DownloadingFragment downloadingFragment;
    @BindView(2131428100)
    SmartTabLayout slUserCache;
    @BindView(2131428358)
    TextView tvSpaceText;
    @BindView(2131428436)
    ViewPager vpUserCache;
    private ArrayList<Fragment> mFragments = new ArrayList<>();
    private String[] titles = {"正在缓存", "已缓存"};
    private boolean isEdit = false;
    public int position = 0;
    private boolean isInitFragment = false;

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int providerPageId() {
        return 9;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerMyCacheComponent.builder().appComponent(appComponent).myCacheModule(new MyCacheModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt(ArmsUtils.getString(this, C3850R.string.user_my_cache), "编辑");
        this.mTitleBarView.chooseWhiteTheme();
        ShowToast.disableShowTip();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3850R.C3857layout.activity_my_cache;
    }

    @Override // com.seven.movie.cachemovie.mvp.contract.MyCacheContract.View
    public void initCacheView(boolean z) {
        this.isInitFragment = true;
        this.downloadingFragment = new DownloadingFragment();
        this.downloadedFragment = new DownloadedFragment();
        this.mFragments.add(this.downloadingFragment);
        this.mFragments.add(this.downloadedFragment);
        getViewPager().setAdapter(new MyCacheFragmentAdapter(getSupportFragmentManager(), this.mFragments, this.titles));
        getTabLayout().setViewPager(getViewPager());
        setTable();
        setCurrentPage(z ? 1 : 0);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        if (this.isInitFragment && !initNodataStatus()) {
            this.isEdit = !this.isEdit;
            setStatus(this.isEdit);
        }
    }

    public void setTable() {
        getTabLayout().setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.cachemovie.mvp.ui.activity.MyCacheActivity.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                MyCacheActivity myCacheActivity = MyCacheActivity.this;
                myCacheActivity.position = i;
                myCacheActivity.setStatus(false);
                ((HLWBaseActivity) MyCacheActivity.this).mTitleBarView.updateRightTxtColor(MyCacheActivity.this.initNodataStatus() ? C3850R.C3853color.text_9f : C3850R.C3853color.black);
                MyCacheActivity myCacheActivity2 = MyCacheActivity.this;
                if (myCacheActivity2.position == 1) {
                    myCacheActivity2.downloadedFragment.refreshData();
                }
            }
        });
    }

    public void setStatus(boolean z) {
        this.isEdit = z;
        if (this.isEdit) {
            getTitleBar().updateRightTxt("取消");
        } else {
            getTitleBar().updateRightTxt("编辑");
        }
        if (this.position == 0) {
            this.downloadingFragment.setData(Boolean.valueOf(this.isEdit));
        } else {
            this.downloadedFragment.setData(Boolean.valueOf(this.isEdit));
        }
    }

    public boolean initNodataStatus() {
        DownloadingFragment downloadingFragment;
        DownloadedFragment downloadedFragment = this.downloadedFragment;
        if (downloadedFragment == null || (downloadingFragment = this.downloadingFragment) == null) {
            return true;
        }
        return this.position == 0 ? downloadingFragment.getDataSize() == 0 : downloadedFragment.getDataSize() == 0;
    }

    @Override // com.seven.movie.cachemovie.mvp.contract.MyCacheContract.View
    public SmartTabLayout getTabLayout() {
        return this.slUserCache;
    }

    @Override // com.seven.movie.cachemovie.mvp.contract.MyCacheContract.View
    public ViewPager getViewPager() {
        return this.vpUserCache;
    }

    @Override // com.seven.movie.cachemovie.mvp.contract.MyCacheContract.View
    public TitleTheme getTitleBar() {
        return this.mTitleBarView;
    }

    @Override // com.seven.movie.cachemovie.mvp.contract.MyCacheContract.View
    public void setCurrentPage(int i) {
        this.vpUserCache.setCurrentItem(i);
    }

    @Override // com.seven.movie.cachemovie.mvp.contract.MyCacheContract.View
    public void showSDCardSpace(String str, String str2) {
        if (str.equals("-1")) {
            this.tvSpaceText.setText("正在计算缓存使用量...");
        } else if (this.tvSpaceText != null) {
            if (StringUtils.isNotEmpty(str2)) {
                str = "缓存占用 " + str + "/ 系统剩余空间 " + str2;
            }
            this.tvSpaceText.setText(str);
        }
    }

    @Subscriber(tag = EventBusHub.TITLE_EDIT_CHANGE)
    public void setTitleEditState(int i) {
        if (this.position == i) {
            if (initNodataStatus()) {
                setStatus(false);
            }
            this.mTitleBarView.updateRightTxtColor(initNodataStatus() ? C3850R.C3853color.text_9f : C3850R.C3853color.black);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ShowToast.enableShowTip();
    }
}
