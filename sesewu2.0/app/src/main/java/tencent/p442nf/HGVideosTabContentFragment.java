package tencent.p442nf;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGVideo;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGVideosListRequest;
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
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p256hf.HGApi;
import tencent.p362ks.Schedulers;
import tencent.p411mf.HGRequestType;
import tencent.p411mf.HGUtil;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.nf.j */
/* loaded from: classes.dex */
public final class HGVideosTabContentFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f14843p0 = 0;

    /* renamed from: l0 */
    public HGVideosListAdapter f14845l0;

    /* renamed from: m0 */
    public int f14846m0;

    /* renamed from: k0 */
    public Map<Integer, View> f14844k0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f14847n0 = "";

    /* renamed from: o0 */
    public String f14848o0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f14844k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f14847n0 = String.valueOf(m948L0().getInt("key_activity_param_1"));
        String string = m948L0().getString("key_activity_param_2");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_2)!!");
        this.f14848o0 = string;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14844k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        smartRefreshLayout.m11341A(new ClassicsHeader(m946M0()));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new LinearLayoutManager(m946M0());
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f14846m0 = 0;
        m6772o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        HGVideosListAdapter iVar = this.f14845l0;
        if (iVar != null) {
            return iVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(4), (int) OkHttpUtils.m3769z(4));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f14844k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        HGVideosListAdapter iVar = new HGVideosListAdapter(this, R.layout.hg_video_item);
        this.f14845l0 = iVar;
        if (iVar != null) {
            iVar.m8741i().m9960i(true);
            HGVideosListAdapter iVar2 = this.f14845l0;
            if (iVar2 != null) {
                LoadMoreModule i = iVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.nf.d
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        HGVideosTabContentFragment jVar = HGVideosTabContentFragment.this;
                        int i2 = HGVideosTabContentFragment.f14843p0;
                        C5964j.m2153e(jVar, "this$0");
                        jVar.m6772o1();
                    }
                };
                i.m9960i(true);
                HGVideosListAdapter iVar3 = this.f14845l0;
                if (iVar3 != null) {
                    iVar3.f8760i = new AbstractC2229c() { // from class: tencent.nf.c
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            HGVideosTabContentFragment jVar = HGVideosTabContentFragment.this;
                            int i3 = HGVideosTabContentFragment.f14843p0;
                            C5964j.m2153e(jVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            HGVideo hGVideo = obj instanceof HGVideo ? (HGVideo) obj : null;
                            if (hGVideo != null) {
                                EnumC4689a aVar = EnumC4689a.HG_OFFICIAL;
                                VideoDetailsActivityV2.m11432D(jVar.m946M0(), new Video(String.valueOf(hGVideo.getId()), hGVideo.getMovName(), hGVideo.getCover(), "", aVar.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, hGVideo.getMovName(), hGVideo.getCover(), String.valueOf(hGVideo.getId()), "", jVar.f14848o0));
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m6772o1() {
        HGApi.C2273a aVar = HGApi.f10264a;
        Objects.requireNonNull(aVar);
        if (HGApi.C2273a.f10266b != null) {
            final int i = this.f14846m0 + 1;
            TreeMap treeMap = new TreeMap();
            treeMap.put("selectionType", "1");
            treeMap.put("pageNo", String.valueOf(i));
            treeMap.put("pageSize", "12");
            treeMap.put("moduleId", this.f14847n0);
            HGUtil.m7051a(HGRequestType.HG_POST, "/home/movlist", treeMap);
            HGVideosListRequest hGVideosListRequest = new HGVideosListRequest("1", String.valueOf(i), "12", this.f14847n0);
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            HGApi aVar3 = HGApi.C2273a.f10266b;
            C5964j.m2155c(aVar3);
            String valueOf = String.valueOf(i);
            String str = this.f14847n0;
            C5964j.m2154d(treeMap, "params");
            aVar2.mo1729c(aVar3.m8273e("1", valueOf, "12", str, treeMap, hGVideosListRequest).m3712c(C3458a.f14832a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.nf.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HGVideosTabContentFragment jVar = HGVideosTabContentFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = HGVideosTabContentFragment.f14843p0;
                    C5964j.m2153e(jVar, "this$0");
                    ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                    HGVideosListAdapter iVar = jVar.f14845l0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (i2 == 1) {
                            HGVideosListAdapter iVar2 = jVar.f14845l0;
                            if (iVar2 != null) {
                                iVar2.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            HGVideosListAdapter iVar3 = jVar.f14845l0;
                            if (iVar3 != null) {
                                iVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        jVar.f14846m0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.nf.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HGVideosTabContentFragment jVar = HGVideosTabContentFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = HGVideosTabContentFragment.f14843p0;
                    C5964j.m2153e(jVar, "this$0");
                    ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                    HGVideosListAdapter iVar = jVar.f14845l0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        HGVideosListAdapter iVar2 = jVar.f14845l0;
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
