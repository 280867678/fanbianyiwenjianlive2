package tencent.p721wf;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCollectionContentResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCommonRequest;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment;
import tencent.p195fg.KHUtil;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p690vf.KHApi;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.wf.h */
/* loaded from: classes.dex */
public final class KHCollectionContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f23741r0 = 0;

    /* renamed from: l0 */
    public Map<Integer, View> f23742l0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f23743m0 = "";

    /* renamed from: n0 */
    public String f23744n0 = "";

    /* renamed from: o0 */
    public int f23745o0;

    /* renamed from: p0 */
    public KHVideosListAdapter f23746p0;

    /* renamed from: q0 */
    public int f23747q0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.kh_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.kh_toolbar));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f23742l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            String string = bundle.getString("key_activity_param_1", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_1, \"\")");
            this.f23743m0 = string;
            String string2 = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f23744n0 = string2;
            this.f23745o0 = bundle.getInt("key_activity_param_3");
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f23742l0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: f1 */
    public void mo58f1(RecyclerView recyclerView) {
        C5964j.m2153e(recyclerView, "recyclerView");
        C5964j.m2153e(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.kh_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.kh_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.wf.a
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                KHCollectionContentFragment hVar = KHCollectionContentFragment.this;
                int i = KHCollectionContentFragment.f23741r0;
                C5964j.m2153e(hVar, "this$0");
                C5964j.m2153e(fVar, "it");
                hVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.kh_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f23747q0 = 0;
        m1789p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        KHVideosListAdapter iVar = this.f23746p0;
        if (iVar != null) {
            return iVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f23742l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        KHVideosListAdapter iVar = new KHVideosListAdapter(this, R.layout.kh_video_item);
        this.f23746p0 = iVar;
        if (iVar != null) {
            iVar.m8741i().m9960i(true);
            KHVideosListAdapter iVar2 = this.f23746p0;
            if (iVar2 != null) {
                LoadMoreModule i = iVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.wf.d
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        KHCollectionContentFragment hVar = KHCollectionContentFragment.this;
                        int i2 = KHCollectionContentFragment.f23741r0;
                        C5964j.m2153e(hVar, "this$0");
                        hVar.m1789p1();
                    }
                };
                i.m9960i(true);
                KHVideosListAdapter iVar3 = this.f23746p0;
                if (iVar3 != null) {
                    iVar3.f8760i = new AbstractC2229c() { // from class: tencent.wf.b
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            KHCollectionContentFragment hVar = KHCollectionContentFragment.this;
                            int i3 = KHCollectionContentFragment.f23741r0;
                            C5964j.m2153e(hVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            KHVideo kHVideo = obj instanceof KHVideo ? (KHVideo) obj : null;
                            if (kHVideo != null) {
                                EnumC4689a aVar = EnumC4689a.KH;
                                VideoDetailsActivityV2.m11432D(hVar.m946M0(), new Video(kHVideo.getId(), kHVideo.getTitle(), kHVideo.getCover(), "", aVar.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, kHVideo.getTitle(), kHVideo.getCover(), kHVideo.getId(), "", hVar.f23744n0));
                            }
                        }
                    };
                } else {
                    C5964j.m2147k("adapter");
                    throw null;
                }
            } else {
                C5964j.m2147k("adapter");
                throw null;
            }
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: o1 */
    public void mo92o1() {
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.wf.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KHCollectionContentFragment hVar = KHCollectionContentFragment.this;
                int i = KHCollectionContentFragment.f23741r0;
                C5964j.m2153e(hVar, "this$0");
                hVar.m950K0().finish();
            }
        });
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f23744n0);
        ((TextView) mo59e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.white));
        ((ImageView) mo59e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
    }

    /* renamed from: p1 */
    public final void m1789p1() {
        Single<KHResponse<KHCollectionContentResponse>> kVar;
        Object obj;
        KHApi.C5871a aVar = KHApi.f22597a;
        Objects.requireNonNull(aVar);
        if (KHApi.C5871a.f22599b != null) {
            final int i = this.f23747q0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Map<String, String> c = KHUtil.m8563c();
            TreeMap treeMap = new TreeMap();
            int i2 = this.f23745o0;
            if (i2 != 0) {
                if (i2 == 6) {
                    treeMap.put("channelId", "0");
                    treeMap.put("pageIndex", String.valueOf(i));
                    treeMap.put("pageSize", "30");
                    treeMap.put("moduleId", this.f23743m0);
                    treeMap.put("oprationType", "1");
                    KHCommonRequest a = KHUtil.m8565a(treeMap);
                    C5964j.m2155c(a);
                    C5964j.m2154d(a, "buildRequestParams(extraParam)!!");
                    Objects.requireNonNull(aVar);
                    KHApi aVar3 = KHApi.C5871a.f22599b;
                    C5964j.m2155c(aVar3);
                    C5964j.m2154d(c, "headers");
                    kVar = aVar3.m2217e(c, a);
                } else if (i2 == 2) {
                    obj = "30";
                } else if (i2 == 3) {
                    treeMap.put("actorId", this.f23743m0);
                    treeMap.put("oprationType", "1");
                    treeMap.put("pageIndex", String.valueOf(i));
                    treeMap.put("pageSize", "20");
                    KHCommonRequest a2 = KHUtil.m8565a(treeMap);
                    C5964j.m2155c(a2);
                    C5964j.m2154d(a2, "buildRequestParams(extraParam)!!");
                    Objects.requireNonNull(aVar);
                    KHApi aVar4 = KHApi.C5871a.f22599b;
                    C5964j.m2155c(aVar4);
                    C5964j.m2154d(c, "headers");
                    kVar = aVar4.m2218d(c, a2);
                } else if (i2 != 4) {
                    treeMap.put("lableId", this.f23743m0);
                    treeMap.put("oprationType", "1");
                    treeMap.put("pageIndex", String.valueOf(i));
                    treeMap.put("pageSize", "20");
                    treeMap.put("type", "2");
                    treeMap.put("isFlag", "1");
                    KHCommonRequest a3 = KHUtil.m8565a(treeMap);
                    C5964j.m2155c(a3);
                    C5964j.m2154d(a3, "buildRequestParams(extraParam)!!");
                    Objects.requireNonNull(aVar);
                    KHApi aVar5 = KHApi.C5871a.f22599b;
                    C5964j.m2155c(aVar5);
                    C5964j.m2154d(c, "headers");
                    kVar = aVar5.m2216f(c, a3);
                } else {
                    treeMap.put("channelIdStrings", this.f23743m0);
                    treeMap.put("oprationType", "1");
                    treeMap.put("pageIndex", String.valueOf(i));
                    treeMap.put("pageSize", "20");
                    KHCommonRequest a4 = KHUtil.m8565a(treeMap);
                    C5964j.m2155c(a4);
                    C5964j.m2154d(a4, "buildRequestParams(extraParam)!!");
                    Objects.requireNonNull(aVar);
                    KHApi aVar6 = KHApi.C5871a.f22599b;
                    C5964j.m2155c(aVar6);
                    C5964j.m2154d(c, "headers");
                    kVar = aVar6.m2212j(c, a4);
                }
                aVar2.mo1729c(kVar.m3712c(C6207e.f23737a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.wf.g
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj2) {
                        KHCollectionContentFragment hVar = KHCollectionContentFragment.this;
                        int i3 = i;
                        List list = (List) obj2;
                        int i4 = KHCollectionContentFragment.f23741r0;
                        C5964j.m2153e(hVar, "this$0");
                        ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                        KHVideosListAdapter iVar = hVar.f23746p0;
                        if (iVar != null) {
                            iVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                KHVideosListAdapter iVar2 = hVar.f23746p0;
                                if (iVar2 != null) {
                                    iVar2.m8741i().m9963f();
                                    KHVideosListAdapter iVar3 = hVar.f23746p0;
                                    if (iVar3 != null) {
                                        LoadMoreModule.m9962g(iVar3.m8741i(), false, 1, null);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                if (i3 == 1) {
                                    KHVideosListAdapter iVar4 = hVar.f23746p0;
                                    if (iVar4 != null) {
                                        iVar4.m8735r(list);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                } else {
                                    KHVideosListAdapter iVar5 = hVar.f23746p0;
                                    if (iVar5 != null) {
                                        iVar5.m8747b(list);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                }
                                hVar.f23747q0 = i3;
                            }
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }
                }, new AbstractC5960c() { // from class: tencent.wf.f
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj2) {
                        KHCollectionContentFragment hVar = KHCollectionContentFragment.this;
                        Throwable th = (Throwable) obj2;
                        int i3 = KHCollectionContentFragment.f23741r0;
                        C5964j.m2153e(hVar, "this$0");
                        ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                        KHVideosListAdapter iVar = hVar.f23746p0;
                        if (iVar != null) {
                            iVar.m8741i().m9963f();
                            KHVideosListAdapter iVar2 = hVar.f23746p0;
                            if (iVar2 != null) {
                                LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                AnimatorSetCompat.m2317s0("无更多更数据");
                                return;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }));
            }
            obj = "30";
            treeMap.put("channelId", this.f23743m0);
            treeMap.put("pageIndex", String.valueOf(i));
            treeMap.put("pageSize", obj);
            treeMap.put("channelType", "1");
            treeMap.put("isFlag", "0");
            KHCommonRequest a5 = KHUtil.m8565a(treeMap);
            C5964j.m2155c(a5);
            C5964j.m2154d(a5, "buildRequestParams(extraParam)!!");
            Objects.requireNonNull(aVar);
            KHApi aVar7 = KHApi.C5871a.f22599b;
            C5964j.m2155c(aVar7);
            C5964j.m2154d(c, "headers");
            kVar = aVar7.m2215g(c, a5);
            aVar2.mo1729c(kVar.m3712c(C6207e.f23737a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.wf.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj2) {
                    KHCollectionContentFragment hVar = KHCollectionContentFragment.this;
                    int i3 = i;
                    List list = (List) obj2;
                    int i4 = KHCollectionContentFragment.f23741r0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    KHVideosListAdapter iVar = hVar.f23746p0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            KHVideosListAdapter iVar2 = hVar.f23746p0;
                            if (iVar2 != null) {
                                iVar2.m8741i().m9963f();
                                KHVideosListAdapter iVar3 = hVar.f23746p0;
                                if (iVar3 != null) {
                                    LoadMoreModule.m9962g(iVar3.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i3 == 1) {
                                KHVideosListAdapter iVar4 = hVar.f23746p0;
                                if (iVar4 != null) {
                                    iVar4.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                KHVideosListAdapter iVar5 = hVar.f23746p0;
                                if (iVar5 != null) {
                                    iVar5.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            hVar.f23747q0 = i3;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.wf.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj2) {
                    KHCollectionContentFragment hVar = KHCollectionContentFragment.this;
                    Throwable th = (Throwable) obj2;
                    int i3 = KHCollectionContentFragment.f23741r0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    KHVideosListAdapter iVar = hVar.f23746p0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        KHVideosListAdapter iVar2 = hVar.f23746p0;
                        if (iVar2 != null) {
                            LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }));
        }
    }
}
