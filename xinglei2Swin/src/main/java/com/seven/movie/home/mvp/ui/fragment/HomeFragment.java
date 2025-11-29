package com.seven.movie.home.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.ArrayUtils;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.jess.arms.utils.PermissionUtil.RequestPermission;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems$Creator;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonres.view.HViewPager;
import com.seven.movie.commonres.viewpager.FragmentNewStatePagerItemAdapter;
import com.seven.movie.commonres.widget.avtab.ClickTabListener;
import com.seven.movie.commonres.widget.avtab.MovieTabLayout;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.CacheComponent;
import com.seven.movie.commonsdk.core.RouterHub.HomeComponent;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.home.R;
import com.seven.movie.home.di.component.DaggerHomeComponent;
import com.seven.movie.home.mvp.contract.HomeContract$View;
import com.seven.movie.home.mvp.presenter.HomePresenter;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;

@Route(path = "/home/HomeFragment")
public class HomeFragment extends HLWBaseFragment<HomePresenter> implements HomeContract$View, ClickTabListener {
    private MarqueeLayout mlMarquee;
    private List<PlateColumn> plateColumns;
    private MovieTabLayout tabLayout;
    private FragmentNewStatePagerItemAdapter tagAdapter;
    private FragmentPagerItems$Creator tagCreator;
    private HViewPager tagViewPager;
    private int type;

    public void onTabChange(int i) {
    }

    public void showGameModel(boolean z) {
    }

    public static HomeFragment newInstance() {
        Fragment homeFragment = new HomeFragment();
        homeFragment.setArguments(new Bundle());
        return homeFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerHomeComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
        this.tabLayout = (MovieTabLayout) getView().findViewById(R.id.movie_tab_layout);
        this.mlMarquee = (MarqueeLayout) findViewById(R.id.ml_layout);
        this.mlMarquee.setRightViewShow(false);
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionProxy.statusBarWhiteFont();
    }

    public void onPageResume() {
        super.onPageResume();
        initImmersionBar();
    }

    public void onDetach() {
        super.onDetach();
    }

    public void onPause() {
        super.onPause();
        if (!PlayerShareUtils.INSTANCE.hasSharePlayer()) {
            PlayerManager.getInstance().onPause();
        }
    }

    public void setData(@Nullable Object obj) {
        PlayerManager.getInstance().onRelease();
    }

    public void initTabView(List<PlateColumn> list) {
        this.plateColumns = list;
        this.tabLayout.setClickTabListener(this);
        this.tagCreator = FragmentPagerItems.with(getContext());
        this.tagAdapter = new FragmentNewStatePagerItemAdapter(getChildFragmentManager(), this.tagCreator.create());
        this.tagViewPager = (HViewPager) getView().findViewById(R.id.view_pager);
        defaultOptions(this.plateColumns, 0);
        for (PlateColumn addPlateFragment : this.plateColumns) {
            addPlateFragment(addPlateFragment);
        }
        this.tagViewPager.setAdapter(this.tagAdapter);
        this.tabLayout.getSmartTabLayout().setViewPager(this.tagViewPager);
        addViewPagerItemChange(this.plateColumns);
    }

    private void addViewPagerItemChange(final List<PlateColumn> list) {
        if (!ArrayUtils.isEmpty(list)) {
            ((HomePresenter) this.mPresenter).selectTab(0);
            if (list.size() > 0) {
                PlateColumn plateColumn = (PlateColumn) list.get(0);
                if (plateColumn != null) {
                    this.tabLayout.showDownHistory(true);
                    this.tabLayout.showFilter(plateColumn.isSupportSearch());
                } else {
                    return;
                }
            }
            this.tabLayout.getSmartTabLayout().setOnPageChangeListener(new OnPageChangeListener() {
                int position = null;

                public void onPageScrollStateChanged(int i) {
                }

                public void onPageScrolled(int i, float f, int i2) {
                }

                public void onPageSelected(int i) {
                    ((HomePresenter) HomeFragment.this.mPresenter).setLastPlateColumn((PlateColumn) list.get(this.position));
                    this.position = i;
                    HomeFragment.this.type = ((PlateColumn) list.get(i)).getContentType();
                    ((HomePresenter) HomeFragment.this.mPresenter).selectTab(i);
                    HomeFragment.this.releasePlayer();
                    if (i <= list.size() - 1) {
                        HomeFragment.this.defaultOptions(list, i);
                    }
                }
            });
        }
    }

    private void defaultOptions(List<PlateColumn> list, int i) {
        PlateColumn plateColumn = (PlateColumn) list.get(i);
        if (plateColumn != null) {
            boolean z = false;
            this.tabLayout.showDownHistory(i == 0 ? 1 : 0);
            this.tabLayout.showFilter(plateColumn.isSupportSearch());
            i = this.tabLayout;
            if (plateColumn.getIsUpload() == 1 && SessionManager.getDefault().getSessionBrand().isVideoUpFlag() != null) {
                z = true;
            }
            i.showScan(z);
        }
    }

    public void showColumn(int i) {
        if (i != 0) {
            this.tagViewPager.setCurrentItem(i);
        }
    }

    public void showSecondPage() {
        this.tabLayout.showPageIcon(R.mipmap.common_nav_back_white, new HOnClickListener() {
            public void onMultiClick(View view) {
                HomeFragment.this.onLeftTitleClick();
            }
        });
    }

    public void onSearchTabClick() {
        PlayerManager.getInstance().onRelease();
        SessionManager.getDefault().putCommonCache("key", this.type);
        Bundle bundle = new Bundle();
        bundle.putInt(RouterHub.ARG_SEARCH_TYPE, ((HomePresenter) this.mPresenter).getContentType());
        EventBus.getDefault().post(new PagerData(RouterHub.SEARCH_SEARCH, bundle), PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    public void onFilterTabClick() {
        PlayerManager.getInstance().onRelease();
        Bundle bundle = new Bundle();
        bundle.putInt("type", ((HomePresenter) this.mPresenter).getContentType());
        EventBus.getDefault().post(new PagerData(RouterHub.SEARCH_FILTER, bundle), PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    public void releasePlayer() {
        if (((HomePresenter) this.mPresenter).isUpPlate() || ((HomePresenter) this.mPresenter).fromUpPlate()) {
            PlayerManager.getInstance().onRelease();
            PosterRecyclerViewScrollListener.getInstance().release();
            EventBus.getDefault().post("", PLAY_SCREEN.CLOSE_VIDEO);
        }
    }

    public void onDownLoadTabClick() {
        PlayerManager.getInstance().onRelease();
        PermissionUtil.externalStorage(getActivity(), new RequestPermission() {
            public void onRequestPermissionSuccess() {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), CacheComponent.CACHE_MY_CACHE);
            }

            public void onRequestPermissionFailure(List<String> list) {
                HomeFragment.this.showMessage("请开启存储权限");
            }
        });
    }

    public void onHistoryTabClick() {
        PlayerManager.getInstance().onRelease();
        EventBus.getDefault().post(new PagerData(RouterHub.USER_HISTORY, null), PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    public void onScanTabClick() {
        if (StartActivityUtils.isLogin()) {
            Utils.navigation(AppManager.getAppManager().getTopActivity(), UploadComponent.UPLOAD_TIPS_SERVICE);
        }
    }

    public void onChannelClick() {
        showNewData(false);
        ((HomePresenter) this.mPresenter).handlePlateColumnData();
        EventBus.getDefault().post(new PagerData(HomeComponent.HOME_GROUP_CHANNEL_FRAGMENT, null), PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    public void showTopNotice(List<SessionNotice> list) {
        this.mlMarquee.setVisibility(list.size() != 0 ? 0 : 8);
        this.mlMarquee.setData(list);
        this.mlMarquee.setMarqueeProvider(new -$$Lambda$HomeFragment$ri4x_ozkGCe0p8r8fFAzn4KzNts());
        this.mlMarquee.setItemClick(new -$$Lambda$HomeFragment$CmOjjPMamNOXB1AJ7ZEyuR0fIR0());
    }

    public /* synthetic */ void lambda$showTopNotice$0$HomeFragment(SessionNotice sessionNotice, View view, int i) {
        ((HomePresenter) this.mPresenter).setMarqueeText(sessionNotice, view);
    }

    public /* synthetic */ void lambda$showTopNotice$1$HomeFragment(SessionNotice sessionNotice, int i) {
        ((HomePresenter) this.mPresenter).topNoticeToAD(i);
    }

    protected void onLoadRetry() {
        super.onLoadRetry();
        ((HomePresenter) this.mPresenter).loadColumnData();
    }

    public void addFragments(List<PlateColumn> list) {
        for (PlateColumn plateColumn : list) {
            addPlateFragment(plateColumn);
            if (this.plateColumns == null) {
                this.plateColumns = new ArrayList();
            }
            this.plateColumns.add(plateColumn);
        }
        this.tagViewPager.getAdapter().notifyDataSetChanged();
        this.tabLayout.getSmartTabLayout().setViewPager(this.tagViewPager);
    }

    public void addPlateFragment(PlateColumn plateColumn) {
        Bundle bundle = new Bundle();
        CharSequence plateName = plateColumn.getPlateName();
        bundle.putParcelable("args_column_item", plateColumn);
        if (plateColumn.getPlateType() == 3) {
            this.tagCreator.add(plateName, ColumnFragment.class, bundle);
        } else if (plateColumn.getPlateType() == 4) {
            this.tagCreator.add(plateName, ColumnUpFragment.class, bundle);
        } else {
            this.tagCreator.add(plateName, ColumnFlowFragment.class, bundle);
        }
    }

    public void resetFragment(List<PlateColumn> list) {
        this.tagCreator.create().clear();
        addFragments(list);
    }

    public void setCurrentItem(int i) {
        this.tagViewPager.setCurrentItem(i);
    }

    public void showNewData(boolean z) {
        this.tabLayout.showNew(z);
    }

    public void onDestroy() {
        super.onDestroy();
        this.mlMarquee.release();
    }
}
