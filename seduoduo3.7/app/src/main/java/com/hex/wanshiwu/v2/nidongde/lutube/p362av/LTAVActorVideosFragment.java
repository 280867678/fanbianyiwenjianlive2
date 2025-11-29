package com.hex.wanshiwu.v2.nidongde.lutube.p362av;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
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
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.lutube.api.LTApi;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTAvActorVideosResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTVideoModel;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p260q.p261a.C2143e;
import us.ljj.vip01.C5413R;

/* compiled from: LTAVActorVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.av.LTAVActorVideosFragment */
/* loaded from: classes2.dex */
public final class LTAVActorVideosFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30622fa = new Companion(null);

    /* renamed from: ga */
    public LTVideosListAdapter f30623ga;

    /* renamed from: ha */
    public String f30624ha;

    /* renamed from: ia */
    public int f30625ia;

    /* renamed from: ka */
    public int f30627ka;
    @NotNull

    /* renamed from: ja */
    public String f30626ja = "";

    /* renamed from: la */
    public boolean f30628la = true;

    /* compiled from: LTAVActorVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.av.LTAVActorVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LTAVActorVideosFragment m12394a(@NotNull String collectionId, @NotNull String title, int i) {
            Intrinsics.m3923c(collectionId, "collectionId");
            Intrinsics.m3923c(title, "title");
            LTAVActorVideosFragment lTAVActorVideosFragment = new LTAVActorVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", collectionId);
            bundle.putString("key_activity_param_title", title);
            bundle.putInt("key_activity_param_platform", i);
            lTAVActorVideosFragment.m38703m(bundle);
            return lTAVActorVideosFragment;
        }
    }

    /* renamed from: a */
    public static final void m12397a(LTAVActorVideosFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        String string = m38812Da().getString("key_activity_param_1");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(KEY_ACTIVITY_PARAM_1)!!");
        this.f30624ha = string;
        String string2 = m38812Da().getString("key_activity_param_title");
        Intrinsics.m3934a((Object) string2);
        Intrinsics.m3926b(string2, "requireArguments().getString(KEY_ACTIVITY_PARAM_TITLE)!!");
        this.f30626ja = string2;
        this.f30627ka = m38812Da().getInt("key_activity_param_platform");
        this.f30628la = LTPlatformUtil.m12243a(this.f30627ka);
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
        LTVideosListAdapter lTVideosListAdapter = this.f30623ga;
        if (lTVideosListAdapter != null) {
            return lTVideosListAdapter;
        }
        Intrinsics.m3918f("listAdapter");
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
        this.f30623ga = new LTVideosListAdapter(this, this.f30628la, R.layout.lt_av_actor_videos_item);
        LTVideosListAdapter lTVideosListAdapter = this.f30623ga;
        if (lTVideosListAdapter != null) {
            lTVideosListAdapter.m31943r().m31815c(true);
            LTVideosListAdapter lTVideosListAdapter2 = this.f30623ga;
            if (lTVideosListAdapter2 != null) {
                lTVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.q.a.d
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        LTAVActorVideosFragment.m12399a(LTAVActorVideosFragment.this);
                    }
                });
                LTVideosListAdapter lTVideosListAdapter3 = this.f30623ga;
                if (lTVideosListAdapter3 != null) {
                    lTVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.q.a.b
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            LTAVActorVideosFragment.m12396a(LTAVActorVideosFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                } else {
                    Intrinsics.m3918f("listAdapter");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("listAdapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("listAdapter");
            throw null;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: Va */
    public void mo9796Va() {
        boolean z = this.f30628la;
        int i = R.color.white;
        int i2 = z ? R.color.white : R.color.nana_action_bar_bg;
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.app_bar)).setBackgroundColor(m38807G().getColor(i2));
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText(this.f30626ja);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(this.f30628la ? R.color.black : R.color.white));
        View R4 = m38794R();
        ImageView imageView = (ImageView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.nav_back));
        Resources G = m38807G();
        if (this.f30628la) {
            i = R.color.black;
        }
        imageView.setImageTintList(ColorStateList.valueOf(G.getColor(i)));
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.q.a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LTAVActorVideosFragment.m12397a(LTAVActorVideosFragment.this, view2);
            }
        });
    }

    /* renamed from: Wa */
    public final void m12402Wa() {
        if (LTApi.f30612a.m12406a() != null) {
            final int i = this.f30625ia + 1;
            LutubeHandler lutubeHandler = LutubeHandler.f29618a;
            String str = this.f30624ha;
            if (str != null) {
                String a = lutubeHandler.m13782a(str, i);
                CompositeDisposable compositeDisposable = this.f29027ca;
                LTApi a2 = LTApi.f30612a.m12406a();
                Intrinsics.m3934a(a2);
                compositeDisposable.mo5602b(a2.m12407j(LutubeHandler.f29618a.m13767j(), a).m5687b(C2143e.f8228a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.q.a.c
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        LTAVActorVideosFragment.m12398a(LTAVActorVideosFragment.this, i, (List) obj);
                    }
                }, new Consumer() { // from class: c.c.a.g.c.q.a.f
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        LTAVActorVideosFragment.m12395a(LTAVActorVideosFragment.this, (Throwable) obj);
                    }
                }));
                return;
            }
            Intrinsics.m3918f("actorId");
            throw null;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8548a(0, 300, 2.0f, true);
        }
        this.f30625ia = 0;
        m12402Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m38810Ea());
        materialHeader.m8576b(R.color.mm_primary_color);
        refreshLayout.m8541a(materialHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(this.f30628la ? R.color.mm_default_bg_color : R.color.nana_common_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(!this.f30628la ? R.color.nana_common_bg : R.color.white));
    }

    /* renamed from: a */
    public static final void m12399a(LTAVActorVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12402Wa();
    }

    /* renamed from: a */
    public static final void m12396a(LTAVActorVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LTVideoModel lTVideoModel = obj instanceof LTVideoModel ? (LTVideoModel) obj : null;
        if (lTVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(lTVideoModel.getVideo_id(), lTVideoModel.getVideo_title(), lTVideoModel.getThumb(), "", Platform.LuTubeAv.f31562va, ""), false, new Report.VideoTrackingModel(Platform.LuTubeAv.f31561ua, lTVideoModel.getVideo_title(), lTVideoModel.getThumb(), lTVideoModel.getVideo_id(), "", this$0.f30626ja));
        }
    }

    /* renamed from: a */
    public static final List m12400a(LTResponse it) {
        Intrinsics.m3923c(it, "it");
        List<LTVideoModel> videos = ((LTAvActorVideosResponse) it.getResponse()).getVideos();
        ArrayList arrayList = new ArrayList();
        for (Object obj : videos) {
            if (!((LTVideoModel) obj).getMain_tag().contains("VIP")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m12398a(LTAVActorVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LTVideosListAdapter lTVideosListAdapter = this$0.f30623ga;
        if (lTVideosListAdapter != null) {
            lTVideosListAdapter.m31943r().m31810h();
            if (it.isEmpty()) {
                LTVideosListAdapter lTVideosListAdapter2 = this$0.f30623ga;
                if (lTVideosListAdapter2 != null) {
                    BaseLoadMoreModule.m31824a(lTVideosListAdapter2.m31943r(), false, 1, null);
                } else {
                    Intrinsics.m3918f("listAdapter");
                    throw null;
                }
            } else {
                Intrinsics.m3926b(it, "it");
                this$0.m12401a(i, it);
            }
        } else {
            Intrinsics.m3918f("listAdapter");
            throw null;
        }
    }

    /* renamed from: a */
    public static final void m12395a(LTAVActorVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LTVideosListAdapter lTVideosListAdapter = this$0.f30623ga;
        if (lTVideosListAdapter != null) {
            lTVideosListAdapter.m31943r().m31810h();
            LTVideosListAdapter lTVideosListAdapter2 = this$0.f30623ga;
            if (lTVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(lTVideosListAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("listAdapter");
            throw null;
        }
        Intrinsics.m3918f("listAdapter");
        throw null;
    }

    /* renamed from: a */
    public final void m12401a(int i, List<LTVideoModel> list) {
        if (i == 1) {
            LTVideosListAdapter lTVideosListAdapter = this.f30623ga;
            if (lTVideosListAdapter != null) {
                lTVideosListAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("listAdapter");
                throw null;
            }
        } else {
            LTVideosListAdapter lTVideosListAdapter2 = this.f30623ga;
            if (lTVideosListAdapter2 != null) {
                lTVideosListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("listAdapter");
                throw null;
            }
        }
        this.f30625ia = i;
    }
}
