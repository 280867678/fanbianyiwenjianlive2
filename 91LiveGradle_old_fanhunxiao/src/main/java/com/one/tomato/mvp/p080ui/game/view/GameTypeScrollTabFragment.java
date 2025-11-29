package com.one.tomato.mvp.p080ui.game.view;

import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.one.tomato.R$id;
import com.one.tomato.entity.GameTypeData;
import com.one.tomato.entity.event.GameTabCilckEvent;
import com.one.tomato.entity.p079db.GameRegisterUserBean;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.game.adapter.GameTypeScrollAdapter;
import com.one.tomato.mvp.p080ui.game.impl.IGameContact$IGameView;
import com.one.tomato.mvp.p080ui.game.presenter.GamePresenter;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.ImmersionBarUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import p114io.reactivex.Observable;
import p114io.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment */
public final class GameTypeScrollTabFragment extends MvpBaseFragment<IGameContact$IGameView, GamePresenter> implements IGameContact$IGameView {
    private HashMap _$_findViewCache;
    private GameTypeScrollAdapter gameAllAdapter;
    private final ArrayList<GameTypeData> gameList = new ArrayList<>();
    private final ArrayList<String> gameRegisterUserBean = new ArrayList<>();
    private GameTabHeadView headView;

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

    @Override // android.support.p002v4.app.Fragment, com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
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
            relativeLayout.setOnClickListener(new GameTypeScrollTabFragment$initView$1(this));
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
        RxBus.getDefault().toObservable(GameTabCilckEvent.class).subscribe(new GameTypeScrollTabFragment$registerRxBus$subscribe$1(this));
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
        setUserVisibleHint(true);
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        showGameList();
    }

    private final void showGameList() {
        requestList();
        String string = PreferencesUtil.getInstance().getString("game_tab_data");
        if (!TextUtils.isEmpty(string)) {
            ArrayList<GameTypeData> arrayList = (ArrayList) BaseApplication.getGson().fromJson(string, new GameTypeScrollTabFragment$showGameList$fromJson$1().getType());
            if (!(arrayList == null || arrayList.isEmpty())) {
                initViewGame(arrayList);
            }
        }
    }

    /* access modifiers changed from: public */
    private final void requestList() {
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_game_refresh);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        ImageLoaderUtil.loadNormalDrawableGif(getContext(), (ImageView) _$_findCachedViewById(R$id.refresh_lottie_main), R.drawable.refresh_empty_load_gif);
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
        hashMap.put("bgFlag", 1);
        GamePresenter gamePresenter = (GamePresenter) getMPresenter();
        if (gamePresenter != null) {
            gamePresenter.requestGameTypeList(hashMap);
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

    @Override // com.one.tomato.mvp.p080ui.game.impl.IGameContact$IGameView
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
            ArrayList arrayList2 = (ArrayList) BaseApplication.getGson().fromJson(PreferencesUtil.getInstance().getString("game_tab_data"), new GameTypeScrollTabFragment$handlerGameType$fromJson$1().getType());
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
        GameRegisterUserBean gameRegisterBean = DBUtil.getGameRegisterBean();
        if (gameRegisterBean != null) {
            ArrayList<String> memberNames = gameRegisterBean.getMemberNames();
            if (!(memberNames == null || memberNames.isEmpty())) {
                this.gameRegisterUserBean.addAll(memberNames);
                startScrollNotice();
            }
        }
        ApiImplService.Companion.getApiImplService().queryGameUser().compose(RxUtils.schedulersTransformer()).subscribe(new GameTypeScrollTabFragment$initNotice$1(this, gameRegisterBean));
    }

    /* access modifiers changed from: public */
    private final void startScrollNotice() {
        ArrayList<String> arrayList = this.gameRegisterUserBean;
        boolean z = false;
        if (!(arrayList == null || arrayList.isEmpty())) {
            ArrayList<GameTypeData> arrayList2 = this.gameList;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                z = true;
            }
            if (!z) {
                Observable.interval(0, 20, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new GameTypeScrollTabFragment$startScrollNotice$subscribe$1(this));
            }
        }
    }
}
