package com.one.cucumber.main;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.LinearSmoothScroller;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.Gson;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.C8770a;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.AllGameBean;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.entity.event.GameEvent;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.main.GameFragment2;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.main.IncomeActivity;
import com.one.cucumber.p292ui.pay.game.GameExchangeActivity;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.GridItemDecoration;
import com.one.cucumber.widget.banner.MZBannerView;
import com.one.cucumber.widget.banner.p304a.AbstractC11018a;
import com.zhouwei.mzbanner.p458a.AbstractC17442b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class GameFragment2 extends BaseFragment {

    /* renamed from: a */
    private static final String f30319a = "key_title";

    /* renamed from: b */
    private static final String f30320b = "lazy";

    /* renamed from: c */
    private Gloading.Holder f30321c;

    /* renamed from: d */
    private RecyclerView f30322d;

    /* renamed from: e */
    private RecyclerView f30323e;

    /* renamed from: f */
    private MZBannerView<String> f30324f;

    /* renamed from: g */
    private ArrayList<AllGameBean> f30325g;

    /* renamed from: h */
    private BaseQuickAdapter<C9153a, BaseViewHolder> f30326h;

    /* renamed from: i */
    private BaseQuickAdapter<AllGameBean, BaseViewHolder> f30327i;

    /* renamed from: j */
    private Map<String, BaseQuickAdapter<GameBean, BaseViewHolder>> f30328j;

    /* renamed from: k */
    private Map<Integer, Integer> f30329k;

    /* renamed from: m */
    private boolean f30331m;

    /* renamed from: l */
    private int f30330l = 0;

    /* renamed from: n */
    private boolean f30332n = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ C8770a m41063a(C8770a aVar) {
        return aVar;
    }

    /* renamed from: a */
    public static GameFragment2 m41056a(boolean z) {
        GameFragment2 gameFragment2 = new GameFragment2();
        Bundle bundle = new Bundle();
        bundle.putBoolean(f30319a, z);
        bundle.putBoolean(f30320b, true);
        gameFragment2.setArguments(bundle);
        return gameFragment2;
    }

    /* renamed from: a */
    public static GameFragment2 m41067a() {
        return m41056a(false);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f30331m = arguments != null && arguments.getBoolean(f30320b);
        this.f30329k = new HashMap();
        this.f30329k.put(1, Integer.valueOf(C8607R.C8609drawable.bingbingqipai));
        this.f30329k.put(2, Integer.valueOf(C8607R.C8609drawable.bgqipai));
        this.f30329k.put(3, Integer.valueOf(C8607R.C8609drawable.agame));
        this.f30329k.put(4, Integer.valueOf(C8607R.C8609drawable.xin));
        this.f30329k.put(5, Integer.valueOf(C8607R.C8609drawable.yoplay));
        this.f30329k.put(6, Integer.valueOf(C8607R.C8609drawable.waliyouxi));
        this.f30328j = new HashMap();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.root == null) {
            this.root = super.onCreateView(layoutInflater, viewGroup, bundle);
            this.f30321c = Gloading.getDefault().wrap(this.root).withRetry(new Runnable() { // from class: com.one.cucumber.main.-$$Lambda$GameFragment2$7vdUNzZK5vfvcXLezmUUdQZRYSo
                @Override // java.lang.Runnable
                public final void run() {
                    GameFragment2.this.m41047d();
                }
            });
            initView();
            if (!this.f30331m) {
                m41047d();
                m41055b();
            }
        }
        return this.f30321c.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        if (this.f30332n && this.f30331m) {
            m41047d();
            m41055b();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.f30332n) {
            m41050c();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f30326h = new BaseQuickAdapter<C9153a, BaseViewHolder>(C8607R.C8611layout.item_game_cls) { // from class: com.one.cucumber.main.GameFragment2.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, C9153a aVar) {
                baseViewHolder.setText(C8607R.C8610id.tv_title, aVar.f30339a);
                baseViewHolder.setTextColor(C8607R.C8610id.tv_title, this.mContext.getResources().getColor(aVar.f30340b ? C8607R.color.theme : C8607R.color.title));
            }
        };
        this.f30327i = new BaseQuickAdapter<AllGameBean, BaseViewHolder>(C8607R.C8611layout.item_game_cls2) { // from class: com.one.cucumber.main.GameFragment2.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, AllGameBean allGameBean) {
                BaseQuickAdapter baseQuickAdapter;
                baseViewHolder.setText(C8607R.C8610id.tv_title, allGameBean.getGameClsName());
                RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(C8607R.C8610id.recycle_view);
                if (GameFragment2.this.f30328j.containsKey(allGameBean.getGameClsName())) {
                    baseQuickAdapter = (BaseQuickAdapter) GameFragment2.this.f30328j.get(allGameBean.getGameClsName());
                } else {
                    C91501 r1 = new C91501(C8607R.C8611layout.item_game2);
                    r1.setNewData(allGameBean.getGames());
                    baseQuickAdapter = r1;
                }
                recyclerView.setLayoutManager(new GridLayoutManager(baseViewHolder.itemView.getContext(), 3));
                recyclerView.setAdapter(baseQuickAdapter);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: com.one.cucumber.main.GameFragment2$2$1 */
            /* loaded from: classes4.dex */
            public class C91501 extends BaseQuickAdapter<GameBean, BaseViewHolder> {
                C91501(int i) {
                    super(i);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public void convert(BaseViewHolder baseViewHolder, final GameBean gameBean) {
                    baseViewHolder.setVisible(C8607R.C8610id.tv_name, true).setText(C8607R.C8610id.tv_name, gameBean.getGameName()).setAlpha(C8607R.C8610id.iv_cover, 1.0f);
                    baseViewHolder.setBackgroundRes(C8607R.C8610id.root, C8607R.color.background);
                    if (GameFragment2.this.f30329k.containsKey(Integer.valueOf(gameBean.getGameCorp()))) {
                        baseViewHolder.setImageResource(C8607R.C8610id.iv_game_brand, ((Integer) GameFragment2.this.f30329k.get(Integer.valueOf(gameBean.getGameCorp()))).intValue());
                        baseViewHolder.setVisible(C8607R.C8610id.iv_game_brand, true);
                    } else {
                        baseViewHolder.setVisible(C8607R.C8610id.iv_game_brand, false);
                    }
                    C8930b.m41336b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_cover), gameBean.getPicUrl());
                    baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.-$$Lambda$GameFragment2$2$1$Ls-PVA9a1WV3pAvWkWm1lg6f4ec
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            GameFragment2.C91492.C91501.this.m41040a(gameBean, view);
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* renamed from: a */
                public /* synthetic */ void m41040a(GameBean gameBean, View view) {
                    C10680c.m36340a(GameFragment2.this.getActivity(), gameBean);
                }
            }
        };
        this.f30322d.addItemDecoration(new GridItemDecoration.C10933a(this.mContext).m35328d(C8607R.dimen.dp_8).m35333a(C8607R.color.background).m35332a(true).m35335a());
        this.f30322d.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        this.f30323e.setLayoutManager(linearLayoutManager);
        this.f30322d.setAdapter(this.f30326h);
        this.f30323e.setAdapter(this.f30327i);
        this.f30326h.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.main.-$$Lambda$GameFragment2$tP9Z9ecXnddcc_ajSKMfDgFvTdg
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                GameFragment2.this.m41065a(linearLayoutManager, baseQuickAdapter, view, i);
            }
        });
        this.f30324f.setIndicatorAlign(MZBannerView.IndicatorAlign.CENTER);
        this.f30324f.setIndicatorRes(C8607R.C8609drawable.shape_indicator_unselected, C8607R.C8609drawable.shape_indicator_selected);
        this.f30324f.setVisibility(0);
        View inflate = LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.home_game_header2, (ViewGroup) null);
        this.f30327i.addHeaderView(inflate);
        inflate.findViewById(C8607R.C8610id.ll_pay).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.-$$Lambda$GameFragment2$KIVvjd8v62vzNlrf9CxSqTSo84g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameFragment2.this.m41049c(view);
            }
        });
        inflate.findViewById(C8607R.C8610id.ll_withdraw).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.-$$Lambda$GameFragment2$gycPl4K9Cob69xaWRUcNhfuQVMg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameFragment2.this.m41054b(view);
            }
        });
        inflate.findViewById(C8607R.C8610id.ll_change).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.-$$Lambda$GameFragment2$2vneUygGg6GdxTIC7X7AGcFKK-4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameFragment2.this.m41064a(view);
            }
        });
        this.f30323e.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.main.GameFragment2.3
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i == 1) {
                    GameFragment2.this.f30330l = -1;
                }
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition() - 1;
                if (findFirstVisibleItemPosition < 0) {
                    findFirstVisibleItemPosition = 0;
                }
                if (GameFragment2.this.f30330l >= findFirstVisibleItemPosition) {
                    findFirstVisibleItemPosition = GameFragment2.this.f30330l;
                }
                List data = GameFragment2.this.f30326h.getData();
                int i3 = 0;
                while (i3 < data.size()) {
                    ((C9153a) data.get(i3)).f30340b = i3 == findFirstVisibleItemPosition;
                    i3++;
                }
                GameFragment2.this.f30326h.setNewData(data);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41065a(LinearLayoutManager linearLayoutManager, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.f30330l = i;
        m41066a(i);
        TopSmoothScroller topSmoothScroller = new TopSmoothScroller(getActivity());
        topSmoothScroller.setTargetPosition(i + 1);
        linearLayoutManager.startSmoothScroll(topSmoothScroller);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m41049c(View view) {
        WalletActivity.m38329a(this.mContext, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m41054b(View view) {
        if (C10537c.m36867b(this.mContext)) {
            startActivity(new Intent(this.mContext, IncomeActivity.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41064a(View view) {
        GameExchangeActivity.m38424a(getContext());
    }

    /* renamed from: a */
    private void m41066a(int i) {
        List<C9153a> data;
        BaseQuickAdapter<C9153a, BaseViewHolder> baseQuickAdapter = this.f30326h;
        if (baseQuickAdapter != null && (data = baseQuickAdapter.getData()) != null && data.size() > 0) {
            int i2 = 0;
            while (i2 < data.size()) {
                data.get(i2).f30340b = i2 == i;
                i2++;
            }
            this.f30326h.setNewData(data);
        }
    }

    /* renamed from: b */
    private void m41055b() {
        if (this.f30324f != null) {
            final C8770a aVar = new C8770a();
            final ArrayList<ADBean> b = C10606a.m36724b(10);
            if (b == null) {
                b = new ArrayList<>();
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < b.size(); i++) {
                arrayList.add(b.get(i).getThumbnail());
            }
            aVar.f28518b = new View.OnClickListener() { // from class: com.one.cucumber.main.-$$Lambda$GameFragment2$ljW1hqrenqfDM7VOVQL_iSeND5I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GameFragment2.this.m41057a(b, view);
                }
            };
            this.f30324f.setPages(arrayList, new AbstractC11018a() { // from class: com.one.cucumber.main.-$$Lambda$GameFragment2$Dhz4agGQw_-u7Ihaxg42Q-dBHsk
                @Override // com.one.cucumber.widget.banner.p304a.AbstractC11018a
                public final AbstractC17442b createViewHolder() {
                    C8770a a;
                    a = GameFragment2.m41063a(C8770a.this);
                    return a;
                }
            });
            this.f30324f.m35046a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41057a(ArrayList arrayList, View view) {
        touchAd((ADBean) arrayList.get(this.f30324f.getViewPager().getCurrentItem() % arrayList.size()));
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_game2;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30322d = (RecyclerView) findViewById(C8607R.C8610id.left_recyclerView);
        this.f30323e = (RecyclerView) findViewById(C8607R.C8610id.right_recyclerView);
        this.f30324f = (MZBannerView) findViewById(C8607R.C8610id.banner);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
    }

    /* renamed from: c */
    private void m41050c() {
        boolean z;
        AllGameBean a = m41058a(this.f30325g);
        if (a != null) {
            List<C9153a> data = this.f30326h.getData();
            int i = 0;
            while (true) {
                if (i >= data.size()) {
                    z = false;
                    break;
                } else if (TextUtils.equals(data.get(i).f30339a, C9025c.C9089w.C9097h.f30044c)) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            List<AllGameBean> data2 = this.f30327i.getData();
            if (!z) {
                this.f30326h.addData(0, (int) new C9153a(C9025c.C9089w.C9097h.f30044c, false));
            } else {
                data2.remove(0);
            }
            data2.add(0, a);
            this.f30327i.setNewData(data2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m41047d() {
        this.f30332n = false;
        C8940b.m41304b(C8915i.f29298dH, AllGameBean.class).m41254a(4).m41253a(new RequestCallback<AllGameBean>() { // from class: com.one.cucumber.main.GameFragment2.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void before() {
                super.before();
                GameFragment2.this.f30321c.showLoading();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AllGameBean> baseModel2, boolean z) {
                GameFragment2.this.f30325g = baseModel2.dataList;
                GameFragment2.this.f30321c.showLoadSuccess();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < baseModel2.dataList.size(); i++) {
                    if (baseModel2.dataList.get(i).getGames().size() > 0) {
                        arrayList.add(baseModel2.dataList.get(i));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    arrayList2.add(new C9153a(((AllGameBean) arrayList.get(i2)).getGameClsName(), false));
                }
                AllGameBean a = GameFragment2.this.m41058a(baseModel2.dataList);
                if (a != null) {
                    arrayList2.add(0, new C9153a(a.getGameClsName(), false));
                    arrayList.add(0, a);
                }
                if (arrayList2.size() > 0) {
                    ((C9153a) arrayList2.get(0)).f30340b = true;
                }
                GameFragment2.this.f30326h.setNewData(arrayList2);
                if (arrayList2.size() > 0) {
                    GameFragment2.this.f30327i.setNewData(arrayList);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AllGameBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                GameFragment2.this.f30321c.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public AllGameBean m41058a(ArrayList<AllGameBean> arrayList) {
        AllGameBean allGameBean;
        ArrayList<GameBean> arrayList2;
        String f = C10633an.m36595a().m36566f("game_history_json");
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
            m41062a(gameBean);
        }
    }

    /* renamed from: a */
    private void m41062a(GameBean gameBean) {
        Gson gson = new Gson();
        String f = C10633an.m36595a().m36566f("game_history_json");
        if (TextUtils.isEmpty(f)) {
            m41053b(gameBean);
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
                    C10633an.m36595a().m36582a("game_history_json", gson.toJson(allGameBean));
                    return;
                }
            }
            if (games.size() >= 6) {
                games.remove(games.size() - 1);
            }
            games.add(0, gameBean);
            allGameBean.setGames(games);
            C10633an.m36595a().m36582a("game_history_json", gson.toJson(allGameBean));
        } catch (Exception unused) {
            m41053b(gameBean);
        }
    }

    /* renamed from: b */
    private void m41053b(GameBean gameBean) {
        Gson gson = new Gson();
        ArrayList<GameBean> arrayList = new ArrayList<>();
        arrayList.add(gameBean);
        AllGameBean allGameBean = new AllGameBean();
        allGameBean.setGames(arrayList);
        C10633an.m36595a().m36582a("game_history_json", gson.toJson(allGameBean));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.main.GameFragment2$a */
    /* loaded from: classes4.dex */
    public static class C9153a {

        /* renamed from: a */
        private String f30339a;

        /* renamed from: b */
        private boolean f30340b;

        public C9153a(String str, boolean z) {
            this.f30339a = str;
            this.f30340b = z;
        }
    }

    /* loaded from: classes4.dex */
    public static class TopSmoothScroller extends LinearSmoothScroller {
        @Override // android.support.p022v7.widget.LinearSmoothScroller
        protected int getHorizontalSnapPreference() {
            return -1;
        }

        @Override // android.support.p022v7.widget.LinearSmoothScroller
        protected int getVerticalSnapPreference() {
            return -1;
        }

        TopSmoothScroller(Context context) {
            super(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onVisibleLoad() {
        MZBannerView<String> mZBannerView = this.f30324f;
        if (mZBannerView != null) {
            mZBannerView.m35046a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onInvisibleLoad() {
        MZBannerView<String> mZBannerView = this.f30324f;
        if (mZBannerView != null) {
            mZBannerView.m35039b();
        }
    }
}
