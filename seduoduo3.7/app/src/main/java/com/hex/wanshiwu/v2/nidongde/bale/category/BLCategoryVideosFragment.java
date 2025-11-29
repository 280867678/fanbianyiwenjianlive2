package com.hex.wanshiwu.v2.nidongde.bale.category;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.bale.api.BLApi;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLCategoryContentRequest;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLResponse;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLVideo;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLVideoListResponse;
import com.hex.wanshiwu.v2.nidongde.bale.tuijian.BLTuiJianListAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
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
import p013c.p059c.p060a.p072g.p077c.p195c.p196a.C1743d;
import us.ljj.vip01.C5413R;

/* compiled from: BLCategoryVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.category.BLCategoryVideosFragment */
/* loaded from: classes2.dex */
public final class BLCategoryVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29488fa = new Companion(null);

    /* renamed from: ga */
    public int f29489ga;

    /* renamed from: ha */
    public BLTuiJianListAdapter f29490ha;
    @NotNull

    /* renamed from: ia */
    public String f29491ia = "";
    @NotNull

    /* renamed from: ja */
    public String f29492ja = "";

    /* compiled from: BLCategoryVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.bale.category.BLCategoryVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final BLCategoryVideosFragment m14041a(@NotNull String tagId, @NotNull String sortId) {
            Intrinsics.m3923c(tagId, "tagId");
            Intrinsics.m3923c(sortId, "sortId");
            BLCategoryVideosFragment bLCategoryVideosFragment = new BLCategoryVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", tagId);
            bundle.putString("key_activity_param_2", sortId);
            bLCategoryVideosFragment.m38703m(bundle);
            return bLCategoryVideosFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        String string = m38812Da().getString("key_activity_param_1");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(KEY_ACTIVITY_PARAM_1)!!");
        this.f29491ia = string;
        if (Intrinsics.m3933a((Object) this.f29491ia, (Object) "-1")) {
            this.f29491ia = "";
        }
        String string2 = m38812Da().getString("key_activity_param_2");
        Intrinsics.m3934a((Object) string2);
        Intrinsics.m3926b(string2, "requireArguments().getString(KEY_ACTIVITY_PARAM_2)!!");
        this.f29492ja = string2;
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
        BLTuiJianListAdapter bLTuiJianListAdapter = this.f29490ha;
        if (bLTuiJianListAdapter != null) {
            return bLTuiJianListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), false, 0, 0, 12, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f29490ha = new BLTuiJianListAdapter(this, R.layout.bl_video_item);
        BLTuiJianListAdapter bLTuiJianListAdapter = this.f29490ha;
        if (bLTuiJianListAdapter != null) {
            bLTuiJianListAdapter.m31943r().m31815c(true);
            BLTuiJianListAdapter bLTuiJianListAdapter2 = this.f29490ha;
            if (bLTuiJianListAdapter2 != null) {
                bLTuiJianListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.c.a.c
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        BLCategoryVideosFragment.m14045a(BLCategoryVideosFragment.this);
                    }
                });
                BLTuiJianListAdapter bLTuiJianListAdapter3 = this.f29490ha;
                if (bLTuiJianListAdapter3 != null) {
                    bLTuiJianListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.c.a.f
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            BLCategoryVideosFragment.m14043a(BLCategoryVideosFragment.this, baseQuickAdapter, view, i);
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
    public final void m14048Va() {
        if (BLApi.f29470a.m14062a() != null) {
            final int i = this.f29489ga + 1;
            BLCategoryContentRequest bLCategoryContentRequest = new BLCategoryContentRequest(this.f29492ja, this.f29491ia);
            CompositeDisposable compositeDisposable = this.f29027ca;
            BLApi a = BLApi.f29470a.m14062a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m14068a(i, bLCategoryContentRequest).m5687b(C1743d.f7784a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.c.a.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    BLCategoryVideosFragment.m14044a(BLCategoryVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.c.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    BLCategoryVideosFragment.m14042a(BLCategoryVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.bl_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f29489ga = 0;
        m14048Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.bl_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.bl_bg));
    }

    /* renamed from: a */
    public static final void m14045a(BLCategoryVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14048Va();
    }

    /* renamed from: a */
    public static final void m14043a(BLCategoryVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        BLVideo bLVideo = obj instanceof BLVideo ? (BLVideo) obj : null;
        if (bLVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(bLVideo.getId()), bLVideo.getTitle(), bLVideo.getImage(), "", Platform.Bala.f31562va, ""), false, new Report.VideoTrackingModel(Platform.Bala.f31561ua, bLVideo.getTitle(), bLVideo.getImage(), String.valueOf(bLVideo.getId()), "", ""));
        }
    }

    /* renamed from: a */
    public static final List m14046a(BLResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((BLVideoListResponse) it.getResult()).getData();
    }

    /* renamed from: a */
    public static final void m14044a(BLCategoryVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        BLTuiJianListAdapter bLTuiJianListAdapter = this$0.f29490ha;
        if (bLTuiJianListAdapter != null) {
            bLTuiJianListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m14047a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m14042a(BLCategoryVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        BLTuiJianListAdapter bLTuiJianListAdapter = this$0.f29490ha;
        if (bLTuiJianListAdapter != null) {
            bLTuiJianListAdapter.m31943r().m31810h();
            BLTuiJianListAdapter bLTuiJianListAdapter2 = this$0.f29490ha;
            if (bLTuiJianListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(bLTuiJianListAdapter2.m31943r(), false, 1, null);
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
    public final void m14047a(int i, List<BLVideo> list) {
        if (list.isEmpty()) {
            BLTuiJianListAdapter bLTuiJianListAdapter = this.f29490ha;
            if (bLTuiJianListAdapter != null) {
                BaseLoadMoreModule.m31824a(bLTuiJianListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                BLTuiJianListAdapter bLTuiJianListAdapter2 = this.f29490ha;
                if (bLTuiJianListAdapter2 != null) {
                    bLTuiJianListAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                BLTuiJianListAdapter bLTuiJianListAdapter3 = this.f29490ha;
                if (bLTuiJianListAdapter3 != null) {
                    bLTuiJianListAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f29489ga = i;
        }
    }
}
