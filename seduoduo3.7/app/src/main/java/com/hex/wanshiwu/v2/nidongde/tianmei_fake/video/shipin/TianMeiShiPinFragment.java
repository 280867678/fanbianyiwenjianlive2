package com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.shipin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeApi;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeFenLei;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeFenLeiResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.fenlei.TianMeiFenLeiAdapter;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.videolist.TianMeiFakeVideoListActivity;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p089C.p092c.p096d.C1182d;
import us.ljj.vip01.C5413R;

/* compiled from: TianMeiShiPinFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.shipin.TianMeiShiPinFragment */
/* loaded from: classes2.dex */
public final class TianMeiShiPinFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31421fa = new Companion(null);

    /* renamed from: ga */
    public int f31422ga;
    @NotNull

    /* renamed from: ha */
    public String f31423ha = "";

    /* renamed from: ia */
    public TianMeiFenLeiAdapter f31424ia;

    /* compiled from: TianMeiShiPinFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.shipin.TianMeiShiPinFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TianMeiShiPinFragment m10917a() {
            TianMeiShiPinFragment tianMeiShiPinFragment = new TianMeiShiPinFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", "");
            tianMeiShiPinFragment.m38703m(bundle);
            return tianMeiShiPinFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        String string = m38812Da().getString("LT_VIDEOS_PATH_KEY");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f31423ha = string;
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
        TianMeiFenLeiAdapter tianMeiFenLeiAdapter = this.f31424ia;
        if (tianMeiFenLeiAdapter != null) {
            return tianMeiFenLeiAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31424ia = new TianMeiFenLeiAdapter(this, R.layout.tian_mei_fake_shi_pin_item);
        TianMeiFenLeiAdapter tianMeiFenLeiAdapter = this.f31424ia;
        if (tianMeiFenLeiAdapter != null) {
            tianMeiFenLeiAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.C.c.d.c
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    TianMeiShiPinFragment.m10919a(TianMeiShiPinFragment.this, baseQuickAdapter, view, i);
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
    public final void m10923Va() {
        if (TianMeiFakeApi.f31363a.m11035a() != null) {
            final int i = this.f31422ga + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            TianMeiFakeApi a = TianMeiFakeApi.f31363a.m11035a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(TianMeiFakeApi.DefaultImpls.m11030a(a, null, 1, null).m5665a(C1182d.f7167a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.C.c.d.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TianMeiShiPinFragment.m10920a(TianMeiShiPinFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.C.c.d.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TianMeiShiPinFragment.m10918a(TianMeiShiPinFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.you_shou_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31422ga = 0;
        m10923Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.you_shou_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.you_shou_bg));
    }

    /* renamed from: a */
    public static final void m10919a(TianMeiShiPinFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        TianMeiFakeFenLei tianMeiFakeFenLei = obj instanceof TianMeiFakeFenLei ? (TianMeiFakeFenLei) obj : null;
        if (tianMeiFakeFenLei != null) {
            TianMeiFakeVideoListActivity.Companion companion = TianMeiFakeVideoListActivity.Companion;
            Context Ea = this$0.m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            this$0.m38757b(companion.m10915a(Ea, "DATA_FROM_XI_LIE", tianMeiFakeFenLei.getId()));
        }
    }

    /* renamed from: a */
    public static final List m10921a(TianMeiFakeResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((TianMeiFakeFenLeiResponse) it.getData()).getCates();
    }

    /* renamed from: a */
    public static final void m10920a(TianMeiShiPinFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TianMeiFenLeiAdapter tianMeiFenLeiAdapter = this$0.f31424ia;
        if (tianMeiFenLeiAdapter != null) {
            tianMeiFenLeiAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10922a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10918a(TianMeiShiPinFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TianMeiFenLeiAdapter tianMeiFenLeiAdapter = this$0.f31424ia;
        if (tianMeiFenLeiAdapter != null) {
            tianMeiFenLeiAdapter.m31943r().m31810h();
            TianMeiFenLeiAdapter tianMeiFenLeiAdapter2 = this$0.f31424ia;
            if (tianMeiFenLeiAdapter2 != null) {
                BaseLoadMoreModule.m31824a(tianMeiFenLeiAdapter2.m31943r(), false, 1, null);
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
    public final void m10922a(int i, List<TianMeiFakeFenLei> list) {
        if (list.isEmpty()) {
            TianMeiFenLeiAdapter tianMeiFenLeiAdapter = this.f31424ia;
            if (tianMeiFenLeiAdapter != null) {
                BaseLoadMoreModule.m31824a(tianMeiFenLeiAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            TianMeiFenLeiAdapter tianMeiFenLeiAdapter2 = this.f31424ia;
            if (tianMeiFenLeiAdapter2 != null) {
                tianMeiFenLeiAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            TianMeiFenLeiAdapter tianMeiFenLeiAdapter3 = this.f31424ia;
            if (tianMeiFenLeiAdapter3 != null) {
                tianMeiFenLeiAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31422ga = i;
    }
}
