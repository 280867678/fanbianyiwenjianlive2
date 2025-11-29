package com.hex.wanshiwu.v2.nidongde.lutube.video;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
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
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.lutube.api.LTApi;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTVideoListModel;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTVideoModel;
import com.hex.wanshiwu.v2.nidongde.lutube.search.LTSearchActivity;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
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
import p013c.p059c.p060a.p072g.p077c.p260q.p265e.C2188d;
import us.ljj.vip01.C5413R;

/* compiled from: LTVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.video.LTVideosFragment */
/* loaded from: classes2.dex */
public final class LTVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30774fa = new Companion(null);

    /* renamed from: ga */
    public int f30775ga;

    /* renamed from: ja */
    public LTVideosAdapter f30778ja;

    /* renamed from: la */
    public int f30780la;
    @NotNull

    /* renamed from: ha */
    public String f30776ha = "";
    @NotNull

    /* renamed from: ia */
    public String f30777ia = "";

    /* renamed from: ka */
    public boolean f30779ka = true;

    /* compiled from: LTVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.video.LTVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LTVideosFragment m12227a(@NotNull String path, @NotNull String category, int i) {
            Intrinsics.m3923c(path, "path");
            Intrinsics.m3923c(category, "category");
            LTVideosFragment lTVideosFragment = new LTVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", path);
            bundle.putString("LT_VIDEOS_CATEGORY_TITLE_KEY", category);
            bundle.putInt("key_activity_param_platform", i);
            lTVideosFragment.m38703m(bundle);
            return lTVideosFragment;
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
        String string = m38812Da().getString("LT_VIDEOS_PATH_KEY");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f30776ha = string;
        String string2 = m38812Da().getString("LT_VIDEOS_CATEGORY_TITLE_KEY");
        Intrinsics.m3934a((Object) string2);
        Intrinsics.m3926b(string2, "requireArguments().getString(LT_VIDEOS_CATEGORY_TITLE_KEY)!!");
        this.f30777ia = string2;
        this.f30780la = m38812Da().getInt("key_activity_param_platform");
        this.f30779ka = LTPlatformUtil.m12243a(this.f30780la);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return LutubeHandler.f29618a.m13762o() ? new LinearLayoutManager(m38810Ea()) : new GridLayoutManager(m38810Ea(), 2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        LTVideosAdapter lTVideosAdapter = this.f30778ja;
        if (lTVideosAdapter != null) {
            return lTVideosAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return LutubeHandler.f29618a.m13762o() ? new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), 0, 0, 6, null) : new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), false, 0, 0, 12, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30778ja = new LTVideosAdapter(this, this.f30779ka, LutubeHandler.f29618a.m13762o() ? R.layout.lt_av_video_item : R.layout.lt_gc_video_item);
        LTVideosAdapter lTVideosAdapter = this.f30778ja;
        if (lTVideosAdapter != null) {
            lTVideosAdapter.m31943r().m31815c(true);
            LTVideosAdapter lTVideosAdapter2 = this.f30778ja;
            if (lTVideosAdapter2 != null) {
                lTVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.q.e.g
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        LTVideosFragment.m12232a(LTVideosFragment.this);
                    }
                });
                LTVideosAdapter lTVideosAdapter3 = this.f30778ja;
                if (lTVideosAdapter3 != null) {
                    lTVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.q.e.f
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            LTVideosFragment.m12229a(LTVideosFragment.this, baseQuickAdapter, view, i);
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
    /* renamed from: Ra */
    public void mo11803Ra() {
        super.mo11803Ra();
        LTVideosAdapter lTVideosAdapter = this.f30778ja;
        if (lTVideosAdapter != null) {
            m12233a(lTVideosAdapter);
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
    public final void m12236Va() {
        if (LTApi.f30612a.m12406a() != null) {
            final int i = this.f30775ga + 1;
            String b = LutubeHandler.f29618a.m13778b(this.f30776ha, i);
            CompositeDisposable compositeDisposable = this.f29027ca;
            LTApi a = LTApi.f30612a.m12406a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m12408i(LutubeHandler.f29618a.m13767j(), b).m5687b(C2188d.f8280a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.q.e.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LTVideosFragment.m12231a(LTVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.q.e.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LTVideosFragment.m12228a(LTVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m38810Ea());
        materialHeader.m8576b(R.color.mm_primary_color);
        refreshLayout.m8541a(materialHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.mm_default_bg_color));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f30775ga = 0;
        m12236Va();
    }

    /* renamed from: a */
    public static final void m12232a(LTVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12236Va();
    }

    /* renamed from: a */
    public static final void m12229a(LTVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LTVideoModel lTVideoModel = obj instanceof LTVideoModel ? (LTVideoModel) obj : null;
        if (lTVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(lTVideoModel.getVideo_id(), lTVideoModel.getVideo_title(), lTVideoModel.getCover(), "", Platform.LuTubeAv.f31562va, ""), false, new Report.VideoTrackingModel(Platform.LuTubeAv.f31561ua, lTVideoModel.getVideo_title(), lTVideoModel.getCover(), lTVideoModel.getVideo_id(), "", this$0.f30777ia));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        if (!this.f30779ka) {
            recyclerView.setBackgroundResource(R.color.nana_common_bg);
        }
    }

    /* renamed from: a */
    public final void m12233a(LTVideosAdapter lTVideosAdapter) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View searchView = w.inflate(R.layout.lt_search_input_layout, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content)), false);
        if (!LTPlatformUtil.m12243a(this.f30780la)) {
            EditText editText = (EditText) searchView.findViewById(R.id.search_input);
            editText.setBackground(ContextCompat.m40140c(editText.getContext(), R.drawable.nana_shape_search_video));
            editText.setHintTextColor(ResUtil.m8910a(R.color.nana_normal_text_color));
            ImageView imageView = (ImageView) searchView.findViewById(R.id.search_left_icon);
            imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.nana_normal_text_color)));
        }
        View findViewById = searchView.findViewById(R.id.lt_search_cover_view);
        findViewById.setVisibility(0);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.q.e.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LTVideosFragment.m12230a(LTVideosFragment.this, view);
            }
        });
        Intrinsics.m3926b(searchView, "searchView");
        BaseQuickAdapter.m31977b(lTVideosAdapter, searchView, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m12230a(LTVideosFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        LTSearchActivity.Companion companion = LTSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m12280a(Ca, this$0.f30780la));
    }

    /* renamed from: a */
    public static final List m12234a(LTResponse it) {
        Intrinsics.m3923c(it, "it");
        List<LTVideoModel> videos = ((LTVideoListModel) it.getResponse()).getVideos();
        ArrayList arrayList = new ArrayList();
        for (Object obj : videos) {
            if (!((LTVideoModel) obj).getMain_tag().contains("VIP")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m12231a(LTVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LTVideosAdapter lTVideosAdapter = this$0.f30778ja;
        if (lTVideosAdapter != null) {
            lTVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m12235a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12228a(LTVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LTVideosAdapter lTVideosAdapter = this$0.f30778ja;
        if (lTVideosAdapter != null) {
            lTVideosAdapter.m31943r().m31810h();
            LTVideosAdapter lTVideosAdapter2 = this$0.f30778ja;
            if (lTVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(lTVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m12235a(int i, List<LTVideoModel> list) {
        if (i == 1) {
            LTVideosAdapter lTVideosAdapter = this.f30778ja;
            if (lTVideosAdapter != null) {
                lTVideosAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            LTVideosAdapter lTVideosAdapter2 = this.f30778ja;
            if (lTVideosAdapter2 != null) {
                lTVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f30775ga = i;
    }
}
