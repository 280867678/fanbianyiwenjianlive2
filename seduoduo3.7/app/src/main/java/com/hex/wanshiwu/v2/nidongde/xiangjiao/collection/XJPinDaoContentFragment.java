package com.hex.wanshiwu.v2.nidongde.xiangjiao.collection;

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
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListWithToolBarFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJApi;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJResponse;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.category.XJCategoryListAdapter;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJPinDaoContentModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.util.XJUtil;
import com.hex.wanshiwu.v2.util.PadUtil;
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
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p125K.p127b.C1320l;
import us.ljj.vip01.C5413R;

/* compiled from: XJPinDaoContentFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.collection.XJPinDaoContentFragment */
/* loaded from: classes2.dex */
public final class XJPinDaoContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31742fa = new Companion(null);
    @NotNull

    /* renamed from: ga */
    public String f31743ga = "";

    /* renamed from: ha */
    public XJCategoryListAdapter f31744ha;

    /* compiled from: XJPinDaoContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.collection.XJPinDaoContentFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XJPinDaoContentFragment m10307a(@NotNull String pdId) {
            Intrinsics.m3923c(pdId, "pdId");
            XJPinDaoContentFragment xJPinDaoContentFragment = new XJPinDaoContentFragment();
            Bundle bundle = new Bundle();
            bundle.putString("XJ_PIN_DAO_ID_KEY", pdId);
            xJPinDaoContentFragment.m38703m(bundle);
            return xJPinDaoContentFragment;
        }
    }

    /* renamed from: a */
    public static final void m10313a(XJPinDaoContentFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        View R = m38794R();
        View view = null;
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.xj_bg));
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        view.setBackgroundColor(m38807G().getColor(R.color.xj_toolbar));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            String string = j.getString("XJ_PIN_DAO_ID_KEY", "");
            Intrinsics.m3926b(string, "getString(XJ_PIN_DAO_ID_KEY, \"\")");
            this.f31743ga = string;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), PadUtil.m8918a(m38810Ea()) ? 3 : 2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        XJCategoryListAdapter xJCategoryListAdapter = this.f31744ha;
        if (xJCategoryListAdapter != null) {
            return xJCategoryListAdapter;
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
        this.f31744ha = new XJCategoryListAdapter(this, R.layout.xj_video_item);
        XJCategoryListAdapter xJCategoryListAdapter = this.f31744ha;
        if (xJCategoryListAdapter != null) {
            xJCategoryListAdapter.m31943r().m31815c(false);
            XJCategoryListAdapter xJCategoryListAdapter2 = this.f31744ha;
            if (xJCategoryListAdapter2 != null) {
                xJCategoryListAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.K.b.a
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        XJPinDaoContentFragment.m10312a(XJPinDaoContentFragment.this, baseQuickAdapter, view, i);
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

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: Va */
    public void mo9796Va() {
        super.mo9796Va();
        View R = m38794R();
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.K.b.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XJPinDaoContentFragment.m10313a(XJPinDaoContentFragment.this, view);
            }
        });
    }

    /* renamed from: Wa */
    public final void m10316Wa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Xa */
    public final void m10315Xa() {
        XJApi a = XJApi.f31718a.m10375a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m10376d(this.f31743ga).m5687b(C1320l.f7320a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.K.b.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XJPinDaoContentFragment.m10311a(XJPinDaoContentFragment.this, (XJPinDaoContentModel) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.K.b.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XJPinDaoContentFragment.m10309a(XJPinDaoContentFragment.this, (Throwable) obj);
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
        m10315Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.xj_bg));
    }

    /* renamed from: a */
    public static final XJPinDaoContentModel m10314a(XJResponse it) {
        Intrinsics.m3923c(it, "it");
        return (XJPinDaoContentModel) it.getData();
    }

    /* renamed from: a */
    public static final void m10311a(XJPinDaoContentFragment this$0, XJPinDaoContentModel it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10316Wa();
        Intrinsics.m3926b(it, "it");
        this$0.m10308a(it);
    }

    /* renamed from: a */
    public static final void m10309a(XJPinDaoContentFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10316Wa();
        ToastUtils.m8718a((CharSequence) "无更多更数据");
    }

    /* renamed from: a */
    public final void m10308a(XJPinDaoContentModel xJPinDaoContentModel) {
        View R = m38794R();
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_title))).setText(xJPinDaoContentModel.getRow().getSpname());
        XJCategoryListAdapter xJCategoryListAdapter = this.f31744ha;
        if (xJCategoryListAdapter != null) {
            List<XJVideoModel> vodrows = xJPinDaoContentModel.getVodrows();
            ArrayList arrayList = new ArrayList();
            for (Object obj : vodrows) {
                if (!XJUtil.m10219c((XJVideoModel) obj)) {
                    arrayList.add(obj);
                }
            }
            xJCategoryListAdapter.m31976b(arrayList);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.xj_toolbar);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.K.b.e
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                XJPinDaoContentFragment.m10310a(XJPinDaoContentFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.xj_bg));
    }

    /* renamed from: a */
    public static final void m10310a(XJPinDaoContentFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m10312a(XJPinDaoContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XJVideoModel xJVideoModel = obj instanceof XJVideoModel ? (XJVideoModel) obj : null;
        if (xJVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(XJUtil.m10223a(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", Platform.XiangJiaoV2.f31562va, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.XiangJiaoV2.f31561ua, xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), XJUtil.m10223a(xJVideoModel), "", xJVideoModel.getTitle()));
        }
    }
}
