package tencent.p440nd;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuRandomRequest;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuRandomResponse;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p347kd.AiQuApi;
import tencent.p362ks.Schedulers;
import tencent.p409md.AiQuVideoAdapter;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.nd.g */
/* loaded from: classes.dex */
public final class AiQuHotFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f14795n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f14796k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public AiQuVideoAdapter f14797l0;

    /* renamed from: m0 */
    public int f14798m0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f14796k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14796k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.aq_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.aq_toolbar);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.nd.f
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                AiQuHotFragment gVar = AiQuHotFragment.this;
                int i = AiQuHotFragment.f14795n0;
                C5964j.m2153e(gVar, "this$0");
                C5964j.m2153e(fVar, "it");
                gVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.aq_bg));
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
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 2.0f, true);
        }
        this.f14798m0 = 0;
        m6783o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        AiQuVideoAdapter iVar = this.f14797l0;
        if (iVar != null) {
            return iVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration(0, (int) OkHttpUtils.m3777r(10.0f), 0, 4);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f14796k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        AiQuVideoAdapter iVar = new AiQuVideoAdapter(this, R.layout.ai_qu_hot_video_item);
        this.f14797l0 = iVar;
        if (iVar != null) {
            iVar.m8741i().m9960i(true);
            AiQuVideoAdapter iVar2 = this.f14797l0;
            if (iVar2 != null) {
                LoadMoreModule i = iVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.nd.d
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        AiQuHotFragment gVar = AiQuHotFragment.this;
                        int i2 = AiQuHotFragment.f14795n0;
                        C5964j.m2153e(gVar, "this$0");
                        gVar.m6783o1();
                    }
                };
                i.m9960i(true);
                AiQuVideoAdapter iVar3 = this.f14797l0;
                if (iVar3 != null) {
                    iVar3.f8760i = new AbstractC2229c() { // from class: tencent.nd.e
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            AiQuHotFragment gVar = AiQuHotFragment.this;
                            int i3 = AiQuHotFragment.f14795n0;
                            C5964j.m2153e(gVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            AiQuVideoModel aiQuVideoModel = obj instanceof AiQuVideoModel ? (AiQuVideoModel) obj : null;
                            if (aiQuVideoModel != null) {
                                EnumC4689a aVar = EnumC4689a.AI_QU_SHI_PIN;
                                VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getName(), aiQuVideoModel.getCover(), aiQuVideoModel.getVideo_url(), aVar.serviceName, RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, aiQuVideoModel.getName(), aiQuVideoModel.getCover(), String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getVideo_url(), "推荐"));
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
    public final void m6783o1() {
        Objects.requireNonNull(AiQuApi.f12791a);
        AiQuApi eVar = AiQuApi.C2892a.f12793b;
        if (eVar != null) {
            final int i = this.f14798m0 + 1;
            this.f9200e0.mo1729c(eVar.m7370e(new AiQuRandomRequest(i, 0, 0, 6, null)).m3723h(C3435c.f14791a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.nd.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    AiQuHotFragment gVar = AiQuHotFragment.this;
                    int i2 = i;
                    AiQuRandomResponse aiQuRandomResponse = (AiQuRandomResponse) obj;
                    int i3 = AiQuHotFragment.f14795n0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    AiQuVideoAdapter iVar = gVar.f14797l0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        C5964j.m2154d(aiQuRandomResponse, "it");
                        List<AiQuVideoModel> data = aiQuRandomResponse.getData();
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = data.iterator();
                        while (true) {
                            boolean z = true;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((AiQuVideoModel) next).getVideo_url() == null) {
                                z = false;
                            }
                            if (z) {
                                arrayList.add(next);
                            }
                        }
                        if (i2 == 1) {
                            AiQuVideoAdapter iVar2 = gVar.f14797l0;
                            if (iVar2 != null) {
                                iVar2.m8735r(arrayList);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            AiQuVideoAdapter iVar3 = gVar.f14797l0;
                            if (iVar3 != null) {
                                iVar3.m8747b(arrayList);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        gVar.f14798m0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.nd.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    AiQuHotFragment gVar = AiQuHotFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = AiQuHotFragment.f14795n0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    AiQuVideoAdapter iVar = gVar.f14797l0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        AiQuVideoAdapter iVar2 = gVar.f14797l0;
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
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
