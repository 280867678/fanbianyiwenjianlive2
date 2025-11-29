package tencent.p138dn;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQRecommendSection;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import com.qq.ssw.v2.nidongde.wqsq.video.WQSQVideoActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSectionAverageGapItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;
import tencent.p821zm.WQSQApi;

/* renamed from: tencent.dn.i */
/* loaded from: classes.dex */
public final class WQSQRecommendVideoFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f8023o0 = 0;

    /* renamed from: l0 */
    public int f8025l0;

    /* renamed from: k0 */
    public Map<Integer, View> f8024k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public final WQSQRecommendVideoAdapter f8026m0 = new WQSQRecommendVideoAdapter(this, R.layout.hg_index_item_header, R.layout.wqsq_index_video_item);

    /* renamed from: n0 */
    public final Map<Integer, String> f8027n0 = new LinkedHashMap();

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f8024k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("key_activity_param_1");
            C5964j.m2155c(parcelable);
            C5964j.m2154d(parcelable, "getParcelable(KEY_ACTIVITY_PARAM_1)!!");
            WQSQNavInfo wQSQNavInfo = (WQSQNavInfo) parcelable;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f8024k0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.dn.g
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                WQSQRecommendVideoFragment iVar = WQSQRecommendVideoFragment.this;
                int i = WQSQRecommendVideoFragment.f8023o0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(fVar, "it");
                iVar.m9032o1();
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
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
        this.f8025l0 = 0;
        m9032o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f8026m0;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSectionAverageGapItemDecoration(4.0f, 4.0f, 4.0f, 8.0f);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f8024k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        WQSQRecommendVideoAdapter hVar = this.f8026m0;
        hVar.f8760i = new AbstractC2229c() { // from class: tencent.dn.b
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                WQSQRecommendVideoFragment iVar = WQSQRecommendVideoFragment.this;
                int i2 = WQSQRecommendVideoFragment.f8023o0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    WQSQVideo wQSQVideo = obj2 instanceof WQSQVideo ? (WQSQVideo) obj2 : null;
                    if (wQSQVideo != null) {
                        VideoDetailsActivityV2.m11432D(iVar.m946M0(), new Video(String.valueOf(wQSQVideo.getId()), wQSQVideo.getName(), wQSQVideo.getLogo(), wQSQVideo.getVideo_url(), EnumC4689a.WQSQ.serviceName, String.valueOf(wQSQVideo.getId())), Boolean.FALSE, null);
                    }
                }
            }
        };
        hVar.f8761j = new OnItemChildClickListener() { // from class: tencent.dn.d
            @Override // tencent.p244h3.OnItemChildClickListener
            /* renamed from: a */
            public final void mo89a(BaseQuickAdapter bVar, View view, int i) {
                WQSQRecommendVideoFragment iVar = WQSQRecommendVideoFragment.this;
                int i2 = WQSQRecommendVideoFragment.f8023o0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && aVar.f9905a) {
                    WQSQRecommendSection wQSQRecommendSection = (WQSQRecommendSection) aVar.f9906b;
                    ActivityC6903p K0 = iVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    iVar.m926W0(WQSQVideoActivity.m11418C(K0, wQSQRecommendSection.getCategory_id() == 0 ? "DATA_FROM_ZUI_XIN" : "DATA_FROM_RECOMMEND_CATEGORY", wQSQRecommendSection.getCategory_id()));
                }
            }
        };
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m9032o1() {
        WQSQApi.C7269a aVar = WQSQApi.f27567a;
        Objects.requireNonNull(aVar);
        if (WQSQApi.C7269a.f27569b != null) {
            final int i = this.f8025l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            WQSQApi eVar = WQSQApi.C7269a.f27569b;
            C5964j.m2155c(eVar);
            aVar2.mo1729c(eVar.m64e("tzI6rSKNakE=").m3712c(C1643a.f8014a).m3712c(new AbstractC5961d() { // from class: tencent.dn.f
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    WQSQRecommendVideoFragment iVar = WQSQRecommendVideoFragment.this;
                    List<WQSQRecommendSection> list = (List) obj;
                    int i2 = WQSQRecommendVideoFragment.f8023o0;
                    C5964j.m2153e(iVar, "this$0");
                    C5964j.m2153e(list, "it");
                    ArrayList Z = outline.m3640Z(iVar.f8027n0);
                    for (WQSQRecommendSection wQSQRecommendSection : list) {
                        if (wQSQRecommendSection.getList() != null) {
                            Z.add(new CommonIndexSectionModel(true, wQSQRecommendSection));
                            for (WQSQVideo wQSQVideo : wQSQRecommendSection.getList()) {
                                Z.add(new CommonIndexSectionModel(false, wQSQVideo));
                                iVar.f8027n0.put(Integer.valueOf(wQSQVideo.getId()), wQSQRecommendSection.getName());
                            }
                        }
                    }
                    return Z;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.dn.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    WQSQRecommendVideoFragment iVar = WQSQRecommendVideoFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = WQSQRecommendVideoFragment.f8023o0;
                    C5964j.m2153e(iVar, "this$0");
                    C5964j.m2154d(list, "it");
                    if (list.isEmpty()) {
                        LoadMoreModule.m9962g(iVar.f8026m0.m8741i(), false, 1, null);
                    } else {
                        if (i2 == 1) {
                            iVar.f8026m0.m8735r(list);
                        } else {
                            iVar.f8026m0.m8747b(list);
                        }
                        iVar.f8025l0 = i2;
                    }
                    ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                    iVar.f8026m0.m8741i().m9963f();
                }
            }, new AbstractC5960c() { // from class: tencent.dn.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    WQSQRecommendVideoFragment iVar = WQSQRecommendVideoFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = WQSQRecommendVideoFragment.f8023o0;
                    C5964j.m2153e(iVar, "this$0");
                    ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                    iVar.f8026m0.m8741i().m9963f();
                    LoadMoreModule.m9962g(iVar.f8026m0.m8741i(), false, 1, null);
                    AnimatorSetCompat.m2317s0("无更多更数据");
                }
            }));
        }
    }
}
