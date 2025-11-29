package com.hex.wanshiwu.v2.nidongde.riye.video;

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
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeResponse;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeVideo;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeVideoResponse;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p300y.p305e.C2440a;
import us.ljj.vip01.C5413R;

/* compiled from: RiYeVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.video.RiYeVideosFragment */
/* loaded from: classes2.dex */
public final class RiYeVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31205fa = new Companion(null);

    /* renamed from: ga */
    public int f31206ga;

    /* renamed from: ia */
    public RiYeVideoAdapter f31208ia;
    @NotNull

    /* renamed from: ha */
    public String f31207ha = "";
    @NotNull

    /* renamed from: ja */
    public String f31209ja = "";
    @NotNull

    /* renamed from: ka */
    public String f31210ka = "1";

    /* compiled from: RiYeVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.riye.video.RiYeVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final RiYeVideosFragment m11389a(@NotNull String path) {
            Intrinsics.m3923c(path, "path");
            RiYeVideosFragment riYeVideosFragment = new RiYeVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", path);
            riYeVideosFragment.m38703m(bundle);
            return riYeVideosFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_zyd_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        String string = m38812Da().getString("LT_VIDEOS_PATH_KEY");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f31207ha = string;
        List a = StringsKt__StringsKt.m3686a((CharSequence) this.f31207ha, new String[]{","}, false, 0, 6, (Object) null);
        this.f31209ja = (String) a.get(0);
        this.f31210ka = (String) a.get(1);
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
        RiYeVideoAdapter riYeVideoAdapter = this.f31208ia;
        if (riYeVideoAdapter != null) {
            return riYeVideoAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), false, 0, (int) SizeUtil.m14511a(8.0f), 6, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31208ia = new RiYeVideoAdapter(this, R.layout.you_shou_video_item);
        RiYeVideoAdapter riYeVideoAdapter = this.f31208ia;
        if (riYeVideoAdapter != null) {
            riYeVideoAdapter.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.y.e.e
                @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                /* renamed from: a */
                public final void mo10726a() {
                    RiYeVideosFragment.m11394a(RiYeVideosFragment.this);
                }
            });
            RiYeVideoAdapter riYeVideoAdapter2 = this.f31208ia;
            if (riYeVideoAdapter2 != null) {
                riYeVideoAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.y.e.b
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        RiYeVideosFragment.m11392a(RiYeVideosFragment.this, baseQuickAdapter, view, i);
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

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m11397Va() {
        if (RiYeApi.f31168a.m11492a() != null) {
            final int i = this.f31206ga + 1;
            this.f29027ca.mo5602b(m11390d(i).m5665a(C2440a.f8559a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.y.e.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    RiYeVideosFragment.m11393a(RiYeVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.y.e.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    RiYeVideosFragment.m11391a(RiYeVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.you_shou_bg));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
        if (r0.equals("%E6%AC%A7%E7%BE%8E") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
        if (r0.equals("%E7%83%AD%E9%97%A8") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
        if (r0.equals("%E6%9C%80%E6%96%B0") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
        r1 = com.hex.wanshiwu.p345v2.nidongde.riye.api.RiYeApi.f31168a.m11492a();
        kotlin.jvm.internal.Intrinsics.m3934a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
        return com.hex.wanshiwu.p345v2.nidongde.riye.api.RiYeApi.DefaultImpls.m11489a(r1, r7.f31210ka, null, r8, 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
        if (r0.equals("%E5%9B%BD%E4%BA%A7") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
        if (r0.equals("%E6%97%A5%E9%9F%A9") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
        if (r0.equals("%E6%8E%A8%E8%8D%90") == false) goto L17;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeResponse<com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeVideoResponse>> m11390d(int r8) {
        /*
            r7 = this;
            java.lang.String r0 = r7.f31209ja
            int r1 = r0.hashCode()
            switch(r1) {
                case -1006319389: goto L37;
                case -872236461: goto L2e;
                case -227846729: goto L25;
                case 122132771: goto L1c;
                case 907276504: goto L13;
                case 1901269885: goto La;
                default: goto L9;
            }
        L9:
            goto L54
        La:
            java.lang.String r1 = "%E5%9B%BD%E4%BA%A7"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L40
            goto L54
        L13:
            java.lang.String r1 = "%E6%97%A5%E9%9F%A9"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L40
            goto L54
        L1c:
            java.lang.String r1 = "%E6%8E%A8%E8%8D%90"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L40
            goto L54
        L25:
            java.lang.String r1 = "%E6%AC%A7%E7%BE%8E"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L40
            goto L54
        L2e:
            java.lang.String r1 = "%E7%83%AD%E9%97%A8"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L40
            goto L54
        L37:
            java.lang.String r1 = "%E6%9C%80%E6%96%B0"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L40
            goto L54
        L40:
            com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi$Companion r0 = com.hex.wanshiwu.p345v2.nidongde.riye.api.RiYeApi.f31168a
            com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi r1 = r0.m11492a()
            kotlin.jvm.internal.Intrinsics.m3934a(r1)
            java.lang.String r2 = r7.f31210ka
            r3 = 0
            r5 = 2
            r6 = 0
            r4 = r8
            io.reactivex.Single r8 = com.hex.wanshiwu.p345v2.nidongde.riye.api.RiYeApi.DefaultImpls.m11489a(r1, r2, r3, r4, r5, r6)
            goto L63
        L54:
            com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi$Companion r0 = com.hex.wanshiwu.p345v2.nidongde.riye.api.RiYeApi.f31168a
            com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi r0 = r0.m11492a()
            kotlin.jvm.internal.Intrinsics.m3934a(r0)
            java.lang.String r1 = r7.f31210ka
            io.reactivex.Single r8 = r0.m11493b(r1, r8)
        L63:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.riye.video.RiYeVideosFragment.m11390d(int):io.reactivex.Single");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31206ga = 0;
        m11397Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.you_shou_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.you_shou_bg));
    }

    /* renamed from: a */
    public static final void m11394a(RiYeVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11397Va();
    }

    /* renamed from: a */
    public static final void m11392a(RiYeVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        RiYeVideo riYeVideo = obj instanceof RiYeVideo ? (RiYeVideo) obj : null;
        if (riYeVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(riYeVideo.getId()), riYeVideo.getTitle(), riYeVideo.getCover(), "", Platform.RiYe.f31562va, ""), false, null);
        }
    }

    /* renamed from: a */
    public static final List m11395a(RiYeResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((RiYeVideoResponse) it.getData()).getList();
    }

    /* renamed from: a */
    public static final void m11393a(RiYeVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        RiYeVideoAdapter riYeVideoAdapter = this$0.f31208ia;
        if (riYeVideoAdapter != null) {
            riYeVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m11396a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11391a(RiYeVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        RiYeVideoAdapter riYeVideoAdapter = this$0.f31208ia;
        if (riYeVideoAdapter != null) {
            riYeVideoAdapter.m31943r().m31810h();
            RiYeVideoAdapter riYeVideoAdapter2 = this$0.f31208ia;
            if (riYeVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(riYeVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m11396a(int i, List<RiYeVideo> list) {
        if (list.isEmpty()) {
            RiYeVideoAdapter riYeVideoAdapter = this.f31208ia;
            if (riYeVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(riYeVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            RiYeVideoAdapter riYeVideoAdapter2 = this.f31208ia;
            if (riYeVideoAdapter2 != null) {
                riYeVideoAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            RiYeVideoAdapter riYeVideoAdapter3 = this.f31208ia;
            if (riYeVideoAdapter3 != null) {
                riYeVideoAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31206ga = i;
    }
}
