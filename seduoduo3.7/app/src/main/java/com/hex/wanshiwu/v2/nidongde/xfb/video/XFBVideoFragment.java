package com.hex.wanshiwu.v2.nidongde.xfb.video;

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
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XFBHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xfb.api.XFBApi;
import com.hex.wanshiwu.v2.nidongde.xfb.api.model.XFBVideo;
import com.hex.wanshiwu.v2.nidongde.xfb.api.model.XFBVideosResponse;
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
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p121J.p124c.C1299c;
import us.ljj.vip01.C5413R;

/* compiled from: XFBVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.video.XFBVideoFragment */
/* loaded from: classes2.dex */
public final class XFBVideoFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31712fa = new Companion(null);

    /* renamed from: ga */
    public int f31713ga;

    /* renamed from: ia */
    public XFBVideoAdapter f31715ia;

    /* renamed from: ja */
    public int f31716ja;
    @NotNull

    /* renamed from: ha */
    public String f31714ha = "";
    @NotNull

    /* renamed from: ka */
    public String f31717ka = "";

    /* compiled from: XFBVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.video.XFBVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XFBVideoFragment m10383a(@NotNull String path, int i) {
            Intrinsics.m3923c(path, "path");
            XFBVideoFragment xFBVideoFragment = new XFBVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", path);
            bundle.putInt("key_activity_param_platform", i);
            xFBVideoFragment.m38703m(bundle);
            return xFBVideoFragment;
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
        this.f31714ha = string;
        this.f31716ja = m38812Da().getInt("key_activity_param_platform");
        String str = Platform.m10779a(this.f31716ja).f31562va;
        Intrinsics.m3926b(str, "of(platform).serviceName");
        this.f31717ka = str;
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
        XFBVideoAdapter xFBVideoAdapter = this.f31715ia;
        if (xFBVideoAdapter != null) {
            return xFBVideoAdapter;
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
        this.f31715ia = new XFBVideoAdapter(this, R.layout.wowo_video_item);
        XFBVideoAdapter xFBVideoAdapter = this.f31715ia;
        if (xFBVideoAdapter != null) {
            xFBVideoAdapter.m31943r().m31815c(true);
            XFBVideoAdapter xFBVideoAdapter2 = this.f31715ia;
            if (xFBVideoAdapter2 != null) {
                xFBVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.J.c.d
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XFBVideoFragment.m10387a(XFBVideoFragment.this);
                    }
                });
                XFBVideoAdapter xFBVideoAdapter3 = this.f31715ia;
                if (xFBVideoAdapter3 != null) {
                    xFBVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.J.c.b
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XFBVideoFragment.m10385a(XFBVideoFragment.this, baseQuickAdapter, view, i);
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
    public final void m10390Va() {
        if (XFBApi.f31690a.m10436a() != null) {
            final int i = this.f31713ga + 1;
            String url = XFBHandler.m13745a(this.f31714ha, i);
            CompositeDisposable compositeDisposable = this.f29027ca;
            XFBApi a = XFBApi.f31690a.m10436a();
            Intrinsics.m3934a(a);
            Intrinsics.m3926b(url, "url");
            Map<String, String> a2 = XFBHandler.m13746a(url);
            Intrinsics.m3926b(a2, "fetchCommonRequestHeader(url)");
            compositeDisposable.mo5602b(a.m10438a(url, a2).m5687b(C1299c.f7295a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.J.c.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XFBVideoFragment.m10386a(XFBVideoFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.J.c.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XFBVideoFragment.m10384a(XFBVideoFragment.this, (Throwable) obj);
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
        this.f31713ga = 0;
        m10390Va();
    }

    /* renamed from: a */
    public static final void m10387a(XFBVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10390Va();
    }

    /* renamed from: a */
    public static final void m10385a(XFBVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XFBVideo xFBVideo = obj instanceof XFBVideo ? (XFBVideo) obj : null;
        if (xFBVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(xFBVideo.getId(), xFBVideo.getBiaoti(), xFBVideo.getTupian(), xFBVideo.getDizhi(), this$0.f31717ka, xFBVideo.getLeixing()), false, new Report.VideoTrackingModel(this$0.f31716ja, xFBVideo.getBiaoti(), xFBVideo.getTupian(), xFBVideo.getId(), xFBVideo.getDizhi(), this$0.f31714ha));
        }
    }

    /* renamed from: a */
    public static final List m10388a(XFBVideosResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getData();
    }

    /* renamed from: a */
    public static final void m10386a(XFBVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XFBVideoAdapter xFBVideoAdapter = this$0.f31715ia;
        if (xFBVideoAdapter != null) {
            xFBVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10389a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10384a(XFBVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XFBVideoAdapter xFBVideoAdapter = this$0.f31715ia;
        if (xFBVideoAdapter != null) {
            xFBVideoAdapter.m31943r().m31810h();
            XFBVideoAdapter xFBVideoAdapter2 = this$0.f31715ia;
            if (xFBVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xFBVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m10389a(int i, List<XFBVideo> list) {
        if (i == 1) {
            XFBVideoAdapter xFBVideoAdapter = this.f31715ia;
            if (xFBVideoAdapter != null) {
                xFBVideoAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            XFBVideoAdapter xFBVideoAdapter2 = this.f31715ia;
            if (xFBVideoAdapter2 != null) {
                xFBVideoAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31713ga = i;
    }
}
