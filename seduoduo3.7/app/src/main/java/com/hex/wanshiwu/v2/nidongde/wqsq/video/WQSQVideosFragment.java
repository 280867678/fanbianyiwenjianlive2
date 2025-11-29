package com.hex.wanshiwu.v2.nidongde.wqsq.video;

import android.os.Bundle;
import android.os.Parcelable;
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
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQApi;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQCommonVideoResponse;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import com.hex.wanshiwu.v2.util.PadUtil;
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
import p013c.p059c.p060a.p072g.p077c.p114I.p120f.C1284e;
import us.ljj.vip01.C5413R;

/* compiled from: WQSQVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.video.WQSQVideosFragment */
/* loaded from: classes2.dex */
public final class WQSQVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31685fa = new Companion(null);

    /* renamed from: ga */
    public int f31686ga;

    /* renamed from: ha */
    public WQSQNavInfo f31687ha;
    @NotNull

    /* renamed from: ia */
    public String f31688ia = "DATA_FROM_ZHUAN_TI";

    /* renamed from: ja */
    public WQSQVideosAdapter f31689ja;

    /* compiled from: WQSQVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.video.WQSQVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final WQSQVideosFragment m10439a(@NotNull String dataFrom, @NotNull WQSQNavInfo navInfo) {
            Intrinsics.m3923c(dataFrom, "dataFrom");
            Intrinsics.m3923c(navInfo, "navInfo");
            WQSQVideosFragment wQSQVideosFragment = new WQSQVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", dataFrom);
            bundle.putParcelable("key_activity_param_2", navInfo);
            wQSQVideosFragment.m38703m(bundle);
            return wQSQVideosFragment;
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
        String string = m38812Da().getString("key_activity_param_1", "DATA_FROM_ZHUAN_TI");
        Intrinsics.m3926b(string, "requireArguments().getString(AppConst.KEY_ACTIVITY_PARAM_1, WQSQ_DATA_FROM_ZUAN_TI)");
        this.f31688ia = string;
        Parcelable parcelable = m38812Da().getParcelable("key_activity_param_2");
        Intrinsics.m3934a(parcelable);
        Intrinsics.m3926b(parcelable, "requireArguments().getParcelable(AppConst.KEY_ACTIVITY_PARAM_2)!!");
        this.f31687ha = (WQSQNavInfo) parcelable;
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
        WQSQVideosAdapter wQSQVideosAdapter = this.f31689ja;
        if (wQSQVideosAdapter != null) {
            return wQSQVideosAdapter;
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
        this.f31689ja = new WQSQVideosAdapter(this, R.layout.wqsq_index_video_item);
        WQSQVideosAdapter wQSQVideosAdapter = this.f31689ja;
        if (wQSQVideosAdapter != null) {
            wQSQVideosAdapter.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.I.f.a
                @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                /* renamed from: a */
                public final void mo10726a() {
                    WQSQVideosFragment.m10444a(WQSQVideosFragment.this);
                }
            });
            WQSQVideosAdapter wQSQVideosAdapter2 = this.f31689ja;
            if (wQSQVideosAdapter2 != null) {
                wQSQVideosAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.I.f.b
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        WQSQVideosFragment.m10442a(WQSQVideosFragment.this, baseQuickAdapter, view, i);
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
    public final String m10448Va() {
        String str;
        String str2 = AppConst.WQSQConfig.f28933a;
        String str3 = this.f31688ia;
        int hashCode = str3.hashCode();
        if (hashCode != -1930941684) {
            str = hashCode != 661122657 ? "/index/album/lists" : "/index/album/lists";
        } else {
            if (str3.equals("DATA_FROM_ZUI_XIN")) {
                str = "/index/cate/more_video";
            }
            str = "/index/cate/videos";
        }
        return Intrinsics.m3930a(str2, (Object) str);
    }

    /* renamed from: Wa */
    public final void m10447Wa() {
        if (WQSQApi.f31645a.m10544a() != null) {
            final int i = this.f31686ga + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            WQSQApi a = WQSQApi.f31645a.m10544a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m10548a(Intrinsics.m3930a(m10448Va(), (Object) m10440d(i))).m5665a(C1284e.f7279a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.I.f.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    WQSQVideosFragment.m10443a(WQSQVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.I.f.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    WQSQVideosFragment.m10441a(WQSQVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m38810Ea());
        materialHeader.m8576b(R.color.zyd_text_selected_color);
        refreshLayout.m8541a(materialHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.zyd_text_selected_color));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m10440d(int r23) {
        /*
            r22 = this;
            r0 = r22
            java.lang.String r1 = r0.f31688ia
            int r2 = r1.hashCode()
            r3 = -1930941684(0xffffffff8ce82b0c, float:-3.5771168E-31)
            r4 = 0
            java.lang.String r5 = "navInfo"
            if (r2 == r3) goto L72
            r3 = 661122657(0x2767ee61, float:3.2186915E-15)
            if (r2 == r3) goto L47
            r3 = 1933271648(0x733b6260, float:1.4846112E31)
            if (r2 == r3) goto L1b
            goto L7a
        L1b:
            java.lang.String r2 = "DATA_FROM_ZHUAN_TI"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L24
            goto L7a
        L24:
            com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQCategoryVideoRequest r1 = new com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQCategoryVideoRequest
            java.lang.String r7 = java.lang.String.valueOf(r23)
            com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo r2 = r0.f31687ha
            if (r2 == 0) goto L43
            int r2 = r2.getId()
            java.lang.String r8 = java.lang.String.valueOf(r2)
            r9 = 0
            r10 = 0
            r12 = 12
            r13 = 0
            java.lang.String r11 = "1"
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            goto Lb1
        L43:
            kotlin.jvm.internal.Intrinsics.m3918f(r5)
            throw r4
        L47:
            java.lang.String r2 = "DATA_FROM_RECOMMEND_CATEGORY"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            goto L7a
        L50:
            com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQCategoryVideoRequest r1 = new com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQCategoryVideoRequest
            java.lang.String r7 = java.lang.String.valueOf(r23)
            com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo r2 = r0.f31687ha
            if (r2 == 0) goto L6e
            int r2 = r2.getId()
            java.lang.String r8 = java.lang.String.valueOf(r2)
            r9 = 0
            r10 = 0
            r12 = 12
            r13 = 0
            java.lang.String r11 = "3"
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            goto Lb1
        L6e:
            kotlin.jvm.internal.Intrinsics.m3918f(r5)
            throw r4
        L72:
            java.lang.String r2 = "DATA_FROM_ZUI_XIN"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L9b
        L7a:
            com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQNavVideoRequest r1 = new com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQNavVideoRequest
            java.lang.String r7 = java.lang.String.valueOf(r23)
            com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo r2 = r0.f31687ha
            if (r2 == 0) goto L97
            int r2 = r2.getId()
            java.lang.String r8 = java.lang.String.valueOf(r2)
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 28
            r13 = 0
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            goto Lb1
        L97:
            kotlin.jvm.internal.Intrinsics.m3918f(r5)
            throw r4
        L9b:
            com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQLatestVideoRequest r1 = new com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQLatestVideoRequest
            java.lang.String r15 = java.lang.String.valueOf(r23)
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 30
            r21 = 0
            r14 = r1
            r14.<init>(r15, r16, r17, r18, r19, r20, r21)
        Lb1:
            java.lang.String r1 = com.hex.wanshiwu.util.GsonUtil.m14696a(r1)
            java.lang.String r1 = com.hex.wanshiwu.p345v2.nidongde.wqsq.util.WQSQRequestUtil.m10468a(r1)
            java.lang.String r2 = "?params="
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.m3930a(r2, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.wqsq.video.WQSQVideosFragment.m10440d(int):java.lang.String");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31686ga = 0;
        m10447Wa();
    }

    /* renamed from: a */
    public static final void m10444a(WQSQVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10447Wa();
    }

    /* renamed from: a */
    public static final void m10442a(WQSQVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        WQSQVideo wQSQVideo = obj instanceof WQSQVideo ? (WQSQVideo) obj : null;
        if (wQSQVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(wQSQVideo.getId()), wQSQVideo.getName(), wQSQVideo.getLogo(), wQSQVideo.getVideo_url(), Platform.WQSQ.f31562va, String.valueOf(wQSQVideo.getId())), false, new Report.VideoTrackingModel(Platform.WQSQ.f31561ua, wQSQVideo.getName(), wQSQVideo.getLogo(), String.valueOf(wQSQVideo.getId()), wQSQVideo.getVideo_url(), ""));
        }
    }

    /* renamed from: a */
    public static final List m10445a(WQSQResponse it) {
        Intrinsics.m3923c(it, "it");
        List<WQSQVideo> lists = ((WQSQCommonVideoResponse) it.getData()).getLists();
        ArrayList arrayList = new ArrayList();
        for (Object obj : lists) {
            if (((WQSQVideo) obj).getNick_name() != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m10443a(WQSQVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        WQSQVideosAdapter wQSQVideosAdapter = this$0.f31689ja;
        if (wQSQVideosAdapter != null) {
            wQSQVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10446a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10441a(WQSQVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        WQSQVideosAdapter wQSQVideosAdapter = this$0.f31689ja;
        if (wQSQVideosAdapter != null) {
            wQSQVideosAdapter.m31943r().m31810h();
            WQSQVideosAdapter wQSQVideosAdapter2 = this$0.f31689ja;
            if (wQSQVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(wQSQVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m10446a(int i, List<WQSQVideo> list) {
        if (list.isEmpty()) {
            WQSQVideosAdapter wQSQVideosAdapter = this.f31689ja;
            if (wQSQVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(wQSQVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            WQSQVideosAdapter wQSQVideosAdapter2 = this.f31689ja;
            if (wQSQVideosAdapter2 != null) {
                wQSQVideosAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            WQSQVideosAdapter wQSQVideosAdapter3 = this.f31689ja;
            if (wQSQVideosAdapter3 != null) {
                wQSQVideosAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31686ga = i;
    }
}
