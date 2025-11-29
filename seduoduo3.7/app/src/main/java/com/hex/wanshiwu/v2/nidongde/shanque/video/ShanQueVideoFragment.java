package com.hex.wanshiwu.v2.nidongde.shanque.video;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.shanque.api.ShanQueApi;
import com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoInfo;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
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
import p013c.p059c.p060a.p072g.p077c.p078A.p081c.C1106g;
import us.ljj.vip01.C5413R;

/* compiled from: ShanQueVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.video.ShanQueVideoFragment */
/* loaded from: classes2.dex */
public final class ShanQueVideoFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31300fa = new Companion(null);

    /* renamed from: ga */
    public ShanQueVideoListAdapter f31301ga;

    /* renamed from: ha */
    public int f31302ha;

    /* renamed from: ia */
    public String f31303ia;
    @NotNull

    /* renamed from: ja */
    public String f31304ja = "SHAN_QUE_DATE_FROM_DASHBOARD";

    /* compiled from: ShanQueVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.video.ShanQueVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ShanQueVideoFragment m11189a(@NotNull String fromTabNav, @NotNull String navInfo) {
            Intrinsics.m3923c(fromTabNav, "fromTabNav");
            Intrinsics.m3923c(navInfo, "navInfo");
            ShanQueVideoFragment shanQueVideoFragment = new ShanQueVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", fromTabNav);
            bundle.putString("key_activity_param_2", navInfo);
            shanQueVideoFragment.m38703m(bundle);
            return shanQueVideoFragment;
        }
    }

    /* renamed from: b */
    public static final void m11191b(ShanQueVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        if (!Intrinsics.m3933a((Object) this$0.f31304ja, (Object) "SHAN_QUE_DATE_FROM_USER_INFO")) {
            Object obj = adapter.m31952j().get(i);
            ShanQueVideoInfo shanQueVideoInfo = obj instanceof ShanQueVideoInfo ? (ShanQueVideoInfo) obj : null;
            if (shanQueVideoInfo != null) {
                ShanQueVideosActivity.Companion companion = ShanQueVideosActivity.Companion;
                Context Ea = this$0.m38810Ea();
                Intrinsics.m3926b(Ea, "requireContext()");
                this$0.m38757b(companion.m11184a(Ea, "SHAN_QUE_DATE_FROM_USER_INFO", shanQueVideoInfo.getUserinfo().getId(), shanQueVideoInfo.getUserinfo().getUser_nicename()));
            }
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        String string = m38812Da().getString("key_activity_param_1");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(KEY_ACTIVITY_PARAM_1)!!");
        this.f31304ja = string;
        String string2 = m38812Da().getString("key_activity_param_2", "SHAN_QUE_DATE_FROM_DASHBOARD");
        Intrinsics.m3926b(string2, "requireArguments().getString(KEY_ACTIVITY_PARAM_2, SHAN_QUE_DATE_FROM_DASHBOARD)");
        this.f31303ia = string2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new StaggeredGridLayoutManager(2, 1);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        ShanQueVideoListAdapter shanQueVideoListAdapter = this.f31301ga;
        if (shanQueVideoListAdapter != null) {
            return shanQueVideoListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(12.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31301ga = new ShanQueVideoListAdapter(this, R.layout.shan_que_video_item);
        ShanQueVideoListAdapter shanQueVideoListAdapter = this.f31301ga;
        if (shanQueVideoListAdapter != null) {
            shanQueVideoListAdapter.m31943r().m31815c(true);
            ShanQueVideoListAdapter shanQueVideoListAdapter2 = this.f31301ga;
            if (shanQueVideoListAdapter2 != null) {
                shanQueVideoListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.A.c.d
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        ShanQueVideoFragment.m11195a(ShanQueVideoFragment.this);
                    }
                });
                ShanQueVideoListAdapter shanQueVideoListAdapter3 = this.f31301ga;
                if (shanQueVideoListAdapter3 != null) {
                    shanQueVideoListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.A.c.c
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            ShanQueVideoFragment.m11193a(ShanQueVideoFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    ShanQueVideoListAdapter shanQueVideoListAdapter4 = this.f31301ga;
                    if (shanQueVideoListAdapter4 != null) {
                        shanQueVideoListAdapter4.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.A.c.f
                            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
                            /* renamed from: a */
                            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                                ShanQueVideoFragment.m11191b(ShanQueVideoFragment.this, baseQuickAdapter, view, i);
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
    public final void m11199Va() {
        if (ShanQueApi.f31281a.m11245a() != null) {
            final int i = this.f31302ha + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            ShanQueApi a = ShanQueApi.f31281a.m11245a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m11246a(m11190d(i)).m5665a(C1106g.f7080a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.A.c.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ShanQueVideoFragment.m11194a(ShanQueVideoFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.A.c.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ShanQueVideoFragment.m11192a(ShanQueVideoFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Wa */
    public final void m11198Wa() {
        m11199Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.comm_background_color));
    }

    /* renamed from: d */
    public final String m11190d(int i) {
        if (Intrinsics.m3933a((Object) this.f31304ja, (Object) "SHAN_QUE_DATE_FROM_USER_INFO")) {
            StringBuilder sb = new StringBuilder();
            sb.append(AppConst.ShanQueConfig.f28914a);
            sb.append("/api/public/?service=Video.getHomeVideo&uid=-1&touid=");
            String str = this.f31303ia;
            if (str != null) {
                sb.append(str);
                sb.append("&p=");
                sb.append(i);
                return sb.toString();
            }
            Intrinsics.m3918f("navInfo");
            throw null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AppConst.ShanQueConfig.f28914a);
        sb2.append("/api/public/?service=");
        String str2 = this.f31303ia;
        if (str2 != null) {
            sb2.append(str2);
            sb2.append("&uid=-1&p=");
            sb2.append(i);
            return sb2.toString();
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
        this.f31302ha = 0;
        m11199Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        refreshLayout.m8541a(new ClassicsHeader(m38810Ea()));
    }

    /* renamed from: a */
    public static final void m11195a(ShanQueVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11198Wa();
    }

    /* renamed from: a */
    public static final void m11193a(ShanQueVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        ShanQueVideoInfo shanQueVideoInfo = obj instanceof ShanQueVideoInfo ? (ShanQueVideoInfo) obj : null;
        if (shanQueVideoInfo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(shanQueVideoInfo.getPlayUrl(), shanQueVideoInfo.getTitle(), shanQueVideoInfo.getThumb(), shanQueVideoInfo.getPlayUrl(), Platform.SHAN_QUE.f31562va, shanQueVideoInfo.getUserinfo().getId()), false, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
        if ((r2.getTitle().length() > 0) != false) goto L13;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List m11196a(com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoResponse r6) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.m3923c(r6, r0)
            com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueData r6 = r6.getData()
            java.util.List r6 = r6.getInfo()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L16:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L48
            java.lang.Object r1 = r6.next()
            r2 = r1
            com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoInfo r2 = (com.hex.wanshiwu.p345v2.nidongde.shanque.api.model.ShanQueVideoInfo) r2
            java.lang.String r3 = r2.is_ad()
            java.lang.String r4 = "0"
            boolean r3 = kotlin.jvm.internal.Intrinsics.m3933a(r3, r4)
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L41
            java.lang.String r2 = r2.getTitle()
            int r2 = r2.length()
            if (r2 <= 0) goto L3d
            r2 = 1
            goto L3e
        L3d:
            r2 = 0
        L3e:
            if (r2 == 0) goto L41
            goto L42
        L41:
            r4 = 0
        L42:
            if (r4 == 0) goto L16
            r0.add(r1)
            goto L16
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.shanque.video.ShanQueVideoFragment.m11196a(com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoResponse):java.util.List");
    }

    /* renamed from: a */
    public static final void m11194a(ShanQueVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        ShanQueVideoListAdapter shanQueVideoListAdapter = this$0.f31301ga;
        if (shanQueVideoListAdapter != null) {
            shanQueVideoListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m11197a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11192a(ShanQueVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        ShanQueVideoListAdapter shanQueVideoListAdapter = this$0.f31301ga;
        if (shanQueVideoListAdapter != null) {
            shanQueVideoListAdapter.m31943r().m31810h();
            ShanQueVideoListAdapter shanQueVideoListAdapter2 = this$0.f31301ga;
            if (shanQueVideoListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(shanQueVideoListAdapter2.m31943r(), false, 1, null);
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
    public final void m11197a(int i, List<ShanQueVideoInfo> list) {
        if (list.isEmpty()) {
            ShanQueVideoListAdapter shanQueVideoListAdapter = this.f31301ga;
            if (shanQueVideoListAdapter != null) {
                BaseLoadMoreModule.m31824a(shanQueVideoListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                ShanQueVideoListAdapter shanQueVideoListAdapter2 = this.f31301ga;
                if (shanQueVideoListAdapter2 != null) {
                    shanQueVideoListAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                ShanQueVideoListAdapter shanQueVideoListAdapter3 = this.f31301ga;
                if (shanQueVideoListAdapter3 != null) {
                    shanQueVideoListAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f31302ha = i;
        }
    }
}
