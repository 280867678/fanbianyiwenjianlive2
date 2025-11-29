package com.seven.movie.home.mvp.p080ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.ArrayUtils;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.PermissionUtil;
import com.ogaclejapan.smarttablayout.utils.p052v4.FragmentPagerItems;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonres.view.HViewPager;
import com.seven.movie.commonres.viewpager.FragmentNewStatePagerItemAdapter;
import com.seven.movie.commonres.widget.avtab.ClickTabListener;
import com.seven.movie.commonres.widget.avtab.MovieTabLayout;
import com.seven.movie.commonres.widget.marquee.MarqueeItemClick;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.contract.HomeContract;
import com.seven.movie.home.mvp.presenter.HomePresenter;
import com.seven.movie.home.p079di.component.DaggerHomeComponent;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.HomeComponent.HOME_FRAGMENT)
/* renamed from: com.seven.movie.home.mvp.ui.fragment.HomeFragment */
/* loaded from: classes12.dex */
public class HomeFragment extends HLWBaseFragment<HomePresenter> implements HomeContract.View, ClickTabListener {
    private MarqueeLayout mlMarquee;
    private List<PlateColumn> plateColumns;
    private MovieTabLayout tabLayout;
    private FragmentNewStatePagerItemAdapter tagAdapter;
    private FragmentPagerItems.Creator tagCreator;
    private HViewPager tagViewPager;
    private int type;

    @Override // com.seven.movie.commonres.widget.avtab.ClickTabListener
    public void onTabChange(int i) {
    }

    @Override // com.seven.movie.home.mvp.contract.HomeContract.View
    public void showGameModel(boolean z) {
    }

    public static HomeFragment newInstance() {
        HomeFragment homeFragment = new HomeFragment();
        homeFragment.setArguments(new Bundle());
        return homeFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerHomeComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4541R.C4548layout.fragment_home, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.tabLayout = (MovieTabLayout) getView().findViewById(C4541R.C4546id.movie_tab_layout);
        this.mlMarquee = (MarqueeLayout) findViewById(C4541R.C4546id.ml_layout);
        this.mlMarquee.setRightViewShow(false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionProxy.statusBarWhiteFont();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
        initImmersionBar();
    }

    @Override // com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (!PlayerShareUtils.INSTANCE.hasSharePlayer()) {
            PlayerManager.getInstance().onPause();
        }
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
        PlayerManager.getInstance().onRelease();
    }

    @Override // com.seven.movie.home.mvp.contract.HomeContract.View
    public void initTabView(List<PlateColumn> list) {
        this.plateColumns = list;
        this.tabLayout.setClickTabListener(this);
        this.tagCreator = FragmentPagerItems.with(getContext());
        this.tagAdapter = new FragmentNewStatePagerItemAdapter(getChildFragmentManager(), this.tagCreator.create());
        this.tagViewPager = (HViewPager) getView().findViewById(C4541R.C4546id.view_pager);
        defaultOptions(this.plateColumns, 0);
        for (PlateColumn plateColumn : this.plateColumns) {
            addPlateFragment(plateColumn);
        }
        this.tagViewPager.setAdapter(this.tagAdapter);
        this.tabLayout.getSmartTabLayout().setViewPager(this.tagViewPager);
        addViewPagerItemChange(this.plateColumns);
    }

    private void addViewPagerItemChange(final List<PlateColumn> list) {
        if (!ArrayUtils.isEmpty(list)) {
            ((HomePresenter) this.mPresenter).selectTab(0);
            if (list.size() > 0) {
                PlateColumn plateColumn = list.get(0);
                if (plateColumn != null) {
                    this.tabLayout.showDownHistory(true);
                    this.tabLayout.showFilter(plateColumn.isSupportSearch());
                } else {
                    return;
                }
            }
            this.tabLayout.getSmartTabLayout().setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.home.mvp.ui.fragment.HomeFragment.1
                int position = 0;

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int i) {
                    ((HomePresenter) ((BaseFragment) HomeFragment.this).mPresenter).setLastPlateColumn((PlateColumn) list.get(this.position));
                    this.position = i;
                    HomeFragment.this.type = ((PlateColumn) list.get(i)).getContentType();
                    ((HomePresenter) ((BaseFragment) HomeFragment.this).mPresenter).selectTab(i);
                    HomeFragment.this.releasePlayer();
                    if (i <= list.size() - 1) {
                        HomeFragment.this.defaultOptions(list, i);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void defaultOptions(List<PlateColumn> list, int i) {
        PlateColumn plateColumn = list.get(i);
        if (plateColumn != null) {
            boolean z = false;
            this.tabLayout.showDownHistory(i == 0);
            this.tabLayout.showFilter(plateColumn.isSupportSearch());
            MovieTabLayout movieTabLayout = this.tabLayout;
            if (plateColumn.getIsUpload() == 1 && SessionManager.getDefault().getSessionBrand().isVideoUpFlag()) {
                z = true;
            }
            movieTabLayout.showScan(z);
        }
    }

    @Override // com.seven.movie.home.mvp.contract.HomeContract.View
    public void showColumn(int i) {
        if (i != 0) {
            this.tagViewPager.setCurrentItem(i);
        }
    }

    @Override // com.seven.movie.home.mvp.contract.HomeContract.View
    public void showSecondPage() {
        this.tabLayout.showPageIcon(C4541R.mipmap.common_nav_back_white, new HOnClickListener() { // from class: com.seven.movie.home.mvp.ui.fragment.HomeFragment.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                HomeFragment.this.onLeftTitleClick();
            }
        });
    }

    @Override // com.seven.movie.commonres.widget.avtab.ClickTabListener
    public void onSearchTabClick() {
        PlayerManager.getInstance().onRelease();
        SessionManager.getDefault().putCommonCache("key", this.type);
        Bundle bundle = new Bundle();
        bundle.putInt(RouterHub.ARG_SEARCH_TYPE, ((HomePresenter) this.mPresenter).getContentType());
        EventBus.getDefault().post(new PagerData(RouterHub.SEARCH_SEARCH, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    @Override // com.seven.movie.commonres.widget.avtab.ClickTabListener
    public void onFilterTabClick() {
        PlayerManager.getInstance().onRelease();
        Bundle bundle = new Bundle();
        bundle.putInt("type", ((HomePresenter) this.mPresenter).getContentType());
        EventBus.getDefault().post(new PagerData(RouterHub.SEARCH_FILTER, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    public void releasePlayer() {
        if (((HomePresenter) this.mPresenter).isUpPlate() || ((HomePresenter) this.mPresenter).fromUpPlate()) {
            PlayerManager.getInstance().onRelease();
            PosterRecyclerViewScrollListener.getInstance().release();
            EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.CLOSE_VIDEO);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.ClickTabListener
    public void onDownLoadTabClick() {
        PlayerManager.getInstance().onRelease();
        PermissionUtil.externalStorage(getActivity(), new PermissionUtil.RequestPermission() { // from class: com.seven.movie.home.mvp.ui.fragment.HomeFragment.3
            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionSuccess() {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CacheComponent.CACHE_MY_CACHE);
            }

            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionFailure(List<String> list) {
                HomeFragment.this.showMessage("请开启存储权限");
            }
        });
    }

    @Override // com.seven.movie.commonres.widget.avtab.ClickTabListener
    public void onHistoryTabClick() {
        PlayerManager.getInstance().onRelease();
        EventBus.getDefault().post(new PagerData(RouterHub.USER_HISTORY, null), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    @Override // com.seven.movie.commonres.widget.avtab.ClickTabListener
    public void onScanTabClick() {
        if (StartActivityUtils.isLogin()) {
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.UploadComponent.UPLOAD_TIPS_SERVICE);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.ClickTabListener
    public void onChannelClick() {
        showNewData(false);
        ((HomePresenter) this.mPresenter).handlePlateColumnData();
        EventBus.getDefault().post(new PagerData(RouterHub.HomeComponent.HOME_GROUP_CHANNEL_FRAGMENT, null), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    @Override // com.seven.movie.home.mvp.contract.HomeContract.View
    public void showTopNotice(List<SessionNotice> list) {
        this.mlMarquee.setVisibility(list.size() != 0 ? 0 : 8);
        this.mlMarquee.setData(list);
        this.mlMarquee.setMarqueeProvider(new MarqueeProvider() { // from class: com.seven.movie.home.mvp.ui.fragment.-$$Lambda$HomeFragment$ri4x_ozkGCe0p8r8fFAzn4KzNts
            @Override // com.seven.movie.commonres.widget.marquee.MarqueeProvider
            public /* synthetic */ View providerItemView() {
                return MarqueeProvider.CC.$default$providerItemView(this);
            }

            @Override // com.seven.movie.commonres.widget.marquee.MarqueeProvider
            public final void setUpItem(Object obj, View view, int i) {
                HomeFragment.this.lambda$showTopNotice$0$HomeFragment((SessionNotice) obj, view, i);
            }
        });
        this.mlMarquee.setItemClick(new MarqueeItemClick() { // from class: com.seven.movie.home.mvp.ui.fragment.-$$Lambda$HomeFragment$CmOjjPMamNOXB1AJ7ZEyuR0fIR0
            @Override // com.seven.movie.commonres.widget.marquee.MarqueeItemClick
            public final void onItemClick(Object obj, int i) {
                HomeFragment.this.lambda$showTopNotice$1$HomeFragment((SessionNotice) obj, i);
            }
        });
    }

    public /* synthetic */ void lambda$showTopNotice$0$HomeFragment(SessionNotice sessionNotice, View view, int i) {
        ((HomePresenter) this.mPresenter).setMarqueeText(sessionNotice, view);
    }

    public /* synthetic */ void lambda$showTopNotice$1$HomeFragment(SessionNotice sessionNotice, int i) {
        ((HomePresenter) this.mPresenter).topNoticeToAD(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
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
        String plateName = plateColumn.getPlateName();
        bundle.putParcelable("args_column_item", plateColumn);
        if (plateColumn.getPlateType() == 3) {
            this.tagCreator.add(plateName, ColumnFragment.class, bundle);
        } else if (plateColumn.getPlateType() == 4) {
            this.tagCreator.add(plateName, ColumnUpFragment.class, bundle);
        } else {
            this.tagCreator.add(plateName, ColumnFlowFragment.class, bundle);
        }
    }

    @Override // com.seven.movie.home.mvp.contract.HomeContract.View
    public void resetFragment(List<PlateColumn> list) {
        this.tagCreator.create().clear();
        addFragments(list);
    }

    @Override // com.seven.movie.home.mvp.contract.HomeContract.View
    public void setCurrentItem(int i) {
        this.tagViewPager.setCurrentItem(i);
    }

    @Override // com.seven.movie.home.mvp.contract.HomeContract.View
    public void showNewData(boolean z) {
        this.tabLayout.showNew(z);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mlMarquee.release();
    }
}
