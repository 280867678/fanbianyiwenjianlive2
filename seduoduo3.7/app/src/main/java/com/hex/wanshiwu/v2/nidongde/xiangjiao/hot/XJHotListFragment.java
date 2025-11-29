package com.hex.wanshiwu.v2.nidongde.xiangjiao.hot;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJApi;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJResponse;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJHotListModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.util.XJUtil;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p125K.p128c.C1325e;
import us.ljj.vip01.C5413R;

/* compiled from: XJHotListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.hot.XJHotListFragment */
/* loaded from: classes2.dex */
public final class XJHotListFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31751fa = new Companion(null);

    /* renamed from: ga */
    public XJHotListAdapter f31752ga;

    /* renamed from: ha */
    public int f31753ha;

    /* renamed from: ia */
    public int f31754ia;

    /* compiled from: XJHotListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.hot.XJHotListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XJHotListFragment m10284a(int i) {
            XJHotListFragment xJHotListFragment = new XJHotListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_xj_hot_type", i);
            xJHotListFragment.m38703m(bundle);
            return xJHotListFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        this.f31754ia = m38812Da().getInt("key_xj_hot_type");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        if (PadUtil.m8918a(m38810Ea())) {
            return new GridLayoutManager(m38810Ea(), 2);
        }
        return new LinearLayoutManager(m38810Ea());
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        XJHotListAdapter xJHotListAdapter = this.f31752ga;
        if (xJHotListAdapter != null) {
            return xJHotListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @Nullable
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        if (PadUtil.m8918a(m38810Ea())) {
            return new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null);
        }
        return super.mo9174Pa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31752ga = new XJHotListAdapter(this, R.layout.xj_video_item);
        XJHotListAdapter xJHotListAdapter = this.f31752ga;
        if (xJHotListAdapter != null) {
            xJHotListAdapter.m31943r().m31815c(true);
            XJHotListAdapter xJHotListAdapter2 = this.f31752ga;
            if (xJHotListAdapter2 != null) {
                xJHotListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.K.c.b
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XJHotListFragment.m10289a(XJHotListFragment.this);
                    }
                });
                XJHotListAdapter xJHotListAdapter3 = this.f31752ga;
                if (xJHotListAdapter3 != null) {
                    xJHotListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.K.c.f
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XJHotListFragment.m10287a(XJHotListFragment.this, baseQuickAdapter, view, i);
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

    /* renamed from: Va */
    public final String m10294Va() {
        int i = this.f31754ia;
        return i != 0 ? i != 1 ? "最新" : "热点" : "推荐";
    }

    /* renamed from: Wa */
    public final void m10293Wa() {
        if (XJApi.f31718a.m10375a() != null) {
            final int i = this.f31753ha + 1;
            String d = m10285d(i);
            CompositeDisposable compositeDisposable = this.f29027ca;
            XJApi a = XJApi.f31718a.m10375a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m10378b(d).m5687b(C1325e.f7327a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.K.c.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XJHotListFragment.m10288a(XJHotListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.K.c.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XJHotListFragment.m10286a(XJHotListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Xa */
    public final void m10292Xa() {
        m10293Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.xj_bg));
    }

    /* renamed from: d */
    public final String m10285d(int i) {
        int i2 = this.f31754ia;
        String str = i2 != 0 ? i2 != 1 ? "latest" : "hot" : "recommend";
        return ((Object) AppConst.XiangJiaoConfig.f28940a) + "/vod/" + str + "-0-0-0-0-0-0-0-0-0-" + i + "?timestamp=" + System.currentTimeMillis();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8548a(1500, 300, 1.0f, true);
        }
        this.f31753ha = 0;
        m10293Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        refreshLayout.m8541a(new ClassicsHeader(m38810Ea()));
    }

    /* renamed from: a */
    public static final void m10289a(XJHotListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10292Xa();
    }

    /* renamed from: a */
    public static final void m10287a(XJHotListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XJVideoModel xJVideoModel = obj instanceof XJVideoModel ? (XJVideoModel) obj : null;
        if (xJVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(XJUtil.m10223a(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", Platform.XiangJiaoV2.f31562va, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.XiangJiaoV2.f31561ua, xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), XJUtil.m10223a(xJVideoModel), "", this$0.m10294Va()));
        }
    }

    /* renamed from: a */
    public static final List m10290a(XJResponse it) {
        Intrinsics.m3923c(it, "it");
        List<XJVideoModel> vodrows = ((XJHotListModel) it.getData()).getVodrows();
        ArrayList arrayList = new ArrayList();
        for (Object obj : vodrows) {
            if (!XJUtil.m10219c((XJVideoModel) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m10288a(XJHotListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XJHotListAdapter xJHotListAdapter = this$0.f31752ga;
        if (xJHotListAdapter != null) {
            xJHotListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10291a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10286a(XJHotListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XJHotListAdapter xJHotListAdapter = this$0.f31752ga;
        if (xJHotListAdapter != null) {
            xJHotListAdapter.m31943r().m31810h();
            XJHotListAdapter xJHotListAdapter2 = this$0.f31752ga;
            if (xJHotListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xJHotListAdapter2.m31943r(), false, 1, null);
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
    public final void m10291a(int i, List<XJVideoModel> list) {
        if (i == 1) {
            XJHotListAdapter xJHotListAdapter = this.f31752ga;
            if (xJHotListAdapter != null) {
                xJHotListAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            XJHotListAdapter xJHotListAdapter2 = this.f31752ga;
            if (xJHotListAdapter2 != null) {
                xJHotListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31753ha = i;
    }
}
