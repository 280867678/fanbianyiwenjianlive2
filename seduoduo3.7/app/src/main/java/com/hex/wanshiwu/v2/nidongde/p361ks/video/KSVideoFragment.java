package com.hex.wanshiwu.v2.nidongde.p361ks.video;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.KSApi;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideo;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideosResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p237m.p245e.C2043a;
import us.ljj.vip01.C5413R;

/* compiled from: KSVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.video.KSVideoFragment */
/* loaded from: classes2.dex */
public final class KSVideoFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30350fa = new Companion(null);

    /* renamed from: ga */
    public KSVideosListAdapter f30351ga;

    /* renamed from: ha */
    public int f30352ha;

    /* renamed from: ia */
    public KSTab f30353ia;

    /* renamed from: ja */
    public int f30354ja = Platform.KS.f31561ua;

    /* compiled from: KSVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.video.KSVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KSVideoFragment m12776a(@NotNull KSTab navInfo, int i) {
            Intrinsics.m3923c(navInfo, "navInfo");
            KSVideoFragment kSVideoFragment = new KSVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_activity_param_1", navInfo);
            bundle.putInt("key_activity_param_2", i);
            kSVideoFragment.m38703m(bundle);
            return kSVideoFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Parcelable parcelable = m38812Da().getParcelable("key_activity_param_1");
        Intrinsics.m3934a(parcelable);
        Intrinsics.m3926b(parcelable, "requireArguments().getParcelable(KEY_ACTIVITY_PARAM_1)!!");
        this.f30353ia = (KSTab) parcelable;
        this.f30354ja = m38812Da().getInt("key_activity_param_2");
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
        KSVideosListAdapter kSVideosListAdapter = this.f30351ga;
        if (kSVideosListAdapter != null) {
            return kSVideosListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), false, 0, 0, 14, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30351ga = new KSVideosListAdapter(this, R.layout.ks_video_item);
        KSVideosListAdapter kSVideosListAdapter = this.f30351ga;
        if (kSVideosListAdapter != null) {
            kSVideosListAdapter.m31943r().m31815c(true);
            KSVideosListAdapter kSVideosListAdapter2 = this.f30351ga;
            if (kSVideosListAdapter2 != null) {
                kSVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.m.e.c
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        KSVideoFragment.m12781a(KSVideoFragment.this);
                    }
                });
                KSVideosListAdapter kSVideosListAdapter3 = this.f30351ga;
                if (kSVideosListAdapter3 != null) {
                    kSVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.m.e.d
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            KSVideoFragment.m12779a(KSVideoFragment.this, baseQuickAdapter, view, i);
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
    public final void m12785Va() {
        if (KSApi.f30158a.m13039a() != null) {
            final int i = this.f30352ha + 1;
            this.f29027ca.mo5602b(m12777d(i).m5665a(C2043a.f8118a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.m.e.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KSVideoFragment.m12780a(KSVideoFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.m.e.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KSVideoFragment.m12778a(KSVideoFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Wa */
    public final void m12784Wa() {
        m12785Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: d */
    public final Single<KSResponse<KSVideosResponse>> m12777d(int i) {
        KSTab kSTab = this.f30353ia;
        if (kSTab == null) {
            Intrinsics.m3918f("navInfo");
            throw null;
        } else if (Intrinsics.m3933a((Object) kSTab.getType(), (Object) "recommend")) {
            KSRequest a = KSHandler.f30347a.m12822a(i, this.f30354ja);
            KSApi a2 = KSApi.f30158a.m13039a();
            Intrinsics.m3934a(a2);
            return a2.m13043d(a.getTimestamp(), a.getData(), a.getSign());
        } else {
            KSHandler kSHandler = KSHandler.f30347a;
            KSTab kSTab2 = this.f30353ia;
            if (kSTab2 != null) {
                KSRequest a3 = kSHandler.m12820a(i, kSTab2.getParams(), this.f30354ja);
                KSApi a4 = KSApi.f30158a.m13039a();
                Intrinsics.m3934a(a4);
                return a4.m13044c(a3.getTimestamp(), a3.getData(), a3.getSign());
            }
            Intrinsics.m3918f("navInfo");
            throw null;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f30352ha = 0;
        m12785Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        refreshLayout.m8541a(new ClassicsHeader(m38810Ea()));
    }

    /* renamed from: a */
    public static final void m12781a(KSVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12784Wa();
    }

    /* renamed from: a */
    public static final void m12779a(KSVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        KSVideo kSVideo = obj instanceof KSVideo ? (KSVideo) obj : null;
        if (kSVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(kSVideo.getId()), kSVideo.getTitle(), kSVideo.getThumbImg(), "", Platform.KS.f31562va, kSVideo.getKw()), false, new Report.VideoTrackingModel(Platform.KS.f31561ua, kSVideo.getTitle(), kSVideo.getThumbImg(), String.valueOf(kSVideo.getId()), "", ""));
        }
    }

    /* renamed from: a */
    public static final List m12782a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((KSVideosResponse) it.getData()).getList();
    }

    /* renamed from: a */
    public static final void m12780a(KSVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        KSVideosListAdapter kSVideosListAdapter = this$0.f30351ga;
        if (kSVideosListAdapter != null) {
            kSVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m12783a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12778a(KSVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        KSVideosListAdapter kSVideosListAdapter = this$0.f30351ga;
        if (kSVideosListAdapter != null) {
            kSVideosListAdapter.m31943r().m31810h();
            KSVideosListAdapter kSVideosListAdapter2 = this$0.f30351ga;
            if (kSVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(kSVideosListAdapter2.m31943r(), false, 1, null);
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
    public final void m12783a(int i, List<KSVideo> list) {
        if (list.isEmpty()) {
            KSVideosListAdapter kSVideosListAdapter = this.f30351ga;
            if (kSVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(kSVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                KSVideosListAdapter kSVideosListAdapter2 = this.f30351ga;
                if (kSVideosListAdapter2 != null) {
                    kSVideosListAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                KSVideosListAdapter kSVideosListAdapter3 = this.f30351ga;
                if (kSVideosListAdapter3 != null) {
                    kSVideosListAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f30352ha = i;
        }
    }
}
