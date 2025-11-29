package com.hex.wanshiwu.v2.nidongde.zyd.video;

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
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDApi;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDCategoryVideosRequest;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDVideosRequest;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDCommonResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDVideo;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.MaterialHeader;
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
import p013c.p059c.p060a.p072g.p077c.p176U.p181e.C1647c;
import p013c.p059c.p060a.p072g.p077c.p176U.p181e.C1649e;
import p013c.p059c.p060a.p072g.p077c.p176U.p181e.C1650f;
import p013c.p059c.p060a.p072g.p077c.p176U.p181e.C1652h;
import us.ljj.vip01.C5413R;

/* compiled from: ZYDVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.video.ZYDVideosFragment */
/* loaded from: classes2.dex */
public final class ZYDVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f32210fa = new Companion(null);

    /* renamed from: ga */
    public int f32211ga;
    @NotNull

    /* renamed from: ha */
    public String f32212ha = "";

    /* renamed from: ia */
    public ZYDVideosAdapter f32213ia;

    /* compiled from: ZYDVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.video.ZYDVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ZYDVideosFragment m9158a(@NotNull String path) {
            Intrinsics.m3923c(path, "path");
            ZYDVideosFragment zYDVideosFragment = new ZYDVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", path);
            zYDVideosFragment.m38703m(bundle);
            return zYDVideosFragment;
        }
    }

    /* renamed from: b */
    public static final List m9163b(ZYDResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((ZYDCommonResponse) it.getData()).getVideoList();
    }

    /* renamed from: c */
    public static final List m9162c(ZYDResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((ZYDCommonResponse) it.getData()).getVideoList();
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
        String string = m38812Da().getString("LT_VIDEOS_PATH_KEY");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f32212ha = string;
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
        ZYDVideosAdapter zYDVideosAdapter = this.f32213ia;
        if (zYDVideosAdapter != null) {
            return zYDVideosAdapter;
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
        this.f32213ia = new ZYDVideosAdapter(this, R.layout.lt_gc_video_item);
        if (!Intrinsics.m3933a((Object) this.f32212ha, (Object) "%E6%8E%A8%E8%8D%90")) {
            ZYDVideosAdapter zYDVideosAdapter = this.f32213ia;
            if (zYDVideosAdapter != null) {
                zYDVideosAdapter.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.U.e.g
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        ZYDVideosFragment.m9168a(ZYDVideosFragment.this);
                    }
                });
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        ZYDVideosAdapter zYDVideosAdapter2 = this.f32213ia;
        if (zYDVideosAdapter2 != null) {
            zYDVideosAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.U.e.a
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    ZYDVideosFragment.m9166a(ZYDVideosFragment.this, baseQuickAdapter, view, i);
                }
            });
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
    public final void m9171Va() {
        if (ZYDApi.f32171a.m9268a() != null) {
            final int i = this.f32211ga + 1;
            this.f29027ca.mo5602b(m9161d(i).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.U.e.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ZYDVideosFragment.m9167a(ZYDVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.U.e.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ZYDVideosFragment.m9165a(ZYDVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m38810Ea());
        materialHeader.m8576b(R.color.zyd_text_selected_color);
        refreshLayout.m8541a(materialHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.zyd_text_selected_color));
    }

    /* renamed from: d */
    public final Single<List<ZYDVideo>> m9161d(int i) {
        String str = this.f32212ha;
        int hashCode = str.hashCode();
        if (hashCode != -1495298863) {
            if (hashCode != -1006319389) {
                if (hashCode == 122132771 && str.equals("%E6%8E%A8%E8%8D%90")) {
                    ZYDApi a = ZYDApi.f32171a.m9268a();
                    Intrinsics.m3934a(a);
                    Single a2 = a.m9270b().m5665a(C1652h.f7684a);
                    Intrinsics.m3926b(a2, "{\n                ZYDApi.api!!.fetchTuiJian().map {\n                    it.data.videoList\n                }\n            }");
                    return a2;
                }
            } else if (str.equals("%E6%9C%80%E6%96%B0")) {
                ZYDApi a3 = ZYDApi.f32171a.m9268a();
                Intrinsics.m3934a(a3);
                Single a4 = a3.m9272a(new ZYDVideosRequest(String.valueOf(i), null, 2, null)).m5665a(C1647c.f7678a);
                Intrinsics.m3926b(a4, "{\n                ZYDApi.api!!.fetchZuiXin(ZYDVideosRequest(page.toString())).map {\n                    it.data.videoList\n                }\n            }");
                return a4;
            }
        } else if (str.equals("%E6%8E%92%E8%A1%8C")) {
            ZYDApi a5 = ZYDApi.f32171a.m9268a();
            Intrinsics.m3934a(a5);
            Single a6 = a5.m9269b(new ZYDVideosRequest(String.valueOf(i), null, 2, null)).m5665a(C1649e.f7681a);
            Intrinsics.m3926b(a6, "{\n                ZYDApi.api!!.fetchRanking(ZYDVideosRequest(page.toString())).map {\n                    it.data.videoList\n                }\n            }");
            return a6;
        }
        ZYDApi a7 = ZYDApi.f32171a.m9268a();
        Intrinsics.m3934a(a7);
        Single a8 = a7.m9275a(new ZYDCategoryVideosRequest(this.f32212ha, String.valueOf(i), null, 4, null)).m5665a(C1650f.f7682a);
        Intrinsics.m3926b(a8, "{\n                ZYDApi.api!!.fetchCategoryVideoList(ZYDCategoryVideosRequest(path, page.toString()))\n                    .map {\n                        it.data.videoList\n                    }\n\n            }");
        return a8;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f32211ga = 0;
        m9171Va();
    }

    /* renamed from: a */
    public static final void m9168a(ZYDVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9171Va();
    }

    /* renamed from: a */
    public static final void m9166a(ZYDVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        ZYDVideo zYDVideo = obj instanceof ZYDVideo ? (ZYDVideo) obj : null;
        if (zYDVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(zYDVideo.getId()), zYDVideo.getTitle(), zYDVideo.getThumb(), "", Platform.ZYD.f31562va, String.valueOf(zYDVideo.getId())), false, new Report.VideoTrackingModel(Platform.ZYD.f31561ua, zYDVideo.getTitle(), zYDVideo.getThumb(), String.valueOf(zYDVideo.getId()), zYDVideo.getPath(), RandomKeywords.m14655a(this$0.f32212ha)));
        }
    }

    /* renamed from: d */
    public static final List m9160d(ZYDResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((ZYDCommonResponse) it.getData()).getVideoList();
    }

    /* renamed from: a */
    public static final List m9169a(ZYDResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((ZYDCommonResponse) it.getData()).getVideoList();
    }

    /* renamed from: a */
    public static final void m9167a(ZYDVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        ZYDVideosAdapter zYDVideosAdapter = this$0.f32213ia;
        if (zYDVideosAdapter != null) {
            zYDVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m9170a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9165a(ZYDVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        ZYDVideosAdapter zYDVideosAdapter = this$0.f32213ia;
        if (zYDVideosAdapter != null) {
            zYDVideosAdapter.m31943r().m31810h();
            ZYDVideosAdapter zYDVideosAdapter2 = this$0.f32213ia;
            if (zYDVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(zYDVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m9170a(int i, List<ZYDVideo> list) {
        if (list.isEmpty()) {
            ZYDVideosAdapter zYDVideosAdapter = this.f32213ia;
            if (zYDVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(zYDVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            ZYDVideosAdapter zYDVideosAdapter2 = this.f32213ia;
            if (zYDVideosAdapter2 != null) {
                zYDVideosAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            ZYDVideosAdapter zYDVideosAdapter3 = this.f32213ia;
            if (zYDVideosAdapter3 != null) {
                zYDVideosAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f32211ga = i;
    }
}
