package com.hex.wanshiwu.v2.nidongde.tjj.style;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListWithToolBarFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.avfan.api.AVFApi;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJStyle;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJStyleResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJStyleResponseType;
import com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang.AVFVideosActivity;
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
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p099D.p102c.C1204a;
import us.ljj.vip01.C5413R;

/* compiled from: TJJStyleFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tjj.style.TJJStyleFragment */
/* loaded from: classes2.dex */
public final class TJJStyleFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31445fa = new Companion(null);

    /* renamed from: ga */
    public TJJStyleAdapter f31446ga;

    /* compiled from: TJJStyleFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tjj.style.TJJStyleFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TJJStyleFragment m10868a() {
            return new TJJStyleFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListWithToolBarFragment, com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_zyd_videos_list;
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
        TJJStyleAdapter tJJStyleAdapter = this.f31446ga;
        if (tJJStyleAdapter != null) {
            return tJJStyleAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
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
        this.f31446ga = new TJJStyleAdapter(R.layout.fg_style_item);
        TJJStyleAdapter tJJStyleAdapter = this.f31446ga;
        if (tJJStyleAdapter != null) {
            tJJStyleAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.D.c.c
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    TJJStyleFragment.m10873a(TJJStyleFragment.this, baseQuickAdapter, view, i);
                }
            });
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

    /* renamed from: Wa */
    public final void m10875Wa() {
        if (AVFApi.f29312a.m14248a() != null && AVFApi.f29312a.m14248a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            AVFApi a = AVFApi.f29312a.m14248a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(AVFApi.DefaultImpls.m14242a(a, false, 1, null).m5665a(C1204a.f7192a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.D.c.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TJJStyleFragment.m10870a(TJJStyleFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.D.c.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TJJStyleFragment.m10871a(TJJStyleFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundResource(R.color.avf_bg);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m10875Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.avf_bg);
        classicsHeader.m8582b(R.color.white);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.D.c.b
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                TJJStyleFragment.m10872a(TJJStyleFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.avf_bg));
    }

    /* renamed from: a */
    public static final void m10872a(TJJStyleFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m10873a(TJJStyleFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            AVFVideosActivity.Companion companion = AVFVideosActivity.Companion;
            Context Ea = this$0.m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            this$0.m38757b(companion.m14096a(Ea, 0, str, 3));
        }
    }

    /* renamed from: a */
    public static final List m10874a(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        List<TJJStyle> data = ((TJJStyleResponse) it.deserialization(new TJJStyleResponseType())).getData();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(data, 10));
        for (TJJStyle tJJStyle : data) {
            arrayList.add(tJJStyle.getTagsTitle());
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m10870a(TJJStyleFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TJJStyleAdapter tJJStyleAdapter = this$0.f31446ga;
        if (tJJStyleAdapter != null) {
            tJJStyleAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10869a(it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10871a(TJJStyleFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TJJStyleAdapter tJJStyleAdapter = this$0.f31446ga;
        if (tJJStyleAdapter != null) {
            tJJStyleAdapter.m31943r().m31810h();
            TJJStyleAdapter tJJStyleAdapter2 = this$0.f31446ga;
            if (tJJStyleAdapter2 != null) {
                BaseLoadMoreModule.m31824a(tJJStyleAdapter2.m31943r(), false, 1, null);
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
    public final void m10869a(List<String> list) {
        TJJStyleAdapter tJJStyleAdapter = this.f31446ga;
        if (tJJStyleAdapter != null) {
            tJJStyleAdapter.m31976b(list);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }
}
