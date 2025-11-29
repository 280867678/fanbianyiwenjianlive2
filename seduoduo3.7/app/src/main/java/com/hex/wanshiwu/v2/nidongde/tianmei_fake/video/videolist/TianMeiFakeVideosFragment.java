package com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.videolist;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeApi;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeCommonVideosResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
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
import p013c.p059c.p060a.p072g.p077c.p089C.p092c.p097e.C1184b;
import us.ljj.vip01.C5413R;

/* compiled from: TianMeiFakeVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.videolist.TianMeiFakeVideosFragment */
/* loaded from: classes2.dex */
public final class TianMeiFakeVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31428fa = new Companion(null);

    /* renamed from: ga */
    public int f31429ga;

    /* renamed from: ha */
    public int f31430ha;
    @NotNull

    /* renamed from: ia */
    public String f31431ia = "DATA_FROM_XI_LIE";

    /* renamed from: ja */
    public TianMeiFakeVideoAdapter f31432ja;

    /* compiled from: TianMeiFakeVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.videolist.TianMeiFakeVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TianMeiFakeVideosFragment m10906a(@NotNull String dataFrom, int i) {
            Intrinsics.m3923c(dataFrom, "dataFrom");
            TianMeiFakeVideosFragment tianMeiFakeVideosFragment = new TianMeiFakeVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", dataFrom);
            bundle.putInt("key_activity_param_2", i);
            tianMeiFakeVideosFragment.m38703m(bundle);
            return tianMeiFakeVideosFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_zyd_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        String string = m38812Da().getString("key_activity_param_1");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(KEY_ACTIVITY_PARAM_1)!!");
        this.f31431ia = string;
        this.f31430ha = m38812Da().getInt("key_activity_param_2", 0);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), PadUtil.m8918a(m38810Ea()) ? 3 : 2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter = this.f31432ja;
        if (tianMeiFakeVideoAdapter != null) {
            return tianMeiFakeVideoAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), false, 0, (int) SizeUtil.m14511a(8.0f), 6, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31432ja = new TianMeiFakeVideoAdapter(this, R.layout.you_shou_video_item);
        TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter = this.f31432ja;
        if (tianMeiFakeVideoAdapter != null) {
            tianMeiFakeVideoAdapter.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.C.c.e.c
                @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                /* renamed from: a */
                public final void mo10726a() {
                    TianMeiFakeVideosFragment.m10911a(TianMeiFakeVideosFragment.this);
                }
            });
            TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter2 = this.f31432ja;
            if (tianMeiFakeVideoAdapter2 != null) {
                tianMeiFakeVideoAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.C.c.e.d
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        TianMeiFakeVideosFragment.m10909a(TianMeiFakeVideosFragment.this, baseQuickAdapter, view, i);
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
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m10914Va() {
        if (TianMeiFakeApi.f31363a.m11035a() != null) {
            final int i = this.f31429ga + 1;
            this.f29027ca.mo5602b(m10907d(i).m5665a(C1184b.f7169a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.C.c.e.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TianMeiFakeVideosFragment.m10910a(TianMeiFakeVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.C.c.e.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TianMeiFakeVideosFragment.m10908a(TianMeiFakeVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.you_shou_bg));
    }

    /* renamed from: d */
    public final Single<TianMeiFakeResponse<TianMeiFakeCommonVideosResponse>> m10907d(int i) {
        if (Intrinsics.m3933a((Object) this.f31431ia, (Object) "DATA_FROM_XI_LIE")) {
            TianMeiFakeApi a = TianMeiFakeApi.f31363a.m11035a();
            Intrinsics.m3934a(a);
            return TianMeiFakeApi.DefaultImpls.m11032a(a, this.f31430ha, i, (String) null, 4, (Object) null);
        }
        TianMeiFakeApi a2 = TianMeiFakeApi.f31363a.m11035a();
        Intrinsics.m3934a(a2);
        return TianMeiFakeApi.DefaultImpls.m11027b(a2, this.f31430ha, i, null, 4, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31429ga = 0;
        m10914Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.you_shou_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.you_shou_bg));
    }

    /* renamed from: a */
    public static final void m10911a(TianMeiFakeVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10914Va();
    }

    /* renamed from: a */
    public static final void m10909a(TianMeiFakeVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        TianMeiFakeVideo tianMeiFakeVideo = obj instanceof TianMeiFakeVideo ? (TianMeiFakeVideo) obj : null;
        if (tianMeiFakeVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(tianMeiFakeVideo.getId()), tianMeiFakeVideo.getTitle(), tianMeiFakeVideo.getImage(), "", Platform.TianMeiFake.f31562va, ""), false, null);
        }
    }

    /* renamed from: a */
    public static final List m10912a(TianMeiFakeResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((TianMeiFakeCommonVideosResponse) it.getData()).getVdieos();
    }

    /* renamed from: a */
    public static final void m10910a(TianMeiFakeVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter = this$0.f31432ja;
        if (tianMeiFakeVideoAdapter != null) {
            tianMeiFakeVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10913a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10908a(TianMeiFakeVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter = this$0.f31432ja;
        if (tianMeiFakeVideoAdapter != null) {
            tianMeiFakeVideoAdapter.m31943r().m31810h();
            TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter2 = this$0.f31432ja;
            if (tianMeiFakeVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(tianMeiFakeVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m10913a(int i, List<TianMeiFakeVideo> list) {
        if (list.isEmpty()) {
            TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter = this.f31432ja;
            if (tianMeiFakeVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(tianMeiFakeVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter2 = this.f31432ja;
            if (tianMeiFakeVideoAdapter2 != null) {
                tianMeiFakeVideoAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter3 = this.f31432ja;
            if (tianMeiFakeVideoAdapter3 != null) {
                tianMeiFakeVideoAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31429ga = i;
    }
}
