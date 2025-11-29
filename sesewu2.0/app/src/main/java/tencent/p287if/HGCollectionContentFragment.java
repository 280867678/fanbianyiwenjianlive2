package tencent.p287if;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGCollectionContentRequest;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGVideo;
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
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p256hf.HGApi;
import tencent.p362ks.Schedulers;
import tencent.p411mf.HGRequestType;
import tencent.p411mf.HGUtil;
import tencent.p442nf.HGVideosListAdapter;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.if.h */
/* loaded from: classes.dex */
public final class HGCollectionContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f10857r0 = 0;

    /* renamed from: l0 */
    public Map<Integer, View> f10858l0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f10859m0 = "";

    /* renamed from: n0 */
    public String f10860n0 = "";

    /* renamed from: o0 */
    public String f10861o0 = "";

    /* renamed from: p0 */
    public HGVideosListAdapter f10862p0;

    /* renamed from: q0 */
    public int f10863q0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f10858l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            String string = bundle.getString("key_activity_param_1", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_1, \"\")");
            this.f10859m0 = string;
            String string2 = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f10860n0 = string2;
            String string3 = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string3, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f10861o0 = string3;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10858l0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.hg_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.if.g
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                HGCollectionContentFragment hVar = HGCollectionContentFragment.this;
                int i = HGCollectionContentFragment.f10857r0;
                C5964j.m2153e(hVar, "this$0");
                C5964j.m2153e(fVar, "it");
                hVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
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
        this.f10863q0 = 0;
        m8115p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        HGVideosListAdapter iVar = this.f10862p0;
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
        this.f10858l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        HGVideosListAdapter iVar = new HGVideosListAdapter(this, R.layout.hg_index_video_item);
        this.f10862p0 = iVar;
        if (iVar != null) {
            iVar.m8741i().m9960i(true);
            HGVideosListAdapter iVar2 = this.f10862p0;
            if (iVar2 != null) {
                LoadMoreModule i = iVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.if.e
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        HGCollectionContentFragment hVar = HGCollectionContentFragment.this;
                        int i2 = HGCollectionContentFragment.f10857r0;
                        C5964j.m2153e(hVar, "this$0");
                        hVar.m8115p1();
                    }
                };
                i.m9960i(true);
                HGVideosListAdapter iVar3 = this.f10862p0;
                if (iVar3 != null) {
                    iVar3.f8760i = new AbstractC2229c() { // from class: tencent.if.c
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            HGCollectionContentFragment hVar = HGCollectionContentFragment.this;
                            int i3 = HGCollectionContentFragment.f10857r0;
                            C5964j.m2153e(hVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            HGVideo hGVideo = obj instanceof HGVideo ? (HGVideo) obj : null;
                            if (hGVideo != null) {
                                EnumC4689a aVar = EnumC4689a.HG_OFFICIAL;
                                VideoDetailsActivityV2.m11432D(hVar.m946M0(), new Video(String.valueOf(hGVideo.getId()), hGVideo.getMovName(), hGVideo.getCover(), "", aVar.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, hGVideo.getMovName(), hGVideo.getCover(), String.valueOf(hGVideo.getId()), "", hVar.f10860n0));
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
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.if.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HGCollectionContentFragment hVar = HGCollectionContentFragment.this;
                int i = HGCollectionContentFragment.f10857r0;
                C5964j.m2153e(hVar, "this$0");
                hVar.m950K0().finish();
            }
        });
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f10860n0);
        ((TextView) mo59e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.black));
        ((ImageView) mo59e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.black)));
    }

    /* renamed from: p1 */
    public final void m8115p1() {
        Objects.requireNonNull(HGApi.f10264a);
        HGApi aVar = HGApi.C2273a.f10266b;
        if (aVar != null) {
            String str = this.f10861o0;
            final int i = this.f10863q0 + 1;
            TreeMap treeMap = new TreeMap();
            treeMap.put("navId", this.f10859m0);
            treeMap.put("navCls", str);
            treeMap.put("pageNo", String.valueOf(i));
            treeMap.put("pageSize", "20");
            HGUtil.m7051a(HGRequestType.HG_POST, "/module/movlist2", treeMap);
            HGCollectionContentRequest hGCollectionContentRequest = new HGCollectionContentRequest(Integer.parseInt(this.f10859m0), Integer.parseInt(str), i, Integer.parseInt("20"));
            CompositeDisposable aVar2 = this.f9200e0;
            String str2 = this.f10859m0;
            String valueOf = String.valueOf(i);
            C5964j.m2154d(treeMap, "params");
            aVar2.mo1729c(aVar.m8275c(str2, str, valueOf, "20", treeMap, hGCollectionContentRequest).m3712c(C2419b.f10850a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.if.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HGCollectionContentFragment hVar = HGCollectionContentFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = HGCollectionContentFragment.f10857r0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    HGVideosListAdapter iVar = hVar.f10862p0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            HGVideosListAdapter iVar2 = hVar.f10862p0;
                            if (iVar2 != null) {
                                iVar2.m8741i().m9963f();
                                HGVideosListAdapter iVar3 = hVar.f10862p0;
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
                            if (i2 == 1) {
                                HGVideosListAdapter iVar4 = hVar.f10862p0;
                                if (iVar4 != null) {
                                    iVar4.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                HGVideosListAdapter iVar5 = hVar.f10862p0;
                                if (iVar5 != null) {
                                    iVar5.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            hVar.f10863q0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.if.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HGCollectionContentFragment hVar = HGCollectionContentFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = HGCollectionContentFragment.f10857r0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    HGVideosListAdapter iVar = hVar.f10862p0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        HGVideosListAdapter iVar2 = hVar.f10862p0;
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
