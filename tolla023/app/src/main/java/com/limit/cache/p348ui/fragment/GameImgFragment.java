package com.limit.cache.p348ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.GameImgAdapter;
import com.limit.cache.bean.ObGame;
import com.limit.cache.bean.ObSubGame;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.GameListActivity;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import java.util.ArrayList;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.GameImgFragment */
/* loaded from: classes.dex */
public final class GameImgFragment extends BaseFragment {

    /* renamed from: c */
    public static final C5714a f23614c = new C5714a(null);

    /* renamed from: d */
    private int f23615d;

    /* renamed from: com.limit.cache.ui.fragment.GameImgFragment$a */
    /* loaded from: classes.dex */
    public static final class C5714a {
        private C5714a() {
        }

        public /* synthetic */ C5714a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final GameImgFragment m7530a(int i, ArrayList<ObSubGame> arrayList) {
            C7603l.m1980e(arrayList, "sub");
            GameImgFragment gameImgFragment = new GameImgFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            bundle.putParcelableArrayList("sub", arrayList);
            C7487r c7487r = C7487r.f29901a;
            gameImgFragment.setArguments(bundle);
            return gameImgFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.GameImgFragment$b */
    /* loaded from: classes.dex */
    public static final class C5715b extends GridLayoutManager.AbstractC0659c {
        C5715b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0659c
        public int getSpanSize(int i) {
            return i == 0 ? 2 : 1;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.GameImgFragment$c */
    /* loaded from: classes.dex */
    public static final class C5716c extends AbstractC5583c<ObGame> {
        C5716c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ObGame obGame) {
            C7603l.m1980e(obGame, C6817am.f26898aH);
            C5477j.m8288y(GameImgFragment.this.f13691b, obGame.getUrl(), false, true);
            C1498z.f6887a.m21613h("dialog_ob_dialog", obGame.getUrl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m7531P(GameImgAdapter gameImgAdapter, GameImgFragment gameImgFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(gameImgAdapter, "$adapter");
        C7603l.m1980e(gameImgFragment, "this$0");
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(gameImgFragment.f13691b);
            return;
        }
        ObSubGame item = gameImgAdapter.getItem(i);
        String str = null;
        if (C7603l.m1984a(item == null ? null : item.getOb_type_code(), "dz")) {
            gameImgFragment.startActivity(new Intent(gameImgFragment.f13691b, GameListActivity.class).putExtra("id", item.getId()).putExtra("title", item.getZhName()));
            return;
        }
        AbstractC5582b m7839b = C5594i.m7839b();
        if (item != null) {
            str = item.getId();
        }
        m7839b.m7934U(str, "").m2583k(C1493w.m21633g(gameImgFragment)).mo2505d(new C5716c(gameImgFragment.getActivity()));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.recyclerview, viewGroup, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
        if (r5 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ad, code lost:
        r6 = r5.findViewById(com.limit.cache.R$id.recyclerView);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b3, code lost:
        ((androidx.recyclerview.widget.RecyclerView) r6).setAdapter(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
        if (r5 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00aa, code lost:
        if (r5 == null) goto L19;
     */
    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        View view2;
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        this.f23615d = arguments == null ? 0 : arguments.getInt("type");
        Bundle arguments2 = getArguments();
        View view3 = null;
        ArrayList parcelableArrayList = arguments2 == null ? null : arguments2.getParcelableArrayList("sub");
        if (parcelableArrayList == null) {
            parcelableArrayList = new ArrayList();
        }
        final GameImgAdapter gameImgAdapter = new GameImgAdapter(this.f23615d, parcelableArrayList);
        int i = this.f23615d;
        if (i == 1) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f13691b, 2);
            View view4 = getView();
            ((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView))).setLayoutManager(gridLayoutManager);
            view2 = getView();
        } else if (i == 2) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13691b);
            View view5 = getView();
            ((RecyclerView) (view5 == null ? null : view5.findViewById(R$id.recyclerView))).setLayoutManager(linearLayoutManager);
            view2 = getView();
        } else if (i == 3) {
            GridLayoutManager gridLayoutManager2 = new GridLayoutManager(this.f13691b, 2);
            gridLayoutManager2.m24911q3(new C5715b());
            View view6 = getView();
            ((RecyclerView) (view6 == null ? null : view6.findViewById(R$id.recyclerView))).setLayoutManager(gridLayoutManager2);
            view2 = getView();
        }
        gameImgAdapter.openLoadAnimation(3);
        gameImgAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.g
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view7, int i2) {
                GameImgFragment.m7531P(GameImgAdapter.this, this, baseQuickAdapter, view7, i2);
            }
        });
    }
}
