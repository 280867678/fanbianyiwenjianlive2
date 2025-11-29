package tencent.p726wk;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouGuoNeiTuiJianSection;
import com.qq.ssw.v2.nidongde.regou.video.video_list.ReGouVideoListActivity;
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
import tencent.p141dq.GridSectionAverageGapItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p478ok.ReGouApi;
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

/* renamed from: tencent.wk.i */
/* loaded from: classes.dex */
public final class ReGouTuiJianFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f23796n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f23797k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final ReGouTuiJianAdapter f23798l0 = new ReGouTuiJianAdapter(this, R.layout.hg_index_item_header, R.layout.re_gou_index_video_item);

    /* renamed from: m0 */
    public final Map<Integer, String> f23799m0 = new LinkedHashMap();

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f23797k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f23797k0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.wk.g
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                ReGouTuiJianFragment iVar = ReGouTuiJianFragment.this;
                int i = ReGouTuiJianFragment.f23796n0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(fVar, "it");
                iVar.m1770o1();
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 4 : 3);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        m1770o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f23798l0;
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
        this.f23797k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        ReGouTuiJianAdapter hVar = this.f23798l0;
        hVar.f8760i = new AbstractC2229c() { // from class: tencent.wk.f
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                ReGouTuiJianFragment iVar = ReGouTuiJianFragment.this;
                int i2 = ReGouTuiJianFragment.f23796n0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    ReGouDSPVideo reGouDSPVideo = obj2 instanceof ReGouDSPVideo ? (ReGouDSPVideo) obj2 : null;
                    if (reGouDSPVideo != null) {
                        VideoDetailsActivityV2.m11432D(iVar.m946M0(), new Video(reGouDSPVideo.getCode(), reGouDSPVideo.getName(), reGouDSPVideo.getPoster(), reGouDSPVideo.getPlayUrl(), EnumC4689a.ReGouGuoNei.serviceName, reGouDSPVideo.getKw()), Boolean.FALSE, null);
                    }
                }
            }
        };
        hVar.f8761j = new OnItemChildClickListener() { // from class: tencent.wk.a
            @Override // tencent.p244h3.OnItemChildClickListener
            /* renamed from: a */
            public final void mo89a(BaseQuickAdapter bVar, View view, int i) {
                ReGouTuiJianFragment iVar = ReGouTuiJianFragment.this;
                int i2 = ReGouTuiJianFragment.f23796n0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && aVar.f9905a) {
                    ReGouGuoNeiTuiJianSection reGouGuoNeiTuiJianSection = (ReGouGuoNeiTuiJianSection) aVar.f9906b;
                    ActivityC6903p K0 = iVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    String valueOf = String.valueOf(reGouGuoNeiTuiJianSection.getId());
                    String name = reGouGuoNeiTuiJianSection.getName();
                    C5964j.m2153e(K0, "activity");
                    C5964j.m2153e(valueOf, "params");
                    C5964j.m2153e(name, "title");
                    Intent intent = new Intent(K0, ReGouVideoListActivity.class);
                    intent.putExtra("key_activity_param_3", valueOf);
                    intent.putExtra("key_activity_param_4", name);
                    iVar.m926W0(intent);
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
    public final void m1770o1() {
        ReGouApi.C4179a aVar = ReGouApi.f16492a;
        Objects.requireNonNull(aVar);
        if (ReGouApi.C4179a.f16494b != null) {
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            ReGouApi nVar = ReGouApi.C4179a.f16494b;
            C5964j.m2155c(nVar);
            aVar2.mo1729c(nVar.m5314b(1).m3712c(C6228d.f23791a).m3712c(new AbstractC5961d() { // from class: tencent.wk.c
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    ReGouTuiJianFragment iVar = ReGouTuiJianFragment.this;
                    List<ReGouGuoNeiTuiJianSection> list = (List) obj;
                    int i = ReGouTuiJianFragment.f23796n0;
                    C5964j.m2153e(iVar, "this$0");
                    C5964j.m2153e(list, "it");
                    ArrayList Z = outline.m3640Z(iVar.f23799m0);
                    for (ReGouGuoNeiTuiJianSection reGouGuoNeiTuiJianSection : list) {
                        Z.add(new CommonIndexSectionModel(true, reGouGuoNeiTuiJianSection));
                        List<ReGouDSPVideo> videoInfoVoList = reGouGuoNeiTuiJianSection.getVideoInfoVoList();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : videoInfoVoList) {
                            if (((ReGouDSPVideo) obj2).getCanPlay()) {
                                arrayList.add(obj2);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ReGouDSPVideo reGouDSPVideo = (ReGouDSPVideo) it.next();
                            Z.add(new CommonIndexSectionModel(false, reGouDSPVideo));
                            iVar.f23799m0.put(Integer.valueOf(reGouDSPVideo.getId()), reGouGuoNeiTuiJianSection.getName());
                        }
                    }
                    return Z;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.wk.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ReGouTuiJianFragment iVar = ReGouTuiJianFragment.this;
                    List list = (List) obj;
                    int i = ReGouTuiJianFragment.f23796n0;
                    C5964j.m2153e(iVar, "this$0");
                    ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                    iVar.f23798l0.m8741i().m9963f();
                    C5964j.m2154d(list, "it");
                    if (list.isEmpty()) {
                        LoadMoreModule.m9962g(iVar.f23798l0.m8741i(), false, 1, null);
                    } else {
                        iVar.f23798l0.m8735r(list);
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.wk.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ReGouTuiJianFragment iVar = ReGouTuiJianFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = ReGouTuiJianFragment.f23796n0;
                    C5964j.m2153e(iVar, "this$0");
                    ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                    iVar.f23798l0.m8741i().m9963f();
                    LoadMoreModule.m9962g(iVar.f23798l0.m8741i(), false, 1, null);
                    AnimatorSetCompat.m2317s0("无更多更数据");
                }
            }));
        }
    }
}
