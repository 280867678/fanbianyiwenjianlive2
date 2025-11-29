package com.hex.wanshiwu.v2.nidongde.p358kh.label;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHApi;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCommonRequest;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHZQLabelContent;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHZQLabelContentsResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.collection.KHCollectionActivity;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p227l.p231d.C1948c;
import us.ljj.vip01.C5413R;

/* compiled from: KHLabelContentFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.label.KHLabelContentFragment */
/* loaded from: classes2.dex */
public final class KHLabelContentFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30032fa = new Companion(null);
    @NotNull

    /* renamed from: ga */
    public final KHLabelContentAdapter f30033ga = new KHLabelContentAdapter(this, R.layout.kh_label_contentl_item);
    @NotNull

    /* renamed from: ha */
    public String f30034ha = "";

    /* compiled from: KHLabelContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.label.KHLabelContentFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KHLabelContentFragment m13206a(@NotNull String labelClassifyId) {
            Intrinsics.m3923c(labelClassifyId, "labelClassifyId");
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", labelClassifyId);
            KHLabelContentFragment kHLabelContentFragment = new KHLabelContentFragment();
            kHLabelContentFragment.m38703m(bundle);
            return kHLabelContentFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        String string = m38812Da().getString("key_activity_param_1");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(AppConst.KEY_ACTIVITY_PARAM_1)!!");
        this.f30034ha = string;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), 3);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        return this.f30033ga;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(15.0f), false, 0, 0, 14, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30033ga.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.l.d.h
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                KHLabelContentFragment.m13211a(KHLabelContentFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m13213Va() {
        if (KHApi.f29992a.m13265a() != null) {
            Map<String, String> headers = KHUtil.m13048c();
            TreeMap treeMap = new TreeMap();
            treeMap.put("labelClassifyId", this.f30034ha);
            treeMap.put("pageIndex", "1");
            treeMap.put("pageSize", "30");
            KHCommonRequest a = KHUtil.m13050a(treeMap);
            Intrinsics.m3934a(a);
            Intrinsics.m3926b(a, "buildRequestParams(extraParam)!!");
            CompositeDisposable compositeDisposable = this.f29027ca;
            KHApi a2 = KHApi.f29992a.m13265a();
            Intrinsics.m3934a(a2);
            Intrinsics.m3926b(headers, "headers");
            compositeDisposable.mo5602b(a2.m13274d(headers, a).m5665a(C1948c.f8013a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.l.d.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHLabelContentFragment.m13208a(KHLabelContentFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.l.d.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHLabelContentFragment.m13209a(KHLabelContentFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.white));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m13213Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.white);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.l.d.i
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                KHLabelContentFragment.m13210a(KHLabelContentFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.white));
    }

    /* renamed from: a */
    public static final void m13210a(KHLabelContentFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m13211a(KHLabelContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        KHZQLabelContent kHZQLabelContent = obj instanceof KHZQLabelContent ? (KHZQLabelContent) obj : null;
        if (kHZQLabelContent != null) {
            KHCollectionActivity.Companion companion = KHCollectionActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m13258a(Ca, kHZQLabelContent.getLableId(), kHZQLabelContent.getLableName(), 1));
        }
    }

    /* renamed from: a */
    public static final List m13212a(KHResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((KHZQLabelContentsResponse) it.getData()).getRecords();
    }

    /* renamed from: a */
    public static final void m13208a(KHLabelContentFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f30033ga.m31943r().m31810h();
        Intrinsics.m3926b(it, "it");
        this$0.m13207a(it);
    }

    /* renamed from: a */
    public static final void m13209a(KHLabelContentFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f30033ga.m31943r().m31810h();
        ToastUtils.m8718a((CharSequence) "无更多更数据");
    }

    /* renamed from: a */
    public final void m13207a(List<KHZQLabelContent> list) {
        this.f30033ga.m31976b(list);
    }
}
