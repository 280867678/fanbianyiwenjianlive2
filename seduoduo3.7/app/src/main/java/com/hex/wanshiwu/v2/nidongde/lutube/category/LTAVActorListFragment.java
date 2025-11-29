package com.hex.wanshiwu.v2.nidongde.lutube.category;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.lutube.api.LTApi;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTAvActorModel;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTAvActorsModel;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.p362av.LTAVActorVideosActivity;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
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
import p013c.p059c.p060a.p072g.p077c.p260q.p262b.C2157m;
import us.ljj.vip01.C5413R;

/* compiled from: LTAVActorListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.category.LTAVActorListFragment */
/* loaded from: classes2.dex */
public final class LTAVActorListFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30633fa = new Companion(null);

    /* renamed from: ga */
    public LTAVActorListAdapter f30634ga;

    /* renamed from: ha */
    public int f30635ha;

    /* renamed from: ia */
    public boolean f30636ia = true;

    /* renamed from: ja */
    public int f30637ja;

    /* compiled from: LTAVActorListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.category.LTAVActorListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LTAVActorListFragment m12384a(int i) {
            LTAVActorListFragment lTAVActorListFragment = new LTAVActorListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            lTAVActorListFragment.m38703m(bundle);
            return lTAVActorListFragment;
        }
    }

    /* renamed from: a */
    public static final List m12389a(LTResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LTAvActorsModel) it.getResponse()).getActors();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f30637ja = j.getInt("key_activity_param_platform");
            this.f30636ia = LTPlatformUtil.m12243a(this.f30637ja);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new StaggeredGridLayoutManager(4, 1);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(15.0f), true, 0, 0, 12, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30634ga = new LTAVActorListAdapter(this, this.f30636ia, R.layout.lt_av_avator_item);
        LTAVActorListAdapter lTAVActorListAdapter = this.f30634ga;
        if (lTAVActorListAdapter != null) {
            lTAVActorListAdapter.m31943r().m31815c(true);
            LTAVActorListAdapter lTAVActorListAdapter2 = this.f30634ga;
            if (lTAVActorListAdapter2 != null) {
                lTAVActorListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.q.b.l
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        LTAVActorListFragment.m12388a(LTAVActorListFragment.this);
                    }
                });
                LTAVActorListAdapter lTAVActorListAdapter3 = this.f30634ga;
                if (lTAVActorListAdapter3 != null) {
                    lTAVActorListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.q.b.c
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            LTAVActorListFragment.m12386a(LTAVActorListFragment.this, baseQuickAdapter, view, i);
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
    public final void m12391Va() {
        if (LTApi.f30612a.m12406a() != null) {
            final int i = this.f30635ha + 1;
            String a = LutubeHandler.f29618a.m13787a(i);
            CompositeDisposable compositeDisposable = this.f29027ca;
            LTApi a2 = LTApi.f30612a.m12406a();
            Intrinsics.m3934a(a2);
            compositeDisposable.mo5602b(a2.m12409h(LutubeHandler.f29618a.m13767j(), a).m5687b(C2157m.f8245a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.q.b.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LTAVActorListFragment.m12387a(LTAVActorListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.q.b.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LTAVActorListFragment.m12385a(LTAVActorListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f30635ha = 0;
        m12391Va();
    }

    /* renamed from: a */
    public static final void m12387a(LTAVActorListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LTAVActorListAdapter lTAVActorListAdapter = this$0.f30634ga;
        if (lTAVActorListAdapter != null) {
            lTAVActorListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m12390a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public LTAVActorListAdapter mo9175Oa() {
        LTAVActorListAdapter lTAVActorListAdapter = this.f30634ga;
        if (lTAVActorListAdapter != null) {
            return lTAVActorListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12385a(LTAVActorListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LTAVActorListAdapter lTAVActorListAdapter = this$0.f30634ga;
        if (lTAVActorListAdapter != null) {
            lTAVActorListAdapter.m31943r().m31810h();
            LTAVActorListAdapter lTAVActorListAdapter2 = this$0.f30634ga;
            if (lTAVActorListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(lTAVActorListAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("adapter");
            throw null;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(!this.f30636ia ? R.color.nana_common_bg : R.color.white));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m38810Ea());
        materialHeader.m8576b(R.color.mm_primary_color);
        refreshLayout.m8541a(materialHeader);
    }

    /* renamed from: a */
    public static final void m12388a(LTAVActorListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12391Va();
    }

    /* renamed from: a */
    public static final void m12386a(LTAVActorListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LTAvActorModel lTAvActorModel = obj instanceof LTAvActorModel ? (LTAvActorModel) obj : null;
        if (lTAvActorModel != null) {
            Context Ea = this$0.m38810Ea();
            LTAVActorVideosActivity.Companion companion = LTAVActorVideosActivity.Companion;
            Context Ea2 = this$0.m38810Ea();
            Intrinsics.m3926b(Ea2, "requireContext()");
            Ea.startActivity(companion.m12403a(Ea2, lTAvActorModel.getActor_name(), String.valueOf(lTAvActorModel.getActor_id()), this$0.f30637ja));
        }
    }

    /* renamed from: a */
    public final void m12390a(int i, List<LTAvActorModel> list) {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        if (i == 1) {
            LTAVActorListAdapter lTAVActorListAdapter = this.f30634ga;
            if (lTAVActorListAdapter != null) {
                lTAVActorListAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            LTAVActorListAdapter lTAVActorListAdapter2 = this.f30634ga;
            if (lTAVActorListAdapter2 != null) {
                lTAVActorListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f30635ha = i;
    }
}
