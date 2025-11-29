package tencent.p131dg;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCommonRequest;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p195fg.KHUtil;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p690vf.KHApi;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p721wf.KHVideosListAdapter;

/* renamed from: tencent.dg.f */
/* loaded from: classes.dex */
public final class KHReDianListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f7910o0 = 0;

    /* renamed from: l0 */
    public KHVideosListAdapter f7912l0;

    /* renamed from: m0 */
    public int f7913m0;

    /* renamed from: k0 */
    public Map<Integer, View> f7911k0 = new LinkedHashMap();

    /* renamed from: n0 */
    public final SimpleDateFormat f7914n0 = new SimpleDateFormat("yyyy-MM-dd");

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f7911k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f7911k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.kh_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        smartRefreshLayout.m11341A(new ClassicsHeader(m946M0()));
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.kh_bg));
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
        this.f7913m0 = 0;
        m9051o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        KHVideosListAdapter iVar = this.f7912l0;
        if (iVar != null) {
            return iVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3777r(6.0f));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f7911k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        KHVideosListAdapter iVar = new KHVideosListAdapter(this, R.layout.kh_re_dian_video_item);
        this.f7912l0 = iVar;
        if (iVar != null) {
            iVar.m8741i().m9960i(true);
            KHVideosListAdapter iVar2 = this.f7912l0;
            if (iVar2 != null) {
                LoadMoreModule i = iVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.dg.e
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        KHReDianListFragment fVar = KHReDianListFragment.this;
                        int i2 = KHReDianListFragment.f7910o0;
                        C5964j.m2153e(fVar, "this$0");
                        fVar.m9051o1();
                    }
                };
                i.m9960i(true);
                KHVideosListAdapter iVar3 = this.f7912l0;
                if (iVar3 != null) {
                    iVar3.f8760i = new AbstractC2229c() { // from class: tencent.dg.b
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            KHReDianListFragment fVar = KHReDianListFragment.this;
                            int i3 = KHReDianListFragment.f7910o0;
                            C5964j.m2153e(fVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            KHVideo kHVideo = obj instanceof KHVideo ? (KHVideo) obj : null;
                            if (kHVideo != null) {
                                EnumC4689a aVar = EnumC4689a.KH;
                                VideoDetailsActivityV2.m11432D(fVar.m946M0(), new Video(kHVideo.getId(), kHVideo.getTitle(), kHVideo.getCover(), "", aVar.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, kHVideo.getTitle(), kHVideo.getCover(), kHVideo.getId(), "", "热点"));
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

    /* renamed from: o1 */
    public final void m9051o1() {
        KHApi.C5871a aVar = KHApi.f22597a;
        Objects.requireNonNull(aVar);
        if (KHApi.C5871a.f22599b != null) {
            final int i = this.f7913m0 + 1;
            Map<String, String> c = KHUtil.m8563c();
            TreeMap treeMap = new TreeMap();
            treeMap.put("pageIndex", String.valueOf(i));
            treeMap.put("pageSize", "12");
            String format = this.f7914n0.format(new Date());
            C5964j.m2154d(format, "dataFormat.format(Date())");
            treeMap.put("recommendTime", format);
            KHCommonRequest a = KHUtil.m8565a(treeMap);
            C5964j.m2155c(a);
            C5964j.m2154d(a, "buildRequestParams(extraParam)!!");
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            KHApi aVar3 = KHApi.C5871a.f22599b;
            C5964j.m2155c(aVar3);
            C5964j.m2154d(c, "headers");
            aVar2.mo1729c(aVar3.m2220b(c, a).m3712c(C1580c.f7907a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.dg.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KHReDianListFragment fVar = KHReDianListFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = KHReDianListFragment.f7910o0;
                    C5964j.m2153e(fVar, "this$0");
                    ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                    KHVideosListAdapter iVar = fVar.f7912l0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            KHVideosListAdapter iVar2 = fVar.f7912l0;
                            if (iVar2 != null) {
                                LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i2 == 1) {
                                KHVideosListAdapter iVar3 = fVar.f7912l0;
                                if (iVar3 != null) {
                                    iVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                KHVideosListAdapter iVar4 = fVar.f7912l0;
                                if (iVar4 != null) {
                                    iVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            fVar.f7913m0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.dg.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KHReDianListFragment fVar = KHReDianListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = KHReDianListFragment.f7910o0;
                    C5964j.m2153e(fVar, "this$0");
                    ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                    KHVideosListAdapter iVar = fVar.f7912l0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        KHVideosListAdapter iVar2 = fVar.f7912l0;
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
