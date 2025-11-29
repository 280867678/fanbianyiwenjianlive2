package tencent.p380lf;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGShouYeSectionModel;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGVideo;
import com.qq.ssw.v2.nidongde.p009hg.collection.HGCollectionActivity;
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
import java.util.TreeMap;
import tencent.p141dq.GridSectionAverageGapItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p256hf.HGApi;
import tencent.p362ks.Schedulers;
import tencent.p411mf.HGRequestType;
import tencent.p411mf.HGUtil;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.lf.k */
/* loaded from: classes.dex */
public final class HGShouYeTabContentFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f13304p0 = 0;

    /* renamed from: n0 */
    public int f13308n0;

    /* renamed from: k0 */
    public Map<Integer, View> f13305k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final HGShouYeTabListAdapter f13306l0 = new HGShouYeTabListAdapter(this, R.layout.hg_index_item_header, R.layout.hg_index_video_item);

    /* renamed from: m0 */
    public final Map<Integer, String> f13307m0 = new LinkedHashMap();

    /* renamed from: o0 */
    public String f13309o0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f13305k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f13308n0 = bundle.getInt("key_activity_param_1");
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(KEY_ACTIVITY_PARAM_2, \"\")");
            this.f13309o0 = string;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13305k0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.lf.f
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                HGShouYeTabContentFragment kVar = HGShouYeTabContentFragment.this;
                int i = HGShouYeTabContentFragment.f13304p0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(fVar, "it");
                kVar.m7177o1();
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
        m7177o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f13306l0;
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
        this.f13305k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        HGShouYeTabListAdapter oVar = this.f13306l0;
        oVar.f8760i = new AbstractC2229c() { // from class: tencent.lf.a
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                HGShouYeTabContentFragment kVar = HGShouYeTabContentFragment.this;
                int i2 = HGShouYeTabContentFragment.f13304p0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                HGVideo hGVideo = null;
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    if (obj2 instanceof HGVideo) {
                        hGVideo = (HGVideo) obj2;
                    }
                    if (hGVideo != null) {
                        EnumC4689a aVar2 = EnumC4689a.HG_OFFICIAL;
                        VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(hGVideo.getId()), hGVideo.getMovName(), hGVideo.getCover(), "", aVar2.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar2.type, hGVideo.getMovName(), hGVideo.getCover(), String.valueOf(hGVideo.getId()), "", kVar.f13309o0));
                    }
                }
            }
        };
        oVar.f8761j = new OnItemChildClickListener() { // from class: tencent.lf.b
            @Override // tencent.p244h3.OnItemChildClickListener
            /* renamed from: a */
            public final void mo89a(BaseQuickAdapter bVar, View view, int i) {
                HGShouYeTabContentFragment kVar = HGShouYeTabContentFragment.this;
                int i2 = HGShouYeTabContentFragment.f13304p0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && aVar.f9905a) {
                    HGShouYeSectionModel hGShouYeSectionModel = (HGShouYeSectionModel) aVar.f9906b;
                    int navId = hGShouYeSectionModel.getNavId() != 0 ? hGShouYeSectionModel.getNavId() : hGShouYeSectionModel.getClsId();
                    String str = hGShouYeSectionModel.getNavId() != 0 ? "1" : "2";
                    ActivityC6903p K0 = kVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    String valueOf = String.valueOf(navId);
                    String name = hGShouYeSectionModel.getName();
                    C5964j.m2153e(K0, "activity");
                    C5964j.m2153e(valueOf, "navId");
                    C5964j.m2153e(name, "navTitle");
                    C5964j.m2153e(str, "clsId");
                    Intent intent = new Intent(K0, HGCollectionActivity.class);
                    intent.putExtra("key_activity_param_1", valueOf);
                    intent.putExtra("key_activity_param_2", name);
                    intent.putExtra("key_activity_param_3", str);
                    kVar.m926W0(intent);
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
    public final void m7177o1() {
        String str;
        String str2;
        HGApi.C2273a aVar = HGApi.f10264a;
        Objects.requireNonNull(aVar);
        if (HGApi.C2273a.f10266b != null) {
            TreeMap treeMap = new TreeMap();
            if (this.f13308n0 == -1) {
                str2 = "/home/selection/query";
                str = str2;
            } else {
                str2 = "/home/selection/query2";
                StringBuilder V = outline.m3644V(str2, "?moduleId=");
                V.append(this.f13308n0);
                str = V.toString();
                treeMap.put("moduleId", String.valueOf(this.f13308n0));
            }
            HGUtil.m7051a(HGRequestType.HG_GET, str2, treeMap);
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            HGApi aVar3 = HGApi.C2273a.f10266b;
            C5964j.m2155c(aVar3);
            C5964j.m2154d(treeMap, "headers");
            aVar2.mo1729c(aVar3.m8277a(str, treeMap).m3712c(C3094d.f13296a).m3712c(new AbstractC5961d() { // from class: tencent.lf.g
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    HGShouYeTabContentFragment kVar = HGShouYeTabContentFragment.this;
                    List<HGShouYeSectionModel> list = (List) obj;
                    int i = HGShouYeTabContentFragment.f13304p0;
                    C5964j.m2153e(kVar, "this$0");
                    C5964j.m2153e(list, "it");
                    ArrayList Z = outline.m3640Z(kVar.f13307m0);
                    for (HGShouYeSectionModel hGShouYeSectionModel : list) {
                        Z.add(new CommonIndexSectionModel(true, hGShouYeSectionModel));
                        List<HGVideo> movList = hGShouYeSectionModel.getMovList();
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = movList.iterator();
                        while (true) {
                            boolean z = false;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((HGVideo) next).getMovPackageId() != 1) {
                                z = true;
                            }
                            if (z) {
                                arrayList.add(next);
                            }
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            HGVideo hGVideo = (HGVideo) it2.next();
                            Z.add(new CommonIndexSectionModel(false, hGVideo));
                            kVar.f13307m0.put(Integer.valueOf(hGVideo.getId()), hGShouYeSectionModel.getName());
                        }
                    }
                    return Z;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.lf.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HGShouYeTabContentFragment kVar = HGShouYeTabContentFragment.this;
                    List list = (List) obj;
                    int i = HGShouYeTabContentFragment.f13304p0;
                    C5964j.m2153e(kVar, "this$0");
                    C5964j.m2154d(list, "it");
                    ((SmartRefreshLayout) kVar.mo59e1(R.id.refreshLayout)).m11328r(500);
                    kVar.f13306l0.m8735r(list);
                }
            }, C3093c.f13295a));
        }
    }
}
