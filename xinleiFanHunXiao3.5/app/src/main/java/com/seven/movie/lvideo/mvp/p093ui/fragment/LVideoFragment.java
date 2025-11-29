package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.AntiShake;
import com.common.use.delayclick.HOnClickListener;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.HFragmentMgr;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.ReflectUtils;
import com.seven.movie.commonservice.app.bean.DispatchOnTouchListener;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.LVideoContract;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.lvideo.mvp.model.api.MultiBrandCtl;
import com.seven.movie.lvideo.mvp.p093ui.widget.LVideoTabView;
import com.seven.movie.lvideo.mvp.presenter.LVideoPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerLVideoComponent;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

@Route(path = "/little_video/LVideoFragment")
/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment */
/* loaded from: classes14.dex */
public class LVideoFragment extends HLWBaseFragment<LVideoPresenter> implements LVideoContract.View {
    private GestureDetector gestureDetector;
    private boolean isTouchToUpInfo;
    @BindView(2131427740)
    ImageView ivBack;
    @BindView(2131427742)
    ImageView ivSearch;
    private MultiBrandCtl pMultiBrandCtl;
    @BindView(2131428164)
    RelativeLayout rlUpload;
    @BindView(2131428354)
    TabLayout tlLvContainer;
    @BindView(2131428747)
    ViewPager2 vpLvContainer;
    private List<LittleVideoTab> lVideoModels = new ArrayList();
    private boolean isLoadFragment = false;
    private boolean hasBack = false;
    DispatchOnTouchListener dispatchOnTouchListener = new DispatchOnTouchListener() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment.5
        @Override // com.seven.movie.commonservice.app.bean.DispatchOnTouchListener
        public boolean onTouch(MotionEvent motionEvent) {
            return LVideoFragment.this.gestureDetector.onTouchEvent(motionEvent);
        }
    };

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static LVideoFragment newInstance() {
        LVideoFragment lVideoFragment = new LVideoFragment();
        lVideoFragment.setArguments(new Bundle());
        return lVideoFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVideoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4717R.C4724layout.fragment_l_video, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionProxy.statusBarWhiteFont();
    }

    private void initViewData() {
        this.pMultiBrandCtl = (MultiBrandCtl) RunEnv.getInstance().fetchMultiBrandCtl("com.seven.movie.lvideo");
        this.lVideoModels = this.pMultiBrandCtl.providerLVideoModel();
    }

    public boolean doRefresh() {
        ViewPager2 viewPager2 = this.vpLvContainer;
        if (viewPager2 == null) {
            return false;
        }
        HLWBaseFragment hLWBaseFragment = this.lVideoModels.get(viewPager2.getCurrentItem()).tabFragment;
        if (hLWBaseFragment instanceof LVAttentionFragment) {
            ((LVAttentionFragment) hLWBaseFragment).doRefresh();
            return true;
        } else if (hLWBaseFragment instanceof LVRecommendFragment) {
            ((LVRecommendFragment) hLWBaseFragment).doRefresh();
            return true;
        } else if (!(hLWBaseFragment instanceof LVHotFragment)) {
            return true;
        } else {
            ((LVHotFragment) hLWBaseFragment).doRefresh();
            return true;
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initGesture();
        initViewData();
        initLoadingView();
        this.vpLvContainer.setAdapter(new LVideoAdapter(this));
        new TabLayoutMediator(this.tlLvContainer, this.vpLvContainer, true, false, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment.1
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int i) {
                LVideoTabView lVideoTabView = new LVideoTabView(LVideoFragment.this.getContext());
                lVideoTabView.setTitle(((LittleVideoTab) LVideoFragment.this.lVideoModels.get(i)).title);
                if (i == 0) {
                    lVideoTabView.selectedStyle();
                } else {
                    lVideoTabView.defaultStyle();
                }
                tab.setCustomView(lVideoTabView);
            }
        }).attach();
        this.tlLvContainer.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment.2
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                Timber.Tree tag = Timber.tag("LLL");
                tag.mo18i("onTabSelected  position:" + tab.getPosition(), new Object[0]);
                ((LVideoTabView) tab.getCustomView()).selectedStyle();
                LVideoFragment.this.videoResume();
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
                Timber.Tree tag = Timber.tag("LLL");
                tag.mo18i("onTabUnselected  position:" + tab.getPosition(), new Object[0]);
                ((LVideoTabView) tab.getCustomView()).defaultStyle();
                HLWBaseFragment hLWBaseFragment = ((LittleVideoTab) LVideoFragment.this.lVideoModels.get(tab.getPosition())).tabFragment;
                if (hLWBaseFragment instanceof LVAttentionFragment) {
                    ((LVAttentionFragment) hLWBaseFragment).onVideoDestroy();
                } else if (hLWBaseFragment instanceof LVRecommendFragment) {
                    ((LVRecommendFragment) hLWBaseFragment).onVideoDestroy();
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
                Timber.Tree tag = Timber.tag("LLL");
                tag.mo18i("onTabReselected position:" + tab.getPosition(), new Object[0]);
            }
        });
        this.ivSearch.setOnClickListener(new HOnClickListener(1500) { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                LVideoPlayerManager.getInstance().onRelease();
                Bundle bundle = new Bundle();
                bundle.putInt(RouterHub.ARG_SEARCH_TYPE, 6);
                if (LVideoFragment.this.hasBack) {
                    bundle.putInt(RouterHub.ARG_SEARCH_INTO_LOCATION, 1);
                } else {
                    bundle.putInt(RouterHub.ARG_SEARCH_INTO_LOCATION, 2);
                }
                EventBus.getDefault().post(new PagerData(RouterHub.SEARCH_SEARCH, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
                HFragmentMgr.getInstance().changeFrontFragment("SearchNewFragment");
            }
        });
        this.ivBack.setOnClickListener(new HOnClickListener(1500) { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                LVideoFragment.this.getActivity().onBackPressed();
            }
        });
    }

    public void initGesture() {
        this.gestureDetector = new GestureDetector(getActivity(), new GestureDetector.SimpleOnGestureListener() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment.6
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (LVideoFragment.this.isVisible() && !LVideoFragment.this.isTouchToUpInfo) {
                    float x = motionEvent.getX() - motionEvent2.getX();
                    if (LVideoFragment.this.vpLvContainer.getCurrentItem() == LVideoFragment.this.lVideoModels.size() - 1 && x > 200.0f && x > Math.abs(motionEvent.getY() - motionEvent2.getY())) {
                        ((LVRecommendFragment) ((LittleVideoTab) LVideoFragment.this.lVideoModels.get(LVideoFragment.this.vpLvContainer.getCurrentItem())).tabFragment).onUserInfo();
                        LVideoFragment.this.isTouchToUpInfo = true;
                        return true;
                    }
                }
                return false;
            }
        });
        try {
            ReflectUtils.reflect(getActivity()).method("registerOnTouchListener", this.dispatchOnTouchListener).get();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.seven.movie.lvideo.mvp.contract.LVideoContract.View
    public void showBackView(boolean z) {
        this.hasBack = z;
        this.ivBack.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.LVideoContract.View
    public void videoResume() {
        List<LittleVideoTab> list = this.lVideoModels;
        if (list != null && list.size() != 0 && this.vpLvContainer != null) {
            new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment.7
                @Override // java.lang.Runnable
                public void run() {
                    LVideoFragment lVideoFragment = LVideoFragment.this;
                    if (lVideoFragment.vpLvContainer != null) {
                        HLWBaseFragment hLWBaseFragment = ((LittleVideoTab) lVideoFragment.lVideoModels.get(LVideoFragment.this.vpLvContainer.getCurrentItem())).tabFragment;
                        if (hLWBaseFragment instanceof LVideoBaseFragment) {
                            ((LVideoBaseFragment) hLWBaseFragment).onPageResume();
                        }
                    }
                }
            }, 100L);
        }
    }

    @Override // com.seven.movie.lvideo.mvp.contract.LVideoContract.View
    public void showUpload(boolean z) {
        this.rlUpload.setVisibility(z ? 0 : 8);
    }

    /* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment$LVideoAdapter */
    /* loaded from: classes14.dex */
    class LVideoAdapter extends FragmentStateAdapter {
        public LVideoAdapter(@NonNull Fragment fragment) {
            super(fragment);
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NonNull
        public Fragment createFragment(int i) {
            return ((LittleVideoTab) LVideoFragment.this.lVideoModels.get(i)).tabFragment;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return LVideoFragment.this.lVideoModels.size();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        ReflectUtils.reflect(this.lVideoModels.get(this.vpLvContainer.getCurrentItem()).tabFragment).field("mHidden", Boolean.valueOf(z));
        if (z) {
            LVideoPlayerManager.getInstance().onRelease();
        } else {
            this.lVideoModels.get(this.vpLvContainer.getCurrentItem()).tabFragment.onPageResume();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPagePause() {
        super.onPagePause();
        this.isTouchToUpInfo = true;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
        this.isTouchToUpInfo = false;
        if (!this.isLoadFragment) {
            initImmersionBar();
            this.isLoadFragment = true;
            this.vpLvContainer.setCurrentItem(this.pMultiBrandCtl.providerShowTabPosition(), false);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.loadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.loadingDialog.hiddenDialog();
    }

    @OnClick({2131428164})
    public void onClick(View view) {
        int id = view.getId();
        if (!AntiShake.check(Integer.valueOf(id)) && id == C4717R.C4722id.rl_upload) {
            ((LVideoPresenter) this.mPresenter).getUploadConfig();
        }
    }
}
