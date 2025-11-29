package com.seven.movie.agent.mvp.p063ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.adapter.GameCenterAdapter;
import com.seven.movie.agent.mvp.adapter.GameTitleAdapter;
import com.seven.movie.agent.mvp.contract.GameCenterKContract;
import com.seven.movie.agent.mvp.presenter.GameCenterKPresenter;
import com.seven.movie.agent.p062di.component.DaggerGameCenterKComponent;
import com.seven.movie.agent.p062di.module.GameCenterKModule;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.game.bean.GameGiftp;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.wallet.bean.GameCenterListp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.AGENT_GAME_CENTER_K)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010-\u001a\u00020\u0012H\u0014J\b\u0010.\u001a\u00020 H\u0016J\b\u0010/\u001a\u00020 H\u0016J\u000e\u00100\u001a\b\u0012\u0004\u0012\u00020+01H\u0016J\b\u00102\u001a\u00020)H\u0016J\b\u00103\u001a\u00020)H\u0002J\b\u00104\u001a\u00020)H\u0002J\b\u00105\u001a\u00020)H\u0016J\u0010\u00106\u001a\u00020)2\u0006\u00107\u001a\u000208H\u0014J\b\u00109\u001a\u00020)H\u0002J\b\u0010:\u001a\u00020)H\u0014J$\u0010;\u001a\u0002082\u0006\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\b\u0010B\u001a\u00020)H\u0016J\u0012\u0010C\u001a\u00020)2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J&\u0010D\u001a\u0004\u0018\u0001082\u0006\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\b\u0010E\u001a\u00020)H\u0016J\u0010\u0010F\u001a\u00020)2\u0006\u0010G\u001a\u00020\u0012H\u0016J\b\u0010H\u001a\u00020)H\u0014J\b\u0010I\u001a\u00020)H\u0014J\b\u0010J\u001a\u00020)H\u0016J\b\u0010K\u001a\u00020 H\u0014J\u0016\u0010L\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+01H\u0016J\u0012\u0010M\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010NH\u0016J\u0010\u0010O\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010P\u001a\u00020)2\u0006\u0010Q\u001a\u00020 H\u0016J\u0016\u0010R\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+01H\u0016J\u0010\u0010S\u001a\u00020)2\u0006\u0010T\u001a\u00020UH\u0016J\b\u0010V\u001a\u00020)H\u0016J\b\u0010W\u001a\u00020)H\u0016J\b\u0010X\u001a\u00020\u0012H\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$¨\u0006Y"}, m104d2 = {"Lcom/seven/movie/agent/mvp/ui/fragment/GameCenterKFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/agent/mvp/presenter/GameCenterKPresenter;", "Lcom/seven/movie/agent/mvp/contract/GameCenterKContract$View;", "()V", "gameCenterAdapter", "Lcom/seven/movie/agent/mvp/adapter/GameCenterAdapter;", "getGameCenterAdapter", "()Lcom/seven/movie/agent/mvp/adapter/GameCenterAdapter;", "setGameCenterAdapter", "(Lcom/seven/movie/agent/mvp/adapter/GameCenterAdapter;)V", "gameTitleAdapter", "Lcom/seven/movie/agent/mvp/adapter/GameTitleAdapter;", "getGameTitleAdapter", "()Lcom/seven/movie/agent/mvp/adapter/GameTitleAdapter;", "setGameTitleAdapter", "(Lcom/seven/movie/agent/mvp/adapter/GameTitleAdapter;)V", "isActivity", "", "isGameOnClick", "()Z", "setGameOnClick", "(Z)V", "isScroll", "setScroll", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getMLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager$delegate", "Lkotlin/Lazy;", "oldPosition", "", "getOldPosition", "()I", "setOldPosition", "(I)V", "selectPosition", "getSelectPosition", "setSelectPosition", "addGameHistoryListData", "", "data", "Lcom/seven/movie/commonservice/wallet/bean/GameCenterListp;", "addTitleData", "asActivity", "getItemNum", "getPostiion", "getTitleData", "", "hiddenDialog", "initGameCenterRecyclerview", "initGameTitleRecyclerView", "initImmersionBar", "initLoadingStatusViewIfNeed", "view", "Landroid/view/View;", "initScrollListener", "initTitleBarView", "initView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onActivityCreated", "onCreateView", "onDestroy", "onHiddenChanged", "hidden", "onLeftTitleClick", "onLoadRetry", "onResume", "providerPageId", "setCenterData", "setData", "", "setGameHistoryListData", "setPosition", "position", "setTitleData", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showDialog", "smoothMoveToTop", "useLoadingView", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.agent.mvp.ui.fragment.GameCenterKFragment */
/* loaded from: classes9.dex */
public final class GameCenterKFragment extends HLWBaseFragment<GameCenterKPresenter> implements GameCenterKContract.View {
    private HashMap _$_findViewCache;
    @NotNull
    public GameCenterAdapter gameCenterAdapter;
    @Nullable
    private GameTitleAdapter gameTitleAdapter;
    private boolean isActivity;
    private boolean isGameOnClick;
    private boolean isScroll = true;
    private final Lazy mLayoutManager$delegate;
    private int oldPosition;
    private int selectPosition;

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayoutManager getMLayoutManager() {
        return (LinearLayoutManager) this.mLayoutManager$delegate.getValue();
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public int providerPageId() {
        return 10;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useLoadingView() {
        return false;
    }

    public GameCenterKFragment() {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(new GameCenterKFragment$mLayoutManager$2(this));
        this.mLayoutManager$delegate = lazy;
    }

    public static final /* synthetic */ GameCenterKPresenter access$getMPresenter$p(GameCenterKFragment gameCenterKFragment) {
        return (GameCenterKPresenter) gameCenterKFragment.mPresenter;
    }

    public final int getOldPosition() {
        return this.oldPosition;
    }

    public final void setOldPosition(int i) {
        this.oldPosition = i;
    }

    public final int getSelectPosition() {
        return this.selectPosition;
    }

    public final void setSelectPosition(int i) {
        this.selectPosition = i;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerGameCenterKComponent.builder().appComponent(appComponent).gameCenterKModule(new GameCenterKModule(this)).build().inject(this);
    }

    @NotNull
    public final GameCenterAdapter getGameCenterAdapter() {
        GameCenterAdapter gameCenterAdapter = this.gameCenterAdapter;
        if (gameCenterAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        return gameCenterAdapter;
    }

    public final void setGameCenterAdapter(@NotNull GameCenterAdapter gameCenterAdapter) {
        Intrinsics.checkNotNullParameter(gameCenterAdapter, "<set-?>");
        this.gameCenterAdapter = gameCenterAdapter;
    }

    @Nullable
    public final GameTitleAdapter getGameTitleAdapter() {
        return this.gameTitleAdapter;
    }

    public final void setGameTitleAdapter(@Nullable GameTitleAdapter gameTitleAdapter) {
        this.gameTitleAdapter = gameTitleAdapter;
    }

    public final boolean isScroll() {
        return this.isScroll;
    }

    public final void setScroll(boolean z) {
        this.isScroll = z;
    }

    public final boolean isGameOnClick() {
        return this.isGameOnClick;
    }

    public final void setGameOnClick(boolean z) {
        this.isGameOnClick = z;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C3715R.C3722layout.activity_game_center_k, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…nter_k, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View onCreateView = super.onCreateView(inflater, viewGroup, bundle);
        this.contentLayout.setBackgroundResource(C3715R.C3719drawable.home_search_bg);
        return onCreateView;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        P p = this.mPresenter;
        Intrinsics.checkNotNull(p);
        ((GameCenterKPresenter) p).init(getArguments());
        initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Intrinsics.checkNotNull(arguments);
            if (arguments.containsKey(ApiConstant.IS_ACTIVITY)) {
                Bundle arguments2 = getArguments();
                Boolean valueOf = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean(ApiConstant.IS_ACTIVITY)) : null;
                Intrinsics.checkNotNull(valueOf);
                this.isActivity = valueOf.booleanValue();
            }
        }
        if (this.isActivity) {
            this.mTitleBarView.hasBackAndTitle("游戏中心");
            this.mTitleBarView.chooseTransparentTheme();
            return;
        }
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLeftTitleClick() {
        if (this.isActivity) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        super.onLeftTitleClick();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void initImmersionBar() {
        super.initImmersionBar();
        if (this.isActivity) {
            this.mImmersionProxy.statusBarWhiteFont();
        } else {
            this.mImmersionProxy.statusBarWhiteFont(_$_findCachedViewById(C3715R.C3720id.v_status));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initLoadingStatusViewIfNeed(view);
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity("暂无游戏"));
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initGameCenterRecyclerview();
        initGameTitleRecyclerView();
        initScrollListener();
        initLoadingView();
        FrameLayout rl_bg = (FrameLayout) _$_findCachedViewById(C3715R.C3720id.rl_bg);
        Intrinsics.checkNotNullExpressionValue(rl_bg, "rl_bg");
        initLoadingStatusViewIfNeed(rl_bg);
        GameCenterKPresenter gameCenterKPresenter = (GameCenterKPresenter) this.mPresenter;
        if (gameCenterKPresenter != null) {
            gameCenterKPresenter.queryHomeGameGiftList();
        }
        if (this.isActivity) {
            this.mTitleBarView.upDataTitleResIdBg(C3715R.C3719drawable.home_search_bg);
        }
    }

    private final void initGameCenterRecyclerview() {
        this.gameCenterAdapter = new GameCenterAdapter();
        RecyclerView rvGame = (RecyclerView) _$_findCachedViewById(C3715R.C3720id.rvGame);
        Intrinsics.checkNotNullExpressionValue(rvGame, "rvGame");
        rvGame.setLayoutManager(new LinearLayoutManager(getActivity()));
        ((RecyclerView) _$_findCachedViewById(C3715R.C3720id.rvGame)).setHasFixedSize(true);
        RecyclerView rvGame2 = (RecyclerView) _$_findCachedViewById(C3715R.C3720id.rvGame);
        Intrinsics.checkNotNullExpressionValue(rvGame2, "rvGame");
        GameCenterAdapter gameCenterAdapter = this.gameCenterAdapter;
        if (gameCenterAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        rvGame2.setAdapter(gameCenterAdapter);
        GameCenterAdapter gameCenterAdapter2 = this.gameCenterAdapter;
        if (gameCenterAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        gameCenterAdapter2.setOnChildItemClickListener(new GameCenterAdapter.OnChildItemClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.GameCenterKFragment$initGameCenterRecyclerview$1
            @Override // com.seven.movie.agent.mvp.adapter.GameCenterAdapter.OnChildItemClickListener
            public void getGameData(@NotNull Gamep gamep) {
                Intrinsics.checkNotNullParameter(gamep, "gamep");
                GameCenterKPresenter access$getMPresenter$p = GameCenterKFragment.access$getMPresenter$p(GameCenterKFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.loginGame(gamep);
                }
            }

            @Override // com.seven.movie.agent.mvp.adapter.GameCenterAdapter.OnChildItemClickListener
            public void getGameGifts(@Nullable GameGiftp gameGiftp) {
                PBootADs pBootADs = gameGiftp != null ? gameGiftp.toPBootADs() : null;
                if (pBootADs != null) {
                    EventBus.getDefault().post(pBootADs, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
                }
            }
        });
    }

    private final void initGameTitleRecyclerView() {
        this.gameTitleAdapter = new GameTitleAdapter();
        RecyclerView rvGameTitle = (RecyclerView) _$_findCachedViewById(C3715R.C3720id.rvGameTitle);
        Intrinsics.checkNotNullExpressionValue(rvGameTitle, "rvGameTitle");
        rvGameTitle.setLayoutManager(getMLayoutManager());
        ((RecyclerView) _$_findCachedViewById(C3715R.C3720id.rvGameTitle)).setHasFixedSize(true);
        RecyclerView rvGameTitle2 = (RecyclerView) _$_findCachedViewById(C3715R.C3720id.rvGameTitle);
        Intrinsics.checkNotNullExpressionValue(rvGameTitle2, "rvGameTitle");
        rvGameTitle2.setAdapter(this.gameTitleAdapter);
        GameTitleAdapter gameTitleAdapter = this.gameTitleAdapter;
        if (gameTitleAdapter != null) {
            gameTitleAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.GameCenterKFragment$initGameTitleRecyclerView$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    LinearLayoutManager mLayoutManager;
                    GameCenterKFragment.this.setSelectPosition(i);
                    GameCenterKFragment.this.setGameOnClick(true);
                    GameCenterKPresenter access$getMPresenter$p = GameCenterKFragment.access$getMPresenter$p(GameCenterKFragment.this);
                    if (access$getMPresenter$p != null) {
                        access$getMPresenter$p.clearSelectData(GameCenterKFragment.this.getGameCenterAdapter().getData());
                    }
                    GameCenterKPresenter access$getMPresenter$p2 = GameCenterKFragment.access$getMPresenter$p(GameCenterKFragment.this);
                    if (access$getMPresenter$p2 != null) {
                        List<GameCenterListp> data = GameCenterKFragment.this.getGameCenterAdapter().getData();
                        Intrinsics.checkNotNullExpressionValue(data, "gameCenterAdapter.data");
                        access$getMPresenter$p2.setSelectPositionData(data, i);
                    }
                    GameTitleAdapter gameTitleAdapter2 = GameCenterKFragment.this.getGameTitleAdapter();
                    if (gameTitleAdapter2 != null) {
                        gameTitleAdapter2.notifyDataSetChanged();
                    }
                    GameCenterKPresenter access$getMPresenter$p3 = GameCenterKFragment.access$getMPresenter$p(GameCenterKFragment.this);
                    if (access$getMPresenter$p3 != null) {
                        RecyclerView rvGame = (RecyclerView) GameCenterKFragment.this._$_findCachedViewById(C3715R.C3720id.rvGame);
                        Intrinsics.checkNotNullExpressionValue(rvGame, "rvGame");
                        access$getMPresenter$p3.smoothMoveToPosition(rvGame, i);
                    }
                    GameCenterKPresenter access$getMPresenter$p4 = GameCenterKFragment.access$getMPresenter$p(GameCenterKFragment.this);
                    if (access$getMPresenter$p4 != null) {
                        mLayoutManager = GameCenterKFragment.this.getMLayoutManager();
                        Intrinsics.checkNotNull(mLayoutManager);
                        access$getMPresenter$p4.titleScrollCenter(mLayoutManager, (RecyclerView) GameCenterKFragment.this._$_findCachedViewById(C3715R.C3720id.rvGameTitle), i);
                    }
                }
            });
        }
    }

    private final void initScrollListener() {
        ((RecyclerView) _$_findCachedViewById(C3715R.C3720id.rvGame)).addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.seven.movie.agent.mvp.ui.fragment.GameCenterKFragment$initScrollListener$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
                LinearLayoutManager mLayoutManager;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i, i2);
                RecyclerView rvGame = (RecyclerView) GameCenterKFragment.this._$_findCachedViewById(C3715R.C3720id.rvGame);
                Intrinsics.checkNotNullExpressionValue(rvGame, "rvGame");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) rvGame.getLayoutManager();
                Intrinsics.checkNotNull(linearLayoutManager);
                int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                if (GameCenterKFragment.this.getOldPosition() != findFirstVisibleItemPosition && GameCenterKFragment.this.isScroll()) {
                    GameCenterKFragment.this.setOldPosition(findFirstVisibleItemPosition);
                    GameCenterKPresenter access$getMPresenter$p = GameCenterKFragment.access$getMPresenter$p(GameCenterKFragment.this);
                    if (access$getMPresenter$p != null) {
                        mLayoutManager = GameCenterKFragment.this.getMLayoutManager();
                        access$getMPresenter$p.titleScrollCenter(mLayoutManager, (RecyclerView) GameCenterKFragment.this._$_findCachedViewById(C3715R.C3720id.rvGameTitle), findFirstVisibleItemPosition);
                    }
                    GameCenterKPresenter access$getMPresenter$p2 = GameCenterKFragment.access$getMPresenter$p(GameCenterKFragment.this);
                    if (access$getMPresenter$p2 != null) {
                        access$getMPresenter$p2.clearSelectData(GameCenterKFragment.this.getGameCenterAdapter().getData());
                    }
                    GameCenterKPresenter access$getMPresenter$p3 = GameCenterKFragment.access$getMPresenter$p(GameCenterKFragment.this);
                    if (access$getMPresenter$p3 != null) {
                        List<GameCenterListp> data = GameCenterKFragment.this.getGameCenterAdapter().getData();
                        Intrinsics.checkNotNullExpressionValue(data, "gameCenterAdapter.data");
                        access$getMPresenter$p3.setSelectPositionData(data, findFirstVisibleItemPosition);
                    }
                    GameTitleAdapter gameTitleAdapter = GameCenterKFragment.this.getGameTitleAdapter();
                    if (gameTitleAdapter != null) {
                        gameTitleAdapter.notifyDataSetChanged();
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (GameCenterKFragment.this.isGameOnClick()) {
                    if (i == 0) {
                        if (!GameCenterKFragment.this.isScroll()) {
                            GameCenterKFragment.this.setScroll(true);
                            GameCenterKFragment.this.setGameOnClick(false);
                        }
                    } else if (GameCenterKFragment.this.isScroll()) {
                        GameCenterKFragment.this.setScroll(false);
                    }
                }
                GameCenterKPresenter access$getMPresenter$p = GameCenterKFragment.access$getMPresenter$p(GameCenterKFragment.this);
                Intrinsics.checkNotNull(access$getMPresenter$p);
                if (access$getMPresenter$p.getMShouldScroll() && i == 0) {
                    GameCenterKPresenter access$getMPresenter$p2 = GameCenterKFragment.access$getMPresenter$p(GameCenterKFragment.this);
                    Intrinsics.checkNotNull(access$getMPresenter$p2);
                    access$getMPresenter$p2.setMShouldScroll(false);
                    GameCenterKPresenter access$getMPresenter$p3 = GameCenterKFragment.access$getMPresenter$p(GameCenterKFragment.this);
                    Intrinsics.checkNotNull(access$getMPresenter$p3);
                    RecyclerView rvGame = (RecyclerView) GameCenterKFragment.this._$_findCachedViewById(C3715R.C3720id.rvGame);
                    Intrinsics.checkNotNullExpressionValue(rvGame, "rvGame");
                    GameCenterKPresenter access$getMPresenter$p4 = GameCenterKFragment.access$getMPresenter$p(GameCenterKFragment.this);
                    Intrinsics.checkNotNull(access$getMPresenter$p4);
                    access$getMPresenter$p3.smoothMoveToPosition(rvGame, access$getMPresenter$p4.getMToPosition());
                }
            }
        });
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterKContract.View
    public void setCenterData(@NotNull List<GameCenterListp> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        GameCenterAdapter gameCenterAdapter = this.gameCenterAdapter;
        if (gameCenterAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        gameCenterAdapter.setNewData(data);
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterKContract.View
    public void setTitleData(@NotNull List<GameCenterListp> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        GameTitleAdapter gameTitleAdapter = this.gameTitleAdapter;
        if (gameTitleAdapter != null) {
            gameTitleAdapter.setNewData(data);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        P p = this.mPresenter;
        Intrinsics.checkNotNull(p);
        if (((GameCenterKPresenter) p).isJumpGame()) {
            GameCenterKPresenter gameCenterKPresenter = (GameCenterKPresenter) this.mPresenter;
            if (gameCenterKPresenter != null) {
                gameCenterKPresenter.exitRecord();
            }
            GameCenterKPresenter gameCenterKPresenter2 = (GameCenterKPresenter) this.mPresenter;
            if (gameCenterKPresenter2 != null) {
                gameCenterKPresenter2.setJumpGame(false);
            }
        }
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterKContract.View
    public void hiddenDialog() {
        this.loadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterKContract.View
    public void showDialog() {
        this.loadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        GameCenterKPresenter gameCenterKPresenter;
        super.onHiddenChanged(z);
        if (!z && (gameCenterKPresenter = (GameCenterKPresenter) this.mPresenter) != null) {
            gameCenterKPresenter.queryGameList();
        }
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterKContract.View
    public int getPostiion() {
        return this.oldPosition;
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterKContract.View
    public void setPosition(int i) {
        this.oldPosition = i;
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterKContract.View
    public void smoothMoveToTop() {
        ((RecyclerView) _$_findCachedViewById(C3715R.C3720id.rvGame)).scrollToPosition(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        GameCenterKPresenter gameCenterKPresenter = (GameCenterKPresenter) this.mPresenter;
        if (gameCenterKPresenter != null) {
            gameCenterKPresenter.queryHomeGameGiftList();
        }
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterKContract.View
    public int getItemNum() {
        GameTitleAdapter gameTitleAdapter = this.gameTitleAdapter;
        if (gameTitleAdapter == null) {
            return 0;
        }
        Intrinsics.checkNotNull(gameTitleAdapter);
        return gameTitleAdapter.getData().size();
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterKContract.View
    public void addTitleData(@NotNull GameCenterListp data) {
        List<GameCenterListp> data2;
        List<GameCenterListp> data3;
        Intrinsics.checkNotNullParameter(data, "data");
        GameCenterAdapter gameCenterAdapter = this.gameCenterAdapter;
        if (gameCenterAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        if (gameCenterAdapter.getData().size() > 0) {
            GameCenterAdapter gameCenterAdapter2 = this.gameCenterAdapter;
            if (gameCenterAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
            }
            if (StringUtils.emptyString(gameCenterAdapter2.getData().get(0).getPlatformCode()).equals(Gamep.GAME_AD)) {
                GameTitleAdapter gameTitleAdapter = this.gameTitleAdapter;
                if (!(gameTitleAdapter == null || (data3 = gameTitleAdapter.getData()) == null)) {
                    data3.add(1, data);
                }
                GameTitleAdapter gameTitleAdapter2 = this.gameTitleAdapter;
                if (gameTitleAdapter2 != null) {
                    gameTitleAdapter2.notifyDataSetChanged();
                    return;
                }
                return;
            }
            GameTitleAdapter gameTitleAdapter3 = this.gameTitleAdapter;
            if (!(gameTitleAdapter3 == null || (data2 = gameTitleAdapter3.getData()) == null)) {
                data2.add(0, data);
            }
            GameTitleAdapter gameTitleAdapter4 = this.gameTitleAdapter;
            if (gameTitleAdapter4 != null) {
                gameTitleAdapter4.notifyDataSetChanged();
            }
        }
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterKContract.View
    public void addGameHistoryListData(@NotNull GameCenterListp data) {
        Intrinsics.checkNotNullParameter(data, "data");
        GameCenterAdapter gameCenterAdapter = this.gameCenterAdapter;
        if (gameCenterAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        gameCenterAdapter.notifyDataSetChanged();
        P p = this.mPresenter;
        Intrinsics.checkNotNull(p);
        RecyclerView rvGame = (RecyclerView) _$_findCachedViewById(C3715R.C3720id.rvGame);
        Intrinsics.checkNotNullExpressionValue(rvGame, "rvGame");
        ((GameCenterKPresenter) p).smoothScrollTo1Position(rvGame, this.selectPosition + 1);
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterKContract.View
    public void setGameHistoryListData(@NotNull GameCenterListp data) {
        Intrinsics.checkNotNullParameter(data, "data");
        GameCenterAdapter gameCenterAdapter = this.gameCenterAdapter;
        if (gameCenterAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        if (gameCenterAdapter.getData().size() > 0) {
            GameCenterAdapter gameCenterAdapter2 = this.gameCenterAdapter;
            if (gameCenterAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
            }
            if (StringUtils.emptyString(gameCenterAdapter2.getData().get(0).getPlatformCode()).equals(Gamep.GAME_AD)) {
                GameCenterAdapter gameCenterAdapter3 = this.gameCenterAdapter;
                if (gameCenterAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
                }
                gameCenterAdapter3.getData().set(1, data);
                GameCenterAdapter gameCenterAdapter4 = this.gameCenterAdapter;
                if (gameCenterAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
                }
                gameCenterAdapter4.notifyItemChanged(1);
                return;
            }
            GameCenterAdapter gameCenterAdapter5 = this.gameCenterAdapter;
            if (gameCenterAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
            }
            gameCenterAdapter5.getData().set(0, data);
            GameCenterAdapter gameCenterAdapter6 = this.gameCenterAdapter;
            if (gameCenterAdapter6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
            }
            gameCenterAdapter6.notifyItemChanged(0);
        }
    }

    @Override // com.seven.movie.agent.mvp.contract.GameCenterKContract.View
    @NotNull
    public List<GameCenterListp> getTitleData() {
        GameTitleAdapter gameTitleAdapter = this.gameTitleAdapter;
        List<GameCenterListp> data = gameTitleAdapter != null ? gameTitleAdapter.getData() : null;
        Intrinsics.checkNotNull(data);
        return data;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }
}
