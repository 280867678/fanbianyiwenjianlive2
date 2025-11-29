package com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.zhuanti;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoApi;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassify;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassifyResponse;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p142N.p143a.p148e.C1443a;
import us.ljj.vip01.C5413R;

/* compiled from: XiongMaoAVZhuanTiFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.zhuanti.XiongMaoAVZhuanTiFragment */
/* loaded from: classes2.dex */
public final class XiongMaoAVZhuanTiFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31920fa = new Companion(null);

    /* renamed from: ga */
    public int f31921ga;

    /* renamed from: ha */
    public XiongMaoZhuanTiAdapter f31922ha;

    /* compiled from: XiongMaoAVZhuanTiFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.zhuanti.XiongMaoAVZhuanTiFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiongMaoAVZhuanTiFragment m9884a() {
            return new XiongMaoAVZhuanTiFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_videos_list;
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
        XiongMaoZhuanTiAdapter xiongMaoZhuanTiAdapter = this.f31922ha;
        if (xiongMaoZhuanTiAdapter != null) {
            return xiongMaoZhuanTiAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(4), 0, 4, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31922ha = new XiongMaoZhuanTiAdapter(this, R.layout.zyd_category_item);
        XiongMaoZhuanTiAdapter xiongMaoZhuanTiAdapter = this.f31922ha;
        if (xiongMaoZhuanTiAdapter != null) {
            xiongMaoZhuanTiAdapter.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.N.a.e.d
                @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                /* renamed from: a */
                public final void mo10726a() {
                    XiongMaoAVZhuanTiFragment.m9889a(XiongMaoAVZhuanTiFragment.this);
                }
            });
            XiongMaoZhuanTiAdapter xiongMaoZhuanTiAdapter2 = this.f31922ha;
            if (xiongMaoZhuanTiAdapter2 != null) {
                xiongMaoZhuanTiAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.N.a.e.e
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        XiongMaoAVZhuanTiFragment.m9887a(XiongMaoAVZhuanTiFragment.this, baseQuickAdapter, view, i);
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

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m9892Va() {
        if (XiongMaoApi.f31878a.m9980a() != null) {
            final int i = this.f31921ga + 1;
            this.f29027ca.mo5602b(m9885d(i).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.N.a.e.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoAVZhuanTiFragment.m9888a(XiongMaoAVZhuanTiFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.N.a.e.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoAVZhuanTiFragment.m9886a(XiongMaoAVZhuanTiFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: d */
    public final Single<List<XiongMaoVideoClassify>> m9885d(int i) {
        XiongMaoApi a = XiongMaoApi.f31878a.m9980a();
        Intrinsics.m3934a(a);
        Single a2 = a.m9989a(3, 0, i).m5665a(C1443a.f7455a);
        Intrinsics.m3926b(a2, "XiongMaoApi.api!!.fetchVideoClassify(3, 0, page).map {\n            it.data.list\n        }");
        return a2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31921ga = 0;
        m9892Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.hg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: a */
    public static final void m9889a(XiongMaoAVZhuanTiFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9892Va();
    }

    /* renamed from: a */
    public static final void m9887a(XiongMaoAVZhuanTiFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XiongMaoVideoClassify xiongMaoVideoClassify = obj instanceof XiongMaoVideoClassify ? (XiongMaoVideoClassify) obj : null;
        if (xiongMaoVideoClassify != null) {
            XiongMaoAVZhuanTiDetailActivity.Companion companion = XiongMaoAVZhuanTiDetailActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m9893a(Ca, String.valueOf(xiongMaoVideoClassify.getId())));
        }
    }

    /* renamed from: a */
    public static final List m9890a(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((XiongMaoVideoClassifyResponse) it.getData()).getList();
    }

    /* renamed from: a */
    public static final void m9888a(XiongMaoAVZhuanTiFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XiongMaoZhuanTiAdapter xiongMaoZhuanTiAdapter = this$0.f31922ha;
        if (xiongMaoZhuanTiAdapter != null) {
            xiongMaoZhuanTiAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m9891a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9886a(XiongMaoAVZhuanTiFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        XiongMaoZhuanTiAdapter xiongMaoZhuanTiAdapter = this$0.f31922ha;
        if (xiongMaoZhuanTiAdapter != null) {
            xiongMaoZhuanTiAdapter.m31943r().m31810h();
            XiongMaoZhuanTiAdapter xiongMaoZhuanTiAdapter2 = this$0.f31922ha;
            if (xiongMaoZhuanTiAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xiongMaoZhuanTiAdapter2.m31943r(), false, 1, null);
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
    public final void m9891a(int i, List<XiongMaoVideoClassify> list) {
        if (list.isEmpty()) {
            XiongMaoZhuanTiAdapter xiongMaoZhuanTiAdapter = this.f31922ha;
            if (xiongMaoZhuanTiAdapter != null) {
                BaseLoadMoreModule.m31824a(xiongMaoZhuanTiAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            XiongMaoZhuanTiAdapter xiongMaoZhuanTiAdapter2 = this.f31922ha;
            if (xiongMaoZhuanTiAdapter2 != null) {
                xiongMaoZhuanTiAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            XiongMaoZhuanTiAdapter xiongMaoZhuanTiAdapter3 = this.f31922ha;
            if (xiongMaoZhuanTiAdapter3 != null) {
                xiongMaoZhuanTiAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31921ga = i;
    }
}
