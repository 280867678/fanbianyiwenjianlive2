package com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.video_list;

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
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoApi;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoDailyVideoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPActivity;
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
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p152c.C1475c;
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p152c.C1476d;
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p152c.C1477e;
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p152c.C1478f;
import us.ljj.vip01.C5413R;

/* compiled from: XiongMaoVideoListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.video_list.XiongMaoVideoListFragment */
/* loaded from: classes2.dex */
public final class XiongMaoVideoListFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31964fa = new Companion(null);

    /* renamed from: ga */
    public int f31965ga;
    @NotNull

    /* renamed from: ha */
    public String f31966ha = "";
    @NotNull

    /* renamed from: ia */
    public String f31967ia = "";

    /* renamed from: ja */
    public XiongMaoDSPVideosListAdapter f31968ja;

    /* renamed from: ka */
    public int f31969ka;

    /* compiled from: XiongMaoVideoListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.video_list.XiongMaoVideoListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiongMaoVideoListFragment m9779a(int i, @NotNull String param, @NotNull String navTitle) {
            Intrinsics.m3923c(param, "param");
            Intrinsics.m3923c(navTitle, "navTitle");
            XiongMaoVideoListFragment xiongMaoVideoListFragment = new XiongMaoVideoListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", param);
            bundle.putString("key_activity_param_3", navTitle);
            xiongMaoVideoListFragment.m38703m(bundle);
            return xiongMaoVideoListFragment;
        }
    }

    /* renamed from: a */
    public static final void m9788a(XiongMaoVideoListFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final List m9782b(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (XiongMaoDailyVideoResponse xiongMaoDailyVideoResponse : (Iterable) it.getData()) {
            arrayList.addAll(xiongMaoDailyVideoResponse.getVideo_list());
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final List m9781c(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((XiongMaoVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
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
            this.f31965ga = j.getInt("key_activity_param_1", 0);
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f31966ha = string;
            String string2 = j.getString("key_activity_param_3", "");
            Intrinsics.m3926b(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f31967ia = string2;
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
        XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter = this.f31968ja;
        if (xiongMaoDSPVideosListAdapter != null) {
            return xiongMaoDSPVideosListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration(1, false, 0, 0, 12, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31968ja = new XiongMaoDSPVideosListAdapter(this, R.layout.xiong_mao_video_list_item);
        XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter = this.f31968ja;
        if (xiongMaoDSPVideosListAdapter != null) {
            xiongMaoDSPVideosListAdapter.m31943r().m31815c(true);
            XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter2 = this.f31968ja;
            if (xiongMaoDSPVideosListAdapter2 != null) {
                xiongMaoDSPVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.N.b.c.b
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XiongMaoVideoListFragment.m9790a(XiongMaoVideoListFragment.this);
                    }
                });
                XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter3 = this.f31968ja;
                if (xiongMaoDSPVideosListAdapter3 != null) {
                    xiongMaoDSPVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.N.b.c.g
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XiongMaoVideoListFragment.m9787a(XiongMaoVideoListFragment.this, baseQuickAdapter, view, i);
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
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.N.b.c.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XiongMaoVideoListFragment.m9788a(XiongMaoVideoListFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText(this.f31967ia);
        if (this.f31965ga == 2) {
            View R3 = m38794R();
            if (R3 != null) {
                view = R3.findViewById(C5413R.C5417id.app_bar);
            }
            view.setVisibility(8);
        }
    }

    /* renamed from: Wa */
    public final int m9795Wa() {
        int i = this.f31965ga;
        return (i == 0 || i == 1) ? 1 : 2;
    }

    /* renamed from: Xa */
    public final void m9794Xa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Ya */
    public final void m9793Ya() {
        if (XiongMaoApi.f31878a.m9980a() != null) {
            final int i = this.f31969ka + 1;
            this.f29027ca.mo5602b(m9780d(i).m5665a(new Function() { // from class: c.c.a.g.c.N.b.c.a
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    List list = (List) obj;
                    XiongMaoVideoListFragment.m9792a(i, list);
                    return list;
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.N.b.c.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoVideoListFragment.m9789a(XiongMaoVideoListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.N.b.c.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoVideoListFragment.m9785a(XiongMaoVideoListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: d */
    public final Single<List<XiongMaoVideo>> m9780d(int i) {
        int i2 = this.f31965ga;
        if (i2 == 0) {
            XiongMaoApi a = XiongMaoApi.f31878a.m9980a();
            Intrinsics.m3934a(a);
            Single a2 = a.m9987a(i, this.f31966ha).m5665a(C1477e.f7492a);
            Intrinsics.m3926b(a2, "{\n            //点击tag跳转过来\n            XiongMaoApi.api!!.fetchTagVideos(page, param).map {\n                it.data.filter {\n                    it.canPlay\n                }\n            }\n        }");
            return a2;
        } else if (i2 == 2) {
            XiongMaoApi a3 = XiongMaoApi.f31878a.m9980a();
            Intrinsics.m3934a(a3);
            Single<List<XiongMaoVideo>> a4 = XiongMaoApi.DefaultImpls.m9977a(a3, i, 0, 2, null).m5665a(C1478f.f7493a).m5665a(C1475c.f7490a);
            Intrinsics.m3926b(a4, "{\n            XiongMaoApi.api!!.fetchDailyVideos(page).map {\n                val result = mutableListOf<XiongMaoVideo>()\n                it.data.forEach {\n                    result.addAll(it.video_list)\n                }\n                result\n            }.map {\n                it.filter {\n                    it.canPlay\n                }\n            }\n        }");
            return a4;
        } else {
            XiongMaoApi a5 = XiongMaoApi.f31878a.m9980a();
            Intrinsics.m3934a(a5);
            Single a6 = a5.m9986a(this.f31966ha, -1, i).m5665a(C1476d.f7491a);
            Intrinsics.m3926b(a6, "{\n            //点击用户头像跳转过来\n            XiongMaoApi.api!!.fetchUserVideos(param, -1, page).map {\n                it.data.filter {\n                    it.canPlay\n                }\n            }\n        }");
            return a6;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31969ka = 0;
        m9793Ya();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: a */
    public static final List m9791a(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((XiongMaoVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final void m9783b(int i, List<XiongMaoVideo> list) {
        if (list.isEmpty()) {
            XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter = this.f31968ja;
            if (xiongMaoDSPVideosListAdapter != null) {
                xiongMaoDSPVideosListAdapter.m31943r().m31810h();
                XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter2 = this.f31968ja;
                if (xiongMaoDSPVideosListAdapter2 != null) {
                    BaseLoadMoreModule.m31824a(xiongMaoDSPVideosListAdapter2.m31943r(), false, 1, null);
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
                XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter3 = this.f31968ja;
                if (xiongMaoDSPVideosListAdapter3 != null) {
                    xiongMaoDSPVideosListAdapter3.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter4 = this.f31968ja;
                if (xiongMaoDSPVideosListAdapter4 != null) {
                    xiongMaoDSPVideosListAdapter4.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f31969ka = i;
        }
    }

    /* renamed from: a */
    public static final void m9789a(XiongMaoVideoListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9794Xa();
        XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter = this$0.f31968ja;
        if (xiongMaoDSPVideosListAdapter != null) {
            xiongMaoDSPVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m9783b(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9785a(XiongMaoVideoListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9794Xa();
        XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter = this$0.f31968ja;
        if (xiongMaoDSPVideosListAdapter != null) {
            xiongMaoDSPVideosListAdapter.m31943r().m31810h();
            XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter2 = this$0.f31968ja;
            if (xiongMaoDSPVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xiongMaoDSPVideosListAdapter2.m31943r(), false, 1, null);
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
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.N.b.c.i
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                XiongMaoVideoListFragment.m9786a(XiongMaoVideoListFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: a */
    public static final void m9786a(XiongMaoVideoListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m9790a(XiongMaoVideoListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9793Ya();
    }

    /* renamed from: a */
    public static final void m9787a(XiongMaoVideoListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XiongMaoVideo xiongMaoVideo = obj instanceof XiongMaoVideo ? (XiongMaoVideo) obj : null;
        if (xiongMaoVideo != null) {
            XiongMaoDSPActivity.Companion companion = XiongMaoDSPActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m9878a(Ca, Platform.XiongMaoDSP.f31561ua, this$0.m9795Wa(), this$0.f31966ha, xiongMaoVideo.getId(), xiongMaoVideo.getVideoPage()));
        }
    }

    /* renamed from: a */
    public static final List m9784a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : it) {
            if (((XiongMaoVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final List m9792a(int i, List it) {
        Intrinsics.m3923c(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            ((XiongMaoVideo) it2.next()).setVideoPage(i);
        }
        return it;
    }
}
