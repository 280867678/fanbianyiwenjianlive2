package com.hex.wanshiwu.v2.nidongde.lailiao.video_list;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListWithToolBarFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.LaiLiaoApi;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoResponse;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
import com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p246n.p250d.C2076b;
import p013c.p059c.p060a.p072g.p077c.p246n.p250d.C2077c;
import us.ljj.vip01.C5413R;

/* compiled from: LaiLiaoDSPVideoListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.video_list.LaiLiaoDSPVideoListFragment */
/* loaded from: classes2.dex */
public final class LaiLiaoDSPVideoListFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30407fa = new Companion(null);

    /* renamed from: ga */
    public int f30408ga;
    @NotNull

    /* renamed from: ha */
    public String f30409ha = "";
    @NotNull

    /* renamed from: ia */
    public String f30410ia = "";

    /* renamed from: ja */
    public LaiLiaoDSPVideosListAdapter f30411ja;

    /* renamed from: ka */
    public int f30412ka;

    /* compiled from: LaiLiaoDSPVideoListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.video_list.LaiLiaoDSPVideoListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LaiLiaoDSPVideoListFragment m12654a(int i, @NotNull String param, @NotNull String navTitle) {
            Intrinsics.m3923c(param, "param");
            Intrinsics.m3923c(navTitle, "navTitle");
            LaiLiaoDSPVideoListFragment laiLiaoDSPVideoListFragment = new LaiLiaoDSPVideoListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", param);
            bundle.putString("key_activity_param_3", navTitle);
            laiLiaoDSPVideoListFragment.m38703m(bundle);
            return laiLiaoDSPVideoListFragment;
        }
    }

    /* renamed from: a */
    public static final void m12661a(LaiLiaoDSPVideoListFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        View R = m38794R();
        View view = null;
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        view.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f30408ga = j.getInt("key_activity_param_1", 0);
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f30409ha = string;
            String string2 = j.getString("key_activity_param_3", "");
            Intrinsics.m3926b(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f30410ia = string2;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), 2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter = this.f30411ja;
        if (laiLiaoDSPVideosListAdapter != null) {
            return laiLiaoDSPVideosListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14510a(2), false, 0, 0, 12, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30411ja = new LaiLiaoDSPVideosListAdapter(this, R.layout.xiong_mao_video_list_item);
        LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter = this.f30411ja;
        if (laiLiaoDSPVideosListAdapter != null) {
            laiLiaoDSPVideosListAdapter.m31943r().m31815c(true);
            LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter2 = this.f30411ja;
            if (laiLiaoDSPVideosListAdapter2 != null) {
                laiLiaoDSPVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.n.d.i
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        LaiLiaoDSPVideoListFragment.m12663a(LaiLiaoDSPVideoListFragment.this);
                    }
                });
                LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter3 = this.f30411ja;
                if (laiLiaoDSPVideosListAdapter3 != null) {
                    laiLiaoDSPVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.n.d.e
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            LaiLiaoDSPVideoListFragment.m12660a(LaiLiaoDSPVideoListFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: Va */
    public void mo9796Va() {
        super.mo9796Va();
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.n.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LaiLiaoDSPVideoListFragment.m12661a(LaiLiaoDSPVideoListFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText(this.f30410ia);
        if (this.f30408ga == 2) {
            View R3 = m38794R();
            if (R3 != null) {
                view = R3.findViewById(C5413R.C5417id.app_bar);
            }
            view.setVisibility(8);
        }
    }

    /* renamed from: Wa */
    public final void m12667Wa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Xa */
    public final void m12666Xa() {
        if (LaiLiaoApi.f30356a.m12770a() != null) {
            final int i = this.f30412ka + 1;
            this.f29027ca.mo5602b(m12655d(i).m5665a(new Function() { // from class: c.c.a.g.c.n.d.h
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    List list = (List) obj;
                    LaiLiaoDSPVideoListFragment.m12665a(i, list);
                    return list;
                }
            }).m5665a(C2077c.f8154a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.n.d.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LaiLiaoDSPVideoListFragment.m12662a(LaiLiaoDSPVideoListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.n.d.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LaiLiaoDSPVideoListFragment.m12658a(LaiLiaoDSPVideoListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: b */
    public final void m12656b(int i, List<LaiLiaoVideo> list) {
        if (list.isEmpty()) {
            LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter = this.f30411ja;
            if (laiLiaoDSPVideosListAdapter != null) {
                laiLiaoDSPVideosListAdapter.m31943r().m31810h();
                LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter2 = this.f30411ja;
                if (laiLiaoDSPVideosListAdapter2 != null) {
                    BaseLoadMoreModule.m31824a(laiLiaoDSPVideosListAdapter2.m31943r(), false, 1, null);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter3 = this.f30411ja;
                if (laiLiaoDSPVideosListAdapter3 != null) {
                    laiLiaoDSPVideosListAdapter3.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter4 = this.f30411ja;
                if (laiLiaoDSPVideosListAdapter4 != null) {
                    laiLiaoDSPVideosListAdapter4.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f30412ka = i;
        }
    }

    /* renamed from: d */
    public final Single<List<LaiLiaoVideo>> m12655d(int i) {
        LaiLiaoApi a = LaiLiaoApi.f30356a.m12770a();
        Intrinsics.m3934a(a);
        Single<List<LaiLiaoVideo>> a2 = LaiLiaoApi.DefaultImpls.m12765a(a, (String) null, (String) null, (String) null, this.f30409ha, i, 7, (Object) null).m5665a(C2076b.f8153a);
        Intrinsics.m3926b(a2, "LaiLiaoApi.api!!\n            .search(\n                key = requestParams,\n                p = page\n\n            ).map { it.data.info }");
        return a2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f30412ka = 0;
        m12666Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: a */
    public static final List m12664a(LaiLiaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getData().getInfo();
    }

    /* renamed from: a */
    public static final void m12662a(LaiLiaoDSPVideoListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12667Wa();
        LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter = this$0.f30411ja;
        if (laiLiaoDSPVideosListAdapter != null) {
            laiLiaoDSPVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m12656b(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12658a(LaiLiaoDSPVideoListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12667Wa();
        LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter = this$0.f30411ja;
        if (laiLiaoDSPVideosListAdapter != null) {
            laiLiaoDSPVideosListAdapter.m31943r().m31810h();
            LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter2 = this$0.f30411ja;
            if (laiLiaoDSPVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(laiLiaoDSPVideosListAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("adapter");
            throw null;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.fg_action_bar_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.n.d.g
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                LaiLiaoDSPVideoListFragment.m12659a(LaiLiaoDSPVideoListFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: a */
    public static final void m12659a(LaiLiaoDSPVideoListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m12663a(LaiLiaoDSPVideoListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12666Xa();
    }

    /* renamed from: a */
    public static final void m12660a(LaiLiaoDSPVideoListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LaiLiaoVideo laiLiaoVideo = obj instanceof LaiLiaoVideo ? (LaiLiaoVideo) obj : null;
        if (laiLiaoVideo != null) {
            LaiLiaoDSPActivity.Companion companion = LaiLiaoDSPActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m12750a(Ca, Platform.LAI_LIAO.f31561ua, this$0.f30408ga, this$0.f30409ha, laiLiaoVideo.getId(), laiLiaoVideo.getVideoPage()));
        }
    }

    /* renamed from: a */
    public static final List m12665a(int i, List it) {
        Intrinsics.m3923c(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            ((LaiLiaoVideo) it2.next()).setVideoPage(i);
        }
        return it;
    }

    /* renamed from: a */
    public static final List m12657a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : it) {
            if (Intrinsics.m3933a((Object) ((LaiLiaoVideo) obj).is_ad(), (Object) "0")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
