package com.hex.wanshiwu.v2.nidongde.p354cl.video;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.lsj.api.LSJApi;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCategoryWrapper;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCollection;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJFangYingTingResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJFangYingTingResponseType;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJNewVideoCategory;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJNewVideoCategoryResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJNewVideoCategoryResponseType;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Tuples;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsJVM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p202e.p204b.C1788h;
import p013c.p059c.p060a.p072g.p077c.p202e.p204b.C1791k;
import p013c.p059c.p060a.p072g.p077c.p202e.p204b.C1798r;
import us.ljj.vip01.C5413R;

/* compiled from: CLVideoWithCategoryFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.cl.video.CLVideoWithCategoryFragment */
/* loaded from: classes2.dex */
public final class CLVideoWithCategoryFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29541fa = new Companion(null);

    /* renamed from: ga */
    public String f29542ga;

    /* renamed from: ha */
    public int f29543ha;
    @Nullable

    /* renamed from: ia */
    public final DateTimeFormatter f29544ia;
    @Nullable

    /* renamed from: ja */
    public final DateTimeFormatter f29545ja;
    @NotNull

    /* renamed from: ka */
    public final CLVideoWithCategoryListAdapter f29546ka;
    @NotNull

    /* renamed from: la */
    public final Map<Integer, String> f29547la;

    /* compiled from: CLVideoWithCategoryFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.cl.video.CLVideoWithCategoryFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final CLVideoWithCategoryFragment m13912a(@NotNull String navInfo) {
            Intrinsics.m3923c(navInfo, "navInfo");
            CLVideoWithCategoryFragment cLVideoWithCategoryFragment = new CLVideoWithCategoryFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", navInfo);
            cLVideoWithCategoryFragment.m38703m(bundle);
            return cLVideoWithCategoryFragment;
        }
    }

    public CLVideoWithCategoryFragment() {
        DateTimeFormatter dateTimeFormatter = null;
        this.f29544ia = Build.VERSION.SDK_INT >= 26 ? DateTimeFormatter.ofPattern("M月dd推荐") : null;
        this.f29545ja = Build.VERSION.SDK_INT >= 26 ? DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSX") : dateTimeFormatter;
        this.f29546ka = new CLVideoWithCategoryListAdapter(this, R.layout.cl_index_item_header, R.layout.cl_one_colum_item);
        this.f29547la = new LinkedHashMap();
    }

    /* renamed from: b */
    public static final void m13916b(CLVideoWithCategoryFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            LSJCategoryWrapper lSJCategoryWrapper = (LSJCategoryWrapper) commonIndexSectionModel.m11901c();
            CLVideosActivity.Companion companion = CLVideosActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            String str = this$0.f29542ga;
            if (str != null) {
                this$0.m38757b(companion.m13907a(Ca, str, lSJCategoryWrapper.getRequestParam()));
            } else {
                Intrinsics.m3918f("navInfo");
                throw null;
            }
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            String string = j.getString("key_activity_param_1");
            Intrinsics.m3934a((Object) string);
            Intrinsics.m3926b(string, "getString(KEY_ACTIVITY_PARAM_1)!!");
            this.f29542ga = string;
        }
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
        return this.f29546ka;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(12), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        String str = this.f29542ga;
        if (str != null) {
            if (!Intrinsics.m3933a((Object) str, (Object) "%E6%94%BE%E6%98%A0%E5%8E%85")) {
                String str2 = this.f29542ga;
                if (str2 == null) {
                    Intrinsics.m3918f("navInfo");
                    throw null;
                } else if (!Intrinsics.m3933a((Object) str2, (Object) "%E6%96%B0%E7%89%87%E5%8C%BA")) {
                    this.f29546ka.m31943r().m31815c(true);
                    this.f29546ka.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.e.b.a
                        @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                        /* renamed from: a */
                        public final void mo10726a() {
                            CLVideoWithCategoryFragment.m13924a(CLVideoWithCategoryFragment.this);
                        }
                    });
                }
            }
            this.f29546ka.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.e.b.g
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    CLVideoWithCategoryFragment.m13922a(CLVideoWithCategoryFragment.this, baseQuickAdapter, view, i);
                }
            });
            this.f29546ka.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.e.b.o
                @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
                /* renamed from: a */
                public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    CLVideoWithCategoryFragment.m13916b(CLVideoWithCategoryFragment.this, baseQuickAdapter, view, i);
                }
            });
            return;
        }
        Intrinsics.m3918f("navInfo");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m13928Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f29546ka.m31943r().m31810h();
    }

    /* renamed from: Wa */
    public final void m13927Wa() {
        final int i;
        Single<List<Tuples<LSJCategoryWrapper, List<LSJVideo>>>> d;
        if (LSJApi.f30444a.m12592a() != null && (d = m13913d((i = this.f29543ha + 1))) != null) {
            this.f29027ca.mo5602b(d.m5665a(new Function() { // from class: c.c.a.g.c.e.b.f
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return CLVideoWithCategoryFragment.m13915b(CLVideoWithCategoryFragment.this, (List) obj);
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.e.b.q
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    CLVideoWithCategoryFragment.m13923a(CLVideoWithCategoryFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.e.b.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    CLVideoWithCategoryFragment.m13920a(CLVideoWithCategoryFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Xa */
    public final void m13926Xa() {
        m13927Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.lsg_bg));
    }

    /* renamed from: d */
    public final Single<List<Tuples<LSJCategoryWrapper, List<LSJVideo>>>> m13913d(int i) {
        LSJApi a = LSJApi.f30444a.m12592a();
        if (a != null) {
            String str = this.f29542ga;
            if (str == null) {
                Intrinsics.m3918f("navInfo");
                throw null;
            } else if (Intrinsics.m3933a((Object) str, (Object) "%E6%94%BE%E6%98%A0%E5%8E%85")) {
                return a.m12594d().m5665a(C1791k.f7837a).m5665a(C1788h.f7834a);
            } else {
                String str2 = this.f29542ga;
                if (str2 == null) {
                    Intrinsics.m3918f("navInfo");
                    throw null;
                } else if (Intrinsics.m3933a((Object) str2, (Object) "%E6%96%B0%E7%89%87%E5%8C%BA")) {
                    return a.m12593e().m5665a(C1798r.f7846a).m5665a(new Function() { // from class: c.c.a.g.c.e.b.e
                        @Override // io.reactivex.functions.Function
                        public final Object apply(Object obj) {
                            return CLVideoWithCategoryFragment.m13919a(CLVideoWithCategoryFragment.this, (List) obj);
                        }
                    });
                }
            }
        }
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f29543ha = 0;
        m13927Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.lsg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.e.b.i
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                CLVideoWithCategoryFragment.m13921a(CLVideoWithCategoryFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.lsg_bg));
    }

    /* renamed from: a */
    public static final void m13921a(CLVideoWithCategoryFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m13927Wa();
    }

    /* renamed from: a */
    public static final void m13924a(CLVideoWithCategoryFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13926Xa();
    }

    /* renamed from: a */
    public static final void m13922a(CLVideoWithCategoryFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            LSJVideo lSJVideo = c instanceof LSJVideo ? (LSJVideo) c : null;
            if (lSJVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(lSJVideo.getId(), lSJVideo.getTitle(), lSJVideo.getVideoImg(), lSJVideo.getPlayUrl(), Platform.LSJ.f31562va, lSJVideo.getKw()), false, null);
            }
        }
    }

    /* renamed from: b */
    public static final List m13914b(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJNewVideoCategoryResponse) it.deserialization(new LSJNewVideoCategoryResponseType())).getData();
    }

    /* renamed from: b */
    public static final List m13915b(CLVideoWithCategoryFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f29547la.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            Tuples pair = (Tuples) it2.next();
            arrayList.add(new CommonIndexSectionModel(true, pair.m4420d()));
            for (LSJVideo lSJVideo : (Iterable) pair.m4419e()) {
                arrayList.add(new CommonIndexSectionModel(false, lSJVideo));
                this$0.f29547la.put(Integer.valueOf(lSJVideo.getVideoId()), ((LSJCategoryWrapper) pair.m4420d()).getTitle());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final List m13918a(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJFangYingTingResponse) it.deserialization(new LSJFangYingTingResponseType())).getData();
    }

    /* renamed from: a */
    public static final void m13923a(CLVideoWithCategoryFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m13925a(i, it);
        this$0.m13928Va();
    }

    /* renamed from: a */
    public static final void m13920a(CLVideoWithCategoryFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f29546ka.m31943r().m31810h();
        BaseLoadMoreModule.m31824a(this$0.f29546ka.m31943r(), false, 1, null);
        ToastUtils.m8718a((CharSequence) "无更多更数据");
    }

    /* renamed from: a */
    public final void m13925a(int i, List<CommonIndexSectionModel> list) {
        if (list.isEmpty()) {
            BaseLoadMoreModule.m31824a(this.f29546ka.m31943r(), false, 1, null);
            return;
        }
        if (i == 1) {
            this.f29546ka.m31976b(list);
        } else {
            this.f29546ka.m31986a((Collection) list);
        }
        this.f29543ha = i;
    }

    /* renamed from: a */
    public static final List m13917a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(it, 10));
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            LSJCollection lSJCollection = (LSJCollection) it2.next();
            arrayList.add(new Tuples(new LSJCategoryWrapper(lSJCollection.getStationName(), String.valueOf(lSJCollection.getStationId())), lSJCollection.getVideoList()));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final List m13919a(CLVideoWithCategoryFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(it, 10));
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            LSJNewVideoCategory lSJNewVideoCategory = (LSJNewVideoCategory) it2.next();
            String recommendDate = lSJNewVideoCategory.getRecommendDate();
            if (Build.VERSION.SDK_INT >= 26) {
                recommendDate = LocalDate.parse(StringsJVM.m3707a(lSJNewVideoCategory.getRecommendDate(), "T", " ", false, 4, (Object) null), this$0.f29545ja).format(this$0.f29544ia);
                Intrinsics.m3926b(recommendDate, "localDate.format(dateShowPattern)");
            }
            arrayList.add(new Tuples(new LSJCategoryWrapper(recommendDate, lSJNewVideoCategory.getRecommendDate()), lSJNewVideoCategory.getVideos()));
        }
        return arrayList;
    }
}
