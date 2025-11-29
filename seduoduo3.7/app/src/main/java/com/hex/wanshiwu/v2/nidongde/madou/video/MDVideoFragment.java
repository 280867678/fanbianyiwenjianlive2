package com.hex.wanshiwu.v2.nidongde.madou.video;

import android.os.Bundle;
import android.os.Parcelable;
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
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.madou.api.MDApi;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.request.MDFetchVideosRequest;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDNavInfo;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDResponse;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideo;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideoListResponse;
import com.hex.wanshiwu.v2.nidongde.madou.util.MDHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hex.wanshiwu.util.ExtentionFunc;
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
import p013c.p059c.p060a.p072g.p077c.p266r.p271e.C2230k;
import us.ljj.vip01.C5413R;

/* compiled from: MDVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.video.MDVideoFragment */
/* loaded from: classes2.dex */
public final class MDVideoFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30901fa = new Companion(null);

    /* renamed from: ga */
    public MDVideosListAdapter f30902ga;

    /* renamed from: ha */
    public int f30903ha;

    /* renamed from: ia */
    public MDNavInfo f30904ia;

    /* compiled from: MDVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.madou.video.MDVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MDVideoFragment m12073a(@NotNull MDNavInfo navInfo) {
            Intrinsics.m3923c(navInfo, "navInfo");
            MDVideoFragment mDVideoFragment = new MDVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_activity_param_1", navInfo);
            mDVideoFragment.m38703m(bundle);
            return mDVideoFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Parcelable parcelable = m38812Da().getParcelable("key_activity_param_1");
        Intrinsics.m3934a(parcelable);
        Intrinsics.m3926b(parcelable, "requireArguments().getParcelable(KEY_ACTIVITY_PARAM_1)!!");
        this.f30904ia = (MDNavInfo) parcelable;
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
        MDVideosListAdapter mDVideosListAdapter = this.f30902ga;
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
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(4), (int) SizeUtil.m14510a(4));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30902ga = new MDVideosListAdapter(this, R.layout.hg_video_item);
        MDVideosListAdapter mDVideosListAdapter = this.f30902ga;
        if (mDVideosListAdapter != null) {
            mDVideosListAdapter.m31943r().m31815c(true);
            MDVideosListAdapter mDVideosListAdapter2 = this.f30902ga;
            if (mDVideosListAdapter2 != null) {
                mDVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.r.e.i
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        MDVideoFragment.m12077a(MDVideoFragment.this);
                    }
                });
                MDVideosListAdapter mDVideosListAdapter3 = this.f30902ga;
                if (mDVideosListAdapter3 != null) {
                    mDVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.r.e.e
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            MDVideoFragment.m12075a(MDVideoFragment.this, baseQuickAdapter, view, i);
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
    public final void m12081Va() {
        if (MDApi.f30786a.m12212a() != null) {
            final int i = this.f30903ha + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            MDApi a = MDApi.f30786a.m12212a();
            Intrinsics.m3934a(a);
            String e = MDHandler.f30900a.m12087e();
            MDNavInfo mDNavInfo = this.f30904ia;
            if (mDNavInfo != null) {
                int nav_id = mDNavInfo.getNav_id();
                MDNavInfo mDNavInfo2 = this.f30904ia;
                if (mDNavInfo2 != null) {
                    int nav_state = mDNavInfo2.getNav_state();
                    MDNavInfo mDNavInfo3 = this.f30904ia;
                    if (mDNavInfo3 != null) {
                        int nav_random = mDNavInfo3.getNav_random();
                        Integer USER_ID = AppConst.MDConfig.f28847h;
                        Intrinsics.m3926b(USER_ID, "USER_ID");
                        int intValue = USER_ID.intValue();
                        MDNavInfo mDNavInfo4 = this.f30904ia;
                        if (mDNavInfo4 != null) {
                            compositeDisposable.mo5602b(a.m12213e(e, ExtentionFunc.m14710a(new MDFetchVideosRequest(nav_id, nav_state, nav_random, intValue, mDNavInfo4.getNav_cid(), i, 0, 64, null))).m5665a(C2230k.f8327a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.r.e.a
                                @Override // io.reactivex.functions.Consumer
                                public final void accept(Object obj) {
                                    MDVideoFragment.m12076a(MDVideoFragment.this, i, (List) obj);
                                }
                            }, new Consumer() { // from class: c.c.a.g.c.r.e.c
                                @Override // io.reactivex.functions.Consumer
                                public final void accept(Object obj) {
                                    MDVideoFragment.m12074a(MDVideoFragment.this, (Throwable) obj);
                                }
                            }));
                        } else {
                            Intrinsics.m3918f("navInfo");
                            throw null;
                        }
                    } else {
                        Intrinsics.m3918f("navInfo");
                        throw null;
                    }
                } else {
                    Intrinsics.m3918f("navInfo");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("navInfo");
                throw null;
            }
        }
    }

    /* renamed from: Wa */
    public final void m12080Wa() {
        m12081Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f30903ha = 0;
        m12081Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        refreshLayout.m8541a(new ClassicsHeader(m38810Ea()));
    }

    /* renamed from: a */
    public static final void m12077a(MDVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12080Wa();
    }

    /* renamed from: a */
    public static final void m12075a(MDVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        MDVideo mDVideo = obj instanceof MDVideo ? (MDVideo) obj : null;
        if (mDVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(mDVideo.getVoid_id()), mDVideo.getVod_name(), mDVideo.getImageUrl(), mDVideo.getVideoUrl(), Platform.MD.f31562va, mDVideo.getKeyword()), false, new Report.VideoTrackingModel(Platform.MD.f31561ua, mDVideo.getVod_name(), mDVideo.getImageUrl(), String.valueOf(mDVideo.getVoid_id()), mDVideo.getVideoUrl(), ""));
        }
    }

    /* renamed from: a */
    public static final List m12078a(MDResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((MDVideoListResponse) it.getData()).getVodlist();
    }

    /* renamed from: a */
    public static final void m12076a(MDVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        MDVideosListAdapter mDVideosListAdapter = this$0.f30902ga;
        if (mDVideosListAdapter != null) {
            mDVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m12079a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12074a(MDVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        MDVideosListAdapter mDVideosListAdapter = this$0.f30902ga;
        if (mDVideosListAdapter != null) {
            mDVideosListAdapter.m31943r().m31810h();
            MDVideosListAdapter mDVideosListAdapter2 = this$0.f30902ga;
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
    public final void m12079a(int i, List<MDVideo> list) {
        if (list.isEmpty()) {
            MDVideosListAdapter mDVideosListAdapter = this.f30902ga;
            if (mDVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(mDVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                MDVideosListAdapter mDVideosListAdapter2 = this.f30902ga;
                if (mDVideosListAdapter2 != null) {
                    mDVideosListAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                MDVideosListAdapter mDVideosListAdapter3 = this.f30902ga;
                if (mDVideosListAdapter3 != null) {
                    mDVideosListAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f30903ha = i;
        }
    }
}
