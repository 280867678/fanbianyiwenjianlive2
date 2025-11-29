package com.one.tomato.mvp.ui.game.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.tomato.R$id;
import com.one.tomato.entity.Ad;
import com.one.tomato.entity.db.AdPage;
import com.one.tomato.entity.db.GameRegisterUserBean;
import com.one.tomato.entity.db.GameTypeData;
import com.one.tomato.entity.db.SubGamesBean;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.chess.view.ChessGameActivity;
import com.one.tomato.mvp.ui.game.adapter.GameTypeScrollAdapter;
import com.one.tomato.mvp.ui.game.impl.IGameContact$IGameView;
import com.one.tomato.mvp.ui.game.presenter.GamePresenter;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.GameUtils;
import com.one.tomato.utils.ImmersionBarUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ad.AdUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.one.tomato.widget.MarqueeTextView;
import com.one.tomato.widget.mzbanner.MZBannerView;
import com.tomatolive.library.utils.ConstantUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* compiled from: GameTypeScrollTabFragment.kt */
/* loaded from: classes3.dex */
public final class GameTypeScrollTabFragment extends MvpBaseFragment<IGameContact$IGameView, GamePresenter> implements IGameContact$IGameView {
    private HashMap _$_findViewCache;
    private AdUtil adUtil;
    private MZBannerView<AdPage> banner;
    private int curPosition;
    private GameTypeScrollAdapter gameAllAdapter;
    private BaseRecyclerViewAdapter<GameTypeData> gameTypeAdapter;
    private boolean isClick;
    private final ArrayList<String> gameRegisterUserBean = new ArrayList<>();
    private final ArrayList<GameTypeData> gameList = new ArrayList<>();

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public int createLayoutID() {
        return R.layout.game_type_scroll_tab_fragment;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public GamePresenter createPresenter() {
        return new GamePresenter();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        View view = getView();
        ImmersionBarUtil.setFragmentTitleBar(this, view != null ? view.findViewById(R.id.title_status_bar) : null);
        initGameTypeAdapter();
        addScroll();
        initBanner();
        configNewYear();
    }

    private final void configNewYear() {
        if (AppUtil.newYearFlag() > 0) {
            View title_status_bar = _$_findCachedViewById(R$id.title_status_bar);
            Intrinsics.checkExpressionValueIsNotNull(title_status_bar, "title_status_bar");
            title_status_bar.setVisibility(8);
            ((LinearLayout) _$_findCachedViewById(R$id.ll_banner)).setBackgroundResource(R.drawable.new_year_game_top_bg);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) DisplayMetricsUtils.dp2px(140.0f));
            layoutParams.topMargin = (int) DisplayMetricsUtils.dp2px(30.0f);
            layoutParams.leftMargin = (int) DisplayMetricsUtils.dp2px(12.0f);
            layoutParams.rightMargin = (int) DisplayMetricsUtils.dp2px(12.0f);
            MZBannerView mzbanner = (MZBannerView) _$_findCachedViewById(R$id.mzbanner);
            Intrinsics.checkExpressionValueIsNotNull(mzbanner, "mzbanner");
            mzbanner.setLayoutParams(layoutParams);
            ((MarqueeTextView) _$_findCachedViewById(R$id.tv_notice)).setTextColor(getResources().getColor(R.color.white));
            ((MarqueeTextView) _$_findCachedViewById(R$id.tv_notice)).setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.new_year_game_notice), (Drawable) null, (Drawable) null, (Drawable) null);
            ((RelativeLayout) _$_findCachedViewById(R$id.rl_game_list_type)).setBackgroundColor(getResources().getColor(R.color.new_year_bg));
        }
    }

    public final void initBanner() {
        View view = getView();
        this.banner = view != null ? (MZBannerView) view.findViewById(R.id.mzbanner) : null;
        this.adUtil = new AdUtil((Activity) getContext());
        final ArrayList<AdPage> adPage = DBUtil.getAdPage(Ad.TYPE_GAME_CENTER_BANNER);
        if (adPage == null || adPage.isEmpty()) {
            adPage.add(new AdPage());
        }
        if ((adPage instanceof ArrayList) && !adPage.isEmpty()) {
            MZBannerView<AdPage> mZBannerView = this.banner;
            if (mZBannerView != null) {
                mZBannerView.setBannerPageClickListener(new MZBannerView.BannerPageClickListener() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$initBanner$1
                    @Override // com.one.tomato.widget.mzbanner.MZBannerView.BannerPageClickListener
                    public final void onPageClick(View view2, int i) {
                        AdUtil adUtil;
                        Object obj = adPage.get(i);
                        Intrinsics.checkExpressionValueIsNotNull(obj, "adPage[position]");
                        AdPage adPage2 = (AdPage) obj;
                        adUtil = GameTypeScrollTabFragment.this.adUtil;
                        if (adUtil != null) {
                            adUtil.clickAd(adPage2);
                        }
                    }
                });
            }
            MZBannerView<AdPage> mZBannerView2 = this.banner;
            if (mZBannerView2 != null) {
                mZBannerView2.setPages(adPage, GameTypeScrollTabFragment$initBanner$2.INSTANCE);
            }
        }
    }

    private final void initGameTypeAdapter() {
        final Context mContext = getMContext();
        final RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
        this.gameTypeAdapter = new BaseRecyclerViewAdapter<GameTypeData>(mContext, R.layout.game_type_item, recyclerView) { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$initGameTypeAdapter$1
            /* JADX INFO: Access modifiers changed from: protected */
            public void convert(BaseViewHolder baseViewHolder, GameTypeData gameTypeData) {
                int i;
                int i2;
                String str;
                TextView textView = null;
                RelativeLayout relativeLayout = baseViewHolder != null ? (RelativeLayout) baseViewHolder.getView(R.id.background_view) : null;
                if (baseViewHolder != null) {
                    textView = (TextView) baseViewHolder.getView(R.id.text_name);
                }
                if (textView != null) {
                    if (gameTypeData == null || (str = gameTypeData.getAdName()) == null) {
                        str = "";
                    }
                    textView.setText(str);
                }
                if (AppUtil.newYearFlag() > 0) {
                    i2 = GameTypeScrollTabFragment.this.curPosition;
                    if (i2 == getData().indexOf(gameTypeData)) {
                        if (relativeLayout != null) {
                            relativeLayout.setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.white));
                        }
                        if (textView != null) {
                            textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.text_dark));
                            return;
                        }
                        return;
                    }
                    if (relativeLayout != null) {
                        relativeLayout.setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.new_year_bg));
                    }
                    if (textView != null) {
                        textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.white));
                        return;
                    }
                    return;
                }
                i = GameTypeScrollTabFragment.this.curPosition;
                if (i == getData().indexOf(gameTypeData)) {
                    if (relativeLayout != null) {
                        relativeLayout.setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.white));
                    }
                    if (textView != null) {
                        textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.text_dark));
                        return;
                    }
                    return;
                }
                if (relativeLayout != null) {
                    relativeLayout.setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.app_bg_grey));
                }
                if (textView != null) {
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.text_646464));
                }
            }
        };
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getMContext(), 1, false));
        }
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.gameTypeAdapter);
        }
        this.gameAllAdapter = new GameTypeScrollAdapter();
        RecyclerView recyclerView4 = (RecyclerView) _$_findCachedViewById(R$id.all_recycler);
        if (recyclerView4 != null) {
            recyclerView4.setLayoutManager(new LinearLayoutManager(getMContext(), 1, false));
        }
        RecyclerView recyclerView5 = (RecyclerView) _$_findCachedViewById(R$id.all_recycler);
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(this.gameAllAdapter);
        }
        GameTypeScrollAdapter gameTypeScrollAdapter = this.gameAllAdapter;
        if (gameTypeScrollAdapter != null) {
            gameTypeScrollAdapter.addCallDeleteBackItem(new GameTypeScrollTabFragment$initGameTypeAdapter$2(this));
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
        setUserVisibleHint(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        showGameList();
    }

    private final void showGameList() {
        requestList();
        String string = PreferencesUtil.getInstance().getString("game_tab_data");
        if (!TextUtils.isEmpty(string)) {
            ArrayList<GameTypeData> arrayList = (ArrayList) BaseApplication.getGson().fromJson(string, new TypeToken<ArrayList<GameTypeData>>() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$showGameList$fromJson$1
            }.getType());
            if (!(arrayList == null || arrayList.isEmpty())) {
                initViewGame(arrayList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestList() {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_refresh);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        ImageLoaderUtil.loadNormalDrawableGif(getContext(), (ImageView) _$_findCachedViewById(R$id.refresh_lottie_main), R.drawable.refresh_empty_load_gif);
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
        hashMap.put("bgFlag", 1);
        GamePresenter mPresenter = getMPresenter();
        if (mPresenter != null) {
            mPresenter.requestGameTypeList(hashMap);
        }
    }

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void onError(String str) {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_no_data);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_content);
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_refresh);
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
    }

    @Override // com.one.tomato.mvp.ui.game.impl.IGameContact$IGameView
    public void handlerGameType(ArrayList<GameTypeData> list) {
        Intrinsics.checkParameterIsNotNull(list, "list");
        boolean z = false;
        if (!list.isEmpty()) {
            ArrayList arrayList = (ArrayList) BaseApplication.getGson().fromJson(PreferencesUtil.getInstance().getString("game_tab_data"), new TypeToken<ArrayList<GameTypeData>>() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$handlerGameType$fromJson$1
            }.getType());
            if (arrayList == null || arrayList.isEmpty()) {
                z = true;
            }
            if (z) {
                initViewGame(list);
            }
            PreferencesUtil.getInstance().putString("game_tab_data", BaseApplication.getGson().toJson(list));
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_no_data);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_content);
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    private final void initViewGame(ArrayList<GameTypeData> arrayList) {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_refresh);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        this.gameList.addAll(arrayList);
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_no_data);
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_content);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ArrayList<SubGamesBean> gameBean = GameUtils.INSTANCE.getGameBean();
        if (gameBean.size() > 0) {
            GameTypeData gameTypeData = new GameTypeData();
            gameTypeData.setGameId(-10);
            gameTypeData.setAdName("最近玩过");
            gameTypeData.setAdType("3");
            gameTypeData.setAdLogoType("1");
            gameTypeData.setSubGames(gameBean);
            arrayList2.add(0, gameTypeData);
        }
        BaseRecyclerViewAdapter<GameTypeData> baseRecyclerViewAdapter = this.gameTypeAdapter;
        if (baseRecyclerViewAdapter != null) {
            baseRecyclerViewAdapter.setNewData(arrayList2);
        }
        BaseRecyclerViewAdapter<GameTypeData> baseRecyclerViewAdapter2 = this.gameTypeAdapter;
        if (baseRecyclerViewAdapter2 != null) {
            baseRecyclerViewAdapter2.setEnableLoadMore(false);
        }
        GameTypeScrollAdapter gameTypeScrollAdapter = this.gameAllAdapter;
        if (gameTypeScrollAdapter != null) {
            gameTypeScrollAdapter.setNewData(arrayList2);
        }
        GameTypeScrollAdapter gameTypeScrollAdapter2 = this.gameAllAdapter;
        if (gameTypeScrollAdapter2 != null) {
            gameTypeScrollAdapter2.setEnableLoadMore(false);
        }
        initNotice();
    }

    private final void addScroll() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$addScroll$1
                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                    GamePresenter mPresenter;
                    GamePresenter mPresenter2;
                    GamePresenter mPresenter3;
                    GamePresenter mPresenter4;
                    Intrinsics.checkParameterIsNotNull(recyclerView2, "recyclerView");
                    super.onScrolled(recyclerView2, i, i2);
                    mPresenter = GameTypeScrollTabFragment.this.getMPresenter();
                    if (mPresenter != null && mPresenter.getMShouldScroll()) {
                        mPresenter2 = GameTypeScrollTabFragment.this.getMPresenter();
                        Integer valueOf = mPresenter2 != null ? Integer.valueOf(mPresenter2.getIndex()) : null;
                        if (valueOf != null) {
                            mPresenter3 = GameTypeScrollTabFragment.this.getMPresenter();
                            if (mPresenter3 != null) {
                                mPresenter3.setMShouldScroll(false);
                            }
                            mPresenter4 = GameTypeScrollTabFragment.this.getMPresenter();
                            if (mPresenter4 != null) {
                                mPresenter4.smoothMoveToPosition(recyclerView2, valueOf.intValue());
                            }
                        }
                    }
                }
            });
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.all_recycler);
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$addScroll$2
                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView3, int i, int i2) {
                    GamePresenter mPresenter;
                    boolean z;
                    GameTypeScrollAdapter gameTypeScrollAdapter;
                    GamePresenter mPresenter2;
                    GamePresenter mPresenter3;
                    GamePresenter mPresenter4;
                    Intrinsics.checkParameterIsNotNull(recyclerView3, "recyclerView");
                    super.onScrolled(recyclerView3, i, i2);
                    mPresenter = GameTypeScrollTabFragment.this.getMPresenter();
                    GameTypeData gameTypeData = null;
                    boolean z2 = true;
                    int i3 = 0;
                    if (mPresenter != null && mPresenter.getMShouldScroll()) {
                        mPresenter2 = GameTypeScrollTabFragment.this.getMPresenter();
                        Integer valueOf = mPresenter2 != null ? Integer.valueOf(mPresenter2.getIndex()) : null;
                        if (valueOf != null) {
                            mPresenter3 = GameTypeScrollTabFragment.this.getMPresenter();
                            if (mPresenter3 != null) {
                                mPresenter3.setMShouldScroll(false);
                            }
                            mPresenter4 = GameTypeScrollTabFragment.this.getMPresenter();
                            if (mPresenter4 != null) {
                                mPresenter4.smoothMoveToPosition(recyclerView3, valueOf.intValue());
                            }
                        }
                    }
                    z = GameTypeScrollTabFragment.this.isClick;
                    if (!z) {
                        RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
                        if (layoutManager != null) {
                            int findFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                            gameTypeScrollAdapter = GameTypeScrollTabFragment.this.gameAllAdapter;
                            if (gameTypeScrollAdapter != null) {
                                gameTypeData = gameTypeScrollAdapter.getItem(findFirstVisibleItemPosition);
                            }
                            GameTypeScrollTabFragment gameTypeScrollTabFragment = GameTypeScrollTabFragment.this;
                            if (gameTypeData == null || gameTypeData.getGameId() != -10) {
                                z2 = false;
                            }
                            if (gameTypeData != null) {
                                i3 = gameTypeData.getGameId();
                            }
                            gameTypeScrollTabFragment.scorllCircleType(z2, i3);
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type android.support.v7.widget.LinearLayoutManager");
                    }
                }

                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView3, int i) {
                    boolean z;
                    Intrinsics.checkParameterIsNotNull(recyclerView3, "recyclerView");
                    super.onScrollStateChanged(recyclerView3, i);
                    if (i == 0) {
                        z = GameTypeScrollTabFragment.this.isClick;
                        if (z) {
                            GameTypeScrollTabFragment.this.isClick = false;
                        }
                    }
                }
            });
        }
        BaseRecyclerViewAdapter<GameTypeData> baseRecyclerViewAdapter = this.gameTypeAdapter;
        if (baseRecyclerViewAdapter != null) {
            baseRecyclerViewAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$addScroll$3
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    BaseRecyclerViewAdapter baseRecyclerViewAdapter2;
                    BaseRecyclerViewAdapter baseRecyclerViewAdapter3;
                    GameTypeData gameTypeData;
                    GameTypeScrollTabFragment.this.isClick = true;
                    GameTypeScrollTabFragment.this.curPosition = i;
                    baseRecyclerViewAdapter2 = GameTypeScrollTabFragment.this.gameTypeAdapter;
                    if (baseRecyclerViewAdapter2 != null) {
                        baseRecyclerViewAdapter2.notifyDataSetChanged();
                    }
                    GameTypeScrollTabFragment gameTypeScrollTabFragment = GameTypeScrollTabFragment.this;
                    baseRecyclerViewAdapter3 = gameTypeScrollTabFragment.gameTypeAdapter;
                    gameTypeScrollTabFragment.scorllCircleAll((baseRecyclerViewAdapter3 == null || (gameTypeData = (GameTypeData) baseRecyclerViewAdapter3.getItem(i)) == null) ? null : Integer.valueOf(gameTypeData.getGameId()));
                }
            });
        }
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_no_data);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$addScroll$4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GameTypeScrollTabFragment.this.requestList();
                }
            });
        }
    }

    public final void scorllCircleAll(Integer num) {
        if (num != null) {
            GameTypeScrollAdapter gameTypeScrollAdapter = this.gameAllAdapter;
            List<GameTypeData> data = gameTypeScrollAdapter != null ? gameTypeScrollAdapter.getData() : null;
            if (data != null) {
                int i = 0;
                for (Object obj : data) {
                    i++;
                    if (i >= 0) {
                        GameTypeData circleAllBean = (GameTypeData) obj;
                        if (num != null && num.intValue() == -10) {
                            GamePresenter mPresenter = getMPresenter();
                            if (mPresenter != null) {
                                RecyclerView all_recycler = (RecyclerView) _$_findCachedViewById(R$id.all_recycler);
                                Intrinsics.checkExpressionValueIsNotNull(all_recycler, "all_recycler");
                                mPresenter.smoothMoveToPosition(all_recycler, i);
                                return;
                            }
                            return;
                        }
                        Intrinsics.checkExpressionValueIsNotNull(circleAllBean, "circleAllBean");
                        int gameId = circleAllBean.getGameId();
                        if (num != null && num.intValue() == gameId) {
                            GamePresenter mPresenter2 = getMPresenter();
                            if (mPresenter2 != null) {
                                RecyclerView all_recycler2 = (RecyclerView) _$_findCachedViewById(R$id.all_recycler);
                                Intrinsics.checkExpressionValueIsNotNull(all_recycler2, "all_recycler");
                                mPresenter2.smoothMoveToPosition(all_recycler2, i);
                                return;
                            }
                            return;
                        }
                    } else {
                        CollectionsKt.throwIndexOverflow();
                        throw null;
                    }
                }
            }
        }
    }

    public final void scorllCircleType(boolean z, int i) {
        int i2 = 0;
        if (z) {
            this.curPosition = 0;
            BaseRecyclerViewAdapter<GameTypeData> baseRecyclerViewAdapter = this.gameTypeAdapter;
            if (baseRecyclerViewAdapter != null) {
                baseRecyclerViewAdapter.notifyDataSetChanged();
            }
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
            if (recyclerView != null) {
                recyclerView.smoothScrollToPosition(0);
                return;
            }
            return;
        }
        BaseRecyclerViewAdapter<GameTypeData> baseRecyclerViewAdapter2 = this.gameTypeAdapter;
        List<GameTypeData> data = baseRecyclerViewAdapter2 != null ? baseRecyclerViewAdapter2.getData() : null;
        if (data != null) {
            for (Object obj : data) {
                i2++;
                if (i2 >= 0) {
                    GameTypeData circleCategory = (GameTypeData) obj;
                    Intrinsics.checkExpressionValueIsNotNull(circleCategory, "circleCategory");
                    if (circleCategory.getGameId() == i) {
                        this.curPosition = i2;
                        BaseRecyclerViewAdapter<GameTypeData> baseRecyclerViewAdapter3 = this.gameTypeAdapter;
                        if (baseRecyclerViewAdapter3 != null) {
                            baseRecyclerViewAdapter3.notifyDataSetChanged();
                        }
                        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
                        if (recyclerView2 != null) {
                            recyclerView2.smoothScrollToPosition(this.curPosition);
                            return;
                        }
                        return;
                    }
                } else {
                    CollectionsKt.throwIndexOverflow();
                    throw null;
                }
            }
        }
    }

    private final void initNotice() {
        final GameRegisterUserBean gameRegisterBean = DBUtil.getGameRegisterBean();
        if (gameRegisterBean != null) {
            ArrayList<String> memberNames = gameRegisterBean.getMemberNames();
            if (!(memberNames == null || memberNames.isEmpty())) {
                this.gameRegisterUserBean.addAll(memberNames);
                startScrollNotice();
            }
        }
        ApiImplService.Companion.getApiImplService().queryGameUser().compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<GameRegisterUserBean>() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$initNotice$1
            public void onResult(GameRegisterUserBean gameRegisterUserBean) {
                ArrayList arrayList;
                if (gameRegisterUserBean != null) {
                    ArrayList<String> memberNames2 = gameRegisterUserBean.getMemberNames();
                    boolean z = false;
                    if (!(memberNames2 == null || memberNames2.isEmpty())) {
                        arrayList = GameTypeScrollTabFragment.this.gameRegisterUserBean;
                        arrayList.addAll(memberNames2);
                        GameRegisterUserBean gameRegisterUserBean2 = gameRegisterBean;
                        ArrayList<String> memberNames3 = gameRegisterUserBean2 != null ? gameRegisterUserBean2.getMemberNames() : null;
                        if (memberNames3 == null || memberNames3.isEmpty()) {
                            z = true;
                        }
                        if (z) {
                            GameTypeScrollTabFragment.this.startScrollNotice();
                        }
                        DBUtil.saveGameRegisterBean(gameRegisterUserBean);
                    }
                }
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                LogUtil.d(":");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startScrollNotice() {
        ArrayList<String> arrayList = this.gameRegisterUserBean;
        boolean z = false;
        if (!(arrayList == null || arrayList.isEmpty())) {
            ArrayList<GameTypeData> arrayList2 = this.gameList;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                z = true;
            }
            if (!z) {
                Observable.interval(0L, 20L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$startScrollNotice$subscribe$1
                    public final void accept(Long l) {
                        ArrayList arrayList3;
                        ArrayList arrayList4;
                        ArrayList arrayList5;
                        ArrayList arrayList6;
                        Random.Default r7 = Random.Default;
                        arrayList3 = GameTypeScrollTabFragment.this.gameRegisterUserBean;
                        int i = 0;
                        int nextInt = r7.nextInt(0, arrayList3.size());
                        arrayList4 = GameTypeScrollTabFragment.this.gameRegisterUserBean;
                        Object obj = arrayList4.get(nextInt);
                        Intrinsics.checkExpressionValueIsNotNull(obj, "gameRegisterUserBean[nextInt]");
                        String string = AppUtil.getString(R.string.game_notice_text1);
                        Intrinsics.checkExpressionValueIsNotNull(string, "AppUtil.getString(R.string.game_notice_text1)");
                        boolean z2 = true;
                        Object[] objArr = {(String) obj};
                        String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
                        Intrinsics.checkExpressionValueIsNotNull(format, "java.lang.String.format(this, *args)");
                        MarqueeTextView marqueeTextView = (MarqueeTextView) GameTypeScrollTabFragment.this._$_findCachedViewById(R$id.tv_notice);
                        if (marqueeTextView != null) {
                            marqueeTextView.setVisibility(0);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) format);
                        Random.Default r72 = Random.Default;
                        arrayList5 = GameTypeScrollTabFragment.this.gameList;
                        int nextInt2 = r72.nextInt(0, arrayList5.size());
                        arrayList6 = GameTypeScrollTabFragment.this.gameList;
                        Object obj2 = arrayList6.get(nextInt2);
                        Intrinsics.checkExpressionValueIsNotNull(obj2, "gameList[gameNameIndex]");
                        final GameTypeData gameTypeData = (GameTypeData) obj2;
                        ArrayList<SubGamesBean> subGames = gameTypeData.getSubGames();
                        if (subGames != null && !subGames.isEmpty()) {
                            z2 = false;
                        }
                        if (!z2) {
                            final SubGamesBean subGamesBean = gameTypeData.getSubGames().get(Random.Default.nextInt(0, gameTypeData.getSubGames().size()));
                            MarqueeTextView marqueeTextView2 = (MarqueeTextView) GameTypeScrollTabFragment.this._$_findCachedViewById(R$id.tv_notice);
                            if (marqueeTextView2 != null) {
                                marqueeTextView2.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$startScrollNotice$subscribe$1.1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        Context mContext;
                                        ArrayList arrayList7;
                                        Context mContext2;
                                        SubGamesBean subGamesBean2 = subGamesBean;
                                        Intrinsics.checkExpressionValueIsNotNull(subGamesBean2, "subGamesBean");
                                        if (Intrinsics.areEqual(subGamesBean2.getAdType(), "7")) {
                                            ArrayList<SubGamesBean> arrayList8 = new ArrayList<>();
                                            arrayList7 = GameTypeScrollTabFragment.this.gameList;
                                            Iterator it2 = arrayList7.iterator();
                                            while (it2.hasNext()) {
                                                GameTypeData its = (GameTypeData) it2.next();
                                                Intrinsics.checkExpressionValueIsNotNull(its, "its");
                                                Iterator<SubGamesBean> it3 = its.getSubGames().iterator();
                                                while (it3.hasNext()) {
                                                    SubGamesBean sub = it3.next();
                                                    Intrinsics.checkExpressionValueIsNotNull(sub, "sub");
                                                    sub.setSelector(false);
                                                    if (Intrinsics.areEqual(sub.getAdType(), "7")) {
                                                        if (Intrinsics.areEqual(sub.getAdGameId(), gameTypeData.getAdGameId())) {
                                                            sub.setSelector(true);
                                                        }
                                                        arrayList8.add(sub);
                                                    }
                                                }
                                            }
                                            ChessGameActivity.Companion companion = ChessGameActivity.Companion;
                                            mContext2 = GameTypeScrollTabFragment.this.getMContext();
                                            if (mContext2 != null) {
                                                companion.startAct(mContext2, arrayList8);
                                            } else {
                                                Intrinsics.throwNpe();
                                                throw null;
                                            }
                                        } else {
                                            GameUtils gameUtils = GameUtils.INSTANCE;
                                            mContext = GameTypeScrollTabFragment.this.getMContext();
                                            if (mContext != null) {
                                                SubGamesBean subGamesBean3 = subGamesBean;
                                                Intrinsics.checkExpressionValueIsNotNull(subGamesBean3, "subGamesBean");
                                                gameUtils.clickGame(mContext, subGamesBean3);
                                                return;
                                            }
                                            Intrinsics.throwNpe();
                                            throw null;
                                        }
                                    }
                                });
                            }
                            spannableStringBuilder.append((CharSequence) gameTypeData.getAdName());
                            Intrinsics.checkExpressionValueIsNotNull(subGamesBean, "subGamesBean");
                            SpannableString spannableString = new SpannableString(subGamesBean.getAdName());
                            spannableString.setSpan(new ClickableSpan() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$startScrollNotice$subscribe$1$titleClickSpan$1
                                @Override // android.text.style.ClickableSpan
                                public void onClick(View widget) {
                                    Intrinsics.checkParameterIsNotNull(widget, "widget");
                                }

                                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                public void updateDrawState(TextPaint ds) {
                                    Intrinsics.checkParameterIsNotNull(ds, "ds");
                                    super.updateDrawState(ds);
                                    ds.setUnderlineText(true);
                                    if (AppUtil.newYearFlag() > 0) {
                                        ds.setColor(Color.parseColor("#323232"));
                                    } else {
                                        ds.setColor(Color.parseColor("#FC4C7B"));
                                    }
                                }
                            }, 0, spannableString.length(), 33);
                            spannableStringBuilder.append((CharSequence) spannableString);
                            spannableStringBuilder.append((CharSequence) AppUtil.getString(R.string.game_notice_text2));
                            spannableStringBuilder.append((CharSequence) String.valueOf(FormatUtil.formatTwo(Double.valueOf(Random.Default.nextDouble(950.0d, 15000.0d)))));
                            spannableStringBuilder.append((CharSequence) AppUtil.getString(R.string.common_renmingbi));
                            Paint paint = new Paint();
                            int measureText = (int) ((paint.measureText(spannableStringBuilder.toString()) / 3) / paint.measureText(ConstantUtils.PLACEHOLDER_STR_ONE));
                            if (measureText >= 0) {
                                while (true) {
                                    spannableStringBuilder.append((CharSequence) ConstantUtils.PLACEHOLDER_STR_ONE);
                                    if (i == measureText) {
                                        break;
                                    }
                                    i++;
                                }
                            }
                            MarqueeTextView marqueeTextView3 = (MarqueeTextView) GameTypeScrollTabFragment.this._$_findCachedViewById(R$id.tv_notice);
                            if (marqueeTextView3 != null) {
                                marqueeTextView3.setText(spannableStringBuilder);
                            }
                        }
                    }
                });
            }
        }
    }
}
