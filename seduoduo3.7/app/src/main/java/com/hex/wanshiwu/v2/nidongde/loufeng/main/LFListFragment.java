package com.hex.wanshiwu.v2.nidongde.loufeng.main;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.Loufeng;
import com.hex.wanshiwu.v2.nidongde.loufeng.LouFengActivity;
import com.hex.wanshiwu.v2.nidongde.loufeng.api.LFApi;
import com.hex.wanshiwu.v2.nidongde.loufeng.api.LFInfo;
import com.hex.wanshiwu.v2.nidongde.loufeng.api.LFListResponse;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: LFListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.main.LFListFragment */
/* loaded from: classes2.dex */
public final class LFListFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30431fa = new Companion(null);

    /* renamed from: ga */
    public LFListAdapter f30432ga;

    /* renamed from: ha */
    public int f30433ha;
    @NotNull

    /* renamed from: ia */
    public String f30434ia = "";
    @NotNull

    /* renamed from: ja */
    public String f30435ja = "";

    /* compiled from: LFListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.main.LFListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LFListFragment m12626a(@NotNull String param1, @NotNull String param2) {
            Intrinsics.m3923c(param1, "param1");
            Intrinsics.m3923c(param2, "param2");
            LFListFragment lFListFragment = new LFListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", param1);
            bundle.putString("key_activity_param_2", param2);
            lFListFragment.m38703m(bundle);
            return lFListFragment;
        }
    }

    /* renamed from: a */
    public static final void m12632a(LFListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12635Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            String string = j.getString("key_activity_param_1");
            Intrinsics.m3934a((Object) string);
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_1)!!");
            this.f30434ia = string;
            String string2 = j.getString("key_activity_param_2");
            Intrinsics.m3934a((Object) string2);
            Intrinsics.m3926b(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_2)!!");
            this.f30435ja = string2;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new StaggeredGridLayoutManager(2, 1);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        LFListAdapter lFListAdapter = this.f30432ga;
        if (lFListAdapter != null) {
            return lFListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(12.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30432ga = new LFListAdapter(this, R.layout.yabo_video_item);
        LFListAdapter lFListAdapter = this.f30432ga;
        if (lFListAdapter != null) {
            lFListAdapter.m31943r().m31815c(true);
            LFListAdapter lFListAdapter2 = this.f30432ga;
            if (lFListAdapter2 != null) {
                lFListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.o.a.c
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        LFListFragment.m12632a(LFListFragment.this);
                    }
                });
                LFListAdapter lFListAdapter3 = this.f30432ga;
                if (lFListAdapter3 != null) {
                    lFListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.o.a.g
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            LFListFragment.m12630a(LFListFragment.this, baseQuickAdapter, view, i);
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

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m12636Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Wa */
    public final void m12635Wa() {
        LFApi a = LFApi.f30423a.m12640a();
        if (a != null) {
            final int i = this.f30433ha + 1;
            String requestParams = Loufeng.m13793a(i, Integer.parseInt(this.f30435ja), Integer.parseInt(this.f30434ia));
            CompositeDisposable compositeDisposable = this.f29027ca;
            Intrinsics.m3926b(requestParams, "requestParams");
            compositeDisposable.mo5602b(a.m12641a(AppConst.LouFengConfig.f28831a + "/apiv286.php?" + System.currentTimeMillis(), requestParams).m5687b(new Function() { // from class: c.c.a.g.c.o.a.f
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return LFListFragment.m12627a(LFListFragment.this, (ResponseBody) obj);
                }
            }).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.o.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LFListFragment.m12631a(LFListFragment.this, i, (LFListResponse) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.o.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LFListFragment.m12628a(LFListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Xa */
    public final void m12634Xa() {
        this.f30433ha = 0;
        m12635Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m12634Xa();
    }

    /* renamed from: a */
    public static final void m12630a(LFListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LFInfo lFInfo = obj instanceof LFInfo ? (LFInfo) obj : null;
        if (lFInfo != null) {
            LouFengActivity.Companion companion = LouFengActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m12652a(Ca, lFInfo.getTitle(), String.valueOf(lFInfo.getId())));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.white);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.o.a.d
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                LFListFragment.m12629a(LFListFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.white));
    }

    /* renamed from: a */
    public static final void m12629a(LFListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final LFListResponse m12627a(LFListFragment this$0, ResponseBody it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        String h = it.m3096h();
        it.close();
        return (LFListResponse) this$0.m14637La().m15432a(Loufeng.m13791b(h), (Class<Object>) LFListResponse.class);
    }

    /* renamed from: a */
    public static final void m12631a(LFListFragment this$0, int i, LFListResponse lFListResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12636Va();
        LFListAdapter lFListAdapter = this$0.f30432ga;
        if (lFListAdapter != null) {
            lFListAdapter.m31943r().m31810h();
            this$0.m12633a(i, lFListResponse.getData());
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12628a(LFListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12636Va();
        LFListAdapter lFListAdapter = this$0.f30432ga;
        if (lFListAdapter != null) {
            lFListAdapter.m31943r().m31810h();
            LFListAdapter lFListAdapter2 = this$0.f30432ga;
            if (lFListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(lFListAdapter2.m31943r(), false, 1, null);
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
    public final void m12633a(int i, List<LFInfo> list) {
        if (list != null) {
            if (i == 1) {
                LFListAdapter lFListAdapter = this.f30432ga;
                if (lFListAdapter != null) {
                    lFListAdapter.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                LFListAdapter lFListAdapter2 = this.f30432ga;
                if (lFListAdapter2 != null) {
                    lFListAdapter2.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f30433ha = i;
        }
    }
}
