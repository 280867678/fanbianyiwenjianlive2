package com.hex.wanshiwu.v2.nidongde.yumi.video;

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
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.yumi.api.YuMiApi;
import com.hex.wanshiwu.v2.nidongde.yumi.api.model.YuMiResponse;
import com.hex.wanshiwu.v2.nidongde.yumi.api.model.YuMiShouYeModel;
import com.hex.wanshiwu.v2.nidongde.yumi.api.model.YuMiVideoModel;
import com.hex.wanshiwu.v2.nidongde.yumi.util.YuMiHandler;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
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
import p013c.p059c.p060a.p072g.p077c.p169S.p172c.C1601a;
import us.ljj.vip01.C5413R;

/* compiled from: YuMiVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.video.YuMiVideosFragment */
/* loaded from: classes2.dex */
public final class YuMiVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f32143fa = new Companion(null);

    /* renamed from: ga */
    public int f32144ga;
    @NotNull

    /* renamed from: ha */
    public String f32145ha = "";
    @NotNull

    /* renamed from: ia */
    public String f32146ia = "";

    /* renamed from: ja */
    public YuMiVideosAdapter f32147ja;

    /* compiled from: YuMiVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.video.YuMiVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YuMiVideosFragment m9320a(@NotNull String path, @NotNull String category) {
            Intrinsics.m3923c(path, "path");
            Intrinsics.m3923c(category, "category");
            YuMiVideosFragment yuMiVideosFragment = new YuMiVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("VIDEOS_PATH_KEY", path);
            bundle.putString("VIDEOS_CATEGORY_TITLE_KEY", category);
            yuMiVideosFragment.m38703m(bundle);
            return yuMiVideosFragment;
        }
    }

    /* renamed from: a */
    public static final void m9324a(YuMiVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9327Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_yu_mi_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        String string = m38812Da().getString("VIDEOS_PATH_KEY");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(VIDEOS_PATH_KEY)!!");
        this.f32145ha = string;
        String string2 = m38812Da().getString("VIDEOS_CATEGORY_TITLE_KEY");
        Intrinsics.m3934a((Object) string2);
        Intrinsics.m3926b(string2, "requireArguments().getString(VIDEOS_CATEGORY_TITLE_KEY)!!");
        this.f32146ia = string2;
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
        YuMiVideosAdapter yuMiVideosAdapter = this.f32147ja;
        if (yuMiVideosAdapter != null) {
            return yuMiVideosAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), true, 0, 0, 12, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f32147ja = new YuMiVideosAdapter(this, R.layout.ym_video_item);
        YuMiVideosAdapter yuMiVideosAdapter = this.f32147ja;
        if (yuMiVideosAdapter != null) {
            yuMiVideosAdapter.m31943r().m31815c(true);
            YuMiVideosAdapter yuMiVideosAdapter2 = this.f32147ja;
            if (yuMiVideosAdapter2 != null) {
                yuMiVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.S.c.c
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        YuMiVideosFragment.m9324a(YuMiVideosFragment.this);
                    }
                });
                YuMiVideosAdapter yuMiVideosAdapter3 = this.f32147ja;
                if (yuMiVideosAdapter3 != null) {
                    yuMiVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.S.c.h
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            YuMiVideosFragment.m9322a(YuMiVideosFragment.this, baseQuickAdapter, view, i);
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
    public final void m9327Va() {
        if (YuMiApi.f32113a.m9418a() != null) {
            final int i = this.f32144ga + 1;
            String a = YuMiHandler.f32141a.m9329a(this.f32145ha);
            CompositeDisposable compositeDisposable = this.f29027ca;
            YuMiApi a2 = YuMiApi.f32113a.m9418a();
            Intrinsics.m3934a(a2);
            compositeDisposable.mo5602b(a2.m9420b(a).m5687b(C1601a.f7629a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.S.c.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YuMiVideosFragment.m9323a(YuMiVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.S.c.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YuMiVideosFragment.m9321a(YuMiVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8548a(0, 300, 2.0f, true);
        }
        this.f32144ga = 0;
        m9327Va();
    }

    /* renamed from: a */
    public static final void m9322a(YuMiVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        YuMiVideoModel yuMiVideoModel = obj instanceof YuMiVideoModel ? (YuMiVideoModel) obj : null;
        if (yuMiVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(YuMiHandler.f32141a.m9330a(yuMiVideoModel), yuMiVideoModel.getTitle(), yuMiVideoModel.getCoverpic(), "", Platform.YU_MI_SHI_PIN.f31562va, yuMiVideoModel.getTags().isEmpty() ^ true ? yuMiVideoModel.getTags().get(0).getTagname() : RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.YU_MI_SHI_PIN.f31561ua, yuMiVideoModel.getTitle(), yuMiVideoModel.getCoverpic(), YuMiHandler.f32141a.m9330a(yuMiVideoModel), "", this$0.f32146ia));
        }
    }

    /* renamed from: a */
    public static final List m9325a(YuMiResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((YuMiShouYeModel) it.getData()).getList();
    }

    /* renamed from: a */
    public static final void m9323a(YuMiVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        YuMiVideosAdapter yuMiVideosAdapter = this$0.f32147ja;
        if (yuMiVideosAdapter != null) {
            yuMiVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m9326a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9321a(YuMiVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        YuMiVideosAdapter yuMiVideosAdapter = this$0.f32147ja;
        if (yuMiVideosAdapter != null) {
            yuMiVideosAdapter.m31943r().m31810h();
            YuMiVideosAdapter yuMiVideosAdapter2 = this$0.f32147ja;
            if (yuMiVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(yuMiVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m9326a(int i, List<YuMiVideoModel> list) {
        if (i == 1) {
            YuMiVideosAdapter yuMiVideosAdapter = this.f32147ja;
            if (yuMiVideosAdapter != null) {
                yuMiVideosAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            YuMiVideosAdapter yuMiVideosAdapter2 = this.f32147ja;
            if (yuMiVideosAdapter2 != null) {
                yuMiVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f32144ga = i;
    }
}
