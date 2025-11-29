package com.hex.wanshiwu.v2.nidongde.smt.video;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import com.hex.wanshiwu.v2.nidongde.smt.api.SMTApi;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideosResponse;
import com.hex.wanshiwu.v2.nidongde.smt.util.SMTHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p082B.p088f.C1142b;
import p013c.p059c.p060a.p072g.p077c.p082B.p088f.C1146f;
import p013c.p059c.p060a.p072g.p077c.p082B.p088f.C1147g;
import us.ljj.vip01.C5413R;

/* compiled from: SMTVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.video.SMTVideoFragment */
/* loaded from: classes2.dex */
public final class SMTVideoFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31350fa = new Companion(null);

    /* renamed from: ga */
    public SMTVideosListAdapter f31351ga;

    /* renamed from: ha */
    public int f31352ha;

    /* renamed from: ia */
    public KSTab f31353ia;

    /* renamed from: ja */
    public int f31354ja = Platform.KS.f31561ua;

    /* compiled from: SMTVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.smt.video.SMTVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SMTVideoFragment m11053a(@NotNull KSTab navInfo, int i) {
            Intrinsics.m3923c(navInfo, "navInfo");
            SMTVideoFragment sMTVideoFragment = new SMTVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_activity_param_1", navInfo);
            bundle.putInt("key_activity_param_2", i);
            sMTVideoFragment.m38703m(bundle);
            return sMTVideoFragment;
        }
    }

    /* renamed from: b */
    public static final List m11056b(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((SMTVideosResponse) it.getData()).getList();
    }

    /* renamed from: c */
    public static final List m11055c(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((SMTVideosResponse) it.getData()).getList();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Parcelable parcelable = m38812Da().getParcelable("key_activity_param_1");
        Intrinsics.m3934a(parcelable);
        Intrinsics.m3926b(parcelable, "requireArguments().getParcelable(KEY_ACTIVITY_PARAM_1)!!");
        this.f31353ia = (KSTab) parcelable;
        this.f31354ja = m38812Da().getInt("key_activity_param_2");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new LinearLayoutManager(m38810Ea());
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        SMTVideosListAdapter sMTVideosListAdapter = this.f31351ga;
        if (sMTVideosListAdapter != null) {
            return sMTVideosListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(4), (int) SizeUtil.m14510a(4), 0, 4, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31351ga = new SMTVideosListAdapter(this, R.layout.smt_video_item);
        SMTVideosListAdapter sMTVideosListAdapter = this.f31351ga;
        if (sMTVideosListAdapter != null) {
            sMTVideosListAdapter.m31943r().m31815c(true);
            SMTVideosListAdapter sMTVideosListAdapter2 = this.f31351ga;
            if (sMTVideosListAdapter2 != null) {
                sMTVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.B.f.h
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        SMTVideoFragment.m11060a(SMTVideoFragment.this);
                    }
                });
                SMTVideosListAdapter sMTVideosListAdapter3 = this.f31351ga;
                if (sMTVideosListAdapter3 != null) {
                    sMTVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.B.f.e
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            SMTVideoFragment.m11058a(SMTVideoFragment.this, baseQuickAdapter, view, i);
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

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m11064Va() {
        if (SMTApi.f31310a.m11173a() != null) {
            final int i = this.f31352ha + 1;
            this.f29027ca.mo5602b(m11054d(i).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.B.f.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTVideoFragment.m11059a(SMTVideoFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.B.f.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTVideoFragment.m11057a(SMTVideoFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Wa */
    public final void m11063Wa() {
        m11064Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: d */
    public final Single<List<SMTVideo>> m11054d(int i) {
        KSTab kSTab = this.f31353ia;
        if (kSTab == null) {
            Intrinsics.m3918f("navInfo");
            throw null;
        } else if (Intrinsics.m3933a((Object) kSTab.getType(), (Object) "smt_9_4_daily")) {
            KSRequest a = SMTHandler.f31349a.m11074a(i);
            SMTApi a2 = SMTApi.f31310a.m11173a();
            Intrinsics.m3934a(a2);
            Single a3 = a2.m11176g(a.getTimestamp(), a.getData(), a.getSign()).m5665a(C1142b.f7120a);
            Intrinsics.m3926b(a3, "{\n            val request = SMTHandler.buildDailyRequest(pageNo)\n            SMTApi.api!!\n                .fetchDailyVideos(\n                    request.timestamp,\n                    request.data,\n                    request.sign\n                ).map {\n                    it.data.list\n                }\n        }");
            return a3;
        } else {
            KSTab kSTab2 = this.f31353ia;
            if (kSTab2 == null) {
                Intrinsics.m3918f("navInfo");
                throw null;
            } else if (Intrinsics.m3933a((Object) kSTab2.getType(), (Object) "smt_9_4_category")) {
                SMTHandler sMTHandler = SMTHandler.f31349a;
                KSTab kSTab3 = this.f31353ia;
                if (kSTab3 != null) {
                    KSRequest a4 = sMTHandler.m11072a(i, kSTab3.getParams());
                    SMTApi a5 = SMTApi.f31310a.m11173a();
                    Intrinsics.m3934a(a5);
                    Single a6 = a5.m11179d(a4.getTimestamp(), a4.getData(), a4.getSign()).m5665a(C1146f.f7125a);
                    Intrinsics.m3926b(a6, "{\n            val request = SMTHandler.buildCategoryVideosRequest(pageNo, navInfo.params)\n            SMTApi.api!!\n                .fetchCategoryVideos(\n                    request.timestamp,\n                    request.data,\n                    request.sign\n                ).map {\n                    it.data.list\n                }\n        }");
                    return a6;
                }
                Intrinsics.m3918f("navInfo");
                throw null;
            } else {
                SMTHandler sMTHandler2 = SMTHandler.f31349a;
                KSTab kSTab4 = this.f31353ia;
                if (kSTab4 != null) {
                    KSRequest a7 = sMTHandler2.m11073a(i, kSTab4);
                    SMTApi a8 = SMTApi.f31310a.m11173a();
                    Intrinsics.m3934a(a8);
                    StringBuilder sb = new StringBuilder();
                    sb.append(AppConst.SMTConfig.f28909a);
                    sb.append("/api.php/");
                    KSTab kSTab5 = this.f31353ia;
                    if (kSTab5 != null) {
                        sb.append((Object) kSTab5.getApi());
                        Single a9 = a8.m11182a(sb.toString(), a7.getTimestamp(), a7.getData(), a7.getSign()).m5665a(C1147g.f7126a);
                        Intrinsics.m3926b(a9, "{\n            val request = SMTHandler.buildVideoInTabRequest(pageNo, navInfo)\n            SMTApi.api!!.fetchVideoInTab(\n                AppConst.SMTConfig.API_URL + \"/api.php/\" + navInfo.api,\n                request.timestamp,\n                request.data,\n                request.sign\n            )\n                .map {\n                    it.data.list\n                }\n        }");
                        return a9;
                    }
                    Intrinsics.m3918f("navInfo");
                    throw null;
                }
                Intrinsics.m3918f("navInfo");
                throw null;
            }
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31352ha = 0;
        m11064Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        refreshLayout.m8541a(new ClassicsHeader(m38810Ea()));
    }

    /* renamed from: a */
    public static final void m11060a(SMTVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11063Wa();
    }

    /* renamed from: a */
    public static final void m11058a(SMTVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        SMTVideo sMTVideo = obj instanceof SMTVideo ? (SMTVideo) obj : null;
        if (sMTVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(sMTVideo.getId()), sMTVideo.getTitle(), sMTVideo.getCover_thumb_full(), "", Platform.SMT.f31562va, String.valueOf(sMTVideo.getId())), false, null);
        }
    }

    /* renamed from: a */
    public static final List m11061a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((SMTVideosResponse) it.getData()).getList();
    }

    /* renamed from: a */
    public static final void m11059a(SMTVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        SMTVideosListAdapter sMTVideosListAdapter = this$0.f31351ga;
        if (sMTVideosListAdapter != null) {
            sMTVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m11062a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11057a(SMTVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        SMTVideosListAdapter sMTVideosListAdapter = this$0.f31351ga;
        if (sMTVideosListAdapter != null) {
            sMTVideosListAdapter.m31943r().m31810h();
            SMTVideosListAdapter sMTVideosListAdapter2 = this$0.f31351ga;
            if (sMTVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(sMTVideosListAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("adapter");
            throw null;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public final void m11062a(int i, List<SMTVideo> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SMTVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        if (list.isEmpty()) {
            SMTVideosListAdapter sMTVideosListAdapter = this.f31351ga;
            if (sMTVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(sMTVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                SMTVideosListAdapter sMTVideosListAdapter2 = this.f31351ga;
                if (sMTVideosListAdapter2 != null) {
                    sMTVideosListAdapter2.m31976b(arrayList);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                SMTVideosListAdapter sMTVideosListAdapter3 = this.f31351ga;
                if (sMTVideosListAdapter3 != null) {
                    sMTVideosListAdapter3.m31986a((Collection) arrayList);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f31352ha = i;
        }
    }
}
