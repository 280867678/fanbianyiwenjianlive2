package com.hex.wanshiwu.v2.nidongde.tjj.home;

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
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.nidongde.avfan.api.AVFApi;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJHomeContentModel;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJHomeContentResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJHomeContentResponseType;
import com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang.AVFVideosActivity;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p099D.p101b.C1198a;
import p013c.p059c.p060a.p072g.p077c.p099D.p101b.C1203f;
import us.ljj.vip01.C5413R;

/* compiled from: TJJHomeFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tjj.home.TJJHomeFragment */
/* loaded from: classes2.dex */
public final class TJJHomeFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31442fa = new Companion(null);

    /* renamed from: ga */
    public TJJHomeAdapter f31443ga;

    /* renamed from: ha */
    public int f31444ha;

    /* compiled from: TJJHomeFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tjj.home.TJJHomeFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TJJHomeFragment m10877a() {
            return new TJJHomeFragment();
        }
    }

    /* renamed from: b */
    public static final void m10878b(TJJHomeFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        TJJHomeContentModel tJJHomeContentModel = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof TJJHomeContentModel) {
                tJJHomeContentModel = (TJJHomeContentModel) c;
            }
            if (tJJHomeContentModel != null) {
                AVFVideosActivity.Companion companion = AVFVideosActivity.Companion;
                Context Ea = this$0.m38810Ea();
                Intrinsics.m3926b(Ea, "requireContext()");
                this$0.m38757b(companion.m14096a(Ea, tJJHomeContentModel.getStationId(), tJJHomeContentModel.getStationName(), 1));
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
        TJJHomeAdapter tJJHomeAdapter = this.f31443ga;
        if (tJJHomeAdapter != null) {
            return tJJHomeAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSectionAverageGapItemDecoration(6.0f, 6.0f, 6.0f, 0.0f);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31443ga = new TJJHomeAdapter(this, R.layout.tjj_home_item_header, R.layout.avf_yuanchuang_item);
        TJJHomeAdapter tJJHomeAdapter = this.f31443ga;
        if (tJJHomeAdapter != null) {
            tJJHomeAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.D.b.e
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    TJJHomeFragment.m10881a(TJJHomeFragment.this, baseQuickAdapter, view, i);
                }
            });
            TJJHomeAdapter tJJHomeAdapter2 = this.f31443ga;
            if (tJJHomeAdapter2 != null) {
                tJJHomeAdapter2.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.D.b.d
                    @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
                    /* renamed from: a */
                    public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        TJJHomeFragment.m10878b(TJJHomeFragment.this, baseQuickAdapter, view, i);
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
    public final void m10885Va() {
        AVFApi a = AVFApi.f29312a.m14248a();
        if (a != null) {
            final int i = this.f31444ha + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            Integer HOME_CONTENT_CLASSIFY_ID = AppConst.TJJConfig.f28915a;
            Intrinsics.m3926b(HOME_CONTENT_CLASSIFY_ID, "HOME_CONTENT_CLASSIFY_ID");
            compositeDisposable.mo5602b(a.m14251b(HOME_CONTENT_CLASSIFY_ID.intValue()).m5665a(C1203f.f7191a).m5665a(C1198a.f7185a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.D.b.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TJJHomeFragment.m10882a(TJJHomeFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.D.b.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TJJHomeFragment.m10880a(TJJHomeFragment.this, (Throwable) obj);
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
        this.f31444ha = 0;
        m10885Va();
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
    public static final void m10881a(TJJHomeFragment this$0, BaseQuickAdapter adapter, View view, int i) {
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
    public static final List m10883a(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        List<TJJHomeContentModel> list = ((TJJHomeContentResponse) it.deserialization(new TJJHomeContentResponseType())).getList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int type = ((TJJHomeContentModel) obj).getType();
            Integer num = AppConst.TJJConfig.f28916b;
            if (num == null || type != num.intValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final List m10879a(List it) {
        List<AVFVideo> list;
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            TJJHomeContentModel tJJHomeContentModel = (TJJHomeContentModel) it2.next();
            int type = tJJHomeContentModel.getType();
            Integer num = AppConst.TJJConfig.f28918d;
            if (num != null && type == num.intValue()) {
                list = tJJHomeContentModel.getSlideVideoList();
            } else {
                Integer num2 = AppConst.TJJConfig.f28917c;
                if (num2 != null && type == num2.intValue()) {
                    list = tJJHomeContentModel.getSquareVideoList();
                } else {
                    Integer num3 = AppConst.TJJConfig.f28919e;
                    list = (num3 != null && type == num3.intValue()) ? tJJHomeContentModel.getVideoList() : null;
                }
            }
            if (list != null) {
                arrayList.add(new CommonIndexSectionModel(true, tJJHomeContentModel));
                for (AVFVideo aVFVideo : list) {
                    arrayList.add(new CommonIndexSectionModel(false, aVFVideo));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m10882a(TJJHomeFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TJJHomeAdapter tJJHomeAdapter = this$0.f31443ga;
        if (tJJHomeAdapter != null) {
            tJJHomeAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10884a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10880a(TJJHomeFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TJJHomeAdapter tJJHomeAdapter = this$0.f31443ga;
        if (tJJHomeAdapter != null) {
            tJJHomeAdapter.m31943r().m31810h();
            TJJHomeAdapter tJJHomeAdapter2 = this$0.f31443ga;
            if (tJJHomeAdapter2 != null) {
                BaseLoadMoreModule.m31824a(tJJHomeAdapter2.m31943r(), false, 1, null);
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
    public final void m10884a(int i, List<CommonIndexSectionModel> list) {
        if (i == 1) {
            TJJHomeAdapter tJJHomeAdapter = this.f31443ga;
            if (tJJHomeAdapter != null) {
                tJJHomeAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            TJJHomeAdapter tJJHomeAdapter2 = this.f31443ga;
            if (tJJHomeAdapter2 != null) {
                tJJHomeAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31444ha = i;
    }
}
