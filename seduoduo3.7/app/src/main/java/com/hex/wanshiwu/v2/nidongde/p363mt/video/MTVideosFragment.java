package com.hex.wanshiwu.v2.nidongde.p363mt.video;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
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
import com.hex.wanshiwu.v2.nidongde.p363mt.api.MTApi;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2Video;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2VideoListResponse;
import com.hex.wanshiwu.v2.nidongde.p363mt.search.MTSearchActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.MaterialHeader;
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
import p013c.p059c.p060a.p072g.p077c.p280u.p283c.C2297f;
import us.ljj.vip01.C5413R;

/* compiled from: MTVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.video.MTVideosFragment */
/* loaded from: classes2.dex */
public final class MTVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31036fa = new Companion(null);

    /* renamed from: ga */
    public int f31037ga;

    /* renamed from: ha */
    public int f31038ha;

    /* renamed from: ia */
    public MTVideosAdapter f31039ia;
    @NotNull

    /* renamed from: ja */
    public String f31040ja = "";

    /* compiled from: MTVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.mt.video.MTVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static /* synthetic */ MTVideosFragment m11839a(Companion companion, int i, String str, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                str = "";
            }
            return companion.m11840a(i, str);
        }

        @NotNull
        /* renamed from: a */
        public final MTVideosFragment m11840a(int i, @NotNull String extraParam) {
            Intrinsics.m3923c(extraParam, "extraParam");
            MTVideosFragment mTVideosFragment = new MTVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("LT_VIDEOS_PATH_KEY", i);
            bundle.putString("key_activity_param_2", extraParam);
            mTVideosFragment.m38703m(bundle);
            return mTVideosFragment;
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
        this.f31038ha = m38812Da().getInt("LT_VIDEOS_PATH_KEY");
        String string = m38812Da().getString("key_activity_param_2", "");
        Intrinsics.m3926b(string, "requireArguments().getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
        this.f31040ja = string;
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
        MTVideosAdapter mTVideosAdapter = this.f31039ia;
        if (mTVideosAdapter != null) {
            return mTVideosAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), 0, 0, 6, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31039ia = new MTVideosAdapter(this, R.layout.lt_av_video_item);
        MTVideosAdapter mTVideosAdapter = this.f31039ia;
        if (mTVideosAdapter != null) {
            mTVideosAdapter.m31943r().m31815c(true);
            MTVideosAdapter mTVideosAdapter2 = this.f31039ia;
            if (mTVideosAdapter2 != null) {
                mTVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.u.c.a
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        MTVideosFragment.m11845a(MTVideosFragment.this);
                    }
                });
                MTVideosAdapter mTVideosAdapter3 = this.f31039ia;
                if (mTVideosAdapter3 != null) {
                    mTVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.u.c.d
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            MTVideosFragment.m11842a(MTVideosFragment.this, baseQuickAdapter, view, i);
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
        if (this.f31038ha != -901) {
            MTVideosAdapter mTVideosAdapter = this.f31039ia;
            if (mTVideosAdapter != null) {
                m11846a(mTVideosAdapter);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m11849Va() {
        String str;
        if (MTApi.f31015a.m11888a() != null) {
            final int i = this.f31037ga + 1;
            String str2 = AppConst.MTConfig.f28850a;
            if (this.f31038ha == -901) {
                str = "/api.php//provide/vod/?ac=detail&st=" + this.f31040ja + "&pg=" + i;
            } else {
                str = "/api.php/provide/vod/?ac=detail&t=" + this.f31038ha + "&pg=" + i;
            }
            String a = Intrinsics.m3930a(str2, (Object) str);
            CompositeDisposable compositeDisposable = this.f29027ca;
            MTApi a2 = MTApi.f31015a.m11888a();
            Intrinsics.m3934a(a2);
            compositeDisposable.mo5602b(a2.m11891a(a).m5665a(C2297f.f8402a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.u.c.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MTVideosFragment.m11844a(MTVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.u.c.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MTVideosFragment.m11841a(MTVideosFragment.this, (Throwable) obj);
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
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8548a(0, 300, 2.0f, true);
        }
        this.f31037ga = 0;
        m11849Va();
    }

    /* renamed from: a */
    public static final void m11845a(MTVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11849Va();
    }

    /* renamed from: a */
    public static final void m11842a(MTVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        MTV2Video mTV2Video = obj instanceof MTV2Video ? (MTV2Video) obj : null;
        if (mTV2Video != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(mTV2Video.getVoid_id()), mTV2Video.getVod_name(), mTV2Video.getVod_pic(), mTV2Video.getVod_play_url(), Platform.MT_AV.f31562va, mTV2Video.getKw()), false, new Report.VideoTrackingModel(Platform.MT_AV.f31561ua, mTV2Video.getVod_name(), mTV2Video.getVod_pic(), String.valueOf(mTV2Video.getVoid_id()), mTV2Video.getVod_play_url(), ""));
        }
    }

    /* renamed from: a */
    public final void m11846a(MTVideosAdapter mTVideosAdapter) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View searchView = w.inflate(R.layout.lt_search_input_layout, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content)), false);
        View findViewById = searchView.findViewById(R.id.lt_search_cover_view);
        findViewById.setVisibility(0);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.u.c.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MTVideosFragment.m11843a(MTVideosFragment.this, view);
            }
        });
        Intrinsics.m3926b(searchView, "searchView");
        BaseQuickAdapter.m31977b(mTVideosAdapter, searchView, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m11843a(MTVideosFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        MTSearchActivity.Companion companion = MTSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m11883a(Ca));
    }

    /* renamed from: a */
    public static final List m11847a(MTV2VideoListResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getList();
    }

    /* renamed from: a */
    public static final void m11844a(MTVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        MTVideosAdapter mTVideosAdapter = this$0.f31039ia;
        if (mTVideosAdapter != null) {
            mTVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m11848a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11841a(MTVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        MTVideosAdapter mTVideosAdapter = this$0.f31039ia;
        if (mTVideosAdapter != null) {
            mTVideosAdapter.m31943r().m31810h();
            MTVideosAdapter mTVideosAdapter2 = this$0.f31039ia;
            if (mTVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(mTVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m11848a(int i, List<MTV2Video> list) {
        if (list.isEmpty()) {
            MTVideosAdapter mTVideosAdapter = this.f31039ia;
            if (mTVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(mTVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                MTVideosAdapter mTVideosAdapter2 = this.f31039ia;
                if (mTVideosAdapter2 != null) {
                    mTVideosAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                MTVideosAdapter mTVideosAdapter3 = this.f31039ia;
                if (mTVideosAdapter3 != null) {
                    mTVideosAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f31037ga = i;
        }
    }
}
