package com.hex.wanshiwu.v2.nidongde.tjj.fenlei;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.avfan.api.AVFApi;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJHomeContentModel;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJHomeContentResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJHomeContentResponseType;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJZhuanTi;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p099D.p100a.C1192a;
import p013c.p059c.p060a.p072g.p077c.p099D.p100a.C1197f;
import us.ljj.vip01.C5413R;

/* compiled from: TJJFenLeiFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tjj.fenlei.TJJFenLeiFragment */
/* loaded from: classes2.dex */
public final class TJJFenLeiFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31439fa = new Companion(null);

    /* renamed from: ga */
    public TJJFenLeiAdapter f31440ga;

    /* compiled from: TJJFenLeiFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tjj.fenlei.TJJFenLeiFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TJJFenLeiFragment m10888a() {
            return new TJJFenLeiFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_zyd_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), 2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        TJJFenLeiAdapter tJJFenLeiAdapter = this.f31440ga;
        if (tJJFenLeiAdapter != null) {
            return tJJFenLeiAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(6.0f), false, 0, 0, 14, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31440ga = new TJJFenLeiAdapter(this, R.layout.tjj_zhuan_ti_item);
        TJJFenLeiAdapter tJJFenLeiAdapter = this.f31440ga;
        if (tJJFenLeiAdapter != null) {
            tJJFenLeiAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.D.a.b
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    TJJFenLeiFragment.m10894a(TJJFenLeiFragment.this, baseQuickAdapter, view, i);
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

    /* renamed from: Va */
    public final void m10896Va() {
        if (AVFApi.f29312a.m14248a() != null && AVFApi.f29312a.m14248a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            AVFApi a = AVFApi.f29312a.m14248a();
            Intrinsics.m3934a(a);
            Integer HOME_CONTENT_CLASSIFY_ID = AppConst.TJJConfig.f28915a;
            Intrinsics.m3926b(HOME_CONTENT_CLASSIFY_ID, "HOME_CONTENT_CLASSIFY_ID");
            compositeDisposable.mo5602b(a.m14251b(HOME_CONTENT_CLASSIFY_ID.intValue()).m5665a(C1197f.f7184a).m5665a(C1192a.f7179a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.D.a.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TJJFenLeiFragment.m10891a(TJJFenLeiFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.D.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TJJFenLeiFragment.m10892a(TJJFenLeiFragment.this, (Throwable) obj);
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

    /* renamed from: b */
    public final void m10889b(List<TJJZhuanTi> list) {
        TJJFenLeiAdapter tJJFenLeiAdapter = this.f31440ga;
        if (tJJFenLeiAdapter != null) {
            tJJFenLeiAdapter.m31976b(list);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m10896Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.avf_bg);
        classicsHeader.m8582b(R.color.white);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.D.a.c
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                TJJFenLeiFragment.m10893a(TJJFenLeiFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.avf_bg));
    }

    /* renamed from: a */
    public static final void m10893a(TJJFenLeiFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m10894a(TJJFenLeiFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        TJJZhuanTi tJJZhuanTi = obj instanceof TJJZhuanTi ? (TJJZhuanTi) obj : null;
        if (tJJZhuanTi != null) {
            AVFVideosActivity.Companion companion = AVFVideosActivity.Companion;
            Context Ea = this$0.m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            this$0.m38757b(companion.m14096a(Ea, tJJZhuanTi.getChoiceId(), tJJZhuanTi.getChoiceTitle(), 2));
        }
    }

    /* renamed from: a */
    public static final List m10895a(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        List<TJJHomeContentModel> list = ((TJJHomeContentResponse) it.deserialization(new TJJHomeContentResponseType())).getList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int type = ((TJJHomeContentModel) obj).getType();
            Integer num = AppConst.TJJConfig.f28916b;
            if (num != null && type == num.intValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final List m10890a(List it) {
        Intrinsics.m3923c(it, "it");
        List<TJJZhuanTi> videoChoiceList = ((TJJHomeContentModel) it.get(0)).getVideoChoiceList();
        Intrinsics.m3934a(videoChoiceList);
        return videoChoiceList;
    }

    /* renamed from: a */
    public static final void m10891a(TJJFenLeiFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TJJFenLeiAdapter tJJFenLeiAdapter = this$0.f31440ga;
        if (tJJFenLeiAdapter != null) {
            tJJFenLeiAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10889b(it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10892a(TJJFenLeiFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TJJFenLeiAdapter tJJFenLeiAdapter = this$0.f31440ga;
        if (tJJFenLeiAdapter != null) {
            tJJFenLeiAdapter.m31943r().m31810h();
            TJJFenLeiAdapter tJJFenLeiAdapter2 = this$0.f31440ga;
            if (tJJFenLeiAdapter2 != null) {
                BaseLoadMoreModule.m31824a(tJJFenLeiAdapter2.m31943r(), false, 1, null);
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
