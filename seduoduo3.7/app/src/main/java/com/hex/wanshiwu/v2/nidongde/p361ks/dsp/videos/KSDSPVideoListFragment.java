package com.hex.wanshiwu.v2.nidongde.p361ks.dsp.videos;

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
import com.hex.wanshiwu.v2.nidongde.p361ks.api.KSApi;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideo;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideosResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.dsp.play.KSDSPActivity;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSHandler;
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
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p237m.p238a.p241c.C2013b;
import p013c.p059c.p060a.p072g.p077c.p237m.p238a.p241c.C2016e;
import p013c.p059c.p060a.p072g.p077c.p237m.p238a.p241c.C2021j;
import us.ljj.vip01.C5413R;

/* compiled from: KSDSPVideoListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.videos.KSDSPVideoListFragment */
/* loaded from: classes2.dex */
public final class KSDSPVideoListFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30215fa = new Companion(null);

    /* renamed from: ga */
    public int f30216ga;
    @NotNull

    /* renamed from: ha */
    public String f30217ha = "";
    @NotNull

    /* renamed from: ia */
    public String f30218ia = "";

    /* renamed from: ja */
    public KSDSPVideosListAdapter f30219ja;

    /* renamed from: ka */
    public int f30220ka;

    /* compiled from: KSDSPVideoListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.videos.KSDSPVideoListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KSDSPVideoListFragment m12938a(int i, @NotNull String param, @NotNull String navTitle) {
            Intrinsics.m3923c(param, "param");
            Intrinsics.m3923c(navTitle, "navTitle");
            KSDSPVideoListFragment kSDSPVideoListFragment = new KSDSPVideoListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", param);
            bundle.putString("key_activity_param_3", navTitle);
            kSDSPVideoListFragment.m38703m(bundle);
            return kSDSPVideoListFragment;
        }
    }

    /* renamed from: a */
    public static final void m12946a(KSDSPVideoListFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final List m12941b(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((KSVideosResponse) it.getData()).getList();
    }

    /* renamed from: c */
    public static final List m12940c(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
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
            this.f30216ga = j.getInt("key_activity_param_1", 0);
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f30217ha = string;
            String string2 = j.getString("key_activity_param_3", "");
            Intrinsics.m3926b(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f30218ia = string2;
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
        KSDSPVideosListAdapter kSDSPVideosListAdapter = this.f30219ja;
        if (kSDSPVideosListAdapter != null) {
            return kSDSPVideosListAdapter;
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
        this.f30219ja = new KSDSPVideosListAdapter(this, R.layout.ks_dsp_video_list_item);
        KSDSPVideosListAdapter kSDSPVideosListAdapter = this.f30219ja;
        if (kSDSPVideosListAdapter != null) {
            kSDSPVideosListAdapter.m31943r().m31815c(true);
            KSDSPVideosListAdapter kSDSPVideosListAdapter2 = this.f30219ja;
            if (kSDSPVideosListAdapter2 != null) {
                kSDSPVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.m.a.c.h
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        KSDSPVideoListFragment.m12948a(KSDSPVideoListFragment.this);
                    }
                });
                KSDSPVideosListAdapter kSDSPVideosListAdapter3 = this.f30219ja;
                if (kSDSPVideosListAdapter3 != null) {
                    kSDSPVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.m.a.c.i
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            KSDSPVideoListFragment.m12945a(KSDSPVideoListFragment.this, baseQuickAdapter, view, i);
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
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.m.a.c.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KSDSPVideoListFragment.m12946a(KSDSPVideoListFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText(this.f30218ia);
        if (this.f30216ga == 2) {
            View R3 = m38794R();
            if (R3 != null) {
                view = R3.findViewById(C5413R.C5417id.app_bar);
            }
            view.setVisibility(8);
        }
    }

    /* renamed from: Wa */
    public final void m12952Wa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Xa */
    public final void m12951Xa() {
        if (KSApi.f30158a.m13039a() != null) {
            final int i = this.f30220ka + 1;
            this.f29027ca.mo5602b(m12939d(i).m5665a(new Function() { // from class: c.c.a.g.c.m.a.c.f
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    List list = (List) obj;
                    KSDSPVideoListFragment.m12950a(i, list);
                    return list;
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.m.a.c.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KSDSPVideoListFragment.m12947a(KSDSPVideoListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.m.a.c.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KSDSPVideoListFragment.m12943a(KSDSPVideoListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: d */
    public final Single<List<KSVideo>> m12939d(int i) {
        int i2 = this.f30216ga;
        if (i2 == 1) {
            KSRequest a = KSHandler.f30347a.m12821a(i, this.f30217ha);
            KSApi a2 = KSApi.f30158a.m13039a();
            Intrinsics.m3934a(a2);
            Single a3 = a2.m13042e(a.getTimestamp(), a.getData(), a.getSign()).m5665a(C2016e.f8088a);
            Intrinsics.m3926b(a3, "{\n            //点击tag跳转过来\n            val request = KSHandler.buildDSPFetchVideosByTagRequest(page, requestParams)\n            KSApi.api!!\n                .fetchDSPVideosByTag(\n                    request.timestamp,\n                    request.data,\n                    request.sign\n                ).map { it.data }\n        }");
            return a3;
        } else if (i2 == 2) {
            KSRequest a4 = KSHandler.f30347a.m12823a(i);
            KSApi a5 = KSApi.f30158a.m13039a();
            Intrinsics.m3934a(a5);
            Single a6 = a5.m13045b(a4.getTimestamp(), a4.getData(), a4.getSign()).m5665a(C2013b.f8085a);
            Intrinsics.m3926b(a6, "{\n            val request = KSHandler.buildDSPDailyVideoRequest(page)\n            KSApi.api!!\n                .fetchDSPDaily(\n                    request.timestamp,\n                    request.data,\n                    request.sign\n                ).map { it.data.list }\n        }");
            return a6;
        } else {
            KSRequest b = KSHandler.f30347a.m12815b(i, this.f30217ha);
            KSApi a7 = KSApi.f30158a.m13039a();
            Intrinsics.m3934a(a7);
            Single a8 = a7.m13041f(b.getTimestamp(), b.getData(), b.getSign()).m5665a(C2021j.f8093a);
            Intrinsics.m3926b(a8, "{\n            //点击用户头像跳转过来\n            val request = KSHandler.buildDSPFetchVideosByUserRequest(page, requestParams)\n            KSApi.api!!\n                .fetchDSPVideosByUser(\n                    request.timestamp,\n                    request.data,\n                    request.sign\n                ).map { it.data }\n        }");
            return a8;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f30220ka = 0;
        m12951Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: b */
    public final void m12942b(int i, List<KSVideo> list) {
        if (list.isEmpty()) {
            KSDSPVideosListAdapter kSDSPVideosListAdapter = this.f30219ja;
            if (kSDSPVideosListAdapter != null) {
                kSDSPVideosListAdapter.m31943r().m31810h();
                KSDSPVideosListAdapter kSDSPVideosListAdapter2 = this.f30219ja;
                if (kSDSPVideosListAdapter2 != null) {
                    BaseLoadMoreModule.m31824a(kSDSPVideosListAdapter2.m31943r(), false, 1, null);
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
                KSDSPVideosListAdapter kSDSPVideosListAdapter3 = this.f30219ja;
                if (kSDSPVideosListAdapter3 != null) {
                    kSDSPVideosListAdapter3.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                KSDSPVideosListAdapter kSDSPVideosListAdapter4 = this.f30219ja;
                if (kSDSPVideosListAdapter4 != null) {
                    kSDSPVideosListAdapter4.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f30220ka = i;
        }
    }

    /* renamed from: a */
    public static final List m12949a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m12947a(KSDSPVideoListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12952Wa();
        KSDSPVideosListAdapter kSDSPVideosListAdapter = this$0.f30219ja;
        if (kSDSPVideosListAdapter != null) {
            kSDSPVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m12942b(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12943a(KSDSPVideoListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12952Wa();
        KSDSPVideosListAdapter kSDSPVideosListAdapter = this$0.f30219ja;
        if (kSDSPVideosListAdapter != null) {
            kSDSPVideosListAdapter.m31943r().m31810h();
            KSDSPVideosListAdapter kSDSPVideosListAdapter2 = this$0.f30219ja;
            if (kSDSPVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(kSDSPVideosListAdapter2.m31943r(), false, 1, null);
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
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.m.a.c.c
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                KSDSPVideoListFragment.m12944a(KSDSPVideoListFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: a */
    public static final void m12944a(KSDSPVideoListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m12948a(KSDSPVideoListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12951Xa();
    }

    /* renamed from: a */
    public static final void m12945a(KSDSPVideoListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        KSVideo kSVideo = obj instanceof KSVideo ? (KSVideo) obj : null;
        if (kSVideo != null) {
            KSDSPActivity.Companion companion = KSDSPActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m13033a(Ca, Platform.KS_DSP.f31561ua, this$0.f30216ga, this$0.f30217ha, kSVideo.getId(), kSVideo.getVideoPage()));
        }
    }

    /* renamed from: a */
    public static final List m12950a(int i, List it) {
        Intrinsics.m3923c(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            ((KSVideo) it2.next()).setVideoPage(i);
        }
        return it;
    }
}
