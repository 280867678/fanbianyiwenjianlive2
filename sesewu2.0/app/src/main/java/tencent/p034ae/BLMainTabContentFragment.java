package tencent.p034ae;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.bale.api.model.BLCategory;
import com.qq.ssw.v2.nidongde.bale.api.model.BLFirstCategoryContent;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideo;
import com.qq.ssw.v2.nidongde.bale.category.BLCategoryTabActivity;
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
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p750xd.BLApi;
import tencent.p764xr.C6840a;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.ae.k */
/* loaded from: classes.dex */
public final class BLMainTabContentFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f5479q0 = 0;

    /* renamed from: n0 */
    public int f5483n0;

    /* renamed from: p0 */
    public ArrayList<BLCategory> f5485p0;

    /* renamed from: k0 */
    public Map<Integer, View> f5480k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final BLMainTabListAdapter f5481l0 = new BLMainTabListAdapter(this, R.layout.xj_index_item_header, R.layout.bl_video_item);

    /* renamed from: m0 */
    public final Map<Integer, String> f5482m0 = new LinkedHashMap();

    /* renamed from: o0 */
    public String f5484o0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f5480k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f5483n0 = bundle.getInt("key_activity_param_1");
            ArrayList<BLCategory> parcelableArrayList = bundle.getParcelableArrayList("key_activity_param_2");
            C5964j.m2155c(parcelableArrayList);
            C5964j.m2154d(parcelableArrayList, "getParcelableArrayList<B…>(KEY_ACTIVITY_PARAM_2)!!");
            this.f5485p0 = parcelableArrayList;
            String string = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f5484o0 = string;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f5480k0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.ae.e
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                BLMainTabContentFragment kVar = BLMainTabContentFragment.this;
                int i = BLMainTabContentFragment.f5479q0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(fVar, "it");
                kVar.m9886o1();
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
        m9886o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f5481l0;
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
        this.f5480k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        BLMainTabListAdapter pVar = this.f5481l0;
        pVar.f8760i = new AbstractC2229c() { // from class: tencent.ae.d
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                BLMainTabContentFragment kVar = BLMainTabContentFragment.this;
                int i2 = BLMainTabContentFragment.f5479q0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                BLVideo bLVideo = null;
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    if (obj2 instanceof BLVideo) {
                        bLVideo = (BLVideo) obj2;
                    }
                    if (bLVideo != null) {
                        EnumC4689a aVar2 = EnumC4689a.Bala;
                        VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(bLVideo.getId()), bLVideo.getTitle(), bLVideo.getImage(), "", aVar2.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar2.type, bLVideo.getTitle(), bLVideo.getImage(), String.valueOf(bLVideo.getId()), "", kVar.f5484o0));
                    }
                }
            }
        };
        pVar.f8761j = new OnItemChildClickListener() { // from class: tencent.ae.a
            @Override // tencent.p244h3.OnItemChildClickListener
            /* renamed from: a */
            public final void mo89a(BaseQuickAdapter bVar, View view, int i) {
                BLMainTabContentFragment kVar = BLMainTabContentFragment.this;
                int i2 = BLMainTabContentFragment.f5479q0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && aVar.f9905a) {
                    ActivityC6903p K0 = kVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    String valueOf = String.valueOf(kVar.f5483n0);
                    String valueOf2 = String.valueOf(((BLFirstCategoryContent) aVar.f9906b).getId());
                    ArrayList<BLCategory> arrayList = kVar.f5485p0;
                    if (arrayList != null) {
                        C5964j.m2153e(K0, UContent.f3484Q);
                        C5964j.m2153e(valueOf, "tagId");
                        C5964j.m2153e(valueOf2, "sortId");
                        C5964j.m2153e(arrayList, "sortCategories");
                        Intent intent = new Intent(K0, BLCategoryTabActivity.class);
                        intent.putExtra("key_activity_param_1", valueOf);
                        intent.putExtra("key_activity_param_2", valueOf2);
                        intent.putParcelableArrayListExtra("key_activity_param_3", arrayList);
                        kVar.m926W0(intent);
                        return;
                    }
                    C5964j.m2147k("sortCategories");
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
    public final void m9886o1() {
        BLApi.C6762a aVar = BLApi.f25411a;
        Objects.requireNonNull(aVar);
        if (BLApi.C6762a.f25413b != null) {
            String str = this.f5483n0 == -1 ? null : this.f5484o0;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            BLApi iVar = BLApi.C6762a.f25413b;
            C5964j.m2155c(iVar);
            aVar2.mo1729c(iVar.m1241f(str).m3723h(C0874c.f5470a).m3723h(new AbstractC5961d() { // from class: tencent.ae.f
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    BLMainTabContentFragment kVar = BLMainTabContentFragment.this;
                    List<BLFirstCategoryContent> list = (List) obj;
                    int i = BLMainTabContentFragment.f5479q0;
                    C5964j.m2153e(kVar, "this$0");
                    C5964j.m2153e(list, "it");
                    ArrayList Z = outline.m3640Z(kVar.f5482m0);
                    for (BLFirstCategoryContent bLFirstCategoryContent : list) {
                        Z.add(new CommonIndexSectionModel(true, bLFirstCategoryContent));
                        for (BLVideo bLVideo : bLFirstCategoryContent.getList()) {
                            Z.add(new CommonIndexSectionModel(false, bLVideo));
                            kVar.f5482m0.put(Integer.valueOf(bLVideo.getId()), bLFirstCategoryContent.getName());
                        }
                    }
                    return Z;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ae.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    BLMainTabContentFragment kVar = BLMainTabContentFragment.this;
                    List list = (List) obj;
                    int i = BLMainTabContentFragment.f5479q0;
                    C5964j.m2153e(kVar, "this$0");
                    C5964j.m2154d(list, "it");
                    ((SmartRefreshLayout) kVar.mo59e1(R.id.refreshLayout)).m11328r(500);
                    kVar.f5481l0.m8735r(list);
                }
            }, C6840a.f25597d, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
