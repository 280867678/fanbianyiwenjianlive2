package com.hex.wanshiwu.v2.nidongde.p363mt.actor;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.MTApi;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2Actor;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2ActorResponse;
import com.hex.wanshiwu.v2.nidongde.p363mt.video.MTVideoActivity;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.MaterialHeader;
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
import p013c.p059c.p060a.p072g.p077c.p280u.p281a.C2280d;
import us.ljj.vip01.C5413R;

/* compiled from: MTActorsFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.actor.MTActorsFragment */
/* loaded from: classes2.dex */
public final class MTActorsFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31012fa = new Companion(null);

    /* renamed from: ga */
    public int f31013ga;

    /* renamed from: ha */
    public MTActorsAdapter f31014ha;

    /* compiled from: MTActorsFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.mt.actor.MTActorsFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MTActorsFragment m11892a() {
            return new MTActorsFragment();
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
        return new GridLayoutManager(m38810Ea(), 4);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        MTActorsAdapter mTActorsAdapter = this.f31014ha;
        if (mTActorsAdapter != null) {
            return mTActorsAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), true, 0, 0, 12, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31014ha = new MTActorsAdapter(this, R.layout.mm_dashboard_item);
        MTActorsAdapter mTActorsAdapter = this.f31014ha;
        if (mTActorsAdapter != null) {
            mTActorsAdapter.m31943r().m31815c(true);
            MTActorsAdapter mTActorsAdapter2 = this.f31014ha;
            if (mTActorsAdapter2 != null) {
                mTActorsAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.u.a.b
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        MTActorsFragment.m11897a(MTActorsFragment.this);
                    }
                });
                MTActorsAdapter mTActorsAdapter3 = this.f31014ha;
                if (mTActorsAdapter3 != null) {
                    mTActorsAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.u.a.e
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            MTActorsFragment.m11895a(MTActorsFragment.this, baseQuickAdapter, view, i);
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
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: Va */
    public final void m11899Va() {
        if (MTApi.f31015a.m11888a() != null) {
            final int i = this.f31013ga + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            MTApi a = MTApi.f31015a.m11888a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m11890b(AppConst.MTConfig.f28850a + "/api.php/provide/actor/?ac=detail&pg=" + i).m5665a(C2280d.f8383a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.u.a.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MTActorsFragment.m11896a(MTActorsFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.u.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MTActorsFragment.m11894a(MTActorsFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m38810Ea());
        materialHeader.m8576b(R.color.mm_primary_color);
        refreshLayout.m8541a(materialHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.mm_default_bg_color));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8548a(0, 300, 2.0f, true);
        }
        this.f31013ga = 0;
        m11899Va();
    }

    /* renamed from: a */
    public static final void m11897a(MTActorsFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11899Va();
    }

    /* renamed from: a */
    public static final void m11895a(MTActorsFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        MTV2Actor mTV2Actor = obj instanceof MTV2Actor ? (MTV2Actor) obj : null;
        if (mTV2Actor != null) {
            MTVideoActivity.Companion companion = MTVideoActivity.Companion;
            Context Ea = this$0.m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            this$0.m38757b(companion.m11851a(Ea, mTV2Actor.getActor_name()));
        }
    }

    /* renamed from: a */
    public static final List m11893a(MTV2ActorResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getList();
    }

    /* renamed from: a */
    public static final void m11896a(MTActorsFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        MTActorsAdapter mTActorsAdapter = this$0.f31014ha;
        if (mTActorsAdapter != null) {
            mTActorsAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m11898a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11894a(MTActorsFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        MTActorsAdapter mTActorsAdapter = this$0.f31014ha;
        if (mTActorsAdapter != null) {
            mTActorsAdapter.m31943r().m31810h();
            MTActorsAdapter mTActorsAdapter2 = this$0.f31014ha;
            if (mTActorsAdapter2 != null) {
                BaseLoadMoreModule.m31824a(mTActorsAdapter2.m31943r(), false, 1, null);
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
    public final void m11898a(int i, List<MTV2Actor> list) {
        if (list.isEmpty()) {
            MTActorsAdapter mTActorsAdapter = this.f31014ha;
            if (mTActorsAdapter != null) {
                mTActorsAdapter.m31943r().m31810h();
                MTActorsAdapter mTActorsAdapter2 = this.f31014ha;
                if (mTActorsAdapter2 != null) {
                    BaseLoadMoreModule.m31824a(mTActorsAdapter2.m31943r(), false, 1, null);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                MTActorsAdapter mTActorsAdapter3 = this.f31014ha;
                if (mTActorsAdapter3 != null) {
                    mTActorsAdapter3.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                MTActorsAdapter mTActorsAdapter4 = this.f31014ha;
                if (mTActorsAdapter4 != null) {
                    mTActorsAdapter4.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f31013ga = i;
        }
    }
}
