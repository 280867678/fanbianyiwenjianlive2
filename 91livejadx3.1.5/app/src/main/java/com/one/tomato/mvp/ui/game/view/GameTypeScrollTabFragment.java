package com.one.tomato.mvp.ui.game.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.gson.reflect.TypeToken;
import com.one.tomato.R$id;
import com.one.tomato.entity.GameTypeData;
import com.one.tomato.entity.db.GameRegisterUserBean;
import com.one.tomato.entity.db.SubGamesBean;
import com.one.tomato.entity.event.GameTabCilckEvent;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.game.adapter.GameTypeScrollAdapter;
import com.one.tomato.mvp.ui.game.impl.IGameContact$IGameView;
import com.one.tomato.mvp.ui.game.presenter.GamePresenter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.GameUtils;
import com.one.tomato.utils.ImmersionBarUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.one.tomato.widget.MarqueeTextView;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* compiled from: GameTypeScrollTabFragment.kt */
/* loaded from: classes3.dex */
public final class GameTypeScrollTabFragment extends MvpBaseFragment<IGameContact$IGameView, GamePresenter> implements IGameContact$IGameView {
    private HashMap _$_findViewCache;
    private GameTypeScrollAdapter gameAllAdapter;
    private GameTabHeadView headView;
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
        ImmersionBarUtil.init(this);
        View view = getView();
        ImmersionBarUtil.setFragmentTitleBar(this, view != null ? view.findViewById(R.id.title_status_bar) : null);
        initGameTypeAdapter();
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_no_data);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GameTypeScrollTabFragment.this.requestList();
                }
            });
        }
    }

    private final void initGameTypeAdapter() {
        this.gameAllAdapter = new GameTypeScrollAdapter();
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.all_recycler);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getMContext(), 1, false));
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.all_recycler);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.gameAllAdapter);
        }
        this.headView = new GameTabHeadView(getContext());
        GameTypeScrollAdapter gameTypeScrollAdapter = this.gameAllAdapter;
        if (gameTypeScrollAdapter != null) {
            gameTypeScrollAdapter.setHeaderView(this.headView);
        }
        registerRxBus();
    }

    private final void registerRxBus() {
        RxBus.getDefault().toObservable(GameTabCilckEvent.class).subscribe(new Consumer<GameTabCilckEvent>() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$registerRxBus$subscribe$1
            public final void accept(GameTabCilckEvent gameTabCilckEvent) {
                GameTabHeadView gameTabHeadView;
                gameTabHeadView = GameTypeScrollTabFragment.this.headView;
                if (gameTabHeadView != null) {
                    gameTabHeadView.refreshLogin();
                }
            }
        });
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
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_game_refresh);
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
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.ll_content);
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        RelativeLayout relativeLayout3 = (RelativeLayout) _$_findCachedViewById(R$id.relate_game_refresh);
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(8);
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.refresh_lottie_main);
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
    }

    @Override // com.one.tomato.mvp.ui.game.impl.IGameContact$IGameView
    public void handlerGameType(ArrayList<GameTypeData> arrayList) {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_game_refresh);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.refresh_lottie_main);
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        boolean z = true;
        if (!(arrayList == null || arrayList.isEmpty())) {
            ArrayList arrayList2 = (ArrayList) BaseApplication.getGson().fromJson(PreferencesUtil.getInstance().getString("game_tab_data"), new TypeToken<ArrayList<GameTypeData>>() { // from class: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$handlerGameType$fromJson$1
            }.getType());
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                z = false;
            }
            if (z) {
                initViewGame(arrayList);
            }
            PreferencesUtil.getInstance().putString("game_tab_data", BaseApplication.getGson().toJson(arrayList));
            return;
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_no_data);
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        RelativeLayout relativeLayout3 = (RelativeLayout) _$_findCachedViewById(R$id.ll_content);
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(0);
        }
    }

    private final void initViewGame(ArrayList<GameTypeData> arrayList) {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_game_refresh);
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
        RelativeLayout relativeLayout3 = (RelativeLayout) _$_findCachedViewById(R$id.ll_content);
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(0);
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
                                        SubGamesBean subGamesBean2 = subGamesBean;
                                        Intrinsics.checkExpressionValueIsNotNull(subGamesBean2, "subGamesBean");
                                        if (Intrinsics.areEqual(subGamesBean2.getAdType(), "7")) {
                                            ArrayList arrayList8 = new ArrayList();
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
                                            return;
                                        }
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
                                    ds.setColor(Color.parseColor("#FC4C7B"));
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
