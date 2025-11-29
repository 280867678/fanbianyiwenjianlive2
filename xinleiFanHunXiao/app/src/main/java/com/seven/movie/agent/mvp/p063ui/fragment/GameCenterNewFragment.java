package com.seven.movie.agent.mvp.p063ui.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.agent.C3727R;
import com.seven.movie.agent.mvp.adapter.GameHorizontalAdapter;
import com.seven.movie.agent.mvp.contract.GameCenterNewContract;
import com.seven.movie.agent.mvp.presenter.GameCenterNewPresenter;
import com.seven.movie.agent.mvp.view.GameSlideView;
import com.seven.movie.agent.p062di.component.DaggerGameCenterNewComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LVLoadingAdapter;
import com.seven.movie.commonres.utils.GameWebview;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.utils.data.GamePlayerDetailHelper;
import com.seven.movie.commonres.widget.HorizontalRecyclerView;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonres.widget.marquee.MarqueeItemClick;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider;
import com.seven.movie.commonres.widget.slidinguppanel.SlidingUpPanelLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import java.util.List;

@Route(path = RouterHub.AGENT_GAME_CENTER_NEW)
/* renamed from: com.seven.movie.agent.mvp.ui.fragment.GameCenterNewFragment */
/* loaded from: classes9.dex */
public class GameCenterNewFragment extends HLWBaseFragment<GameCenterNewPresenter> implements GameCenterNewContract.View {
    private List<GameCenterp> data;
    @BindView(2131427558)
    FrameLayout flWebview;
    private int gameWebHeight;
    public Gamep gamep;
    @BindView(2131427574)
    GameSlideView gsvView;
    private int itemScrollX;
    private GameHorizontalAdapter mGameHorizontalAdapter;
    LinearLayoutManager mLinearLayoutManager;
    @BindView(2131427767)
    MarqueeLayout mlMarquee;
    @BindView(2131427892)
    RelativeLayout rlRoot;
    @BindView(2131427911)
    HorizontalRecyclerView rvList;
    @BindView(2131427946)
    SlidingUpPanelLayout slidingLayout;
    @BindView(2131428100)
    TextView tvError;
    private PMWebview webview;
    private boolean isFirstLoadGameData = true;
    private int position = 0;
    private boolean isActivity = false;

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean hasCreateAnim() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useLoadingView() {
        return false;
    }

    public static GameCenterNewFragment newInstance() {
        GameCenterNewFragment gameCenterNewFragment = new GameCenterNewFragment();
        gameCenterNewFragment.setArguments(new Bundle());
        return gameCenterNewFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerGameCenterNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C3727R.C3734layout.fragment_game_center_new, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(C3727R.C3730color.public_black));
        return onCreateView;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed(View view) {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.from(new LVLoadingAdapter()).wrap(view).withRetry(new Runnable() { // from class: com.seven.movie.agent.mvp.ui.fragment.GameCenterNewFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    ((GameCenterNewPresenter) ((BaseFragment) GameCenterNewFragment.this).mPresenter).queryGameList();
                }
            });
            this.mGloadingHolder.withData("暂无游戏");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        super.initTitleBarView();
        this.isActivity = getArguments().getBoolean(ApiConstant.IS_ACTIVITY, false);
        if (this.isActivity) {
            this.mTitleBarView.hasBackAndTitle("游戏中心");
        } else {
            this.mTitleBarView.hasOnlyTitle("游戏中心");
        }
        this.mTitleBarView.setTitleBarBg(C3727R.C3730color.lv_background);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLeftTitleClick() {
        if (this.isActivity) {
            getActivity().finish();
        } else {
            super.onLeftTitleClick();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initLoadingView();
        initLoadingStatusViewIfNeed(this.rlRoot);
        this.mlMarquee.setRightViewShow(false);
        this.itemScrollX = (int) DeviceUtils.dpToPixel(getActivity(), 68.0f);
        initRecyclerView();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        P p = this.mPresenter;
        if (((GameCenterNewPresenter) p).isEnterApplet) {
            ((GameCenterNewPresenter) p).isEnterApplet = false;
            randomSetGame();
        }
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void setGameData(List<GameCenterp> list) {
        this.data = list;
    }

    public void initRecyclerView() {
        this.mLinearLayoutManager = new LinearLayoutManager(getHActivity(), 0, false) { // from class: com.seven.movie.agent.mvp.ui.fragment.GameCenterNewFragment.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.rvList.setLayoutManager(this.mLinearLayoutManager);
        this.mGameHorizontalAdapter = new GameHorizontalAdapter();
        this.rvList.setAdapter(this.mGameHorizontalAdapter);
        this.mGameHorizontalAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.GameCenterNewFragment.3
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                GameCenterNewFragment.this.selectPositionData(i);
            }
        });
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void loadWebView(String str, String str2, int i) {
        if (this.webview == null) {
            this.webview = new PMWebview(getActivity());
            this.flWebview.addView(this.webview);
        }
        this.gameWebHeight = new GameWebview(getActivity(), this.webview, StringUtils.emptyString(str)).getWHeight();
        this.webview.getLayoutParams().height = this.gameWebHeight;
        this.flWebview.getLayoutParams().height = this.gameWebHeight;
        this.webview.requestLayout();
        this.flWebview.requestLayout();
        this.webview.loadUrl(str);
        setBottomGameList(this.contentLayout.getHeight(), this.gameWebHeight);
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void setBottomGameHeight(int i) {
        this.slidingLayout.setPanelHeight(i);
        if (this.isFirstLoadGameData) {
            this.isFirstLoadGameData = false;
            this.gsvView.setSlidingUpPanelLayout(this.slidingLayout);
            this.gsvView.setData(this, this.data);
        }
    }

    public void setBottomGameList(int i, int i2) {
        ((GameCenterNewPresenter) this.mPresenter).getBottomGameHeight(i, i2);
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void setGameDetailData(List<Gamep> list) {
        this.mGameHorizontalAdapter.setNewData(list);
        randomSetGame();
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void showGameError() {
        this.tvError.setVisibility(0);
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void showGameSuccess() {
        this.tvError.setVisibility(8);
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void showNewLoading() {
        this.loadingDialog.showDialog();
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void hideNewLoading() {
        this.loadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void setGamep(Gamep gamep) {
        this.gamep = gamep;
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void destoryWebview() {
        PMWebview pMWebview = this.webview;
        if (pMWebview != null) {
            pMWebview.loadUrl("");
            this.webview.pauseTimers();
            this.webview.resumeTimers();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        clearWebviewData();
        destoryWebview();
        this.mlMarquee.release();
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void showTopNotice(List<SessionNotice> list) {
        this.mlMarquee.setVisibility(list.size() != 0 ? 0 : 8);
        this.mlMarquee.setData(list);
        this.mlMarquee.setMarqueeProvider(new MarqueeProvider() { // from class: com.seven.movie.agent.mvp.ui.fragment.-$$Lambda$GameCenterNewFragment$PzRTrKYn1VuT9tKeRpzbEBx6P4g
            @Override // com.seven.movie.commonres.widget.marquee.MarqueeProvider
            public /* synthetic */ View providerItemView() {
                return MarqueeProvider.CC.$default$providerItemView(this);
            }

            @Override // com.seven.movie.commonres.widget.marquee.MarqueeProvider
            public final void setUpItem(Object obj, View view, int i) {
                GameCenterNewFragment.this.lambda$showTopNotice$0$GameCenterNewFragment((SessionNotice) obj, view, i);
            }
        });
        this.mlMarquee.setItemClick(new MarqueeItemClick() { // from class: com.seven.movie.agent.mvp.ui.fragment.-$$Lambda$GameCenterNewFragment$9ZJXM14ol9PikRKgRyT20HWbuaM
            @Override // com.seven.movie.commonres.widget.marquee.MarqueeItemClick
            public final void onItemClick(Object obj, int i) {
                GameCenterNewFragment.this.lambda$showTopNotice$1$GameCenterNewFragment((SessionNotice) obj, i);
            }
        });
    }

    public /* synthetic */ void lambda$showTopNotice$0$GameCenterNewFragment(SessionNotice sessionNotice, View view, int i) {
        ((GameCenterNewPresenter) this.mPresenter).setMarqueeText(sessionNotice, view);
    }

    public /* synthetic */ void lambda$showTopNotice$1$GameCenterNewFragment(SessionNotice sessionNotice, int i) {
        ((GameCenterNewPresenter) this.mPresenter).topNoticeToAD(i);
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void clearWebviewData() {
        Gamep gamep = this.gamep;
        if (gamep != null) {
            if (gamep.getId() != 0) {
                ((GameCenterNewPresenter) this.mPresenter).exitRecord(this.gamep.getId());
            }
            if (this.webview != null && StringUtils.equalsIgnoreCase(this.gamep.getPlatformCode(), "dd")) {
                this.webview.loadUrl("javascript:WhLeaveGame()");
            }
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            clearWebviewData();
            destoryWebview();
            return;
        }
        randomSetGame();
    }

    public void randomSetGame() {
        int random = NumberUtils.getRandom(this.mGameHorizontalAdapter.getData().size() - 1);
        smoothScrollGameList(random);
        selectPositionData(random);
    }

    public void selectPositionData(int i) {
        GameHorizontalAdapter gameHorizontalAdapter = this.mGameHorizontalAdapter;
        if (gameHorizontalAdapter != null && gameHorizontalAdapter.getData().size() != 0) {
            this.position = i;
            clearWebviewData();
            destoryWebview();
            this.gamep = this.mGameHorizontalAdapter.getData().get(i);
            GamePlayerDetailHelper.INSTANCE.getHandleGamepSelectPosition(this.mGameHorizontalAdapter.getData(), i);
            ((GameCenterNewPresenter) this.mPresenter).loginGame(this.gamep);
            this.mGameHorizontalAdapter.notifyDataSetChanged();
        }
    }

    public void smoothScrollGameList(int i) {
        HorizontalRecyclerView horizontalRecyclerView = this.rvList;
        horizontalRecyclerView.smoothScrollBy(this.itemScrollX * (i - this.position), (int) horizontalRecyclerView.getY());
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterNewContract.View
    public void addHistory() {
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.agent.mvp.ui.fragment.-$$Lambda$GameCenterNewFragment$0e2maSBuA1HkPAPdJTCQLLcS_dw
            @Override // java.lang.Runnable
            public final void run() {
                GameCenterNewFragment.this.lambda$addHistory$2$GameCenterNewFragment();
            }
        }, 500L);
    }

    public /* synthetic */ void lambda$addHistory$2$GameCenterNewFragment() {
        this.gsvView.addHistoryRefresh();
    }
}
