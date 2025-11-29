package com.hex.wanshiwu.v2.nidongde.p364sg.video;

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
import com.hex.wanshiwu.v2.nidongde.p364sg.api.model.SGVideoWrapper;
import com.hex.wanshiwu.v2.nidongde.p364sg.util.SGHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: SGVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.video.SGVideoFragment */
/* loaded from: classes2.dex */
public final class SGVideoFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31275fa = new Companion(null);

    /* renamed from: ga */
    public int f31276ga;

    /* renamed from: ia */
    public SGVideoAdapter f31278ia;

    /* renamed from: ja */
    public int f31279ja;
    @NotNull

    /* renamed from: ha */
    public String f31277ha = "";
    @NotNull

    /* renamed from: ka */
    public String f31280ka = "";

    /* compiled from: SGVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.sg.video.SGVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SGVideoFragment m11247a(@NotNull String sortId, int i) {
            Intrinsics.m3923c(sortId, "sortId");
            SGVideoFragment sGVideoFragment = new SGVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", sortId);
            bundle.putInt("key_activity_param_platform", i);
            sGVideoFragment.m38703m(bundle);
            return sGVideoFragment;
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
        this.f31277ha = string;
        this.f31279ja = m38812Da().getInt("key_activity_param_platform");
        String str = Platform.m10779a(this.f31279ja).f31562va;
        Intrinsics.m3926b(str, "of(platform).serviceName");
        this.f31280ka = str;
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
        SGVideoAdapter sGVideoAdapter = this.f31278ia;
        if (sGVideoAdapter != null) {
            return sGVideoAdapter;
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
        this.f31278ia = new SGVideoAdapter(this, R.layout.wowo_video_item);
        SGVideoAdapter sGVideoAdapter = this.f31278ia;
        if (sGVideoAdapter != null) {
            sGVideoAdapter.m31943r().m31815c(true);
            SGVideoAdapter sGVideoAdapter2 = this.f31278ia;
            if (sGVideoAdapter2 != null) {
                sGVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.z.d.b
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        SGVideoFragment.m11251a(SGVideoFragment.this);
                    }
                });
                SGVideoAdapter sGVideoAdapter3 = this.f31278ia;
                if (sGVideoAdapter3 != null) {
                    sGVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.z.d.a
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            SGVideoFragment.m11249a(SGVideoFragment.this, baseQuickAdapter, view, i);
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
    public final void m11253Va() {
        final int i = this.f31276ga + 1;
        this.f29027ca.mo5602b(SGHandler.f31271a.m11267a(this.f31277ha, i).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.z.d.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                SGVideoFragment.m11250a(SGVideoFragment.this, i, (List) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.z.d.d
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                SGVideoFragment.m11248a(SGVideoFragment.this, (Throwable) obj);
            }
        }));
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
        this.f31276ga = 0;
        m11253Va();
    }

    /* renamed from: a */
    public static final void m11251a(SGVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11253Va();
    }

    /* renamed from: a */
    public static final void m11249a(SGVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        SGVideoWrapper sGVideoWrapper = obj instanceof SGVideoWrapper ? (SGVideoWrapper) obj : null;
        if (sGVideoWrapper != null) {
            String a = SGHandler.f31271a.m11268a(sGVideoWrapper.getUrl());
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(sGVideoWrapper.getId()), sGVideoWrapper.getVideoName(), sGVideoWrapper.getCover(), a, this$0.f31280ka, this$0.f31277ha), false, new Report.VideoTrackingModel(this$0.f31279ja, sGVideoWrapper.getVideoName(), sGVideoWrapper.getCover(), String.valueOf(sGVideoWrapper.getId()), a, this$0.f31277ha));
        }
    }

    /* renamed from: a */
    public static final void m11250a(SGVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        SGVideoAdapter sGVideoAdapter = this$0.f31278ia;
        if (sGVideoAdapter != null) {
            sGVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m11252a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11248a(SGVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        SGVideoAdapter sGVideoAdapter = this$0.f31278ia;
        if (sGVideoAdapter != null) {
            sGVideoAdapter.m31943r().m31810h();
            SGVideoAdapter sGVideoAdapter2 = this$0.f31278ia;
            if (sGVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(sGVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m11252a(int i, List<SGVideoWrapper> list) {
        if (list.isEmpty()) {
            SGVideoAdapter sGVideoAdapter = this.f31278ia;
            if (sGVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(sGVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            SGVideoAdapter sGVideoAdapter2 = this.f31278ia;
            if (sGVideoAdapter2 != null) {
                sGVideoAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            SGVideoAdapter sGVideoAdapter3 = this.f31278ia;
            if (sGVideoAdapter3 != null) {
                sGVideoAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31276ga = i;
    }
}
