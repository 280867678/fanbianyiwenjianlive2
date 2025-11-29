package com.hex.wanshiwu.v2.nidongde.aiqu.collection;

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
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListWithToolBarFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.AiQuApi;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuHomeCategoryDetailRequest;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuHomeCategoryModel;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuResponse;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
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
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p182a.p184b.C1665d;
import us.ljj.vip01.C5413R;

/* compiled from: AiQuCollectionFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.collection.AiQuCollectionFragment */
/* loaded from: classes2.dex */
public final class AiQuCollectionFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29289fa = new Companion(null);

    /* renamed from: ha */
    public AiQuVideoAdapter f29291ha;

    /* renamed from: ia */
    public int f29292ia;
    @NotNull

    /* renamed from: ga */
    public String f29290ga = "";
    @NotNull

    /* renamed from: ja */
    public String f29293ja = "";

    /* compiled from: AiQuCollectionFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.collection.AiQuCollectionFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AiQuCollectionFragment m14321a(@NotNull String pdId) {
            Intrinsics.m3923c(pdId, "pdId");
            AiQuCollectionFragment aiQuCollectionFragment = new AiQuCollectionFragment();
            Bundle bundle = new Bundle();
            bundle.putString("KEY_NI_DONG_DE_PARAM_COLLECTION_ID", pdId);
            aiQuCollectionFragment.m38703m(bundle);
            return aiQuCollectionFragment;
        }
    }

    /* renamed from: a */
    public static final void m14325a(AiQuCollectionFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        View R = m38794R();
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.aq_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            String string = j.getString("KEY_NI_DONG_DE_PARAM_COLLECTION_ID", "");
            Intrinsics.m3926b(string, "getString(KEY_NI_DONG_DE_PARAM_COLLECTION_ID, \"\")");
            this.f29290ga = string;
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
        AiQuVideoAdapter aiQuVideoAdapter = this.f29291ha;
        if (aiQuVideoAdapter != null) {
            return aiQuVideoAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @Nullable
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f29291ha = new AiQuVideoAdapter(this, R.layout.ai_qu_video_item);
        AiQuVideoAdapter aiQuVideoAdapter = this.f29291ha;
        if (aiQuVideoAdapter != null) {
            aiQuVideoAdapter.m31943r().m31815c(true);
            AiQuVideoAdapter aiQuVideoAdapter2 = this.f29291ha;
            if (aiQuVideoAdapter2 != null) {
                aiQuVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.a.b.f
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        AiQuCollectionFragment.m14327a(AiQuCollectionFragment.this);
                    }
                });
                AiQuVideoAdapter aiQuVideoAdapter3 = this.f29291ha;
                if (aiQuVideoAdapter3 != null) {
                    aiQuVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.a.b.b
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            AiQuCollectionFragment.m14324a(AiQuCollectionFragment.this, baseQuickAdapter, view, i);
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
        (R == null ? null : R.findViewById(C5413R.C5417id.app_bar)).setBackgroundColor(m38807G().getColor(R.color.aq_toolbar));
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.aq_navigator_text_color));
        View R3 = m38794R();
        ((ImageView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_back))).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.aq_navigator_text_color)));
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.a.b.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AiQuCollectionFragment.m14325a(AiQuCollectionFragment.this, view2);
            }
        });
    }

    /* renamed from: Wa */
    public final void m14331Wa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Xa */
    public final void m14330Xa() {
        AiQuApi a = AiQuApi.f29269a.m14368a();
        if (a != null) {
            final int i = this.f29292ia + 1;
            this.f29027ca.mo5602b(a.m14372a(new AiQuHomeCategoryDetailRequest(i, this.f29290ga, 0, 4, null)).m5687b(C1665d.f7700a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.a.b.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AiQuCollectionFragment.m14326a(AiQuCollectionFragment.this, i, (AiQuHomeCategoryModel) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.a.b.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AiQuCollectionFragment.m14322a(AiQuCollectionFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8548a(1500, 300, 2.0f, true);
        }
        this.f29292ia = 0;
        m14330Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.aq_bg));
    }

    /* renamed from: a */
    public static final AiQuHomeCategoryModel m14328a(AiQuResponse it) {
        Intrinsics.m3923c(it, "it");
        return (AiQuHomeCategoryModel) it.getData();
    }

    /* renamed from: a */
    public static final void m14326a(AiQuCollectionFragment this$0, int i, AiQuHomeCategoryModel it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14331Wa();
        AiQuVideoAdapter aiQuVideoAdapter = this$0.f29291ha;
        if (aiQuVideoAdapter != null) {
            aiQuVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m14329a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m14322a(AiQuCollectionFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14331Wa();
        AiQuVideoAdapter aiQuVideoAdapter = this$0.f29291ha;
        if (aiQuVideoAdapter != null) {
            aiQuVideoAdapter.m31943r().m31810h();
            AiQuVideoAdapter aiQuVideoAdapter2 = this$0.f29291ha;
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
    public final void m14329a(int i, AiQuHomeCategoryModel aiQuHomeCategoryModel) {
        List<AiQuVideoModel> movies = aiQuHomeCategoryModel.getMovies();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = movies.iterator();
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
            this.f29293ja = aiQuHomeCategoryModel.getName();
            View R = m38794R();
            ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_title))).setText(this.f29293ja);
            AiQuVideoAdapter aiQuVideoAdapter = this.f29291ha;
            if (aiQuVideoAdapter != null) {
                aiQuVideoAdapter.m31976b(arrayList);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            AiQuVideoAdapter aiQuVideoAdapter2 = this.f29291ha;
            if (aiQuVideoAdapter2 != null) {
                aiQuVideoAdapter2.m31986a((Collection) arrayList);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f29292ia = i;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.aq_toolbar);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.a.b.g
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                AiQuCollectionFragment.m14323a(AiQuCollectionFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.aq_bg));
    }

    /* renamed from: a */
    public static final void m14323a(AiQuCollectionFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m14327a(AiQuCollectionFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14330Xa();
    }

    /* renamed from: a */
    public static final void m14324a(AiQuCollectionFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        AiQuVideoModel aiQuVideoModel = obj instanceof AiQuVideoModel ? (AiQuVideoModel) obj : null;
        if (aiQuVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getName(), aiQuVideoModel.getCover(), aiQuVideoModel.getVideo_url(), Platform.AI_QU_SHI_PIN.f31562va, RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.AI_QU_SHI_PIN.f31561ua, aiQuVideoModel.getName(), aiQuVideoModel.getCover(), String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getVideo_url(), this$0.f29293ja));
        }
    }
}
