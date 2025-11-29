package com.hex.wanshiwu.v2.nidongde.bale.main;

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
import com.hex.wanshiwu.v2.nidongde.bale.api.BLApi;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLCategory;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLFirstCategoryContent;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLResponse;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLVideo;
import com.hex.wanshiwu.v2.nidongde.bale.category.BLCategoryTabActivity;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p195c.p197b.C1753h;
import us.ljj.vip01.C5413R;

/* compiled from: BLMainTabContentFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.main.BLMainTabContentFragment */
/* loaded from: classes2.dex */
public final class BLMainTabContentFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29493fa = new Companion(null);

    /* renamed from: ia */
    public int f29496ia;

    /* renamed from: ka */
    public ArrayList<BLCategory> f29498ka;
    @NotNull

    /* renamed from: ga */
    public final BLMainTabListAdapter f29494ga = new BLMainTabListAdapter(this, R.layout.xj_index_item_header, R.layout.bl_video_item);
    @NotNull

    /* renamed from: ha */
    public final Map<Integer, String> f29495ha = new LinkedHashMap();
    @NotNull

    /* renamed from: ja */
    public String f29497ja = "";

    /* compiled from: BLMainTabContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.bale.main.BLMainTabContentFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final BLMainTabContentFragment m14031a(int i, @NotNull String title, @NotNull List<BLCategory> sortCategories) {
            Intrinsics.m3923c(title, "title");
            Intrinsics.m3923c(sortCategories, "sortCategories");
            BLMainTabContentFragment bLMainTabContentFragment = new BLMainTabContentFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putParcelableArrayList("key_activity_param_2", new ArrayList<>(sortCategories));
            bundle.putString("key_activity_param_3", title);
            bLMainTabContentFragment.m38703m(bundle);
            return bLMainTabContentFragment;
        }
    }

    /* renamed from: b */
    public static final void m14033b(BLMainTabContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            BLCategoryTabActivity.Companion companion = BLCategoryTabActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            String valueOf = String.valueOf(this$0.f29496ia);
            String valueOf2 = String.valueOf(((BLFirstCategoryContent) commonIndexSectionModel.m11901c()).getId());
            ArrayList<BLCategory> arrayList = this$0.f29498ka;
            if (arrayList != null) {
                this$0.m38757b(companion.m14059a(Ca, valueOf, valueOf2, arrayList));
            } else {
                Intrinsics.m3918f("sortCategories");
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
            this.f29496ia = j.getInt("key_activity_param_1");
            ArrayList<BLCategory> parcelableArrayList = j.getParcelableArrayList("key_activity_param_2");
            Intrinsics.m3934a(parcelableArrayList);
            Intrinsics.m3926b(parcelableArrayList, "getParcelableArrayList<BLCategory>(KEY_ACTIVITY_PARAM_2)!!");
            this.f29498ka = parcelableArrayList;
            String string = j.getString("key_activity_param_3", "");
            Intrinsics.m3926b(string, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f29497ja = string;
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
        return this.f29494ga;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @Nullable
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f29494ga.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.c.b.b
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BLMainTabContentFragment.m14037a(BLMainTabContentFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f29494ga.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.c.b.e
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            /* renamed from: a */
            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BLMainTabContentFragment.m14033b(BLMainTabContentFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m14040Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8534b(TbsListener.ErrorCode.INFO_CODE_MINIQB);
    }

    /* renamed from: Wa */
    public final void m14039Wa() {
        if (BLApi.f29470a.m14062a() != null) {
            String str = this.f29496ia == -1 ? null : this.f29497ja;
            CompositeDisposable compositeDisposable = this.f29027ca;
            BLApi a = BLApi.f29470a.m14062a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m14067a(str).m5687b(C1753h.f7795a).m5687b(new Function() { // from class: c.c.a.g.c.c.b.d
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return BLMainTabContentFragment.m14035a(BLMainTabContentFragment.this, (List) obj);
                }
            }).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.c.b.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    BLMainTabContentFragment.m14032b(BLMainTabContentFragment.this, (List) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.bl_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m14039Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.bl_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.c.b.i
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                BLMainTabContentFragment.m14036a(BLMainTabContentFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.bl_bg));
    }

    /* renamed from: a */
    public static final void m14036a(BLMainTabContentFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m14039Wa();
    }

    /* renamed from: a */
    public static final void m14037a(BLMainTabContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        BLVideo bLVideo = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof BLVideo) {
                bLVideo = (BLVideo) c;
            }
            if (bLVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(bLVideo.getId()), bLVideo.getTitle(), bLVideo.getImage(), "", Platform.Bala.f31562va, ""), false, new Report.VideoTrackingModel(Platform.Bala.f31561ua, bLVideo.getTitle(), bLVideo.getImage(), String.valueOf(bLVideo.getId()), "", this$0.f29497ja));
            }
        }
    }

    /* renamed from: b */
    public static final void m14032b(BLMainTabContentFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m14034a(it);
    }

    /* renamed from: a */
    public static final List m14038a(BLResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getResult()) {
            if (!((BLFirstCategoryContent) obj).isAd()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!((BLFirstCategoryContent) obj2).getList().isEmpty()) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* renamed from: a */
    public static final List m14035a(BLMainTabContentFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f29495ha.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            BLFirstCategoryContent bLFirstCategoryContent = (BLFirstCategoryContent) it2.next();
            arrayList.add(new CommonIndexSectionModel(true, bLFirstCategoryContent));
            for (BLVideo bLVideo : bLFirstCategoryContent.getList()) {
                arrayList.add(new CommonIndexSectionModel(false, bLVideo));
                this$0.f29495ha.put(Integer.valueOf(bLVideo.getId()), bLFirstCategoryContent.getName());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m14034a(List<CommonIndexSectionModel> list) {
        m14040Va();
        this.f29494ga.m31976b(list);
    }
}
