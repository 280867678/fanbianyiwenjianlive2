package tencent.p818zj;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaMainTabVideoResponse;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaNav;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideo;
import com.qq.ssw.v2.nidongde.papa51.api.model.Papa_Pa_Id;
import com.qq.ssw.v2.nidongde.papa51.category.PaPa51CategoryTabActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.pro.UContent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p127dc.C1514a0;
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
import tencent.p694vj.PaPa51Api;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.zj.k */
/* loaded from: classes.dex */
public final class PaPaMainTabContentFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f27529o0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f27530k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final PaPaMainTabListAdapter f27531l0 = new PaPaMainTabListAdapter(this, R.layout.xj_index_item_header, R.layout.bl_video_item);

    /* renamed from: m0 */
    public final Map<Integer, String> f27532m0 = new LinkedHashMap();

    /* renamed from: n0 */
    public PaPaNav f27533n0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f27530k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("key_activity_param_1");
            C5964j.m2155c(parcelable);
            C5964j.m2154d(parcelable, "getParcelable(KEY_ACTIVITY_PARAM_1)!!");
            this.f27533n0 = (PaPaNav) parcelable;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f27530k0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.zj.c
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                PaPaMainTabContentFragment kVar = PaPaMainTabContentFragment.this;
                int i = PaPaMainTabContentFragment.f27529o0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(fVar, "it");
                kVar.m88o1();
            }
        };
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
        m88o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f27531l0;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f27530k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        PaPaMainTabListAdapter oVar = this.f27531l0;
        oVar.f8760i = new AbstractC2229c() { // from class: tencent.zj.d
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                PaPaMainTabContentFragment kVar = PaPaMainTabContentFragment.this;
                int i2 = PaPaMainTabContentFragment.f27529o0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    PaPaVideo paPaVideo = obj2 instanceof PaPaVideo ? (PaPaVideo) obj2 : null;
                    if (paPaVideo != null) {
                        VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(paPaVideo.getV_id()), paPaVideo.getV_title(), paPaVideo.getV_cover(), "", EnumC4689a.PaPa51.serviceName, ""), Boolean.FALSE, null);
                    }
                }
            }
        };
        oVar.f8761j = new OnItemChildClickListener() { // from class: tencent.zj.f
            @Override // tencent.p244h3.OnItemChildClickListener
            /* renamed from: a */
            public final void mo89a(BaseQuickAdapter bVar, View view, int i) {
                PaPaMainTabContentFragment kVar = PaPaMainTabContentFragment.this;
                int i2 = PaPaMainTabContentFragment.f27529o0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && aVar.f9905a) {
                    ActivityC6903p K0 = kVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    String valueOf = String.valueOf(((PaPaMainTabVideoResponse) aVar.f9906b).getPa_id());
                    PaPaNav paPaNav = kVar.f27533n0;
                    if (paPaNav != null) {
                        String valueOf2 = String.valueOf(paPaNav.getVc_id());
                        PaPaNav paPaNav2 = kVar.f27533n0;
                        if (paPaNav2 != null) {
                            List<Papa_Pa_Id> son = paPaNav2.getSon();
                            C5964j.m2153e(K0, UContent.f3484Q);
                            C5964j.m2153e(valueOf, "pa_id");
                            C5964j.m2153e(valueOf2, "vc_id");
                            C5964j.m2153e(son, "pa_ids");
                            Intent intent = new Intent(K0, PaPa51CategoryTabActivity.class);
                            intent.putExtra("key_activity_param_1", valueOf);
                            intent.putExtra("key_activity_param_2", valueOf2);
                            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                            arrayList.addAll(son);
                            intent.putParcelableArrayListExtra("key_activity_param_3", arrayList);
                            kVar.m926W0(intent);
                            return;
                        }
                        C5964j.m2147k("papaNav");
                        throw null;
                    }
                    C5964j.m2147k("papaNav");
                    throw null;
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
    public final void m88o1() {
        PaPa51Api.C5905a aVar = PaPa51Api.f22663a;
        Objects.requireNonNull(aVar);
        if (PaPa51Api.C5905a.f22665b != null) {
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            PaPa51Api iVar = PaPa51Api.C5905a.f22665b;
            C5964j.m2155c(iVar);
            PaPaNav paPaNav = this.f27533n0;
            if (paPaNav != null) {
                int vc_id = paPaNav.getVc_id();
                String str = C1514a0.f7514d;
                C5964j.m2154d(str, "CHANNEL_APK");
                String str2 = C1514a0.f7515e;
                C5964j.m2154d(str2, "PLATFORM");
                String str3 = C1514a0.f7516f;
                C5964j.m2154d(str3, "VERSION");
                aVar2.mo1729c(iVar.m2196c(str, 10, 1, str2, vc_id, str3).m3712c(C7239a.f27518a).m3712c(new AbstractC5961d() { // from class: tencent.zj.g
                    @Override // tencent.p702vr.AbstractC5961d
                    public final Object apply(Object obj) {
                        PaPaMainTabContentFragment kVar = PaPaMainTabContentFragment.this;
                        List<PaPaMainTabVideoResponse> list = (List) obj;
                        int i = PaPaMainTabContentFragment.f27529o0;
                        C5964j.m2153e(kVar, "this$0");
                        C5964j.m2153e(list, "it");
                        ArrayList Z = outline.m3640Z(kVar.f27532m0);
                        for (PaPaMainTabVideoResponse paPaMainTabVideoResponse : list) {
                            Z.add(new CommonIndexSectionModel(true, paPaMainTabVideoResponse));
                            for (PaPaVideo paPaVideo : paPaMainTabVideoResponse.getData_list()) {
                                Z.add(new CommonIndexSectionModel(false, paPaVideo));
                                kVar.f27532m0.put(Integer.valueOf(paPaVideo.getV_id()), paPaMainTabVideoResponse.getPa_name());
                            }
                        }
                        return Z;
                    }
                }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zj.b
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        PaPaMainTabContentFragment kVar = PaPaMainTabContentFragment.this;
                        List list = (List) obj;
                        int i = PaPaMainTabContentFragment.f27529o0;
                        C5964j.m2153e(kVar, "this$0");
                        C5964j.m2154d(list, "it");
                        ((SmartRefreshLayout) kVar.mo59e1(R.id.refreshLayout)).m11328r(500);
                        kVar.f27531l0.m8735r(list);
                    }
                }, C7243e.f27522a));
                return;
            }
            C5964j.m2147k("papaNav");
            throw null;
        }
    }
}
