package com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.recommend;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoApi;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoAVRecommendItem;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoAVRecommendResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.zhuanti.XiongMaoAVZhuanTiDetailActivity;
import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoImgUtil;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p142N.p143a.p145b.C1420e;
import us.ljj.vip01.C5413R;

/* compiled from: XiongMaoAVRecommendFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.recommend.XiongMaoAVRecommendFragment */
/* loaded from: classes2.dex */
public final class XiongMaoAVRecommendFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31904fa = new Companion(null);
    @NotNull

    /* renamed from: ga */
    public final XiongMaoAVRecommencdAdapter f31905ga = new XiongMaoAVRecommencdAdapter(this, R.layout.hg_index_item_header, R.layout.hg_index_video_item);
    @NotNull

    /* renamed from: ha */
    public final Map<Integer, String> f31906ha = new LinkedHashMap();

    /* compiled from: XiongMaoAVRecommendFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.recommend.XiongMaoAVRecommendFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiongMaoAVRecommendFragment m9942a() {
            return new XiongMaoAVRecommendFragment();
        }
    }

    /* renamed from: b */
    public static final void m9944b(XiongMaoAVRecommendFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XiongMaoAVRecommendItem xiongMaoAVRecommendItem = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof XiongMaoAVRecommendItem) {
                xiongMaoAVRecommendItem = (XiongMaoAVRecommendItem) c;
            }
            if (xiongMaoAVRecommendItem != null) {
                XiongMaoAVZhuanTiDetailActivity.Companion companion = XiongMaoAVZhuanTiDetailActivity.Companion;
                FragmentActivity Ca = this$0.m38814Ca();
                Intrinsics.m3926b(Ca, "requireActivity()");
                this$0.m38757b(companion.m9893a(Ca, xiongMaoAVRecommendItem.getId()));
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
        return this.f31905ga;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSectionAverageGapItemDecoration(4.0f, 4.0f, 4.0f, 8.0f);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31905ga.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.N.a.b.a
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                XiongMaoAVRecommendFragment.m9949a(XiongMaoAVRecommendFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f31905ga.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.N.a.b.b
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            /* renamed from: a */
            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                XiongMaoAVRecommendFragment.m9944b(XiongMaoAVRecommendFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m9952Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f31905ga.m31943r().m31810h();
    }

    /* renamed from: Wa */
    public final void m9951Wa() {
        if (XiongMaoApi.f31878a.m9980a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            XiongMaoApi a = XiongMaoApi.f31878a.m9980a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(XiongMaoApi.DefaultImpls.m9975b(a, 0, 1, null).m5665a(C1420e.f7431a).m5665a(new Function() { // from class: c.c.a.g.c.N.a.b.f
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return XiongMaoAVRecommendFragment.m9946a(XiongMaoAVRecommendFragment.this, (List) obj);
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.N.a.b.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoAVRecommendFragment.m9943b(XiongMaoAVRecommendFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.N.a.b.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoAVRecommendFragment.m9947a(XiongMaoAVRecommendFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m9951Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.hg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.N.a.b.g
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                XiongMaoAVRecommendFragment.m9948a(XiongMaoAVRecommendFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: a */
    public static final void m9948a(XiongMaoAVRecommendFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m9951Wa();
    }

    /* renamed from: a */
    public static final void m9949a(XiongMaoAVRecommendFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            XiongMaoVideo xiongMaoVideo = c instanceof XiongMaoVideo ? (XiongMaoVideo) c : null;
            if (xiongMaoVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(xiongMaoVideo.getId()), xiongMaoVideo.getTitle(), XiongMaoImgUtil.f31973a.m9756b(xiongMaoVideo.getImg()), xiongMaoVideo.getUrl(), Platform.XiongMao.f31562va, String.valueOf(xiongMaoVideo.getId())), false, null);
            }
        }
    }

    /* renamed from: b */
    public static final void m9943b(XiongMaoAVRecommendFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m9945a(it);
        this$0.m9952Va();
    }

    /* renamed from: a */
    public static final List m9950a(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(((XiongMaoAVRecommendResponse) it.getData()).getVideo_default());
        arrayList.addAll(((XiongMaoAVRecommendResponse) it.getData()).getSpecial());
        arrayList.addAll(((XiongMaoAVRecommendResponse) it.getData()).getVideo_class());
        return arrayList;
    }

    /* renamed from: a */
    public static final List m9946a(XiongMaoAVRecommendFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f31906ha.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            XiongMaoAVRecommendItem xiongMaoAVRecommendItem = (XiongMaoAVRecommendItem) it2.next();
            arrayList.add(new CommonIndexSectionModel(true, xiongMaoAVRecommendItem));
            for (XiongMaoVideo xiongMaoVideo : xiongMaoAVRecommendItem.getVideo_list()) {
                arrayList.add(new CommonIndexSectionModel(false, xiongMaoVideo));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m9947a(XiongMaoAVRecommendFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f31905ga.m31943r().m31810h();
        BaseLoadMoreModule.m31824a(this$0.f31905ga.m31943r(), false, 1, null);
        ToastUtils.m8718a((CharSequence) "无更多更数据");
    }

    /* renamed from: a */
    public final void m9945a(List<CommonIndexSectionModel> list) {
        if (list.isEmpty()) {
            BaseLoadMoreModule.m31824a(this.f31905ga.m31943r(), false, 1, null);
        } else {
            this.f31905ga.m31976b(list);
        }
    }
}
