package com.hex.wanshiwu.v2.nidongde.zhibo.juhe;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.zhibo.actor.ZBActorActivity;
import com.hex.wanshiwu.v2.nidongde.zhibo.api.ZhiBoApi;
import com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBFirstJuHeCategoriesResponse;
import com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBFirstJuHeCategory;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p173T.p175b.C1615a;
import us.ljj.vip01.C5413R;

/* compiled from: ZBJuHeFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.juhe.ZBJuHeFragment */
/* loaded from: classes2.dex */
public final class ZBJuHeFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f32167fa = new Companion(null);

    /* renamed from: ga */
    public ZBJuHeAdapter f32168ga;

    /* renamed from: ha */
    public int f32169ha = 1;

    /* renamed from: ia */
    public String f32170ia;

    /* compiled from: ZBJuHeFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.juhe.ZBJuHeFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ZBJuHeFragment m9282a(int i) {
            ZBJuHeFragment zBJuHeFragment = new ZBJuHeFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            zBJuHeFragment.m38703m(bundle);
            return zBJuHeFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            this.f32169ha = j.getInt("key_activity_param_1");
        }
        if (this.f32169ha == 1) {
            String SECOND_TAB_API = AppConst.ZhiBoConfig.f29006b;
            Intrinsics.m3926b(SECOND_TAB_API, "SECOND_TAB_API");
            this.f32170ia = Intrinsics.m3930a(StringsKt__StringsKt.m3670c(SECOND_TAB_API, "/", null, 2, null), (Object) "/");
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), PadUtil.m8918a(m38810Ea()) ? 6 : 4);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        ZBJuHeAdapter zBJuHeAdapter = this.f32168ga;
        if (zBJuHeAdapter != null) {
            return zBJuHeAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14510a(24), false, 0, 0, 14, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f32168ga = new ZBJuHeAdapter(this, R.layout.zb_ju_he_category_item);
        ZBJuHeAdapter zBJuHeAdapter = this.f32168ga;
        if (zBJuHeAdapter != null) {
            zBJuHeAdapter.m31943r().m31815c(false);
            ZBJuHeAdapter zBJuHeAdapter2 = this.f32168ga;
            if (zBJuHeAdapter2 != null) {
                zBJuHeAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.T.b.b
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        ZBJuHeFragment.m9286a(ZBJuHeFragment.this, baseQuickAdapter, view, i);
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

    /* renamed from: Va */
    public final Single<List<ZBFirstJuHeCategory>> m9290Va() {
        int i = this.f32169ha;
        String SECOND_TAB_API = AppConst.ZhiBoConfig.f29006b;
        Intrinsics.m3926b(SECOND_TAB_API, "SECOND_TAB_API");
        ZhiBoApi a = ZhiBoApi.f32160a.m9294a();
        Intrinsics.m3934a(a);
        Single a2 = a.m9296b(SECOND_TAB_API).m5665a(C1615a.f7645a);
        Intrinsics.m3926b(a2, "{\n                url = com.hex.wanshiwu.v2.config.AppConst.ZhiBoConfig.SECOND_TAB_API\n                ZhiBoApi.api!!.fetchFirstJuHeCategory(url)\n                        .map {\n                            it.pingtai\n                        }\n            }");
        return a2;
    }

    /* renamed from: Wa */
    public final void m9289Wa() {
        if (ZhiBoApi.f32160a.m9294a() != null) {
            this.f29027ca.mo5602b(m9290Va().m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.T.b.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ZBJuHeFragment.m9284a(ZBJuHeFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.T.b.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ZBJuHeFragment.m9285a(ZBJuHeFragment.this, (Throwable) obj);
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
        m9289Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        refreshLayout.m8541a(new ClassicsHeader(m38810Ea()));
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.kh_bg));
    }

    /* renamed from: a */
    public static final void m9286a(ZBJuHeFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        ZBFirstJuHeCategory zBFirstJuHeCategory = obj instanceof ZBFirstJuHeCategory ? (ZBFirstJuHeCategory) obj : null;
        if (zBFirstJuHeCategory != null) {
            ZBActorActivity.Companion companion = ZBActorActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            String str = this$0.f32170ia;
            if (str != null) {
                this$0.m38757b(companion.m9309a(Ca, Intrinsics.m3930a(str, (Object) zBFirstJuHeCategory.getAddress()), zBFirstJuHeCategory.getTitle(), this$0.f32169ha));
            } else {
                Intrinsics.m3918f("baseUrl");
                throw null;
            }
        }
    }

    /* renamed from: a */
    public static final List m9287a(ZBFirstJuHeCategoriesResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getPingtai();
    }

    /* renamed from: a */
    public static final void m9284a(ZBJuHeFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        ZBJuHeAdapter zBJuHeAdapter = this$0.f32168ga;
        if (zBJuHeAdapter != null) {
            zBJuHeAdapter.m31943r().m31810h();
            ZBJuHeAdapter zBJuHeAdapter2 = this$0.f32168ga;
            if (zBJuHeAdapter2 != null) {
                BaseLoadMoreModule.m31824a(zBJuHeAdapter2.m31943r(), false, 1, null);
                Intrinsics.m3926b(it, "it");
                this$0.m9283a(it);
                return;
            }
            Intrinsics.m3918f("adapter");
            throw null;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9285a(ZBJuHeFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        ZBJuHeAdapter zBJuHeAdapter = this$0.f32168ga;
        if (zBJuHeAdapter != null) {
            zBJuHeAdapter.m31943r().m31810h();
            ZBJuHeAdapter zBJuHeAdapter2 = this$0.f32168ga;
            if (zBJuHeAdapter2 != null) {
                BaseLoadMoreModule.m31824a(zBJuHeAdapter2.m31943r(), false, 1, null);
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
    public final void m9283a(List<ZBFirstJuHeCategory> list) {
        if (list.isEmpty()) {
            ZBJuHeAdapter zBJuHeAdapter = this.f32168ga;
            if (zBJuHeAdapter != null) {
                BaseLoadMoreModule.m31824a(zBJuHeAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            ZBJuHeAdapter zBJuHeAdapter2 = this.f32168ga;
            if (zBJuHeAdapter2 != null) {
                zBJuHeAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
    }
}
