package tencent.p197fi;

import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.madou.api.model.request.MDFetchVideosRequest;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDNavInfo;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1553s;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p785yh.MDApi;

/* renamed from: tencent.fi.n */
/* loaded from: classes.dex */
public final class MDVideoFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f9316o0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f9317k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public MDVideosListAdapter f9318l0;

    /* renamed from: m0 */
    public int f9319m0;

    /* renamed from: n0 */
    public MDNavInfo f9320n0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f9317k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Parcelable parcelable = m948L0().getParcelable("key_activity_param_1");
        C5964j.m2155c(parcelable);
        C5964j.m2154d(parcelable, "requireArguments().getPa…e(KEY_ACTIVITY_PARAM_1)!!");
        this.f9320n0 = (MDNavInfo) parcelable;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9317k0;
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
        this.f9319m0 = 0;
        m8560o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        MDVideosListAdapter qVar = this.f9318l0;
        if (qVar != null) {
            return qVar;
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
        this.f9317k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        MDVideosListAdapter qVar = new MDVideosListAdapter(this, R.layout.hg_video_item);
        this.f9318l0 = qVar;
        if (qVar != null) {
            qVar.m8741i().m9960i(true);
            MDVideosListAdapter qVar2 = this.f9318l0;
            if (qVar2 != null) {
                LoadMoreModule i = qVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.fi.d
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        MDVideoFragment nVar = MDVideoFragment.this;
                        int i2 = MDVideoFragment.f9316o0;
                        C5964j.m2153e(nVar, "this$0");
                        nVar.m8560o1();
                    }
                };
                i.m9960i(true);
                MDVideosListAdapter qVar3 = this.f9318l0;
                if (qVar3 != null) {
                    qVar3.f8760i = new AbstractC2229c() { // from class: tencent.fi.b
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            MDVideoFragment nVar = MDVideoFragment.this;
                            int i3 = MDVideoFragment.f9316o0;
                            C5964j.m2153e(nVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            MDVideo mDVideo = obj instanceof MDVideo ? (MDVideo) obj : null;
                            if (mDVideo != null) {
                                EnumC4689a aVar = EnumC4689a.MD;
                                VideoDetailsActivityV2.m11432D(nVar.m946M0(), new Video(String.valueOf(mDVideo.getVoid_id()), mDVideo.getVod_name(), mDVideo.getImageUrl(), mDVideo.getVideoUrl(), aVar.serviceName, mDVideo.getKeyword()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, mDVideo.getVod_name(), mDVideo.getImageUrl(), String.valueOf(mDVideo.getVoid_id()), mDVideo.getVideoUrl(), ""));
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
    public final void m8560o1() {
        Objects.requireNonNull(MDApi.f26534a);
        MDApi eVar = MDApi.C7014a.f26536b;
        if (eVar != null) {
            final int i = this.f9319m0 + 1;
            CompositeDisposable aVar = this.f9200e0;
            C5964j.m2155c(eVar);
            String i2 = C5964j.m2149i(C1553s.f7708c, "home/vod");
            MDNavInfo mDNavInfo = this.f9320n0;
            if (mDNavInfo != null) {
                int nav_id = mDNavInfo.getNav_id();
                MDNavInfo mDNavInfo2 = this.f9320n0;
                if (mDNavInfo2 != null) {
                    int nav_state = mDNavInfo2.getNav_state();
                    MDNavInfo mDNavInfo3 = this.f9320n0;
                    if (mDNavInfo3 != null) {
                        int nav_random = mDNavInfo3.getNav_random();
                        Integer num = C1553s.f7713h;
                        C5964j.m2154d(num, "USER_ID");
                        int intValue = num.intValue();
                        MDNavInfo mDNavInfo4 = this.f9320n0;
                        if (mDNavInfo4 != null) {
                            aVar.mo1729c(eVar.m530f(i2, OkHttpUtils.m3795G(new MDFetchVideosRequest(nav_id, nav_state, nav_random, intValue, mDNavInfo4.getNav_cid(), i, 0, 64, null))).m3712c(C2005e.f9306a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.fi.c
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    MDVideoFragment nVar = MDVideoFragment.this;
                                    int i3 = i;
                                    List list = (List) obj;
                                    int i4 = MDVideoFragment.f9316o0;
                                    C5964j.m2153e(nVar, "this$0");
                                    ((SmartRefreshLayout) nVar.mo59e1(R.id.refreshLayout)).m11329q();
                                    MDVideosListAdapter qVar = nVar.f9318l0;
                                    if (qVar != null) {
                                        qVar.m8741i().m9963f();
                                        C5964j.m2154d(list, "it");
                                        if (list.isEmpty()) {
                                            MDVideosListAdapter qVar2 = nVar.f9318l0;
                                            if (qVar2 != null) {
                                                LoadMoreModule.m9962g(qVar2.m8741i(), false, 1, null);
                                            } else {
                                                C5964j.m2147k("adapter");
                                                throw null;
                                            }
                                        } else {
                                            if (i3 == 1) {
                                                MDVideosListAdapter qVar3 = nVar.f9318l0;
                                                if (qVar3 != null) {
                                                    qVar3.m8735r(list);
                                                } else {
                                                    C5964j.m2147k("adapter");
                                                    throw null;
                                                }
                                            } else {
                                                MDVideosListAdapter qVar4 = nVar.f9318l0;
                                                if (qVar4 != null) {
                                                    qVar4.m8747b(list);
                                                } else {
                                                    C5964j.m2147k("adapter");
                                                    throw null;
                                                }
                                            }
                                            nVar.f9319m0 = i3;
                                        }
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                }
                            }, new AbstractC5960c() { // from class: tencent.fi.a
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    MDVideoFragment nVar = MDVideoFragment.this;
                                    Throwable th = (Throwable) obj;
                                    int i3 = MDVideoFragment.f9316o0;
                                    C5964j.m2153e(nVar, "this$0");
                                    ((SmartRefreshLayout) nVar.mo59e1(R.id.refreshLayout)).m11329q();
                                    MDVideosListAdapter qVar = nVar.f9318l0;
                                    if (qVar != null) {
                                        qVar.m8741i().m9963f();
                                        MDVideosListAdapter qVar2 = nVar.f9318l0;
                                        if (qVar2 != null) {
                                            LoadMoreModule.m9962g(qVar2.m8741i(), false, 1, null);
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
                        } else {
                            C5964j.m2147k("navInfo");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("navInfo");
                        throw null;
                    }
                } else {
                    C5964j.m2147k("navInfo");
                    throw null;
                }
            } else {
                C5964j.m2147k("navInfo");
                throw null;
            }
        }
    }
}
