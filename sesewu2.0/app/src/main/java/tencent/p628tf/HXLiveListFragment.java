package tencent.p628tf;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXLiveModel;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXLiveRequest;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p473of.HXApi;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* renamed from: tencent.tf.m */
/* loaded from: classes.dex */
public final class HXLiveListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f20647n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f20648k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public HXLiveListAdapter f20649l0;

    /* renamed from: m0 */
    public int f20650m0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20648k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20648k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.xj_bg));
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
        return new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 4 : 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f20650m0 = 0;
        m3342o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        HXLiveListAdapter lVar = this.f20649l0;
        if (lVar != null) {
            return lVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(8.0f), false, 0, 0, 8);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20648k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        HXLiveListAdapter lVar = new HXLiveListAdapter(this, R.layout.hx_live_video_item);
        this.f20649l0 = lVar;
        if (lVar != null) {
            lVar.m8741i().m9960i(true);
            HXLiveListAdapter lVar2 = this.f20649l0;
            if (lVar2 != null) {
                LoadMoreModule i = lVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.tf.b
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        HXLiveListFragment mVar = HXLiveListFragment.this;
                        int i2 = HXLiveListFragment.f20647n0;
                        C5964j.m2153e(mVar, "this$0");
                        mVar.m3342o1();
                    }
                };
                i.m9960i(true);
                HXLiveListAdapter lVar3 = this.f20649l0;
                if (lVar3 != null) {
                    lVar3.f8760i = new AbstractC2229c() { // from class: tencent.tf.c
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            HXLiveListFragment mVar = HXLiveListFragment.this;
                            int i3 = HXLiveListFragment.f20647n0;
                            C5964j.m2153e(mVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            HXLiveModel hXLiveModel = obj instanceof HXLiveModel ? (HXLiveModel) obj : null;
                            if (hXLiveModel != null) {
                                EnumC4689a aVar = EnumC4689a.Hong_Xing_Shi_Pin;
                                int i4 = aVar.type;
                                String title = hXLiveModel.getTitle();
                                String thumb = hXLiveModel.getThumb();
                                C5964j.m2153e(hXLiveModel, "liveVideo");
                                Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(i4, title, thumb, C5964j.m2149i("LIVE_VIDEO_FLAG", Integer.valueOf(hXLiveModel.getId())), "", "直播");
                                String b = RandomKeywords.m9085b();
                                C5964j.m2153e(hXLiveModel, "liveVideo");
                                VideoDetailsActivityV2.m11432D(mVar.m946M0(), new Video(C5964j.m2149i("LIVE_VIDEO_FLAG", Integer.valueOf(hXLiveModel.getId())), hXLiveModel.getTitle(), hXLiveModel.getThumb(), "", aVar.serviceName, b), Boolean.FALSE, videoTrackingModel);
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
    public final void m3342o1() {
        HXApi.C4133a aVar = HXApi.f16417a;
        Objects.requireNonNull(aVar);
        if (HXApi.C4133a.f16419b != null) {
            final int i = this.f20650m0 + 1;
            HXLiveRequest hXLiveRequest = new HXLiveRequest(String.valueOf(i), null, null, 6, null);
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            HXApi mVar = HXApi.C4133a.f16419b;
            C5964j.m2155c(mVar);
            aVar2.mo1729c(mVar.m5336f(hXLiveRequest).m3723h(C5463d.f20636a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.tf.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HXLiveListFragment mVar2 = HXLiveListFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = HXLiveListFragment.f20647n0;
                    C5964j.m2153e(mVar2, "this$0");
                    ((SmartRefreshLayout) mVar2.mo59e1(R.id.refreshLayout)).m11329q();
                    HXLiveListAdapter lVar = mVar2.f20649l0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            HXLiveListAdapter lVar2 = mVar2.f20649l0;
                            if (lVar2 != null) {
                                LoadMoreModule.m9962g(lVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i2 == 1) {
                                HXLiveListAdapter lVar3 = mVar2.f20649l0;
                                if (lVar3 != null) {
                                    lVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                HXLiveListAdapter lVar4 = mVar2.f20649l0;
                                if (lVar4 != null) {
                                    lVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            mVar2.f20650m0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.tf.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HXLiveListFragment mVar2 = HXLiveListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = HXLiveListFragment.f20647n0;
                    C5964j.m2153e(mVar2, "this$0");
                    ((SmartRefreshLayout) mVar2.mo59e1(R.id.refreshLayout)).m11329q();
                    HXLiveListAdapter lVar = mVar2.f20649l0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        HXLiveListAdapter lVar2 = mVar2.f20649l0;
                        if (lVar2 != null) {
                            LoadMoreModule.m9962g(lVar2.m8741i(), false, 1, null);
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
