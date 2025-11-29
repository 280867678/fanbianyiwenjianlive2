package tencent.p725wj;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1514a0;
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
import tencent.p694vj.PaPa51Api;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.wj.k */
/* loaded from: classes.dex */
public final class PaPaCategoryVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f23781q0 = 0;

    /* renamed from: l0 */
    public int f23783l0;

    /* renamed from: m0 */
    public PaPaCategoryListAdapter f23784m0;

    /* renamed from: k0 */
    public Map<Integer, View> f23782k0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f23785n0 = "";

    /* renamed from: o0 */
    public String f23786o0 = "";

    /* renamed from: p0 */
    public String f23787p0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f23782k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f23785n0 = string;
        String string2 = m948L0().getString("key_activity_param_2");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_2)!!");
        this.f23786o0 = string2;
        String string3 = m948L0().getString("key_activity_param_3");
        C5964j.m2155c(string3);
        C5964j.m2154d(string3, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_3)!!");
        this.f23787p0 = string3;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f23782k0;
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
        this.f23783l0 = 0;
        m1771o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        PaPaCategoryListAdapter gVar = this.f23784m0;
        if (gVar != null) {
            return gVar;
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
        this.f23782k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        PaPaCategoryListAdapter gVar = new PaPaCategoryListAdapter(this, R.layout.bl_video_item);
        this.f23784m0 = gVar;
        if (gVar != null) {
            gVar.m8741i().m9960i(true);
            PaPaCategoryListAdapter gVar2 = this.f23784m0;
            if (gVar2 != null) {
                LoadMoreModule i = gVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.wj.c
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        PaPaCategoryVideosFragment kVar = PaPaCategoryVideosFragment.this;
                        int i2 = PaPaCategoryVideosFragment.f23781q0;
                        C5964j.m2153e(kVar, "this$0");
                        kVar.m1771o1();
                    }
                };
                i.m9960i(true);
                PaPaCategoryListAdapter gVar3 = this.f23784m0;
                if (gVar3 != null) {
                    gVar3.f8760i = new AbstractC2229c() { // from class: tencent.wj.b
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            PaPaCategoryVideosFragment kVar = PaPaCategoryVideosFragment.this;
                            int i3 = PaPaCategoryVideosFragment.f23781q0;
                            C5964j.m2153e(kVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            Report.VideoTrackingModel videoTrackingModel = null;
                            PaPaVideo paPaVideo = obj instanceof PaPaVideo ? (PaPaVideo) obj : null;
                            if (paPaVideo != null) {
                                if (!(kVar.f23787p0.length() == 0)) {
                                    videoTrackingModel = new Report.VideoTrackingModel(EnumC4689a.PaPa51.type, paPaVideo.getV_title(), paPaVideo.getV_cover(), String.valueOf(paPaVideo.getV_id()), "", kVar.f23787p0);
                                }
                                VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(paPaVideo.getV_id()), paPaVideo.getV_title(), paPaVideo.getV_cover(), "", EnumC4689a.PaPa51.serviceName, ""), Boolean.FALSE, videoTrackingModel);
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
    public final void m1771o1() {
        PaPa51Api.C5905a aVar = PaPa51Api.f22663a;
        Objects.requireNonNull(aVar);
        if (PaPa51Api.C5905a.f22665b != null) {
            final int i = this.f23783l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            PaPa51Api iVar = PaPa51Api.C5905a.f22665b;
            C5964j.m2155c(iVar);
            String str = this.f23785n0;
            String str2 = this.f23786o0;
            String str3 = C1514a0.f7514d;
            C5964j.m2154d(str3, "CHANNEL_APK");
            String str4 = C1514a0.f7515e;
            C5964j.m2154d(str4, "PLATFORM");
            String str5 = C1514a0.f7516f;
            C5964j.m2154d(str5, "VERSION");
            aVar2.mo1729c(iVar.m2188k(1, str3, 10, 0, str, i, str4, 0, str2, str5, 0).m3712c(C6220d.f23770a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.wj.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    PaPaCategoryVideosFragment kVar = PaPaCategoryVideosFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = PaPaCategoryVideosFragment.f23781q0;
                    C5964j.m2153e(kVar, "this$0");
                    ((SmartRefreshLayout) kVar.mo59e1(R.id.refreshLayout)).m11329q();
                    PaPaCategoryListAdapter gVar = kVar.f23784m0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            PaPaCategoryListAdapter gVar2 = kVar.f23784m0;
                            if (gVar2 != null) {
                                LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i2 == 1) {
                                PaPaCategoryListAdapter gVar3 = kVar.f23784m0;
                                if (gVar3 != null) {
                                    gVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                PaPaCategoryListAdapter gVar4 = kVar.f23784m0;
                                if (gVar4 != null) {
                                    gVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            kVar.f23783l0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.wj.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    PaPaCategoryVideosFragment kVar = PaPaCategoryVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = PaPaCategoryVideosFragment.f23781q0;
                    C5964j.m2153e(kVar, "this$0");
                    ((SmartRefreshLayout) kVar.mo59e1(R.id.refreshLayout)).m11329q();
                    PaPaCategoryListAdapter gVar = kVar.f23784m0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        PaPaCategoryListAdapter gVar2 = kVar.f23784m0;
                        if (gVar2 != null) {
                            LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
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
