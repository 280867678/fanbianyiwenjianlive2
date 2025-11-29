package com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.nidongde.avfan.api.AVFApi;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFYuanChuangModel;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFYuanChuangResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFYuanChuangResponseType;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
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
import p013c.p059c.p060a.p072g.p077c.p189b.p194e.C1733j;
import p013c.p059c.p060a.p072g.p077c.p189b.p194e.C1736m;
import us.ljj.vip01.C5413R;

/* compiled from: AVFYuanChuangFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang.AVFYuanChuangFragment */
/* loaded from: classes2.dex */
public final class AVFYuanChuangFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29467fa = new Companion(null);

    /* renamed from: ga */
    public AVFYuanChuangAdapter f29468ga;

    /* renamed from: ha */
    public int f29469ha;

    /* compiled from: AVFYuanChuangFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang.AVFYuanChuangFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AVFYuanChuangFragment m14070a() {
            return new AVFYuanChuangFragment();
        }
    }

    /* renamed from: b */
    public static final void m14071b(AVFYuanChuangFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        AVFYuanChuangModel aVFYuanChuangModel = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof AVFYuanChuangModel) {
                aVFYuanChuangModel = (AVFYuanChuangModel) c;
            }
            if (aVFYuanChuangModel != null) {
                AVFVideosActivity.Companion companion = AVFVideosActivity.Companion;
                Context Ea = this$0.m38810Ea();
                Intrinsics.m3926b(Ea, "requireContext()");
                this$0.m38757b(companion.m14096a(Ea, aVFYuanChuangModel.getContentId(), aVFYuanChuangModel.getContentName(), 0));
            }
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
        AVFYuanChuangAdapter aVFYuanChuangAdapter = this.f29468ga;
        if (aVFYuanChuangAdapter != null) {
            return aVFYuanChuangAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSectionAverageGapItemDecoration(4.0f, 0.0f, 6.0f, 0.0f);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f29468ga = new AVFYuanChuangAdapter(this, R.layout.avf_yuanchuang_item_header, R.layout.avf_yuanchuang_item);
        AVFYuanChuangAdapter aVFYuanChuangAdapter = this.f29468ga;
        if (aVFYuanChuangAdapter != null) {
            aVFYuanChuangAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.b.e.d
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    AVFYuanChuangFragment.m14074a(AVFYuanChuangFragment.this, baseQuickAdapter, view, i);
                }
            });
            AVFYuanChuangAdapter aVFYuanChuangAdapter2 = this.f29468ga;
            if (aVFYuanChuangAdapter2 != null) {
                aVFYuanChuangAdapter2.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.b.e.n
                    @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
                    /* renamed from: a */
                    public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        AVFYuanChuangFragment.m14071b(AVFYuanChuangFragment.this, baseQuickAdapter, view, i);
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
    public final void m14078Va() {
        AVFApi a = AVFApi.f29312a.m14248a();
        if (a != null) {
            final int i = this.f29469ha + 1;
            this.f29027ca.mo5602b(AVFApi.DefaultImpls.m14244a(a, 0, 0, 3, null).m5665a(C1736m.f7776a).m5665a(C1733j.f7772a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.b.e.l
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFYuanChuangFragment.m14075a(AVFYuanChuangFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.b.e.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFYuanChuangFragment.m14073a(AVFYuanChuangFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.avf_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f29469ha = 0;
        m14078Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.avf_bg);
        classicsHeader.m8582b(R.color.white);
        refreshLayout.m8541a(classicsHeader);
    }

    /* renamed from: a */
    public static final void m14074a(AVFYuanChuangFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            AVFVideo aVFVideo = c instanceof AVFVideo ? (AVFVideo) c : null;
            if (aVFVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(aVFVideo.getId(), aVFVideo.getTitle(), aVFVideo.getVideoImg(), aVFVideo.getPlayUrl(), Platform.AVF.f31562va, aVFVideo.getKw()), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final List m14076a(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((AVFYuanChuangResponse) it.deserialization(new AVFYuanChuangResponseType())).getData();
    }

    /* renamed from: a */
    public static final List m14072a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            AVFYuanChuangModel aVFYuanChuangModel = (AVFYuanChuangModel) it2.next();
            List<AVFVideo> videoList = aVFYuanChuangModel.getVideoList();
            if (!videoList.isEmpty()) {
                arrayList.add(new CommonIndexSectionModel(true, aVFYuanChuangModel));
                for (AVFVideo aVFVideo : videoList) {
                    arrayList.add(new CommonIndexSectionModel(false, aVFVideo));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m14075a(AVFYuanChuangFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        AVFYuanChuangAdapter aVFYuanChuangAdapter = this$0.f29468ga;
        if (aVFYuanChuangAdapter != null) {
            aVFYuanChuangAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m14077a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m14073a(AVFYuanChuangFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        AVFYuanChuangAdapter aVFYuanChuangAdapter = this$0.f29468ga;
        if (aVFYuanChuangAdapter != null) {
            aVFYuanChuangAdapter.m31943r().m31810h();
            AVFYuanChuangAdapter aVFYuanChuangAdapter2 = this$0.f29468ga;
            if (aVFYuanChuangAdapter2 != null) {
                BaseLoadMoreModule.m31824a(aVFYuanChuangAdapter2.m31943r(), false, 1, null);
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
    public final void m14077a(int i, List<CommonIndexSectionModel> list) {
        if (i == 1) {
            AVFYuanChuangAdapter aVFYuanChuangAdapter = this.f29468ga;
            if (aVFYuanChuangAdapter != null) {
                aVFYuanChuangAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            AVFYuanChuangAdapter aVFYuanChuangAdapter2 = this.f29468ga;
            if (aVFYuanChuangAdapter2 != null) {
                aVFYuanChuangAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f29469ha = i;
    }
}
