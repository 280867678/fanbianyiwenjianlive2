package tencent.p781yd;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.bale.api.model.BLCategoryContentRequest;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p097ce.BLTuiJianListAdapter;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p750xd.BLApi;
import tencent.p764xr.C6840a;

/* renamed from: tencent.yd.j */
/* loaded from: classes.dex */
public final class BLCategoryVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f26476p0 = 0;

    /* renamed from: l0 */
    public int f26478l0;

    /* renamed from: m0 */
    public BLTuiJianListAdapter f26479m0;

    /* renamed from: k0 */
    public Map<Integer, View> f26477k0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f26480n0 = "";

    /* renamed from: o0 */
    public String f26481o0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f26477k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f26480n0 = string;
        if (C5964j.m2157a(string, "-1")) {
            this.f26480n0 = "";
        }
        String string2 = m948L0().getString("key_activity_param_2");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_2)!!");
        this.f26481o0 = string2;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f26477k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.bl_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.bl_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.bl_bg));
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
        this.f26478l0 = 0;
        m545o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        BLTuiJianListAdapter hVar = this.f26479m0;
        if (hVar != null) {
            return hVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(8.0f), false, 0, 0, 12);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f26477k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        BLTuiJianListAdapter hVar = new BLTuiJianListAdapter(this, R.layout.bl_video_item);
        this.f26479m0 = hVar;
        hVar.m8741i().m9960i(true);
        BLTuiJianListAdapter hVar2 = this.f26479m0;
        if (hVar2 != null) {
            LoadMoreModule i = hVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.yd.b
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    BLCategoryVideosFragment jVar = BLCategoryVideosFragment.this;
                    int i2 = BLCategoryVideosFragment.f26476p0;
                    C5964j.m2153e(jVar, "this$0");
                    jVar.m545o1();
                }
            };
            i.m9960i(true);
            BLTuiJianListAdapter hVar3 = this.f26479m0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.yd.e
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        BLCategoryVideosFragment jVar = BLCategoryVideosFragment.this;
                        int i3 = BLCategoryVideosFragment.f26476p0;
                        C5964j.m2153e(jVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        BLVideo bLVideo = obj instanceof BLVideo ? (BLVideo) obj : null;
                        if (bLVideo != null) {
                            EnumC4689a aVar = EnumC4689a.Bala;
                            VideoDetailsActivityV2.m11432D(jVar.m946M0(), new Video(String.valueOf(bLVideo.getId()), bLVideo.getTitle(), bLVideo.getImage(), "", aVar.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, bLVideo.getTitle(), bLVideo.getImage(), String.valueOf(bLVideo.getId()), "", ""));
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
    public final void m545o1() {
        BLApi.C6762a aVar = BLApi.f25411a;
        Objects.requireNonNull(aVar);
        if (BLApi.C6762a.f25413b != null) {
            final int i = this.f26478l0 + 1;
            BLCategoryContentRequest bLCategoryContentRequest = new BLCategoryContentRequest(this.f26481o0, this.f26480n0);
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            BLApi iVar = BLApi.C6762a.f25413b;
            C5964j.m2155c(iVar);
            aVar2.mo1729c(iVar.m1243d(i, bLCategoryContentRequest).m3723h(C6987d.f26467a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.yd.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    BLCategoryVideosFragment jVar = BLCategoryVideosFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = BLCategoryVideosFragment.f26476p0;
                    C5964j.m2153e(jVar, "this$0");
                    ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                    BLTuiJianListAdapter hVar = jVar.f26479m0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            BLTuiJianListAdapter hVar2 = jVar.f26479m0;
                            if (hVar2 != null) {
                                LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i2 == 1) {
                                BLTuiJianListAdapter hVar3 = jVar.f26479m0;
                                if (hVar3 != null) {
                                    hVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                BLTuiJianListAdapter hVar4 = jVar.f26479m0;
                                if (hVar4 != null) {
                                    hVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            jVar.f26478l0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.yd.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    BLCategoryVideosFragment jVar = BLCategoryVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = BLCategoryVideosFragment.f26476p0;
                    C5964j.m2153e(jVar, "this$0");
                    ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                    BLTuiJianListAdapter hVar = jVar.f26479m0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        BLTuiJianListAdapter hVar2 = jVar.f26479m0;
                        if (hVar2 != null) {
                            LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
