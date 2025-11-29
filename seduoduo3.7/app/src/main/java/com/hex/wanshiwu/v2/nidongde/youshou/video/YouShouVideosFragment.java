package com.hex.wanshiwu.v2.nidongde.youshou.video;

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
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouResponse;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouTuiJian;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouTuiJianVideoBlock;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideo;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p164R.p168d.C1575d;
import us.ljj.vip01.C5413R;

/* compiled from: YouShouVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.video.YouShouVideosFragment */
/* loaded from: classes2.dex */
public final class YouShouVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f32109fa = new Companion(null);

    /* renamed from: ga */
    public int f32110ga;
    @NotNull

    /* renamed from: ha */
    public String f32111ha = "";

    /* renamed from: ia */
    public YouShouVideoAdapter f32112ia;

    /* compiled from: YouShouVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.video.YouShouVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YouShouVideosFragment m9423a(@NotNull String path) {
            Intrinsics.m3923c(path, "path");
            YouShouVideosFragment youShouVideosFragment = new YouShouVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", path);
            youShouVideosFragment.m38703m(bundle);
            return youShouVideosFragment;
        }
    }

    /* renamed from: b */
    public static final List m9426b(YouShouResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((YouShouTuiJianVideoBlock) it.getData()).getContent();
    }

    /* renamed from: c */
    public static final List m9425c(YouShouResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((YouShouTuiJianVideoBlock) it.getData()).getContent();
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
        this.f32111ha = string;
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
        YouShouVideoAdapter youShouVideoAdapter = this.f32112ia;
        if (youShouVideoAdapter != null) {
            return youShouVideoAdapter;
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
        this.f32112ia = new YouShouVideoAdapter(this, R.layout.you_shou_video_item);
        if (!Intrinsics.m3933a((Object) this.f32111ha, (Object) "%E6%8E%A8%E8%8D%90")) {
            YouShouVideoAdapter youShouVideoAdapter = this.f32112ia;
            if (youShouVideoAdapter != null) {
                youShouVideoAdapter.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.R.d.a
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        YouShouVideosFragment.m9431a(YouShouVideosFragment.this);
                    }
                });
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        YouShouVideoAdapter youShouVideoAdapter2 = this.f32112ia;
        if (youShouVideoAdapter2 != null) {
            youShouVideoAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.R.d.c
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    YouShouVideosFragment.m9429a(YouShouVideosFragment.this, baseQuickAdapter, view, i);
                }
            });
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
    public final void m9434Va() {
        if (YouShouApi.f32072a.m9531a() != null) {
            final int i = this.f32110ga + 1;
            this.f29027ca.mo5602b(m9424d(i).m5665a(C1575d.f7600a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.R.d.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YouShouVideosFragment.m9430a(YouShouVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.R.d.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YouShouVideosFragment.m9428a(YouShouVideosFragment.this, (Throwable) obj);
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

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
        if (r0.equals("%E6%9C%80%E6%96%B0") == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
        if (r0.equals("%E6%8E%92%E8%A1%8C") == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
        r5 = com.hex.wanshiwu.p345v2.nidongde.youshou.api.YouShouApi.f32072a.m9531a();
        kotlin.jvm.internal.Intrinsics.m3934a(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007d, code lost:
        if (kotlin.jvm.internal.Intrinsics.m3933a((java.lang.Object) r13.f32111ha, (java.lang.Object) "%E6%8E%92%E8%A1%8C") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007f, code lost:
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0081, code lost:
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
        if (kotlin.jvm.internal.Intrinsics.m3933a((java.lang.Object) r13.f32111ha, (java.lang.Object) "%E6%8E%92%E8%A1%8C") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008a, code lost:
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008c, code lost:
        r10 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008d, code lost:
        r14 = com.hex.wanshiwu.p345v2.nidongde.youshou.api.YouShouApi.DefaultImpls.m9528a(r5, null, r14, 0, r9, r10, 5, null).m5665a(p013c.p059c.p060a.p072g.p077c.p164R.p168d.C1573b.f7598a);
        kotlin.jvm.internal.Intrinsics.m3926b(r14, "{\n                YouShouApi.api!!.fetchRankVideos(\n                    page = page,\n                    type = if (path == TAB_PAI_HANG) 1 else 2,\n                    tid = if (path == TAB_PAI_HANG) 1 else 2\n                ).map {\n                    it.data.content\n                }\n            }");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009f, code lost:
        return r14;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<java.util.List<com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideo>> m9424d(int r14) {
        /*
            r13 = this;
            java.lang.String r0 = r13.f32111ha
            int r1 = r0.hashCode()
            r2 = -1495298863(0xffffffffa6df8cd1, float:-1.5511902E-15)
            r3 = 1
            java.lang.String r4 = "%E6%8E%92%E8%A1%8C"
            if (r1 == r2) goto L45
            r2 = -1006319389(0xffffffffc404c8e3, float:-531.13885)
            if (r1 == r2) goto L3c
            r2 = 122132771(0x7479923, float:1.5016099E-34)
            if (r1 == r2) goto L19
            goto L4b
        L19:
            java.lang.String r1 = "%E6%8E%A8%E8%8D%90"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L4b
        L22:
            com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi$Companion r14 = com.hex.wanshiwu.p345v2.nidongde.youshou.api.YouShouApi.f32072a
            com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi r14 = r14.m9531a()
            kotlin.jvm.internal.Intrinsics.m3934a(r14)
            r0 = 0
            io.reactivex.Single r14 = com.hex.wanshiwu.p345v2.nidongde.youshou.api.YouShouApi.DefaultImpls.m9525a(r14, r0, r3, r0)
            c.c.a.g.c.R.d.g r0 = p013c.p059c.p060a.p072g.p077c.p164R.p168d.C1578g.f7604a
            io.reactivex.Single r14 = r14.m5665a(r0)
            java.lang.String r0 = "{\n                YouShouApi.api!!.fetchTuiJian().map {\n                    it.data.video.content\n                }\n            }"
            kotlin.jvm.internal.Intrinsics.m3926b(r14, r0)
            goto L9f
        L3c:
            java.lang.String r1 = "%E6%9C%80%E6%96%B0"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6b
            goto L4b
        L45:
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L6b
        L4b:
            com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi$Companion r0 = com.hex.wanshiwu.p345v2.nidongde.youshou.api.YouShouApi.f32072a
            com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi r1 = r0.m9531a()
            kotlin.jvm.internal.Intrinsics.m3934a(r1)
            r2 = 0
            r4 = 0
            java.lang.String r5 = r13.f32111ha
            r6 = 5
            r7 = 0
            r3 = r14
            io.reactivex.Single r14 = com.hex.wanshiwu.p345v2.nidongde.youshou.api.YouShouApi.DefaultImpls.m9526a(r1, r2, r3, r4, r5, r6, r7)
            c.c.a.g.c.R.d.f r0 = p013c.p059c.p060a.p072g.p077c.p164R.p168d.C1577f.f7603a
            io.reactivex.Single r14 = r14.m5665a(r0)
            java.lang.String r0 = "{\n                YouShouApi.api!!.search(\n                    page = page,\n                    search = path\n                ).map {\n                    it.data.content\n                }\n            }"
            kotlin.jvm.internal.Intrinsics.m3926b(r14, r0)
            goto L9f
        L6b:
            com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi$Companion r0 = com.hex.wanshiwu.p345v2.nidongde.youshou.api.YouShouApi.f32072a
            com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi r5 = r0.m9531a()
            kotlin.jvm.internal.Intrinsics.m3934a(r5)
            r6 = 0
            r8 = 0
            java.lang.String r0 = r13.f32111ha
            boolean r0 = kotlin.jvm.internal.Intrinsics.m3933a(r0, r4)
            r1 = 2
            if (r0 == 0) goto L81
            r9 = 1
            goto L82
        L81:
            r9 = 2
        L82:
            java.lang.String r0 = r13.f32111ha
            boolean r0 = kotlin.jvm.internal.Intrinsics.m3933a(r0, r4)
            if (r0 == 0) goto L8c
            r10 = 1
            goto L8d
        L8c:
            r10 = 2
        L8d:
            r11 = 5
            r12 = 0
            r7 = r14
            io.reactivex.Single r14 = com.hex.wanshiwu.p345v2.nidongde.youshou.api.YouShouApi.DefaultImpls.m9528a(r5, r6, r7, r8, r9, r10, r11, r12)
            c.c.a.g.c.R.d.b r0 = p013c.p059c.p060a.p072g.p077c.p164R.p168d.C1573b.f7598a
            io.reactivex.Single r14 = r14.m5665a(r0)
            java.lang.String r0 = "{\n                YouShouApi.api!!.fetchRankVideos(\n                    page = page,\n                    type = if (path == TAB_PAI_HANG) 1 else 2,\n                    tid = if (path == TAB_PAI_HANG) 1 else 2\n                ).map {\n                    it.data.content\n                }\n            }"
            kotlin.jvm.internal.Intrinsics.m3926b(r14, r0)
        L9f:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.youshou.video.YouShouVideosFragment.m9424d(int):io.reactivex.Single");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f32110ga = 0;
        m9434Va();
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
    public static final void m9431a(YouShouVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9434Va();
    }

    /* renamed from: a */
    public static final void m9429a(YouShouVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        YouShouVideo youShouVideo = obj instanceof YouShouVideo ? (YouShouVideo) obj : null;
        if (youShouVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(youShouVideo.getVid(), youShouVideo.getName(), youShouVideo.getPic(), "", Platform.YouShou.f31562va, youShouVideo.getVid()), false, null);
        }
    }

    /* renamed from: a */
    public static final List m9432a(YouShouResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((YouShouTuiJian) it.getData()).getVideo().getContent();
    }

    /* renamed from: a */
    public static final void m9430a(YouShouVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        YouShouVideoAdapter youShouVideoAdapter = this$0.f32112ia;
        if (youShouVideoAdapter != null) {
            youShouVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m9433a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9428a(YouShouVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        YouShouVideoAdapter youShouVideoAdapter = this$0.f32112ia;
        if (youShouVideoAdapter != null) {
            youShouVideoAdapter.m31943r().m31810h();
            YouShouVideoAdapter youShouVideoAdapter2 = this$0.f32112ia;
            if (youShouVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(youShouVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m9433a(int i, List<YouShouVideo> list) {
        if (list.isEmpty()) {
            YouShouVideoAdapter youShouVideoAdapter = this.f32112ia;
            if (youShouVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(youShouVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            YouShouVideoAdapter youShouVideoAdapter2 = this.f32112ia;
            if (youShouVideoAdapter2 != null) {
                youShouVideoAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            YouShouVideoAdapter youShouVideoAdapter3 = this.f32112ia;
            if (youShouVideoAdapter3 != null) {
                youShouVideoAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f32110ga = i;
    }

    /* renamed from: a */
    public static final List m9427a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : it) {
            if (((YouShouVideo) obj).isNotAd()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
