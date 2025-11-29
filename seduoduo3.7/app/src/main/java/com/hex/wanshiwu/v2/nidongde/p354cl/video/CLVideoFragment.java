package com.hex.wanshiwu.v2.nidongde.p354cl.video;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.lsj.api.LSJApi;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotSearchVideosResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotSearchVideosResponseType;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p202e.p204b.C1783c;
import p013c.p059c.p060a.p072g.p077c.p202e.p204b.C1792l;
import p013c.p059c.p060a.p072g.p077c.p202e.p204b.C1796p;
import us.ljj.vip01.C5413R;

/* compiled from: CLVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.cl.video.CLVideoFragment */
/* loaded from: classes2.dex */
public final class CLVideoFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29536fa = new Companion(null);

    /* renamed from: ga */
    public CLVideosListAdapter f29537ga;

    /* renamed from: ha */
    public int f29538ha;

    /* renamed from: ia */
    public String f29539ia;
    @Nullable

    /* renamed from: ja */
    public String f29540ja;

    /* compiled from: CLVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.cl.video.CLVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final CLVideoFragment m13929a(@NotNull String navInfo, @NotNull String extraParam) {
            Intrinsics.m3923c(navInfo, "navInfo");
            Intrinsics.m3923c(extraParam, "extraParam");
            CLVideoFragment cLVideoFragment = new CLVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", navInfo);
            bundle.putString("key_activity_param_2", extraParam);
            cLVideoFragment.m38703m(bundle);
            return cLVideoFragment;
        }
    }

    /* renamed from: b */
    public static final List m13932b(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJHotSearchVideosResponse) it.deserialization(new LSJHotSearchVideosResponseType())).getData();
    }

    /* renamed from: c */
    public static final List m13931c(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJHotSearchVideosResponse) it.deserialization(new LSJHotSearchVideosResponseType())).getData();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        String string = m38812Da().getString("key_activity_param_1");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(KEY_ACTIVITY_PARAM_1)!!");
        this.f29539ia = string;
        this.f29540ja = m38812Da().getString("key_activity_param_2");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        String str = this.f29539ia;
        if (str != null) {
            if (!Intrinsics.m3933a((Object) str, (Object) "%E6%8E%A8%E8%8D%90")) {
                String str2 = this.f29539ia;
                if (str2 == null) {
                    Intrinsics.m3918f("navInfo");
                    throw null;
                } else if (!Intrinsics.m3933a((Object) str2, (Object) "%E7%83%AD%E9%97%A8")) {
                    return new LinearLayoutManager(m38810Ea());
                }
            }
            return new GridLayoutManager(m38810Ea(), 2);
        }
        Intrinsics.m3918f("navInfo");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        CLVideosListAdapter cLVideosListAdapter = this.f29537ga;
        if (cLVideosListAdapter != null) {
            return cLVideosListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        String str = this.f29539ia;
        if (str != null) {
            if (!Intrinsics.m3933a((Object) str, (Object) "%E6%8E%A8%E8%8D%90")) {
                String str2 = this.f29539ia;
                if (str2 == null) {
                    Intrinsics.m3918f("navInfo");
                    throw null;
                } else if (!Intrinsics.m3933a((Object) str2, (Object) "%E7%83%AD%E9%97%A8")) {
                    return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(12), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8));
                }
            }
            return new GridSpacingItemDecoration((int) SizeUtil.m14510a(4), true, 0, 0, 12, null);
        }
        Intrinsics.m3918f("navInfo");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo9173Qa() {
        /*
            r5 = this;
            com.hex.wanshiwu.v2.nidongde.cl.video.CLVideosListAdapter r0 = new com.hex.wanshiwu.v2.nidongde.cl.video.CLVideosListAdapter
            java.lang.String r1 = r5.f29539ia
            java.lang.String r2 = "navInfo"
            r3 = 0
            if (r1 == 0) goto L65
            java.lang.String r4 = "%E6%8E%A8%E8%8D%90"
            boolean r1 = kotlin.jvm.internal.Intrinsics.m3933a(r1, r4)
            if (r1 != 0) goto L26
            java.lang.String r1 = r5.f29539ia
            if (r1 == 0) goto L22
            java.lang.String r2 = "%E7%83%AD%E9%97%A8"
            boolean r1 = kotlin.jvm.internal.Intrinsics.m3933a(r1, r2)
            if (r1 == 0) goto L1e
            goto L26
        L1e:
            r1 = 2131558463(0x7f0d003f, float:1.8742243E38)
            goto L29
        L22:
            kotlin.jvm.internal.Intrinsics.m3918f(r2)
            throw r3
        L26:
            r1 = 2131558597(0x7f0d00c5, float:1.8742514E38)
        L29:
            r0.<init>(r5, r1)
            r5.f29537ga = r0
            com.hex.wanshiwu.v2.nidongde.cl.video.CLVideosListAdapter r0 = r5.f29537ga
            java.lang.String r1 = "adapter"
            if (r0 == 0) goto L61
            com.chad.library.adapter.base.module.BaseLoadMoreModule r0 = r0.m31943r()
            r2 = 1
            r0.m31815c(r2)
            com.hex.wanshiwu.v2.nidongde.cl.video.CLVideosListAdapter r0 = r5.f29537ga
            if (r0 == 0) goto L5d
            com.chad.library.adapter.base.module.BaseLoadMoreModule r0 = r0.m31943r()
            c.c.a.g.c.e.b.j r2 = new c.c.a.g.c.e.b.j
            r2.<init>()
            r0.m31828a(r2)
            com.hex.wanshiwu.v2.nidongde.cl.video.CLVideosListAdapter r0 = r5.f29537ga
            if (r0 == 0) goto L59
            c.c.a.g.c.e.b.n r1 = new c.c.a.g.c.e.b.n
            r1.<init>()
            r0.m31992a(r1)
            return
        L59:
            kotlin.jvm.internal.Intrinsics.m3918f(r1)
            throw r3
        L5d:
            kotlin.jvm.internal.Intrinsics.m3918f(r1)
            throw r3
        L61:
            kotlin.jvm.internal.Intrinsics.m3918f(r1)
            throw r3
        L65:
            kotlin.jvm.internal.Intrinsics.m3918f(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.p354cl.video.CLVideoFragment.mo9173Qa():void");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m13940Va() {
        if (LSJApi.f30444a.m12592a() != null) {
            final int i = this.f29538ha + 1;
            this.f29027ca.mo5602b(m13930d(i).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.e.b.m
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    CLVideoFragment.m13936a(CLVideoFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.e.b.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    CLVideoFragment.m13934a(CLVideoFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Wa */
    public final void m13939Wa() {
        m13940Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.lsg_bg));
    }

    /* renamed from: d */
    public final Single<List<LSJVideo>> m13930d(int i) {
        int i2;
        if (i == 1) {
            i2 = 0;
        } else {
            CLVideosListAdapter cLVideosListAdapter = this.f29537ga;
            if (cLVideosListAdapter != null) {
                i2 = ((LSJVideo) _Collections.m4183f((List<? extends Object>) cLVideosListAdapter.m31952j())).getVideoId();
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        String str = this.f29539ia;
        if (str != null) {
            if (!Intrinsics.m3933a((Object) str, (Object) "%E6%8E%A8%E8%8D%90")) {
                String str2 = this.f29539ia;
                if (str2 == null) {
                    Intrinsics.m3918f("navInfo");
                    throw null;
                } else if (!Intrinsics.m3933a((Object) str2, (Object) "%E7%83%AD%E9%97%A8")) {
                    String str3 = this.f29539ia;
                    if (str3 == null) {
                        Intrinsics.m3918f("navInfo");
                        throw null;
                    } else if (Intrinsics.m3933a((Object) str3, (Object) "%E6%94%BE%E6%98%A0%E5%8E%85")) {
                        LSJApi a = LSJApi.f30444a.m12592a();
                        Intrinsics.m3934a(a);
                        String str4 = this.f29540ja;
                        Intrinsics.m3934a((Object) str4);
                        Single<List<LSJVideo>> a2 = LSJApi.DefaultImpls.m12585a(a, str4, i2, 0, 4, (Object) null).m5665a(C1792l.f7838a);
                        Intrinsics.m3926b(a2, "{\n            LSJApi.api!!\n                .fetchFangYingTingVideo(\n                    extraParam!!,\n                    lastId = lastId,\n                )\n                .map {\n                    it.deserialization(LSJHotSearchVideosResponseType()).data\n                }\n\n        }");
                        return a2;
                    } else {
                        LSJApi a3 = LSJApi.f30444a.m12592a();
                        Intrinsics.m3934a(a3);
                        String str5 = this.f29540ja;
                        if (str5 == null) {
                            str5 = "";
                        }
                        Single<List<LSJVideo>> a4 = LSJApi.DefaultImpls.m12587a(a3, 0, i, str5, 1, (Object) null).m5665a(C1783c.f7829a);
                        Intrinsics.m3926b(a4, "{\n            LSJApi.api!!\n                .fetchDayVideo(\n                    page = pageNo,\n                    recommendDate = extraParam ?: \"\"\n                )\n                .map {\n                    it.deserialization(LSJHotSearchVideosResponseType()).data\n                }\n        }");
                        return a4;
                    }
                }
            }
            LSJApi a5 = LSJApi.f30444a.m12592a();
            Intrinsics.m3934a(a5);
            String str6 = this.f29539ia;
            if (str6 != null) {
                Single<List<LSJVideo>> a6 = LSJApi.DefaultImpls.m12589a(a5, 0, i2, Intrinsics.m3933a((Object) str6, (Object) "%E6%8E%A8%E8%8D%90") ? 1 : 2, 1, (Object) null).m5665a(C1796p.f7843a);
                Intrinsics.m3926b(a6, "{\n            LSJApi.api!!\n                .fetchGoldVideo(\n                    lastId = lastId,\n                    sortBy = if (navInfo == TAB_TUI_JIAN) 1 else 2\n                )\n                .map {\n                    it.deserialization(LSJHotSearchVideosResponseType()).data\n                }\n        }");
                return a6;
            }
            Intrinsics.m3918f("navInfo");
            throw null;
        }
        Intrinsics.m3918f("navInfo");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f29538ha = 0;
        m13940Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.lsg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.lsg_bg));
    }

    /* renamed from: a */
    public static final void m13937a(CLVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13939Wa();
    }

    /* renamed from: a */
    public static final void m13935a(CLVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LSJVideo lSJVideo = obj instanceof LSJVideo ? (LSJVideo) obj : null;
        if (lSJVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(lSJVideo.getId(), lSJVideo.getTitle(), lSJVideo.getVideoImg(), lSJVideo.getPlayUrl(), Platform.LSJ.f31562va, lSJVideo.getKw()), false, null);
        }
    }

    /* renamed from: a */
    public static final List m13933a(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJHotSearchVideosResponse) it.deserialization(new LSJHotSearchVideosResponseType())).getData();
    }

    /* renamed from: a */
    public static final void m13936a(CLVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        CLVideosListAdapter cLVideosListAdapter = this$0.f29537ga;
        if (cLVideosListAdapter != null) {
            cLVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m13938a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13934a(CLVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        CLVideosListAdapter cLVideosListAdapter = this$0.f29537ga;
        if (cLVideosListAdapter != null) {
            cLVideosListAdapter.m31943r().m31810h();
            CLVideosListAdapter cLVideosListAdapter2 = this$0.f29537ga;
            if (cLVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(cLVideosListAdapter2.m31943r(), false, 1, null);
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
    public final void m13938a(int i, List<LSJVideo> list) {
        if (list.isEmpty()) {
            CLVideosListAdapter cLVideosListAdapter = this.f29537ga;
            if (cLVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(cLVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                CLVideosListAdapter cLVideosListAdapter2 = this.f29537ga;
                if (cLVideosListAdapter2 != null) {
                    cLVideosListAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                CLVideosListAdapter cLVideosListAdapter3 = this.f29537ga;
                if (cLVideosListAdapter3 != null) {
                    cLVideosListAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f29538ha = i;
        }
    }
}
