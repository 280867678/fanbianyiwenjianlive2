package com.hex.wanshiwu.v2.nidongde.p358kh.p359hj;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListWithToolBarFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHApi;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCommonRequest;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHHeJiCategory;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHHeJiCategoryResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.collection.KHCollectionActivity;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p227l.p229b.C1934e;
import us.ljj.vip01.C5413R;

/* compiled from: KHHeJiListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.hj.KHHeJiListFragment */
/* loaded from: classes2.dex */
public final class KHHeJiListFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30024fa = new Companion(null);

    /* renamed from: ga */
    public KHCategoryListAdapter f30025ga;

    /* renamed from: ha */
    public int f30026ha;

    /* compiled from: KHHeJiListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.hj.KHHeJiListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KHHeJiListFragment m13236a() {
            return new KHHeJiListFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        View R = m38794R();
        View view = null;
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.kh_bg));
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        view.setBackgroundColor(m38807G().getColor(R.color.kh_toolbar));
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
        KHCategoryListAdapter kHCategoryListAdapter = this.f30025ga;
        if (kHCategoryListAdapter != null) {
            return kHCategoryListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14511a(6.0f));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30025ga = new KHCategoryListAdapter(this, R.layout.kh_category_item);
        KHCategoryListAdapter kHCategoryListAdapter = this.f30025ga;
        if (kHCategoryListAdapter != null) {
            kHCategoryListAdapter.m31943r().m31815c(false);
            KHCategoryListAdapter kHCategoryListAdapter2 = this.f30025ga;
            if (kHCategoryListAdapter2 != null) {
                kHCategoryListAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.l.b.a
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        KHHeJiListFragment.m13240a(KHHeJiListFragment.this, baseQuickAdapter, view, i);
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
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: Va */
    public void mo9796Va() {
        super.mo9796Va();
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.l.b.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KHHeJiListFragment.m13241a(KHHeJiListFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText("合集");
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.white));
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.white)));
    }

    /* renamed from: Wa */
    public final void m13243Wa() {
        if (KHApi.f29992a.m13265a() != null) {
            Map<String, String> headers = KHUtil.m13048c();
            KHCommonRequest a = KHUtil.m13050a((Map<String, Object>) null);
            Intrinsics.m3934a(a);
            Intrinsics.m3926b(a, "buildRequestParams(null)!!");
            CompositeDisposable compositeDisposable = this.f29027ca;
            KHApi a2 = KHApi.f29992a.m13265a();
            Intrinsics.m3934a(a2);
            Intrinsics.m3926b(headers, "headers");
            compositeDisposable.mo5602b(a2.m13269i(headers, a).m5665a(C1934e.f7999a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.l.b.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHHeJiListFragment.m13237a(KHHeJiListFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.l.b.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHHeJiListFragment.m13238a(KHHeJiListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.kh_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f30026ha = 0;
        m13243Wa();
    }

    /* renamed from: a */
    public static final void m13241a(KHHeJiListFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.kh_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.l.b.d
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                KHHeJiListFragment.m13239a(KHHeJiListFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.kh_bg));
    }

    /* renamed from: a */
    public static final void m13239a(KHHeJiListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m13240a(KHHeJiListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        KHHeJiCategory kHHeJiCategory = obj instanceof KHHeJiCategory ? (KHHeJiCategory) obj : null;
        if (kHHeJiCategory != null) {
            KHCollectionActivity.Companion companion = KHCollectionActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m13258a(Ca, kHHeJiCategory.getChannelIdStrings(), kHHeJiCategory.getChannelGroupName(), 4));
        }
    }

    /* renamed from: a */
    public static final List m13242a(KHResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((KHHeJiCategoryResponse) it.getData()).getRecords();
    }

    /* renamed from: a */
    public static final void m13237a(KHHeJiListFragment this$0, List list) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        KHCategoryListAdapter kHCategoryListAdapter = this$0.f30025ga;
        if (kHCategoryListAdapter != null) {
            kHCategoryListAdapter.m31943r().m31810h();
            KHCategoryListAdapter kHCategoryListAdapter2 = this$0.f30025ga;
            if (kHCategoryListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(kHCategoryListAdapter2.m31943r(), false, 1, null);
                KHCategoryListAdapter kHCategoryListAdapter3 = this$0.f30025ga;
                if (kHCategoryListAdapter3 != null) {
                    kHCategoryListAdapter3.m31976b(list);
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

    /* renamed from: a */
    public static final void m13238a(KHHeJiListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        KHCategoryListAdapter kHCategoryListAdapter = this$0.f30025ga;
        if (kHCategoryListAdapter != null) {
            kHCategoryListAdapter.m31943r().m31810h();
            KHCategoryListAdapter kHCategoryListAdapter2 = this$0.f30025ga;
            if (kHCategoryListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(kHCategoryListAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("adapter");
            throw null;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }
}
