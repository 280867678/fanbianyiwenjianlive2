package com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListWithToolBarFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.avfan.api.AVFApi;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.request.TJJFetchVideoByStyleRequest;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.request.TJJFetchZhuanTiRequest;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFCommonVideosResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFCommonVideosResponseType;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFYuanChuangVideosResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFYuanChuangVideosResponseType;
import com.hex.wanshiwu.v2.nidongde.avfan.category.AVFVideoAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsJVM;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p189b.p194e.C1725b;
import p013c.p059c.p060a.p072g.p077c.p189b.p194e.C1728e;
import p013c.p059c.p060a.p072g.p077c.p189b.p194e.C1730g;
import p013c.p059c.p060a.p072g.p077c.p189b.p194e.C1734k;
import us.ljj.vip01.C5413R;

/* compiled from: AVFVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang.AVFVideosFragment */
/* loaded from: classes2.dex */
public final class AVFVideosFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29460fa = new Companion(null);

    /* renamed from: ga */
    public int f29461ga;
    @NotNull

    /* renamed from: ha */
    public String f29462ha = "";

    /* renamed from: ia */
    public AVFVideoAdapter f29463ia;

    /* renamed from: ja */
    public int f29464ja;

    /* renamed from: ka */
    public int f29465ka;

    /* compiled from: AVFVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang.AVFVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AVFVideosFragment m14081a(int i, @NotNull String title, int i2) {
            Intrinsics.m3923c(title, "title");
            AVFVideosFragment aVFVideosFragment = new AVFVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", title);
            bundle.putInt("key_activity_param_3", i2);
            aVFVideosFragment.m38703m(bundle);
            return aVFVideosFragment;
        }
    }

    /* renamed from: a */
    public static final void m14089a(AVFVideosFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final List m14085b(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((AVFYuanChuangVideosResponse) it.deserialization(new AVFYuanChuangVideosResponseType())).getList();
    }

    /* renamed from: c */
    public static final List m14084c(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((AVFCommonVideosResponse) it.deserialization(new AVFCommonVideosResponseType())).getData();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        View R = m38794R();
        View view = null;
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.avf_bg));
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        view.setBackgroundColor(m38807G().getColor(R.color.avf_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f29461ga = j.getInt("key_activity_param_1", 0);
            String string = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f29462ha = string;
            this.f29465ka = j.getInt("key_activity_param_3", 0);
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
        AVFVideoAdapter aVFVideoAdapter = this.f29463ia;
        if (aVFVideoAdapter != null) {
            return aVFVideoAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(6), (int) SizeUtil.m14510a(4), (int) SizeUtil.m14510a(4));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        RequestOptions requestOptions;
        if (this.f29465ka == 0) {
            requestOptions = AppConst.AVFConfig.f28761i;
        } else {
            requestOptions = AppConst.TJJConfig.f28920f;
        }
        Intrinsics.m3926b(requestOptions, "if (dataFrom == AVF_VIDEOS_FROM_YUAN_CHUANG)\n                com.hex.wanshiwu.v2.config.AppConst.AVFConfig.AVF_IMAGE_LOAD_OPTIONS\n            else\n                com.hex.wanshiwu.v2.config.AppConst.TJJConfig.TJJ_IMAGE_LOAD_OPTIONS");
        this.f29463ia = new AVFVideoAdapter(this, R.layout.avf_video_item, requestOptions);
        AVFVideoAdapter aVFVideoAdapter = this.f29463ia;
        if (aVFVideoAdapter != null) {
            aVFVideoAdapter.m31943r().m31815c(true);
            AVFVideoAdapter aVFVideoAdapter2 = this.f29463ia;
            if (aVFVideoAdapter2 != null) {
                aVFVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.b.e.o
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        AVFVideosFragment.m14091a(AVFVideosFragment.this);
                    }
                });
                AVFVideoAdapter aVFVideoAdapter3 = this.f29463ia;
                if (aVFVideoAdapter3 != null) {
                    aVFVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.b.e.i
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            AVFVideosFragment.m14088a(AVFVideosFragment.this, baseQuickAdapter, view, i);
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
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.b.e.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AVFVideosFragment.m14089a(AVFVideosFragment.this, view);
            }
        });
    }

    /* renamed from: Wa */
    public final void m14095Wa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        AVFVideoAdapter aVFVideoAdapter = this.f29463ia;
        if (aVFVideoAdapter != null) {
            aVFVideoAdapter.m31943r().m31810h();
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: Xa */
    public final void m14094Xa() {
        if (AVFApi.f29312a.m14248a() != null) {
            final int i = this.f29464ja + 1;
            this.f29027ca.mo5602b(m14083d(i).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.b.e.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFVideosFragment.m14090a(AVFVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.b.e.p
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFVideosFragment.m14086a(AVFVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: d */
    public final Single<List<AVFVideo>> m14083d(int i) {
        int i2;
        if (i == 1) {
            i2 = 0;
        } else {
            AVFVideoAdapter aVFVideoAdapter = this.f29463ia;
            if (aVFVideoAdapter != null) {
                i2 = ((AVFVideo) _Collections.m4183f((List<? extends Object>) aVFVideoAdapter.m31952j())).getVideoId();
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        int i3 = this.f29465ka;
        if (i3 == 0) {
            AVFApi a = AVFApi.f29312a.m14248a();
            Intrinsics.m3934a(a);
            Single<List<AVFVideo>> a2 = AVFApi.DefaultImpls.m14241b(a, this.f29461ga, i2, 0, 4, null).m5665a(C1728e.f7766a);
            Intrinsics.m3926b(a2, "AVFApi.api!!.fetchYuanChuangVideos(pdid, lastId).map {\n                it.deserialization(AVFYuanChuangVideosResponseType()).list\n            }");
            return a2;
        } else if (i3 == 2) {
            AVFApi a3 = AVFApi.f29312a.m14248a();
            Intrinsics.m3934a(a3);
            Single a4 = a3.m14255a(new TJJFetchZhuanTiRequest(this.f29461ga, 0, i2, 0, 8, null)).m5665a(C1725b.f7763a);
            Intrinsics.m3926b(a4, "AVFApi.api!!.fetchZhuanTi(\n                TJJFetchZhuanTiRequest(\n                    pdid,\n                    choiceSort = 0,\n                    lastId\n                )\n            ).map {\n                it.deserialization(AVFYuanChuangVideosResponseType()).list\n            }");
            return a4;
        } else if (i3 != 3) {
            AVFApi a5 = AVFApi.f29312a.m14248a();
            Intrinsics.m3934a(a5);
            Single<List<AVFVideo>> a6 = AVFApi.DefaultImpls.m14245a(a5, this.f29461ga, i2, 0, 4, (Object) null).m5665a(C1734k.f7773a);
            Intrinsics.m3926b(a6, "AVFApi.api!!.fetchHomeMoreVideos(pdid, lastId).map {\n                it.deserialization(AVFYuanChuangVideosResponseType()).list\n            }");
            return a6;
        } else {
            AVFApi a7 = AVFApi.f29312a.m14248a();
            Intrinsics.m3934a(a7);
            Single a8 = a7.m14256a(new TJJFetchVideoByStyleRequest(i, 0, 0, CollectionsJVM.m4215a(this.f29462ha), 6, null)).m5665a(C1730g.f7768a);
            Intrinsics.m3926b(a8, "AVFApi.api!!.fetchVideoByStyle(\n                TJJFetchVideoByStyleRequest(\n                    pageNo,\n                    tagsTitles = listOf(title)\n                )\n            ).map {\n                it.deserialization(AVFCommonVideosResponseType()).data\n            }");
            return a8;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f29464ja = 0;
        m14094Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.avf_bg));
    }

    /* renamed from: a */
    public static final void m14090a(AVFVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14095Wa();
        Intrinsics.m3926b(it, "it");
        this$0.m14093a(i, it);
    }

    /* renamed from: a */
    public static final void m14086a(AVFVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14095Wa();
        ToastUtils.m8718a((CharSequence) "无更多更数据");
    }

    /* renamed from: a */
    public static final List m14092a(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((AVFYuanChuangVideosResponse) it.deserialization(new AVFYuanChuangVideosResponseType())).getList();
    }

    /* renamed from: a */
    public final void m14093a(int i, List<AVFVideo> list) {
        View R = m38794R();
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_title))).setText(this.f29462ha);
        if (list.isEmpty()) {
            AVFVideoAdapter aVFVideoAdapter = this.f29463ia;
            if (aVFVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(aVFVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                AVFVideoAdapter aVFVideoAdapter2 = this.f29463ia;
                if (aVFVideoAdapter2 != null) {
                    aVFVideoAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                AVFVideoAdapter aVFVideoAdapter3 = this.f29463ia;
                if (aVFVideoAdapter3 != null) {
                    aVFVideoAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f29464ja = i;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.avf_bg);
        classicsHeader.m8582b(R.color.white);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.b.e.a
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                AVFVideosFragment.m14087a(AVFVideosFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.avf_bg));
    }

    /* renamed from: d */
    public static final List m14082d(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((AVFYuanChuangVideosResponse) it.deserialization(new AVFYuanChuangVideosResponseType())).getList();
    }

    /* renamed from: a */
    public static final void m14087a(AVFVideosFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m14091a(AVFVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14094Xa();
    }

    /* renamed from: a */
    public static final void m14088a(AVFVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        AVFVideo aVFVideo = obj instanceof AVFVideo ? (AVFVideo) obj : null;
        if (aVFVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(aVFVideo.getId(), aVFVideo.getTitle(), aVFVideo.getVideoImg(), aVFVideo.getPlayUrl(), Platform.AVF.f31562va, aVFVideo.getKw()), false, null);
        }
    }
}
