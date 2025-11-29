package com.one.cucumber.game.p288ui;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.FragmentActivity;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.Gson;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AllGameBean;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.entity.GameNoticeBean;
import com.one.cucumber.entity.GameTransferBean;
import com.one.cucumber.entity.event.GameEvent;
import com.one.cucumber.game.components.GameBalanceView;
import com.one.cucumber.game.components.GameHeaderOptView;
import com.one.cucumber.game.components.GameHistoryPlayHeaderView;
import com.one.cucumber.game.components.GameNoticeView;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.C10991ab;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.one.cucumber.game.ui.HomeTabGameFragment */
/* loaded from: classes4.dex */
public class HomeTabGameFragment extends BaseFragment {

    /* renamed from: a */
    private static final String f29613a = "game_history_json";

    /* renamed from: o */
    private static final long f29614o = 500;

    /* renamed from: p */
    private static final long f29615p = 1000;

    /* renamed from: b */
    private View f29616b;

    /* renamed from: c */
    private Gloading.Holder f29617c;

    /* renamed from: d */
    private GameNoticeView f29618d;

    /* renamed from: e */
    private SmartRefreshLayout f29619e;

    /* renamed from: f */
    private GameHeaderOptView f29620f;

    /* renamed from: g */
    private GameHistoryPlayHeaderView f29621g;

    /* renamed from: h */
    private RecyclerView f29622h;

    /* renamed from: i */
    private GameBalanceView f29623i;

    /* renamed from: j */
    private BaseQuickAdapter<GameBean, BaseViewHolder> f29624j;

    /* renamed from: k */
    private AnimationSet f29625k;

    /* renamed from: l */
    private AnimationSet f29626l;

    /* renamed from: m */
    private int f29627m;

    /* renamed from: n */
    private boolean f29628n = true;

    /* renamed from: q */
    private Timer f29629q = new Timer();

    /* renamed from: r */
    private AbstractC8983b f29630r;

    /* renamed from: com.one.cucumber.game.ui.HomeTabGameFragment$b */
    /* loaded from: classes3.dex */
    public interface AbstractC8983b {
        /* renamed from: a */
        void mo39416a(boolean z);
    }

    /* renamed from: a */
    public static HomeTabGameFragment m41216a() {
        return new HomeTabGameFragment();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        m41204c();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
    }

    /* renamed from: b */
    private void m41208b() {
        this.f29619e.mo33364c(true);
        this.f29619e.mo33368b(false);
        this.f29619e.mo33353f(false);
        this.f29619e.mo33330r(true);
        this.f29619e.mo33373a(new AbstractC11542e() { // from class: com.one.cucumber.game.ui.HomeTabGameFragment.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(@AbstractC0208af AbstractC11536j jVar) {
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(@AbstractC0208af AbstractC11536j jVar) {
                HomeTabGameFragment.this.m41204c();
            }
        });
        this.f29624j = new BaseQuickAdapter<GameBean, BaseViewHolder>(C8607R.C8611layout.item_tab_game) { // from class: com.one.cucumber.game.ui.HomeTabGameFragment.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, final GameBean gameBean) {
                C8930b.m41340a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_game_cover), gameBean.getPicUrl(), C8930b.m41352a(10));
                baseViewHolder.setText(C8607R.C8610id.tv_game_name, gameBean.getGameName());
                baseViewHolder.setGone(C8607R.C8610id.iv_corp_wali, gameBean.isWaliGame());
                baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.game.ui.HomeTabGameFragment.2.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (gameBean.isWaliGame()) {
                            C10680c.m36316b(HomeTabGameFragment.this.getActivity(), gameBean);
                        } else {
                            C10650ay.m36467a("不是瓦力游戏，请重新配置");
                        }
                    }
                });
            }
        };
        this.f29621g = new GameHistoryPlayHeaderView(getContext());
        this.f29624j.addHeaderView(this.f29621g);
        this.f29620f = new GameHeaderOptView(getContext());
        this.f29624j.addHeaderView(this.f29620f);
        this.f29622h.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.game.ui.HomeTabGameFragment.3
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (HomeTabGameFragment.this.f29623i.getVisibility() == 0) {
                    HomeTabGameFragment.this.m41215a(i);
                }
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
            }
        });
        this.f29622h.setLayoutManager(new GridLayoutManager(getContext(), 2));
        this.f29622h.setAdapter(this.f29624j);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_home_tab_game;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f29616b = findViewById(C8607R.C8610id.fake_status_bar);
        this.f29619e = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f29618d = (GameNoticeView) findViewById(C8607R.C8610id.game_notice_view);
        this.f29623i = (GameBalanceView) findViewById(C8607R.C8610id.game_balance_view);
        this.f29623i.setVisibility(0);
        this.f29623i.setGameBalanceFetching();
        this.f29623i.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.one.cucumber.game.ui.HomeTabGameFragment.4
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int width = HomeTabGameFragment.this.f29623i.getWidth();
                if (width <= 0) {
                    width = HomeTabGameFragment.this.getResources().getDimensionPixelSize(C8607R.dimen.dp_118);
                }
                HomeTabGameFragment.this.f29627m = (width * 2) / 3;
                HomeTabGameFragment.this.f29623i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                C10624ag.m36658b("onGlobalLayout mFloatIconMoveDistance " + HomeTabGameFragment.this.f29627m);
            }
        });
        this.f29622h = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f29617c = Gloading.getDefault().wrap(findViewById(C8607R.C8610id.ll_game_content)).withRetry(new Runnable() { // from class: com.one.cucumber.game.ui.HomeTabGameFragment.5
            @Override // java.lang.Runnable
            public void run() {
                HomeTabGameFragment.this.m41204c();
            }
        });
        m41208b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m41204c() {
        m41200e();
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityCreated(@AbstractC0209ag Bundle bundle) {
        super.onActivityCreated(bundle);
        m41214a(getActivity());
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        this.f29623i.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.game.ui.HomeTabGameFragment.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C10991ab.m35105a(HomeTabGameFragment.this.getActivity(), new C10991ab.AbstractC10994a() { // from class: com.one.cucumber.game.ui.HomeTabGameFragment.6.1
                    @Override // com.one.cucumber.widget.C10991ab.AbstractC10994a
                    /* renamed from: a */
                    public void mo35090a() {
                        HomeTabGameFragment.this.m41194h();
                    }
                }).m35100c();
            }
        });
    }

    /* renamed from: a */
    private void m41214a(Context context) {
        int statusBarHeight = CommonUtil.getStatusBarHeight(context);
        ViewGroup.LayoutParams layoutParams = this.f29616b.getLayoutParams();
        layoutParams.height = statusBarHeight;
        this.f29616b.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m41202d() {
        C8940b.m41304b(C8915i.f29358eo, GameNoticeBean.class).m41253a(new RequestCallback<GameNoticeBean>() { // from class: com.one.cucumber.game.ui.HomeTabGameFragment.7
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameNoticeBean> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    boolean z2 = false;
                    GameNoticeBean gameNoticeBean = baseModel2.dataList.get(0);
                    HomeTabGameFragment.this.f29618d.setNotice(gameNoticeBean);
                    if (gameNoticeBean != null) {
                        HomeTabGameFragment.this.f29630r.mo39416a(gameNoticeBean.getActivitySwitch() == 1);
                        GameHeaderOptView gameHeaderOptView = HomeTabGameFragment.this.f29620f;
                        if (gameNoticeBean.getActivitySwitch() == 1) {
                            z2 = true;
                        }
                        gameHeaderOptView.setShowGiveVip(z2);
                        return;
                    }
                    HomeTabGameFragment.this.f29630r.mo39416a(false);
                    HomeTabGameFragment.this.f29620f.setShowGiveVip(false);
                }
            }
        });
    }

    /* renamed from: e */
    private void m41200e() {
        C8940b.m41304b(C8915i.f29357en, AllGameBean.class).m41250a("gameCorp", (Object) 6).m41253a(new RequestCallback<AllGameBean>() { // from class: com.one.cucumber.game.ui.HomeTabGameFragment.8
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void before() {
                super.before();
                if (HomeTabGameFragment.this.f29624j.getItemCount() <= 1) {
                    HomeTabGameFragment.this.f29617c.showLoading();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AllGameBean> baseModel2, boolean z) {
                AllGameBean allGameBean;
                HomeTabGameFragment.this.f29617c.showLoadSuccess();
                ArrayList arrayList = new ArrayList();
                if (!(baseModel2.dataList == null || baseModel2.dataList.size() <= 0 || (allGameBean = baseModel2.dataList.get(0)) == null)) {
                    arrayList.addAll(allGameBean.getGames());
                }
                HomeTabGameFragment.this.f29624j.setNewData(arrayList);
                AllGameBean a = HomeTabGameFragment.this.m41209a(baseModel2.dataList);
                if (a != null) {
                    HomeTabGameFragment.this.f29621g.setNewData(a.getGames());
                } else {
                    HomeTabGameFragment.this.f29621g.setNewData(null);
                }
                HomeTabGameFragment.this.m41194h();
                HomeTabGameFragment.this.m41202d();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AllGameBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                HomeTabGameFragment.this.f29617c.showNetError();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                HomeTabGameFragment.this.f29619e.mo33366c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m41198f() {
        if (this.f29626l == null) {
            this.f29626l = new AnimationSet(true);
            this.f29626l.setFillAfter(true);
            TranslateAnimation translateAnimation = new TranslateAnimation(this.f29627m, 0.0f, 0.0f, 0.0f);
            translateAnimation.setStartOffset(300L);
            translateAnimation.setDuration(f29614o);
            this.f29626l.addAnimation(translateAnimation);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 1.0f);
            alphaAnimation.setStartOffset(300L);
            alphaAnimation.setDuration(f29614o);
            this.f29626l.addAnimation(alphaAnimation);
        }
        this.f29623i.startAnimation(this.f29626l);
        this.f29628n = true;
    }

    /* renamed from: g */
    private void m41196g() {
        if (this.f29625k == null) {
            this.f29625k = new AnimationSet(true);
            this.f29625k.setFillAfter(true);
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, this.f29627m, 0.0f, 0.0f);
            translateAnimation.setDuration(f29614o);
            this.f29625k.addAnimation(translateAnimation);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.5f);
            alphaAnimation.setStartOffset(f29614o);
            alphaAnimation.setDuration(100L);
            this.f29625k.addAnimation(alphaAnimation);
        }
        this.f29623i.startAnimation(this.f29625k);
        this.f29628n = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41215a(int i) {
        if (i == 0) {
            this.f29629q = new Timer();
            this.f29629q.schedule(new C8981a(), 1000L);
            return;
        }
        Timer timer = this.f29629q;
        if (timer != null) {
            timer.cancel();
        }
        if (this.f29628n) {
            m41196g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.game.ui.HomeTabGameFragment$a */
    /* loaded from: classes4.dex */
    public class C8981a extends TimerTask {
        C8981a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            FragmentActivity activity = HomeTabGameFragment.this.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: com.one.cucumber.game.ui.HomeTabGameFragment.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!HomeTabGameFragment.this.f29628n) {
                            HomeTabGameFragment.this.m41198f();
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m41194h() {
        C8940b.m41304b(C8915i.f29299dI, GameTransferBean.class).m41250a("gameCorp", (Object) 6).m41253a(new RequestCallback<GameTransferBean>() { // from class: com.one.cucumber.game.ui.HomeTabGameFragment.9
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void before() {
                super.before();
                HomeTabGameFragment.this.f29623i.setGameBalanceFetching();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameTransferBean> baseModel2, boolean z) {
                ArrayList<GameTransferBean> arrayList = baseModel2.dataList;
                if (arrayList.size() <= 0) {
                    HomeTabGameFragment.this.f29623i.setGameBalanceFetchFailed();
                    return;
                }
                GameTransferBean gameTransferBean = arrayList.get(0);
                if (gameTransferBean == null) {
                    return;
                }
                if (gameTransferBean.isGameBalanceIsError()) {
                    HomeTabGameFragment.this.f29623i.setGameBalanceFetchFailed();
                } else {
                    HomeTabGameFragment.this.f29623i.setGameBalance(String.valueOf(gameTransferBean.getGameBalance() / 100.0f));
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GameTransferBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                HomeTabGameFragment.this.f29623i.setGameBalanceFetchFailed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public AllGameBean m41209a(ArrayList<AllGameBean> arrayList) {
        AllGameBean allGameBean;
        ArrayList<GameBean> arrayList2;
        String f = C10633an.m36595a().m36566f(f29613a);
        if (TextUtils.isEmpty(f)) {
            return null;
        }
        try {
            AllGameBean allGameBean2 = (AllGameBean) new Gson().fromJson(f, (Class<Object>) AllGameBean.class);
            allGameBean = new AllGameBean();
            allGameBean.setGameClsName(C9025c.C9089w.C9097h.f30044c);
            arrayList2 = new ArrayList<>();
            allGameBean.setGames(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList<GameBean> games = arrayList.get(i).getGames();
                if (games != null) {
                    Iterator<GameBean> it2 = games.iterator();
                    while (it2.hasNext()) {
                        GameBean next = it2.next();
                        if (next != null) {
                            arrayList3.add(next);
                        }
                    }
                }
            }
            ArrayList<GameBean> games2 = allGameBean2.getGames();
            for (int i2 = 0; i2 < games2.size(); i2++) {
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    if (games2.get(i2).getId() == ((GameBean) arrayList3.get(i3)).getId()) {
                        arrayList2.add(games2.get(i2));
                    }
                }
            }
        } catch (Exception unused) {
        }
        if (arrayList2.size() > 0) {
            return allGameBean;
        }
        return null;
    }

    public void onEventMainThread(GameEvent gameEvent) {
        GameBean gameBean;
        if (gameEvent.what == 1003 && (gameBean = gameEvent.getGameBean()) != null) {
            m41213a(gameBean);
        }
    }

    /* renamed from: a */
    private void m41213a(GameBean gameBean) {
        Gson gson = new Gson();
        String f = C10633an.m36595a().m36566f(f29613a);
        if (TextUtils.isEmpty(f)) {
            m41207b(gameBean);
            return;
        }
        try {
            AllGameBean allGameBean = (AllGameBean) gson.fromJson(f, (Class<Object>) AllGameBean.class);
            ArrayList<GameBean> games = allGameBean.getGames();
            if (games == null) {
                games = new ArrayList<>();
            }
            for (int i = 0; i < games.size(); i++) {
                if (games.get(i).getId() == gameBean.getId()) {
                    games.remove(i);
                    games.add(0, gameBean);
                    allGameBean.setGames(games);
                    C10633an.m36595a().m36582a(f29613a, gson.toJson(allGameBean));
                    return;
                }
            }
            if (games.size() >= 6) {
                games.remove(games.size() - 1);
            }
            games.add(0, gameBean);
            allGameBean.setGames(games);
            C10633an.m36595a().m36582a(f29613a, gson.toJson(allGameBean));
        } catch (Exception unused) {
            m41207b(gameBean);
        }
    }

    /* renamed from: b */
    private void m41207b(GameBean gameBean) {
        Gson gson = new Gson();
        ArrayList<GameBean> arrayList = new ArrayList<>();
        arrayList.add(gameBean);
        AllGameBean allGameBean = new AllGameBean();
        allGameBean.setGames(arrayList);
        C10633an.m36595a().m36582a(f29613a, gson.toJson(allGameBean));
    }

    public void setOnGameStateListener(AbstractC8983b bVar) {
        this.f29630r = bVar;
    }
}
