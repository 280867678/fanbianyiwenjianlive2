package com.hex.wanshiwu.v2.nidongde.yingtao.video;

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
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.YTApi;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTResponse;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTVideo;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p159Q.p163d.C1549e;
import us.ljj.vip01.C5413R;

/* compiled from: YTVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.video.YTVideosFragment */
/* loaded from: classes2.dex */
public final class YTVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f32068fa = new Companion(null);

    /* renamed from: ga */
    public int f32069ga;

    /* renamed from: ha */
    public int f32070ha = -1;

    /* renamed from: ia */
    public YTVideosAdapter f32071ia;

    /* compiled from: YTVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.video.YTVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YTVideosFragment m9537a(int i) {
            YTVideosFragment yTVideosFragment = new YTVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("LT_VIDEOS_PATH_KEY", i);
            yTVideosFragment.m38703m(bundle);
            return yTVideosFragment;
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
        this.f32070ha = m38812Da().getInt("LT_VIDEOS_PATH_KEY", -1);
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
        YTVideosAdapter yTVideosAdapter = this.f32071ia;
        if (yTVideosAdapter != null) {
            return yTVideosAdapter;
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
        this.f32071ia = new YTVideosAdapter(this, R.layout.lt_gc_video_item);
        YTVideosAdapter yTVideosAdapter = this.f32071ia;
        if (yTVideosAdapter != null) {
            yTVideosAdapter.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.Q.d.a
                @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                /* renamed from: a */
                public final void mo10726a() {
                    YTVideosFragment.m9541a(YTVideosFragment.this);
                }
            });
            YTVideosAdapter yTVideosAdapter2 = this.f32071ia;
            if (yTVideosAdapter2 != null) {
                yTVideosAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.Q.d.c
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        YTVideosFragment.m9539a(YTVideosFragment.this, baseQuickAdapter, view, i);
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
    public final void m9544Va() {
        final int i = this.f32069ga + 1;
        String str = this.f32070ha == -1 ? "user_recommend" : "recommend";
        int i2 = this.f32070ha;
        String valueOf = i2 == -1 ? "" : String.valueOf(i2);
        YTApi a = YTApi.f32039a.m9624a();
        if (a != null) {
            this.f29027ca.mo5602b(YTApi.DefaultImpls.m9620a(a, null, null, null, null, null, str, valueOf, String.valueOf(i), null, null, 799, null).m5665a(C1549e.f7572a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.Q.d.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YTVideosFragment.m9540a(YTVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.Q.d.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YTVideosFragment.m9538a(YTVideosFragment.this, (Throwable) obj);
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

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f32069ga = 0;
        m9544Va();
    }

    /* renamed from: a */
    public static final void m9541a(YTVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9544Va();
    }

    /* renamed from: a */
    public static final void m9539a(YTVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        YTVideo yTVideo = obj instanceof YTVideo ? (YTVideo) obj : null;
        if (yTVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(yTVideo.getId()), yTVideo.getTitle(), yTVideo.getImg(), "", Platform.YT.f31562va, String.valueOf(yTVideo.getId())), false, new Report.VideoTrackingModel(Platform.YT.f31561ua, yTVideo.getTitle(), yTVideo.getImg(), String.valueOf(yTVideo.getId()), "", ""));
        }
    }

    /* renamed from: a */
    public static final List m9542a(YTResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m9540a(YTVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        YTVideosAdapter yTVideosAdapter = this$0.f32071ia;
        if (yTVideosAdapter != null) {
            yTVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m9543a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9538a(YTVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        YTVideosAdapter yTVideosAdapter = this$0.f32071ia;
        if (yTVideosAdapter != null) {
            yTVideosAdapter.m31943r().m31810h();
            YTVideosAdapter yTVideosAdapter2 = this$0.f32071ia;
            if (yTVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(yTVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m9543a(int i, List<YTVideo> list) {
        if (list.isEmpty()) {
            YTVideosAdapter yTVideosAdapter = this.f32071ia;
            if (yTVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(yTVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            YTVideosAdapter yTVideosAdapter2 = this.f32071ia;
            if (yTVideosAdapter2 != null) {
                yTVideosAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            YTVideosAdapter yTVideosAdapter3 = this.f32071ia;
            if (yTVideosAdapter3 != null) {
                yTVideosAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f32069ga = i;
    }
}
