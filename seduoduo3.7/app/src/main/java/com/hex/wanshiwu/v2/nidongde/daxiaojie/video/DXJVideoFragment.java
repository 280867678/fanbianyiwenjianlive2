package com.hex.wanshiwu.v2.nidongde.daxiaojie.video;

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
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.daxiaojie.api.DXJApi;
import com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response.DXJResponse;
import com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response.DXJVideo;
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
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p206g.p208b.C1809b;
import us.ljj.vip01.C5413R;

/* compiled from: DXJVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.daxiaojie.video.DXJVideoFragment */
/* loaded from: classes2.dex */
public final class DXJVideoFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29584fa = new Companion(null);

    /* renamed from: ga */
    public int f29585ga;

    /* renamed from: ia */
    public DXJVideoAdapter f29587ia;

    /* renamed from: ja */
    public int f29588ja;
    @NotNull

    /* renamed from: ha */
    public String f29586ha = "";
    @NotNull

    /* renamed from: ka */
    public String f29589ka = "";

    /* compiled from: DXJVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.daxiaojie.video.DXJVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final DXJVideoFragment m13796a(@NotNull String cid, int i) {
            Intrinsics.m3923c(cid, "cid");
            DXJVideoFragment dXJVideoFragment = new DXJVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", cid);
            bundle.putInt("key_activity_param_platform", i);
            dXJVideoFragment.m38703m(bundle);
            return dXJVideoFragment;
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
        this.f29586ha = string;
        this.f29588ja = m38812Da().getInt("key_activity_param_platform");
        String str = Platform.m10779a(this.f29588ja).f31562va;
        Intrinsics.m3926b(str, "of(platform).serviceName");
        this.f29589ka = str;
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
        DXJVideoAdapter dXJVideoAdapter = this.f29587ia;
        if (dXJVideoAdapter != null) {
            return dXJVideoAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), false, 0, 0, 14, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f29587ia = new DXJVideoAdapter(this, R.layout.wowo_video_item);
        DXJVideoAdapter dXJVideoAdapter = this.f29587ia;
        if (dXJVideoAdapter != null) {
            dXJVideoAdapter.m31943r().m31815c(true);
            DXJVideoAdapter dXJVideoAdapter2 = this.f29587ia;
            if (dXJVideoAdapter2 != null) {
                dXJVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.g.b.d
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        DXJVideoFragment.m13801a(DXJVideoFragment.this);
                    }
                });
                DXJVideoAdapter dXJVideoAdapter3 = this.f29587ia;
                if (dXJVideoAdapter3 != null) {
                    dXJVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.g.b.c
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            DXJVideoFragment.m13799a(DXJVideoFragment.this, baseQuickAdapter, view, i);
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
    public final void m13804Va() {
        if (DXJApi.f29567a.m13824a() != null) {
            final int i = this.f29585ga + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            DXJApi a = DXJApi.f29567a.m13824a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m13826a(AppConst.DXJConfig.f28771a + "/rar.ashx?action=getvideos&vtype=" + this.f29586ha + "&tags=%E5%85%A8%E9%83%A8&pageindex=" + i + "&pagesize=12&time=" + System.currentTimeMillis()).m5665a(C1809b.f7860a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.g.b.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    DXJVideoFragment.m13800a(DXJVideoFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.g.b.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    DXJVideoFragment.m13798a(DXJVideoFragment.this, (Throwable) obj);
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

    /* renamed from: c */
    public final String m13797c(String str) {
        String str2;
        if (this.f29588ja == Platform.DXJ_AV.f31561ua) {
            str2 = AppConst.DXJConfig.f28772b;
        } else {
            str2 = AppConst.DXJConfig.f28773c;
        }
        return Intrinsics.m3930a(str2, (Object) str);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f29585ga = 0;
        m13804Va();
    }

    /* renamed from: a */
    public static final void m13801a(DXJVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13804Va();
    }

    /* renamed from: a */
    public static final void m13799a(DXJVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        DXJVideo dXJVideo = obj instanceof DXJVideo ? (DXJVideo) obj : null;
        if (dXJVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(dXJVideo.getId()), dXJVideo.getTitle(), dXJVideo.getCoverimg(), this$0.m13797c(dXJVideo.getVurl()), Platform.SG.f31562va, RandomKeywords.m14654b()), false, null);
        }
    }

    /* renamed from: a */
    public static final List m13802a(DXJResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m13800a(DXJVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        DXJVideoAdapter dXJVideoAdapter = this$0.f29587ia;
        if (dXJVideoAdapter != null) {
            dXJVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m13803a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13798a(DXJVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        DXJVideoAdapter dXJVideoAdapter = this$0.f29587ia;
        if (dXJVideoAdapter != null) {
            dXJVideoAdapter.m31943r().m31810h();
            DXJVideoAdapter dXJVideoAdapter2 = this$0.f29587ia;
            if (dXJVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(dXJVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m13803a(int i, List<DXJVideo> list) {
        if (list.isEmpty()) {
            DXJVideoAdapter dXJVideoAdapter = this.f29587ia;
            if (dXJVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(dXJVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            DXJVideoAdapter dXJVideoAdapter2 = this.f29587ia;
            if (dXJVideoAdapter2 != null) {
                dXJVideoAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            DXJVideoAdapter dXJVideoAdapter3 = this.f29587ia;
            if (dXJVideoAdapter3 != null) {
                dXJVideoAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f29585ga = i;
    }
}
