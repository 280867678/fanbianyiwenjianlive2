package tencent.p097ce;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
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
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p750xd.BLApi;
import tencent.p764xr.C6840a;

/* renamed from: tencent.ce.l */
/* loaded from: classes.dex */
public final class BLTuiJianVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f6813p0 = 0;

    /* renamed from: l0 */
    public int f6815l0;

    /* renamed from: o0 */
    public BLTuiJianListAdapter f6818o0;

    /* renamed from: k0 */
    public Map<Integer, View> f6814k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f6816m0 = "";

    /* renamed from: n0 */
    public String f6817n0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f6814k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("VIDEOS_PATH_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getString(VIDEOS_PATH_KEY)!!");
        this.f6816m0 = string;
        String string2 = m948L0().getString("VIDEOS_CATEGORY_TITLE_KEY");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getSt…EOS_CATEGORY_TITLE_KEY)!!");
        this.f6817n0 = string2;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f6814k0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.ce.g
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                BLTuiJianVideosFragment lVar = BLTuiJianVideosFragment.this;
                int i = BLTuiJianVideosFragment.f6813p0;
                C5964j.m2153e(lVar, "this$0");
                C5964j.m2153e(fVar, "it");
                lVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.bl_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        if (XJUtil.m3482D(m946M0())) {
            return new GridLayoutManager(m946M0(), 2);
        }
        return new LinearLayoutManager(m946M0());
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f6815l0 = 0;
        m9375o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        BLTuiJianListAdapter hVar = this.f6818o0;
        if (hVar != null) {
            return hVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        if (XJUtil.m3482D(m946M0())) {
            return new GridSpacingItemDecoration((int) OkHttpUtils.m3769z(8), false, 0, 0, 14);
        }
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(16), 0, 4);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f6814k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        BLTuiJianListAdapter hVar = new BLTuiJianListAdapter(this, R.layout.bl_tui_jian_video_item);
        this.f6818o0 = hVar;
        hVar.m8741i().m9960i(true);
        BLTuiJianListAdapter hVar2 = this.f6818o0;
        if (hVar2 != null) {
            LoadMoreModule i = hVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.ce.e
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    BLTuiJianVideosFragment lVar = BLTuiJianVideosFragment.this;
                    int i2 = BLTuiJianVideosFragment.f6813p0;
                    C5964j.m2153e(lVar, "this$0");
                    lVar.m9375o1();
                }
            };
            i.m9960i(true);
            BLTuiJianListAdapter hVar3 = this.f6818o0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.ce.b
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        BLTuiJianVideosFragment lVar = BLTuiJianVideosFragment.this;
                        int i3 = BLTuiJianVideosFragment.f6813p0;
                        C5964j.m2153e(lVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        BLVideo bLVideo = obj instanceof BLVideo ? (BLVideo) obj : null;
                        if (bLVideo != null) {
                            EnumC4689a aVar = EnumC4689a.Bala;
                            VideoDetailsActivityV2.m11432D(lVar.m946M0(), new Video(String.valueOf(bLVideo.getId()), bLVideo.getTitle(), bLVideo.getImage(), "", aVar.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, bLVideo.getTitle(), bLVideo.getImage(), String.valueOf(bLVideo.getId()), "", lVar.f6817n0));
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
    public final void m9375o1() {
        BLApi.C6762a aVar = BLApi.f25411a;
        Objects.requireNonNull(aVar);
        if (BLApi.C6762a.f25413b != null) {
            final int i = this.f6815l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            BLApi iVar = BLApi.C6762a.f25413b;
            C5964j.m2155c(iVar);
            aVar2.mo1729c(iVar.m1245b(this.f6816m0, i).m3723h(C1349f.f6807a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ce.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    BLTuiJianVideosFragment lVar = BLTuiJianVideosFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = BLTuiJianVideosFragment.f6813p0;
                    C5964j.m2153e(lVar, "this$0");
                    ((SmartRefreshLayout) lVar.mo59e1(R.id.refreshLayout)).m11329q();
                    BLTuiJianListAdapter hVar = lVar.f6818o0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            BLTuiJianListAdapter hVar2 = lVar.f6818o0;
                            if (hVar2 != null) {
                                LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i2 == 1) {
                                BLTuiJianListAdapter hVar3 = lVar.f6818o0;
                                if (hVar3 != null) {
                                    hVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                BLTuiJianListAdapter hVar4 = lVar.f6818o0;
                                if (hVar4 != null) {
                                    hVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            lVar.f6815l0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.ce.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    BLTuiJianVideosFragment lVar = BLTuiJianVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = BLTuiJianVideosFragment.f6813p0;
                    C5964j.m2153e(lVar, "this$0");
                    ((SmartRefreshLayout) lVar.mo59e1(R.id.refreshLayout)).m11329q();
                    BLTuiJianListAdapter hVar = lVar.f6818o0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        BLTuiJianListAdapter hVar2 = lVar.f6818o0;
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
