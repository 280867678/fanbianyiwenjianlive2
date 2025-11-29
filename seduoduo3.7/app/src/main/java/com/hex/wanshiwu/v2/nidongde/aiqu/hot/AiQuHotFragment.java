package com.hex.wanshiwu.v2.nidongde.aiqu.hot;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.AiQuApi;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuRandomRequest;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuRandomResponse;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuResponse;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import com.hex.wanshiwu.v2.nidongde.aiqu.collection.AiQuVideoAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p182a.p185c.C1672d;
import us.ljj.vip01.C5413R;

/* compiled from: AiQuHotFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.hot.AiQuHotFragment */
/* loaded from: classes2.dex */
public final class AiQuHotFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29295fa = new Companion(null);

    /* renamed from: ga */
    public AiQuVideoAdapter f29296ga;

    /* renamed from: ha */
    public int f29297ha;

    /* compiled from: AiQuHotFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.hot.AiQuHotFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AiQuHotFragment m14310a() {
            return new AiQuHotFragment();
        }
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
        AiQuVideoAdapter aiQuVideoAdapter = this.f29296ga;
        if (aiQuVideoAdapter != null) {
            return aiQuVideoAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new VerticalLinearLayoutSpaceItemDecoration(0, (int) SizeUtil.m14511a(10.0f), 0, 4, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f29296ga = new AiQuVideoAdapter(this, R.layout.ai_qu_hot_video_item);
        AiQuVideoAdapter aiQuVideoAdapter = this.f29296ga;
        if (aiQuVideoAdapter != null) {
            aiQuVideoAdapter.m31943r().m31815c(true);
            AiQuVideoAdapter aiQuVideoAdapter2 = this.f29296ga;
            if (aiQuVideoAdapter2 != null) {
                aiQuVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.a.c.b
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        AiQuHotFragment.m14315a(AiQuHotFragment.this);
                    }
                });
                AiQuVideoAdapter aiQuVideoAdapter3 = this.f29296ga;
                if (aiQuVideoAdapter3 != null) {
                    aiQuVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.a.c.f
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            AiQuHotFragment.m14313a(AiQuHotFragment.this, baseQuickAdapter, view, i);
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
    public final void m14319Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Wa */
    public final void m14318Wa() {
        AiQuApi a = AiQuApi.f29269a.m14368a();
        if (a != null) {
            final int i = this.f29297ha + 1;
            this.f29027ca.mo5602b(a.m14371a(new AiQuRandomRequest(i, 0, 0, 6, null)).m5687b(C1672d.f7708a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.a.c.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AiQuHotFragment.m14314a(AiQuHotFragment.this, i, (AiQuRandomResponse) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.a.c.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AiQuHotFragment.m14311a(AiQuHotFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.aq_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8548a(1500, 300, 2.0f, true);
        }
        this.f29297ha = 0;
        m14318Wa();
    }

    /* renamed from: a */
    public static final AiQuRandomResponse m14316a(AiQuResponse it) {
        Intrinsics.m3923c(it, "it");
        return (AiQuRandomResponse) it.getData();
    }

    /* renamed from: a */
    public static final void m14314a(AiQuHotFragment this$0, int i, AiQuRandomResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14319Va();
        AiQuVideoAdapter aiQuVideoAdapter = this$0.f29296ga;
        if (aiQuVideoAdapter != null) {
            aiQuVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m14317a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m14311a(AiQuHotFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14319Va();
        AiQuVideoAdapter aiQuVideoAdapter = this$0.f29296ga;
        if (aiQuVideoAdapter != null) {
            aiQuVideoAdapter.m31943r().m31810h();
            AiQuVideoAdapter aiQuVideoAdapter2 = this$0.f29296ga;
            if (aiQuVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(aiQuVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m14317a(int i, AiQuRandomResponse aiQuRandomResponse) {
        List<AiQuVideoModel> data = aiQuRandomResponse.getData();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = data.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AiQuVideoModel) next).getVideo_url() == null) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        if (i == 1) {
            AiQuVideoAdapter aiQuVideoAdapter = this.f29296ga;
            if (aiQuVideoAdapter != null) {
                aiQuVideoAdapter.m31976b(arrayList);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            AiQuVideoAdapter aiQuVideoAdapter2 = this.f29296ga;
            if (aiQuVideoAdapter2 != null) {
                aiQuVideoAdapter2.m31986a((Collection) arrayList);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f29297ha = i;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.aq_toolbar);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.a.c.a
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                AiQuHotFragment.m14312a(AiQuHotFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.aq_bg));
    }

    /* renamed from: a */
    public static final void m14312a(AiQuHotFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m14315a(AiQuHotFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14318Wa();
    }

    /* renamed from: a */
    public static final void m14313a(AiQuHotFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        AiQuVideoModel aiQuVideoModel = obj instanceof AiQuVideoModel ? (AiQuVideoModel) obj : null;
        if (aiQuVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getName(), aiQuVideoModel.getCover(), aiQuVideoModel.getVideo_url(), Platform.AI_QU_SHI_PIN.f31562va, RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.AI_QU_SHI_PIN.f31561ua, aiQuVideoModel.getName(), aiQuVideoModel.getCover(), String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getVideo_url(), "推荐"));
        }
    }
}
