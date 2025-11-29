package com.hex.wanshiwu.v2.nidongde.p357hg.shouye;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.HGApi;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGResponse;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGShouYeSectionModel;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGVideo;
import com.hex.wanshiwu.v2.nidongde.p357hg.collection.HGCollectionActivity;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGRequestType;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.tencent.smtt.sdk.TbsListener;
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
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p214i.p218d.C1867c;
import p013c.p059c.p060a.p072g.p077c.p214i.p218d.C1873i;
import us.ljj.vip01.C5413R;

/* compiled from: HGShouYeTabContentFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.shouye.HGShouYeTabContentFragment */
/* loaded from: classes2.dex */
public final class HGShouYeTabContentFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29888fa = new Companion(null);

    /* renamed from: ia */
    public int f29891ia;
    @NotNull

    /* renamed from: ga */
    public final HGShouYeTabListAdapter f29889ga = new HGShouYeTabListAdapter(this, R.layout.hg_index_item_header, R.layout.hg_index_video_item);
    @NotNull

    /* renamed from: ha */
    public final Map<Integer, String> f29890ha = new LinkedHashMap();
    @NotNull

    /* renamed from: ja */
    public String f29892ja = "";

    /* compiled from: HGShouYeTabContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hg.shouye.HGShouYeTabContentFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HGShouYeTabContentFragment m13479a(int i, @NotNull String category) {
            Intrinsics.m3923c(category, "category");
            HGShouYeTabContentFragment hGShouYeTabContentFragment = new HGShouYeTabContentFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", category);
            hGShouYeTabContentFragment.m38703m(bundle);
            return hGShouYeTabContentFragment;
        }
    }

    /* renamed from: a */
    public static final void m13483a(Throwable th) {
    }

    /* renamed from: b */
    public static final void m13481b(HGShouYeTabContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            HGShouYeSectionModel hGShouYeSectionModel = (HGShouYeSectionModel) commonIndexSectionModel.m11901c();
            int navId = hGShouYeSectionModel.getNavId() != 0 ? hGShouYeSectionModel.getNavId() : hGShouYeSectionModel.getClsId();
            String str = hGShouYeSectionModel.getNavId() != 0 ? "1" : "2";
            HGCollectionActivity.Companion companion = HGCollectionActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m13540a(Ca, String.valueOf(navId), hGShouYeSectionModel.getName(), str));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            this.f29891ia = j.getInt("key_activity_param_1");
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(KEY_ACTIVITY_PARAM_2, \"\")");
            this.f29892ja = string;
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
        return this.f29889ga;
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
        this.f29889ga.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.i.d.b
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HGShouYeTabContentFragment.m13486a(HGShouYeTabContentFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f29889ga.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.i.d.f
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            /* renamed from: a */
            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HGShouYeTabContentFragment.m13481b(HGShouYeTabContentFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m13489Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8534b(TbsListener.ErrorCode.INFO_CODE_MINIQB);
    }

    /* renamed from: Wa */
    public final void m13488Wa() {
        String str;
        String str2;
        if (HGApi.f29856a.m13543a() != null) {
            TreeMap headers = new TreeMap();
            if (this.f29891ia == -1) {
                str2 = "/home/selection/query";
                str = str2;
            } else {
                str2 = "/home/selection/query2";
                str = str2 + "?moduleId=" + this.f29891ia;
                headers.put("moduleId", String.valueOf(this.f29891ia));
            }
            HGUtil.m13463a(HGRequestType.HG_GET, str2, headers);
            CompositeDisposable compositeDisposable = this.f29027ca;
            HGApi a = HGApi.f29856a.m13543a();
            Intrinsics.m3934a(a);
            Intrinsics.m3926b(headers, "headers");
            compositeDisposable.mo5602b(a.m13545a(str, headers).m5665a(C1867c.f7923a).m5665a(new Function() { // from class: c.c.a.g.c.i.d.g
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return HGShouYeTabContentFragment.m13480b(HGShouYeTabContentFragment.this, (List) obj);
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.i.d.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HGShouYeTabContentFragment.m13484a(HGShouYeTabContentFragment.this, (List) obj);
                }
            }, C1873i.f7930a));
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
        m13488Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.hg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.i.d.e
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                HGShouYeTabContentFragment.m13485a(HGShouYeTabContentFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: a */
    public static final void m13485a(HGShouYeTabContentFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m13488Wa();
    }

    /* renamed from: a */
    public static final void m13486a(HGShouYeTabContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        HGVideo hGVideo = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof HGVideo) {
                hGVideo = (HGVideo) c;
            }
            if (hGVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(hGVideo.getId()), hGVideo.getMovName(), hGVideo.getCover(), "", Platform.HG_OFFICIAL.f31562va, ""), false, new Report.VideoTrackingModel(Platform.HG_OFFICIAL.f31561ua, hGVideo.getMovName(), hGVideo.getCover(), String.valueOf(hGVideo.getId()), "", this$0.f29892ja));
            }
        }
    }

    /* renamed from: b */
    public static final List m13480b(HGShouYeTabContentFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f29890ha.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            HGShouYeSectionModel hGShouYeSectionModel = (HGShouYeSectionModel) it2.next();
            arrayList.add(new CommonIndexSectionModel(true, hGShouYeSectionModel));
            List<HGVideo> movList = hGShouYeSectionModel.getMovList();
            ArrayList<HGVideo> arrayList2 = new ArrayList();
            Iterator<T> it3 = movList.iterator();
            while (true) {
                boolean z = false;
                if (!it3.hasNext()) {
                    break;
                }
                Object next = it3.next();
                if (((HGVideo) next).getMovPackageId() != 1) {
                    z = true;
                }
                if (z) {
                    arrayList2.add(next);
                }
            }
            for (HGVideo hGVideo : arrayList2) {
                arrayList.add(new CommonIndexSectionModel(false, hGVideo));
                this$0.f29890ha.put(Integer.valueOf(hGVideo.getId()), hGShouYeSectionModel.getName());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final List m13487a(HGResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m13484a(HGShouYeTabContentFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m13482a(it);
    }

    /* renamed from: a */
    public final void m13482a(List<CommonIndexSectionModel> list) {
        m13489Va();
        this.f29889ga.m31976b(list);
    }
}
