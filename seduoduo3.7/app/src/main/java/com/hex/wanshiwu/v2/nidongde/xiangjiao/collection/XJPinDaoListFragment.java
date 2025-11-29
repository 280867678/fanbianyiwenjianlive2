package com.hex.wanshiwu.v2.nidongde.xiangjiao.collection;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJApi;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJResponse;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJFenLeiListModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJFenLeiModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.util.XJUtil;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: XJPinDaoListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.collection.XJPinDaoListFragment */
/* loaded from: classes2.dex */
public final class XJPinDaoListFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31746fa = new Companion(null);

    /* renamed from: ga */
    public XJPinDaoListAdapter f31747ga;

    /* renamed from: ha */
    public int f31748ha;
    @NotNull

    /* renamed from: ia */
    public final Map<String, String> f31749ia = new LinkedHashMap();

    /* compiled from: XJPinDaoListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.collection.XJPinDaoListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XJPinDaoListFragment m10296a() {
            return new XJPinDaoListFragment();
        }
    }

    /* renamed from: b */
    public static final void m10297b(XJPinDaoListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XJFenLeiModel xJFenLeiModel = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof XJFenLeiModel) {
                xJFenLeiModel = (XJFenLeiModel) c;
            }
            if (xJFenLeiModel != null) {
                XJPinDaoContentActivity.Companion companion = XJPinDaoContentActivity.Companion;
                Context Ea = this$0.m38810Ea();
                Intrinsics.m3926b(Ea, "requireContext()");
                this$0.m38757b(companion.m10317a(Ea, xJFenLeiModel.getSpid()));
            }
        }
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
        XJPinDaoListAdapter xJPinDaoListAdapter = this.f31747ga;
        if (xJPinDaoListAdapter != null) {
            return xJPinDaoListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31747ga = new XJPinDaoListAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
        XJPinDaoListAdapter xJPinDaoListAdapter = this.f31747ga;
        if (xJPinDaoListAdapter != null) {
            xJPinDaoListAdapter.m31943r().m31815c(true);
            XJPinDaoListAdapter xJPinDaoListAdapter2 = this.f31747ga;
            if (xJPinDaoListAdapter2 != null) {
                xJPinDaoListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.K.b.f
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XJPinDaoListFragment.m10302a(XJPinDaoListFragment.this);
                    }
                });
                XJPinDaoListAdapter xJPinDaoListAdapter3 = this.f31747ga;
                if (xJPinDaoListAdapter3 != null) {
                    xJPinDaoListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.K.b.i
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XJPinDaoListFragment.m10300a(XJPinDaoListFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    XJPinDaoListAdapter xJPinDaoListAdapter4 = this.f31747ga;
                    if (xJPinDaoListAdapter4 != null) {
                        xJPinDaoListAdapter4.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.K.b.d
                            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
                            /* renamed from: a */
                            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                                XJPinDaoListFragment.m10297b(XJPinDaoListFragment.this, baseQuickAdapter, view, i);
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
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: Va */
    public final void m10304Va() {
        XJApi a = XJApi.f31718a.m10375a();
        if (a != null) {
            final int i = this.f31748ha + 1;
            this.f29027ca.mo5602b(a.m10377c(String.valueOf(i)).m5687b(new Function() { // from class: c.c.a.g.c.K.b.h
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return XJPinDaoListFragment.m10299a(XJPinDaoListFragment.this, (XJResponse) obj);
                }
            }).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.K.b.k
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XJPinDaoListFragment.m10301a(XJPinDaoListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.K.b.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XJPinDaoListFragment.m10298a(XJPinDaoListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.xj_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8548a(1500, 300, 1.0f, true);
        }
        this.f31748ha = 0;
        m10304Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.xj_toolbar);
        refreshLayout.m8541a(classicsHeader);
    }

    /* renamed from: a */
    public static final void m10302a(XJPinDaoListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10304Va();
    }

    /* renamed from: a */
    public static final void m10300a(XJPinDaoListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XJVideoModel xJVideoModel = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof XJVideoModel) {
                xJVideoModel = (XJVideoModel) c;
            }
            if (xJVideoModel != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(XJUtil.m10223a(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", Platform.XiangJiaoV2.f31562va, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.XiangJiaoV2.f31561ua, xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), XJUtil.m10223a(xJVideoModel), "", this$0.f31749ia.get(xJVideoModel.getPlay_url())));
            }
        }
    }

    /* renamed from: a */
    public static final List m10299a(XJPinDaoListFragment this$0, XJResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f31749ia.clear();
        ArrayList arrayList = new ArrayList();
        for (XJFenLeiModel xJFenLeiModel : ((XJFenLeiListModel) it.getData()).getRows()) {
            List<XJVideoModel> vodrows = xJFenLeiModel.getVodrows();
            ArrayList<XJVideoModel> arrayList2 = new ArrayList();
            for (Object obj : vodrows) {
                if (true ^ XJUtil.m10219c((XJVideoModel) obj)) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new CommonIndexSectionModel(true, xJFenLeiModel));
                for (XJVideoModel xJVideoModel : arrayList2) {
                    arrayList.add(new CommonIndexSectionModel(false, xJVideoModel));
                    this$0.f31749ia.put(xJVideoModel.getPlay_url(), xJFenLeiModel.getSpname());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m10301a(XJPinDaoListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XJPinDaoListAdapter xJPinDaoListAdapter = this$0.f31747ga;
        if (xJPinDaoListAdapter != null) {
            xJPinDaoListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10303a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10298a(XJPinDaoListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XJPinDaoListAdapter xJPinDaoListAdapter = this$0.f31747ga;
        if (xJPinDaoListAdapter != null) {
            xJPinDaoListAdapter.m31943r().m31810h();
            XJPinDaoListAdapter xJPinDaoListAdapter2 = this$0.f31747ga;
            if (xJPinDaoListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xJPinDaoListAdapter2.m31943r(), false, 1, null);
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
    public final void m10303a(int i, List<CommonIndexSectionModel> list) {
        if (i == 1) {
            XJPinDaoListAdapter xJPinDaoListAdapter = this.f31747ga;
            if (xJPinDaoListAdapter != null) {
                xJPinDaoListAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            XJPinDaoListAdapter xJPinDaoListAdapter2 = this.f31747ga;
            if (xJPinDaoListAdapter2 != null) {
                xJPinDaoListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31748ha = i;
    }
}
