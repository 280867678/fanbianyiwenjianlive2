package com.hex.wanshiwu.v2.nidongde.yaojing.video;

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
import com.hex.wanshiwu.v2.nidongde.yaojing.api.YJApi;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJCategoryVideoResponse;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJResponse;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJVideo;
import com.hex.wanshiwu.v2.nidongde.yaojing.util.YJHandler;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p156P.p158b.C1518a;
import us.ljj.vip01.C5413R;

/* compiled from: YJVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.video.YJVideoFragment */
/* loaded from: classes2.dex */
public final class YJVideoFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f32033fa = new Companion(null);

    /* renamed from: ga */
    public int f32034ga;

    /* renamed from: ia */
    public YJVideoAdapter f32036ia;

    /* renamed from: ja */
    public int f32037ja;
    @NotNull

    /* renamed from: ha */
    public String f32035ha = "";
    @NotNull

    /* renamed from: ka */
    public String f32038ka = "";

    /* compiled from: YJVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.video.YJVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YJVideoFragment m9628a(@NotNull String cid, int i) {
            Intrinsics.m3923c(cid, "cid");
            YJVideoFragment yJVideoFragment = new YJVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", cid);
            bundle.putInt("key_activity_param_platform", i);
            yJVideoFragment.m38703m(bundle);
            return yJVideoFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        String string = m38812Da().getString("key_activity_param_1");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(KEY_ACTIVITY_PARAM_1)!!");
        this.f32035ha = string;
        this.f32037ja = m38812Da().getInt("key_activity_param_platform");
        String str = Platform.m10779a(this.f32037ja).f31562va;
        Intrinsics.m3926b(str, "of(platform).serviceName");
        this.f32038ka = str;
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
        YJVideoAdapter yJVideoAdapter = this.f32036ia;
        if (yJVideoAdapter != null) {
            return yJVideoAdapter;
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
        this.f32036ia = new YJVideoAdapter(this, R.layout.wowo_video_item);
        YJVideoAdapter yJVideoAdapter = this.f32036ia;
        if (yJVideoAdapter != null) {
            yJVideoAdapter.m31943r().m31815c(true);
            YJVideoAdapter yJVideoAdapter2 = this.f32036ia;
            if (yJVideoAdapter2 != null) {
                yJVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.P.b.e
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        YJVideoFragment.m9632a(YJVideoFragment.this);
                    }
                });
                YJVideoAdapter yJVideoAdapter3 = this.f32036ia;
                if (yJVideoAdapter3 != null) {
                    yJVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.P.b.c
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            YJVideoFragment.m9630a(YJVideoFragment.this, baseQuickAdapter, view, i);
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
    public final void m9635Va() {
        if (YJApi.f32013a.m9663a() != null) {
            final int i = this.f32034ga + 1;
            TreeMap param = new TreeMap();
            param.put("cid", this.f32035ha);
            param.put("page", String.valueOf(i));
            param.put("type", "vod");
            YJHandler.m9642a(param);
            CompositeDisposable compositeDisposable = this.f29027ca;
            YJApi a = YJApi.f32013a.m9663a();
            Intrinsics.m3934a(a);
            Intrinsics.m3926b(param, "param");
            compositeDisposable.mo5602b(a.m9664b(param).m5665a(C1518a.f7537a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.P.b.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YJVideoFragment.m9631a(YJVideoFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.P.b.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YJVideoFragment.m9629a(YJVideoFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m38810Ea());
        materialHeader.m8576b(R.color.mm_primary_color);
        refreshLayout.m8541a(materialHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.mm_default_bg_color));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f32034ga = 0;
        m9635Va();
    }

    /* renamed from: a */
    public static final void m9632a(YJVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9635Va();
    }

    /* renamed from: a */
    public static final void m9630a(YJVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        YJVideo yJVideo = obj instanceof YJVideo ? (YJVideo) obj : null;
        if (yJVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(yJVideo.getParam(), yJVideo.getTitle(), yJVideo.getCover(), "", this$0.f32038ka, this$0.f32035ha), false, new Report.VideoTrackingModel(this$0.f32037ja, yJVideo.getTitle(), yJVideo.getCover(), yJVideo.getParam(), "", ""));
        }
    }

    /* renamed from: a */
    public static final List m9633a(YJResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((YJCategoryVideoResponse) it.getExt()).getVodList();
    }

    /* renamed from: a */
    public static final void m9631a(YJVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        YJVideoAdapter yJVideoAdapter = this$0.f32036ia;
        if (yJVideoAdapter != null) {
            yJVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m9634a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9629a(YJVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        YJVideoAdapter yJVideoAdapter = this$0.f32036ia;
        if (yJVideoAdapter != null) {
            yJVideoAdapter.m31943r().m31810h();
            YJVideoAdapter yJVideoAdapter2 = this$0.f32036ia;
            if (yJVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(yJVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m9634a(int i, List<YJVideo> list) {
        if (list.isEmpty()) {
            YJVideoAdapter yJVideoAdapter = this.f32036ia;
            if (yJVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(yJVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            YJVideoAdapter yJVideoAdapter2 = this.f32036ia;
            if (yJVideoAdapter2 != null) {
                yJVideoAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            YJVideoAdapter yJVideoAdapter3 = this.f32036ia;
            if (yJVideoAdapter3 != null) {
                yJVideoAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f32034ga = i;
    }
}
