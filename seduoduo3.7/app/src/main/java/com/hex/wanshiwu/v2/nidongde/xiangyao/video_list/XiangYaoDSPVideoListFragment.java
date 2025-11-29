package com.hex.wanshiwu.v2.nidongde.xiangyao.video_list;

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
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.XiangYaoApi;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoRecommendVideosResponse;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiangyao.video.XiangYaoDSPActivity;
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
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p132L.p136d.C1376d;
import p013c.p059c.p060a.p072g.p077c.p132L.p136d.C1378f;
import p013c.p059c.p060a.p072g.p077c.p132L.p136d.C1382j;
import us.ljj.vip01.C5413R;

/* compiled from: XiangYaoDSPVideoListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.video_list.XiangYaoDSPVideoListFragment */
/* loaded from: classes2.dex */
public final class XiangYaoDSPVideoListFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31827fa = new Companion(null);

    /* renamed from: ga */
    public int f31828ga;
    @NotNull

    /* renamed from: ha */
    public String f31829ha = "";
    @NotNull

    /* renamed from: ia */
    public String f31830ia = "";

    /* renamed from: ja */
    public XiangYaoDSPVideosListAdapter f31831ja;

    /* renamed from: ka */
    public int f31832ka;

    /* compiled from: XiangYaoDSPVideoListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.video_list.XiangYaoDSPVideoListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiangYaoDSPVideoListFragment m10089a(int i, @NotNull String param, @NotNull String navTitle) {
            Intrinsics.m3923c(param, "param");
            Intrinsics.m3923c(navTitle, "navTitle");
            XiangYaoDSPVideoListFragment xiangYaoDSPVideoListFragment = new XiangYaoDSPVideoListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", param);
            bundle.putString("key_activity_param_3", navTitle);
            xiangYaoDSPVideoListFragment.m38703m(bundle);
            return xiangYaoDSPVideoListFragment;
        }
    }

    /* renamed from: a */
    public static final void m10097a(XiangYaoDSPVideoListFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final List m10092b(XiangYaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((XiangYaoRecommendVideosResponse) it.getData()).getData();
    }

    /* renamed from: c */
    public static final List m10091c(XiangYaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((XiangYaoRecommendVideosResponse) it.getData()).getData();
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
            this.f31828ga = j.getInt("key_activity_param_1", 0);
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f31829ha = string;
            String string2 = j.getString("key_activity_param_3", "");
            Intrinsics.m3926b(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f31830ia = string2;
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
        XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter = this.f31831ja;
        if (xiangYaoDSPVideosListAdapter != null) {
            return xiangYaoDSPVideosListAdapter;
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
        this.f31831ja = new XiangYaoDSPVideosListAdapter(this, R.layout.xiong_mao_video_list_item);
        XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter = this.f31831ja;
        if (xiangYaoDSPVideosListAdapter != null) {
            xiangYaoDSPVideosListAdapter.m31943r().m31815c(true);
            XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter2 = this.f31831ja;
            if (xiangYaoDSPVideosListAdapter2 != null) {
                xiangYaoDSPVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.L.d.a
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XiangYaoDSPVideoListFragment.m10099a(XiangYaoDSPVideoListFragment.this);
                    }
                });
                XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter3 = this.f31831ja;
                if (xiangYaoDSPVideosListAdapter3 != null) {
                    xiangYaoDSPVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.L.d.i
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XiangYaoDSPVideoListFragment.m10096a(XiangYaoDSPVideoListFragment.this, baseQuickAdapter, view, i);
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
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.L.d.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XiangYaoDSPVideoListFragment.m10097a(XiangYaoDSPVideoListFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText(this.f31830ia);
        if (this.f31828ga == 2) {
            View R3 = m38794R();
            if (R3 != null) {
                view = R3.findViewById(C5413R.C5417id.app_bar);
            }
            view.setVisibility(8);
        }
    }

    /* renamed from: Wa */
    public final void m10103Wa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Xa */
    public final void m10102Xa() {
        if (XiangYaoApi.f31775a.m10213a() != null) {
            final int i = this.f31832ka + 1;
            this.f29027ca.mo5602b(m10090d(i).m5665a(new Function() { // from class: c.c.a.g.c.L.d.e
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    List list = (List) obj;
                    XiangYaoDSPVideoListFragment.m10101a(i, list);
                    return list;
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.L.d.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiangYaoDSPVideoListFragment.m10098a(XiangYaoDSPVideoListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.L.d.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiangYaoDSPVideoListFragment.m10094a(XiangYaoDSPVideoListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: d */
    public final Single<List<XiangYaoVideo>> m10090d(int i) {
        int i2 = this.f31828ga;
        if (i2 == 1) {
            XiangYaoApi a = XiangYaoApi.f31775a.m10213a();
            Intrinsics.m3934a(a);
            Single<List<XiangYaoVideo>> a2 = XiangYaoApi.DefaultImpls.m10206b(a, null, i, this.f31829ha, null, 9, null).m5665a(C1376d.f7382a);
            Intrinsics.m3926b(a2, "{\n            //点击tag跳转过来\n            XiangYaoApi.api!!.fetchVideoByTag(\n                page = page,\n                tagId = requestParams\n            ).map {\n                it.data.data\n            }\n        }");
            return a2;
        } else if (i2 == 2) {
            XiangYaoApi a3 = XiangYaoApi.f31775a.m10213a();
            Intrinsics.m3934a(a3);
            Single<List<XiangYaoVideo>> a4 = XiangYaoApi.DefaultImpls.m10210a(a3, null, i, null, 5, null).m5665a(C1382j.f7389a);
            Intrinsics.m3926b(a4, "{\n            XiangYaoApi.api!!.fetchDailyVideos(\n                page = page,\n            ).map {\n                it.data.data\n            }\n        }");
            return a4;
        } else {
            XiangYaoApi a5 = XiangYaoApi.f31775a.m10213a();
            Intrinsics.m3934a(a5);
            Single<List<XiangYaoVideo>> a6 = XiangYaoApi.DefaultImpls.m10209a(a5, (String) null, i, this.f31829ha, (String) null, 9, (Object) null).m5665a(C1378f.f7384a);
            Intrinsics.m3926b(a6, "{\n            //点击用户头像跳转过来\n            XiangYaoApi.api!!.fetchDSPByUser(\n                page = page,\n                userId = requestParams\n            ).map {\n                it.data.data\n            }\n        }");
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
        this.f31832ka = 0;
        m10102Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: b */
    public final void m10093b(int i, List<XiangYaoVideo> list) {
        if (list.isEmpty()) {
            XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter = this.f31831ja;
            if (xiangYaoDSPVideosListAdapter != null) {
                xiangYaoDSPVideosListAdapter.m31943r().m31810h();
                XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter2 = this.f31831ja;
                if (xiangYaoDSPVideosListAdapter2 != null) {
                    BaseLoadMoreModule.m31824a(xiangYaoDSPVideosListAdapter2.m31943r(), false, 1, null);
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
                XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter3 = this.f31831ja;
                if (xiangYaoDSPVideosListAdapter3 != null) {
                    xiangYaoDSPVideosListAdapter3.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter4 = this.f31831ja;
                if (xiangYaoDSPVideosListAdapter4 != null) {
                    xiangYaoDSPVideosListAdapter4.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f31832ka = i;
        }
    }

    /* renamed from: a */
    public static final List m10100a(XiangYaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((XiangYaoRecommendVideosResponse) it.getData()).getData();
    }

    /* renamed from: a */
    public static final void m10098a(XiangYaoDSPVideoListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10103Wa();
        XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter = this$0.f31831ja;
        if (xiangYaoDSPVideosListAdapter != null) {
            xiangYaoDSPVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10093b(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10094a(XiangYaoDSPVideoListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10103Wa();
        XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter = this$0.f31831ja;
        if (xiangYaoDSPVideosListAdapter != null) {
            xiangYaoDSPVideosListAdapter.m31943r().m31810h();
            XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter2 = this$0.f31831ja;
            if (xiangYaoDSPVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xiangYaoDSPVideosListAdapter2.m31943r(), false, 1, null);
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
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.L.d.c
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                XiangYaoDSPVideoListFragment.m10095a(XiangYaoDSPVideoListFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: a */
    public static final void m10095a(XiangYaoDSPVideoListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m10099a(XiangYaoDSPVideoListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10102Xa();
    }

    /* renamed from: a */
    public static final void m10096a(XiangYaoDSPVideoListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XiangYaoVideo xiangYaoVideo = obj instanceof XiangYaoVideo ? (XiangYaoVideo) obj : null;
        if (xiangYaoVideo != null) {
            XiangYaoDSPActivity.Companion companion = XiangYaoDSPActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m10151a(Ca, Platform.XiangYao.f31561ua, this$0.f31828ga, this$0.f31829ha, xiangYaoVideo.getId(), xiangYaoVideo.getVideoPage()));
        }
    }

    /* renamed from: a */
    public static final List m10101a(int i, List it) {
        Intrinsics.m3923c(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            ((XiangYaoVideo) it2.next()).setVideoPage(i);
        }
        return it;
    }
}
