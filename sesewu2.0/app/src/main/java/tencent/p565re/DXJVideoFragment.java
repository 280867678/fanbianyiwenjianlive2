package tencent.p565re;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p095cc.CommonVideoGridSpacingItemDecoration;
import tencent.p127dc.C1531h;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p472oe.DXJApi;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.re.g */
/* loaded from: classes.dex */
public final class DXJVideoFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f19881q0 = 0;

    /* renamed from: l0 */
    public int f19883l0;

    /* renamed from: n0 */
    public DXJVideoAdapter f19885n0;

    /* renamed from: o0 */
    public int f19886o0;

    /* renamed from: k0 */
    public Map<Integer, View> f19882k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f19884m0 = "";

    /* renamed from: p0 */
    public String f19887p0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f19882k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f19884m0 = string;
        int i = m948L0().getInt("key_activity_param_platform");
        this.f19886o0 = i;
        C5964j.m2154d(EnumC4689a.m4489b(i).serviceName, "of(platform).serviceName");
        String string2 = m948L0().getString("key_activity_param_3");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getSt…t.KEY_ACTIVITY_PARAM_3)!!");
        this.f19887p0 = string2;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f19882k0;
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
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m946M0());
        materialHeader.m11342j(R.color.mm_primary_color);
        smartRefreshLayout.m11341A(materialHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.mm_default_bg_color));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f19883l0 = 0;
        m3756o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        DXJVideoAdapter fVar = this.f19885n0;
        if (fVar != null) {
            return fVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        int z = (int) OkHttpUtils.m3769z(4);
        return new CommonVideoGridSpacingItemDecoration(z, true, z, z);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f19882k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        DXJVideoAdapter fVar = new DXJVideoAdapter(this, R.layout.wowo_video_item);
        this.f19885n0 = fVar;
        fVar.m8741i().m9960i(true);
        DXJVideoAdapter fVar2 = this.f19885n0;
        if (fVar2 != null) {
            LoadMoreModule i = fVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.re.b
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    DXJVideoFragment gVar = DXJVideoFragment.this;
                    int i2 = DXJVideoFragment.f19881q0;
                    C5964j.m2153e(gVar, "this$0");
                    gVar.m3756o1();
                }
            };
            i.m9960i(true);
            DXJVideoAdapter fVar3 = this.f19885n0;
            if (fVar3 != null) {
                fVar3.f8760i = new AbstractC2229c() { // from class: tencent.re.d
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        String str;
                        DXJVideoFragment gVar = DXJVideoFragment.this;
                        int i3 = DXJVideoFragment.f19881q0;
                        C5964j.m2153e(gVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        Report.VideoTrackingModel videoTrackingModel = null;
                        DXJVideo dXJVideo = obj instanceof DXJVideo ? (DXJVideo) obj : null;
                        if (dXJVideo != null) {
                            if (!(gVar.f19887p0.length() == 0)) {
                                videoTrackingModel = new Report.VideoTrackingModel(EnumC4689a.DXJ_AV.type, dXJVideo.getTitle(), dXJVideo.getCoverimg(), String.valueOf(dXJVideo.getId()), "", gVar.f19887p0);
                            }
                            String valueOf = String.valueOf(dXJVideo.getId());
                            String title = dXJVideo.getTitle();
                            String coverimg = dXJVideo.getCoverimg();
                            String vurl = dXJVideo.getVurl();
                            int i4 = gVar.f19886o0;
                            EnumC4689a aVar = EnumC4689a.DXJ_AV;
                            if (i4 == aVar.type) {
                                str = C1531h.f7582b;
                            } else {
                                str = C1531h.f7583c;
                            }
                            VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(valueOf, title, coverimg, C5964j.m2149i(str, vurl), aVar.serviceName, String.valueOf(dXJVideo.getId())), Boolean.FALSE, videoTrackingModel);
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
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m3756o1() {
        DXJApi.C4119a aVar = DXJApi.f16400a;
        Objects.requireNonNull(aVar);
        if (DXJApi.C4119a.f16402b != null) {
            final int i = this.f19883l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            DXJApi iVar = DXJApi.C4119a.f16402b;
            C5964j.m2155c(iVar);
            aVar2.mo1729c(iVar.m5344c(C1531h.f7581a + "/rar.ashx?action=getvideos&vtype=" + this.f19884m0 + "&tags=%E5%85%A8%E9%83%A8&pageindex=" + i + "&pagesize=12&time=" + System.currentTimeMillis()).m3712c(C5155e.f19879a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.re.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    DXJVideoFragment gVar = DXJVideoFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = DXJVideoFragment.f19881q0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    DXJVideoAdapter fVar = gVar.f19885n0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            DXJVideoAdapter fVar2 = gVar.f19885n0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        if (i2 == 1) {
                            DXJVideoAdapter fVar3 = gVar.f19885n0;
                            if (fVar3 != null) {
                                fVar3.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            DXJVideoAdapter fVar4 = gVar.f19885n0;
                            if (fVar4 != null) {
                                fVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        gVar.f19883l0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.re.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    DXJVideoFragment gVar = DXJVideoFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = DXJVideoFragment.f19881q0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    DXJVideoAdapter fVar = gVar.f19885n0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        DXJVideoAdapter fVar2 = gVar.f19885n0;
                        if (fVar2 != null) {
                            LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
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
