package com.limit.cache.p348ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.R$id;
import com.limit.cache.adapter.GameListAdapter;
import com.limit.cache.bean.DZListData;
import com.limit.cache.bean.DzData;
import com.limit.cache.bean.ObGame;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.umeng.analytics.pro.C6817am;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.GameListFragment */
/* loaded from: classes.dex */
public final class GameListFragment extends LazyFragment implements AbstractC6546h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5717a f23617f = new C5717a(null);

    /* renamed from: g */
    private GameListAdapter f23618g;

    /* renamed from: h */
    private LoadService<Object> f23619h;

    /* renamed from: j */
    private String f23621j;

    /* renamed from: i */
    private int f23620i = 1;

    /* renamed from: k */
    private int f23622k = 1;

    /* renamed from: com.limit.cache.ui.fragment.GameListFragment$a */
    /* loaded from: classes.dex */
    public static final class C5717a {
        private C5717a() {
        }

        public /* synthetic */ C5717a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final GameListFragment m7521a(int i, String str) {
            GameListFragment gameListFragment = new GameListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            bundle.putString("id", str);
            gameListFragment.setArguments(bundle);
            return gameListFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.GameListFragment$b */
    /* loaded from: classes.dex */
    public static final class C5718b extends AbstractC5583c<DZListData> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5718b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            GameListFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            View view = GameListFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
            View view3 = GameListFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).m5247r();
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(DZListData dZListData) {
            LoadService loadService;
            List<DzData> data;
            C7603l.m1980e(dZListData, C6817am.f26898aH);
            View view = GameListFragment.this.getView();
            Boolean bool = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
            View view2 = GameListFragment.this.getView();
            ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.mRefresh))).m5247r();
            LoadService loadService2 = GameListFragment.this.f23619h;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            if (GameListFragment.this.f23622k == 1) {
                GameListAdapter gameListAdapter = GameListFragment.this.f23618g;
                if (gameListAdapter != null) {
                    gameListAdapter.setNewData(dZListData.getList());
                }
            } else {
                GameListAdapter gameListAdapter2 = GameListFragment.this.f23618g;
                if (gameListAdapter2 != null) {
                    gameListAdapter2.addData((Collection) dZListData.getList());
                }
            }
            if (dZListData.getList().size() < 10) {
                View view3 = GameListFragment.this.getView();
                ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5269I(false);
            }
            GameListAdapter gameListAdapter3 = GameListFragment.this.f23618g;
            if (gameListAdapter3 != null && (data = gameListAdapter3.getData()) != null) {
                bool = Boolean.valueOf(data.isEmpty());
            }
            C7603l.m1982c(bool);
            if (!bool.booleanValue() || (loadService = GameListFragment.this.f23619h) == null) {
                return;
            }
            loadService.showCallback(C5446a.class);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.GameListFragment$c */
    /* loaded from: classes.dex */
    public static final class C5719c extends AbstractC5583c<ObGame> {

        /* renamed from: e */
        final /* synthetic */ String f23625e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5719c(String str, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            GameListFragment.this = r1;
            this.f23625e = str;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ObGame obGame) {
            C7603l.m1980e(obGame, C6817am.f26898aH);
            C5477j.m8288y(GameListFragment.this.f13691b, obGame.getUrl(), true, true);
            C1498z.f6887a.m21612i("dialog_ob_dialog_dz_item", obGame.getUrl(), this.f23625e);
        }
    }

    /* renamed from: U */
    private final void m7525U() {
        C5594i.m7839b().m7890k1(this.f23621j, this.f23622k, this.f23620i).m2583k(C1493w.m21633g(this)).mo2505d(new C5718b(getActivity()));
    }

    /* renamed from: V */
    public static final void m7524V(GameListFragment gameListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(gameListFragment, "this$0");
        GameListAdapter gameListAdapter = gameListFragment.f23618g;
        String str = null;
        DzData item = gameListAdapter == null ? null : gameListAdapter.getItem(i);
        String gameCode = item == null ? null : item.getGameCode();
        String str2 = gameListFragment.f23621j;
        if (item != null) {
            str = item.getZhGname();
        }
        gameListFragment.m7522X(str2, gameCode, str);
    }

    /* renamed from: X */
    private final void m7522X(String str, String str2, String str3) {
        C5594i.m7839b().m7934U(str, str2).m2583k(C1493w.m21633g(this)).mo2505d(new C5719c(str3, getActivity()));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        }
        this.f23618g = new GameListAdapter();
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setAdapter(this.f23618g);
        View view4 = getView();
        if (view4 != null) {
            view2 = view4.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view2).m5263O(this);
        GameListAdapter gameListAdapter = this.f23618g;
        if (gameListAdapter == null) {
            return;
        }
        gameListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.h
            {
                GameListFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                GameListFragment.m7524V(GameListFragment.this, baseQuickAdapter, view5, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        Bundle arguments = getArguments();
        String str = null;
        Integer valueOf = arguments == null ? null : Integer.valueOf(arguments.getInt("type", 1));
        C7603l.m1982c(valueOf);
        this.f23620i = valueOf.intValue();
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("id");
        }
        this.f23621j = str;
        m7525U();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23622k++;
        m7525U();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        LoadService<Object> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false), this);
        this.f23619h = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        this.f23622k = 1;
        m7525U();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23622k = 1;
        m7525U();
    }
}
