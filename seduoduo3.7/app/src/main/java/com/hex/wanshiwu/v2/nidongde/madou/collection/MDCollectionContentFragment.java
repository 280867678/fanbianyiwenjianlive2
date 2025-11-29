package com.hex.wanshiwu.v2.nidongde.madou.collection;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListWithToolBarFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.madou.api.MDApi;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.request.MDFetchCategoryVideosRequest;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDResponse;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideo;
import com.hex.wanshiwu.v2.nidongde.madou.util.MDHandler;
import com.hex.wanshiwu.v2.nidongde.madou.video.MDVideosListAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.util.ExtentionFunc;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p266r.p267a.C2192a;
import us.ljj.vip01.C5413R;

/* compiled from: MDCollectionContentFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.collection.MDCollectionContentFragment */
/* loaded from: classes2.dex */
public final class MDCollectionContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30797fa = new Companion(null);

    /* renamed from: ga */
    public int f30798ga;
    @NotNull

    /* renamed from: ha */
    public String f30799ha = "";

    /* renamed from: ia */
    public MDVideosListAdapter f30800ia;

    /* renamed from: ja */
    public int f30801ja;

    /* compiled from: MDCollectionContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.madou.collection.MDCollectionContentFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MDCollectionContentFragment m12198a(int i, @NotNull String navName) {
            Intrinsics.m3923c(navName, "navName");
            MDCollectionContentFragment mDCollectionContentFragment = new MDCollectionContentFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", navName);
            mDCollectionContentFragment.m38703m(bundle);
            return mDCollectionContentFragment;
        }
    }

    /* renamed from: a */
    public static final void m12202a(MDCollectionContentFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        View R = m38794R();
        View view = null;
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.hg_bg));
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        view.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f30798ga = j.getInt("key_activity_param_1", 0);
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f30799ha = string;
        }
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
        MDVideosListAdapter mDVideosListAdapter = this.f30800ia;
        if (mDVideosListAdapter != null) {
            return mDVideosListAdapter;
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
        this.f30800ia = new MDVideosListAdapter(this, R.layout.hg_index_video_item);
        MDVideosListAdapter mDVideosListAdapter = this.f30800ia;
        if (mDVideosListAdapter != null) {
            mDVideosListAdapter.m31943r().m31815c(true);
            MDVideosListAdapter mDVideosListAdapter2 = this.f30800ia;
            if (mDVideosListAdapter2 != null) {
                mDVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.r.a.d
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        MDCollectionContentFragment.m12204a(MDCollectionContentFragment.this);
                    }
                });
                MDVideosListAdapter mDVideosListAdapter3 = this.f30800ia;
                if (mDVideosListAdapter3 != null) {
                    mDVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.r.a.c
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            MDCollectionContentFragment.m12201a(MDCollectionContentFragment.this, baseQuickAdapter, view, i);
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

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: Va */
    public void mo9796Va() {
        super.mo9796Va();
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.r.a.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MDCollectionContentFragment.m12202a(MDCollectionContentFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText(this.f30799ha);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.black));
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.black)));
    }

    /* renamed from: Wa */
    public final void m12208Wa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Xa */
    public final void m12207Xa() {
        MDApi a = MDApi.f30786a.m12212a();
        if (a != null) {
            final int i = this.f30801ja + 1;
            this.f29027ca.mo5602b(a.m12216b(MDHandler.f30900a.m12091a(), ExtentionFunc.m14710a(new MDFetchCategoryVideosRequest(this.f30798ga, i, 0, 4, null))).m5665a(C2192a.f8285a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.r.a.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MDCollectionContentFragment.m12203a(MDCollectionContentFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.r.a.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MDCollectionContentFragment.m12199a(MDCollectionContentFragment.this, (Throwable) obj);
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
        this.f30801ja = 0;
        m12207Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: a */
    public static final List m12205a(MDResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m12203a(MDCollectionContentFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12208Wa();
        MDVideosListAdapter mDVideosListAdapter = this$0.f30800ia;
        if (mDVideosListAdapter != null) {
            mDVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m12206a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12199a(MDCollectionContentFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12208Wa();
        MDVideosListAdapter mDVideosListAdapter = this$0.f30800ia;
        if (mDVideosListAdapter != null) {
            mDVideosListAdapter.m31943r().m31810h();
            MDVideosListAdapter mDVideosListAdapter2 = this$0.f30800ia;
            if (mDVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(mDVideosListAdapter2.m31943r(), false, 1, null);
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
    public final void m12206a(int i, List<MDVideo> list) {
        if (list.isEmpty()) {
            MDVideosListAdapter mDVideosListAdapter = this.f30800ia;
            if (mDVideosListAdapter != null) {
                mDVideosListAdapter.m31943r().m31810h();
                MDVideosListAdapter mDVideosListAdapter2 = this.f30800ia;
                if (mDVideosListAdapter2 != null) {
                    BaseLoadMoreModule.m31824a(mDVideosListAdapter2.m31943r(), false, 1, null);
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
                MDVideosListAdapter mDVideosListAdapter3 = this.f30800ia;
                if (mDVideosListAdapter3 != null) {
                    mDVideosListAdapter3.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                MDVideosListAdapter mDVideosListAdapter4 = this.f30800ia;
                if (mDVideosListAdapter4 != null) {
                    mDVideosListAdapter4.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f30801ja = i;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.hg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.r.a.b
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                MDCollectionContentFragment.m12200a(MDCollectionContentFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: a */
    public static final void m12200a(MDCollectionContentFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m12204a(MDCollectionContentFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12207Xa();
    }

    /* renamed from: a */
    public static final void m12201a(MDCollectionContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        MDVideo mDVideo = obj instanceof MDVideo ? (MDVideo) obj : null;
        if (mDVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(mDVideo.getVoid_id()), mDVideo.getVod_name(), mDVideo.getImageUrl(), mDVideo.getVideoUrl(), Platform.MD.f31562va, mDVideo.getKeyword()), false, new Report.VideoTrackingModel(Platform.MD.f31561ua, mDVideo.getVod_name(), mDVideo.getImageUrl(), String.valueOf(mDVideo.getVoid_id()), mDVideo.getVideoUrl(), ""));
        }
    }
}
