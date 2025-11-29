package com.seven.movie.lvideo.mvp.ui.fragment;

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
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout.Tab;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.HFragmentMgr;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.ReflectUtils;
import com.seven.movie.commonservice.app.bean.DispatchOnTouchListener;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerLVideoComponent;
import com.seven.movie.lvideo.mvp.contract.LVideoContract$View;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.lvideo.mvp.model.api.MultiBrandCtl;
import com.seven.movie.lvideo.mvp.presenter.LVideoPresenter;
import com.seven.movie.lvideo.mvp.ui.widget.LVideoTabView;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Route(path = "/little_video/LVideoFragment")
public class LVideoFragment extends HLWBaseFragment<LVideoPresenter> implements LVideoContract$View {
    DispatchOnTouchListener dispatchOnTouchListener = new DispatchOnTouchListener() {
        public boolean onTouch(MotionEvent motionEvent) {
            return LVideoFragment.this.gestureDetector.onTouchEvent(motionEvent);
        }
    };
    private GestureDetector gestureDetector;
    private boolean hasBack = false;
    private boolean isLoadFragment = false;
    private boolean isTouchToUpInfo;
    @BindView(2131427739)
    ImageView ivBack;
    @BindView(2131427741)
    ImageView ivSearch;
    private List<LittleVideoTab> lVideoModels = new ArrayList();
    private MultiBrandCtl pMultiBrandCtl;
    @BindView(2131428159)
    RelativeLayout rlUpload;
    @BindView(2131428348)
    TabLayout tlLvContainer;
    @BindView(2131428740)
    ViewPager2 vpLvContainer;

    class LVideoAdapter extends FragmentStateAdapter {
        public LVideoAdapter(@NonNull Fragment fragment) {
            super(fragment);
        }

        @NonNull
        public Fragment createFragment(int i) {
            return ((LittleVideoTab) LVideoFragment.this.lVideoModels.get(i)).tabFragment;
        }

        public int getItemCount() {
            return LVideoFragment.this.lVideoModels.size();
        }
    }

    public void setData(@Nullable Object obj) {
    }

    public static LVideoFragment newInstance() {
        Fragment lVideoFragment = new LVideoFragment();
        lVideoFragment.setArguments(new Bundle());
        return lVideoFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVideoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_l_video, viewGroup, false);
    }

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
        HLWBaseFragment hLWBaseFragment = ((LittleVideoTab) this.lVideoModels.get(viewPager2.getCurrentItem())).tabFragment;
        if (hLWBaseFragment instanceof LVAttentionFragment) {
            ((LVAttentionFragment) hLWBaseFragment).doRefresh();
        } else if (hLWBaseFragment instanceof LVRecommendFragment) {
            ((LVRecommendFragment) hLWBaseFragment).doRefresh();
        } else if (hLWBaseFragment instanceof LVHotFragment) {
            ((LVHotFragment) hLWBaseFragment).doRefresh();
        }
        return true;
    }

    public void initWidget() {
        super.initWidget();
        initGesture();
        initViewData();
        initLoadingView();
        this.vpLvContainer.setAdapter(new LVideoAdapter(this));
        new TabLayoutMediator(this.tlLvContainer, this.vpLvContainer, true, false, new TabConfigurationStrategy() {
            public void onConfigureTab(@NonNull Tab tab, int i) {
                View lVideoTabView = new LVideoTabView(LVideoFragment.this.getContext());
                lVideoTabView.setTitle(((LittleVideoTab) LVideoFragment.this.lVideoModels.get(i)).title);
                if (i == 0) {
                    lVideoTabView.selectedStyle();
                } else {
                    lVideoTabView.defaultStyle();
                }
                tab.setCustomView(lVideoTabView);
            }
        }).attach();
        this.tlLvContainer.addOnTabSelectedListener(new TabLayout$OnTabSelectedListener() {
            public void onTabSelected(Tab tab) {
                Tree tag = Timber.tag("LLL");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onTabSelected  position:");
                stringBuilder.append(tab.getPosition());
                tag.i(stringBuilder.toString(), new Object[0]);
                ((LVideoTabView) tab.getCustomView()).selectedStyle();
                LVideoFragment.this.videoResume();
            }

            public void onTabUnselected(Tab tab) {
                Tree tag = Timber.tag("LLL");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onTabUnselected  position:");
                stringBuilder.append(tab.getPosition());
                tag.i(stringBuilder.toString(), new Object[0]);
                ((LVideoTabView) tab.getCustomView()).defaultStyle();
                tab = ((LittleVideoTab) LVideoFragment.this.lVideoModels.get(tab.getPosition())).tabFragment;
                if (tab instanceof LVAttentionFragment) {
                    ((LVAttentionFragment) tab).onVideoDestroy();
                } else if (tab instanceof LVRecommendFragment) {
                    ((LVRecommendFragment) tab).onVideoDestroy();
                }
            }

            public void onTabReselected(Tab tab) {
                Tree tag = Timber.tag("LLL");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onTabReselected position:");
                stringBuilder.append(tab.getPosition());
                tag.i(stringBuilder.toString(), new Object[0]);
            }
        });
        this.ivSearch.setOnClickListener(new HOnClickListener(1500) {
            public void onMultiClick(View view) {
                LVideoPlayerManager.getInstance().onRelease();
                view = new Bundle();
                view.putInt(RouterHub.ARG_SEARCH_TYPE, 6);
                boolean access$100 = LVideoFragment.this.hasBack;
                String str = RouterHub.ARG_SEARCH_INTO_LOCATION;
                if (access$100) {
                    view.putInt(str, 1);
                } else {
                    view.putInt(str, 2);
                }
                EventBus.getDefault().post(new PagerData(RouterHub.SEARCH_SEARCH, view), PLAYER_CONTAINER.INTO_ACTIVITY);
                HFragmentMgr.getInstance().changeFrontFragment("SearchNewFragment");
            }
        });
        this.ivBack.setOnClickListener(new HOnClickListener(1500) {
            public void onMultiClick(View view) {
                LVideoFragment.this.getActivity().onBackPressed();
            }
        });
    }

    public void initGesture() {
        this.gestureDetector = new GestureDetector(getActivity(), new LVideoFragment$6(this));
        try {
            ReflectUtils.reflect(getActivity()).method("registerOnTouchListener", new Object[]{this.dispatchOnTouchListener}).get();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showBackView(boolean z) {
        this.hasBack = z;
        this.ivBack.setVisibility(z ? false : true);
    }

    public void videoResume() {
        List list = this.lVideoModels;
        if (list != null && list.size() != 0) {
            if (this.vpLvContainer != null) {
                new Handler().postDelayed(new LVideoFragment$7(this), 100);
            }
        }
    }

    public void showUpload(boolean z) {
        this.rlUpload.setVisibility(z ? false : true);
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        ReflectUtils.reflect(((LittleVideoTab) this.lVideoModels.get(this.vpLvContainer.getCurrentItem())).tabFragment).field("mHidden", Boolean.valueOf(z));
        if (z) {
            LVideoPlayerManager.getInstance().onRelease();
        } else {
            ((LittleVideoTab) this.lVideoModels.get(this.vpLvContainer.getCurrentItem())).tabFragment.onPageResume();
        }
    }

    public void onPagePause() {
        super.onPagePause();
        this.isTouchToUpInfo = true;
    }

    public void onPageResume() {
        super.onPageResume();
        this.isTouchToUpInfo = false;
        if (!this.isLoadFragment) {
            initImmersionBar();
            this.isLoadFragment = true;
            this.vpLvContainer.setCurrentItem(this.pMultiBrandCtl.providerShowTabPosition(), false);
        }
    }

    public void showLoadingView() {
        this.loadingDialog.showDialog();
    }

    public void hiddenLoading() {
        this.loadingDialog.hiddenDialog();
    }

    @OnClick({2131428159})
    public void onClick(View view) {
        view = view.getId();
        if (!AntiShake.check(Integer.valueOf(view)) && view == R.id.rl_upload) {
            ((LVideoPresenter) this.mPresenter).getUploadConfig();
        }
    }
}
