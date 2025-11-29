package tencent.p693vi;

import android.content.Context;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.api.model.ADModel;
import com.qq.ssw.v2.nidongde.maomi.collection.MMCollectionDetailActivity;
import com.qq.ssw.v2.nidongde.maomi.model.MMCollectionModel;
import com.qq.ssw.v2.nidongde.maomi.model.MMIndexVideoModel;
import com.qq.ssw.v2.nidongde.maomi.model.MMVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.youth.banner.Banner;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p173eq.ADBanner;
import tencent.p173eq.ADBannerAdapter;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p331js.RxJavaPlugins;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p538qi.MMApi;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p762xp.ADRepo;
import tencent.p764xr.C6840a;

/* renamed from: tencent.vi.h */
/* loaded from: classes.dex */
public final class MMIndexFragment extends BaseNiDongDeFragment {

    /* renamed from: l0 */
    public static final /* synthetic */ int f22650l0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f22651h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final MMIndexAdapter f22652i0 = new MMIndexAdapter(this, R.layout.mm_index_item_header, R.layout.mm_index_item);

    /* renamed from: j0 */
    public final Map<Integer, String> f22653j0 = new LinkedHashMap();

    /* renamed from: k0 */
    public ADBannerAdapter f22654k0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.mm_index_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((CoordinatorLayout) m2200e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.mm_default_bg_color));
        ((AppBarLayout) m2200e1(R.id.app_bar)).setBackgroundColor(m939Q().getColor(R.color.mm_default_bg_color));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f22654k0 = new ADBannerAdapter(this, null, 2);
        Banner banner = (Banner) m2200e1(R.id.adContainer);
        if (!(banner instanceof Banner)) {
            banner = null;
        }
        if (banner != null) {
            ADBannerAdapter dVar = this.f22654k0;
            if (dVar != null) {
                banner.setAdapter(dVar);
                banner.addBannerLifecycleObserver(this);
            } else {
                C5964j.m2147k("bannerAdapter");
                throw null;
            }
        }
        ADRepo aVar = ADRepo.f25573a;
        List<ADModel> a = ADRepo.m1216a();
        if (a != null) {
            ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(a, 10));
            for (ADModel aDModel : a) {
                arrayList.add(new ADBanner(aDModel.getIcon(), aDModel.getHref()));
            }
            ADBannerAdapter dVar2 = this.f22654k0;
            if (dVar2 != null) {
                dVar2.setDatas(arrayList);
            } else {
                C5964j.m2147k("bannerAdapter");
                throw null;
            }
        }
        MMIndexAdapter gVar = this.f22652i0;
        gVar.f8760i = new AbstractC2229c() { // from class: tencent.vi.f
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                MMIndexFragment hVar = MMIndexFragment.this;
                int i2 = MMIndexFragment.f22650l0;
                C5964j.m2153e(hVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                MMVideo mMVideo = null;
                CommonIndexSectionModel aVar2 = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar2 != null && !aVar2.f9905a) {
                    Object obj2 = aVar2.f9906b;
                    if (obj2 instanceof MMVideo) {
                        mMVideo = (MMVideo) obj2;
                    }
                    if (mMVideo != null) {
                        EnumC4689a aVar3 = EnumC4689a.MaoMiShiPin;
                        VideoDetailsActivityV2.m11432D(hVar.m946M0(), new Video(String.valueOf(mMVideo.getId()), mMVideo.getName(), mMVideo.getImage(), "", aVar3.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar3.type, mMVideo.getName(), mMVideo.getImage(), String.valueOf(mMVideo.getId()), "", hVar.f22653j0.get(Integer.valueOf(mMVideo.getId()))));
                    }
                }
            }
        };
        gVar.f8761j = new OnItemChildClickListener() { // from class: tencent.vi.b
            @Override // tencent.p244h3.OnItemChildClickListener
            /* renamed from: a */
            public final void mo89a(BaseQuickAdapter bVar, View view, int i) {
                MMIndexFragment hVar = MMIndexFragment.this;
                int i2 = MMIndexFragment.f22650l0;
                C5964j.m2153e(hVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                MMCollectionModel mMCollectionModel = null;
                CommonIndexSectionModel aVar2 = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar2 != null && aVar2.f9905a) {
                    Object obj2 = aVar2.f9906b;
                    if (obj2 instanceof MMCollectionModel) {
                        mMCollectionModel = (MMCollectionModel) obj2;
                    }
                    if (mMCollectionModel != null) {
                        Context M0 = hVar.m946M0();
                        Context M02 = hVar.m946M0();
                        C5964j.m2154d(M02, "requireContext()");
                        M0.startActivity(MMCollectionDetailActivity.m11526C(M02, String.valueOf(mMCollectionModel.getId()), mMCollectionModel.getName()));
                    }
                }
            }
        };
        ((RecyclerView) m2200e1(R.id.recycler_view)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 4 : 3));
        outline.m3626g0(10.0f, 10.0f, 10.0f, 0.0f, (RecyclerView) m2200e1(R.id.recycler_view));
        ((RecyclerView) m2200e1(R.id.recycler_view)).setAdapter(this.f22652i0);
        MaterialHeader materialHeader = new MaterialHeader(m946M0());
        materialHeader.m11342j(R.color.mm_primary_color);
        ((SmartRefreshLayout) m2200e1(R.id.refreshLayout)).m11341A(materialHeader);
        ((SmartRefreshLayout) m2200e1(R.id.refreshLayout)).f3321l0 = new OnRefreshListener() { // from class: tencent.vi.c
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                MMIndexFragment hVar = MMIndexFragment.this;
                int i = MMIndexFragment.f22650l0;
                C5964j.m2153e(hVar, "this$0");
                C5964j.m2153e(fVar, "it");
                hVar.m2199f1(false);
            }
        };
        m2199f1(true);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f22651h0.clear();
    }

    /* renamed from: e1 */
    public View m2200e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f22651h0;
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

    /* renamed from: f1 */
    public final void m2199f1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) m2200e1(R.id.refreshLayout)).m11331l();
        }
        Objects.requireNonNull(MMApi.f18193a);
        if (MMApi.C4647a.f18195b != null) {
            this.f22653j0.clear();
            CompositeDisposable aVar = this.f9200e0;
            MMApi eVar = MMApi.C4647a.f18195b;
            C5964j.m2155c(eVar);
            aVar.mo1729c(eVar.m4513a().m3723h(C5895e.f22647a).m3723h(new AbstractC5961d() { // from class: tencent.vi.d
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    MMIndexFragment hVar = MMIndexFragment.this;
                    List<MMIndexVideoModel> list = (List) obj;
                    int i = MMIndexFragment.f22650l0;
                    C5964j.m2153e(hVar, "this$0");
                    C5964j.m2153e(list, "data");
                    ArrayList arrayList = new ArrayList();
                    for (MMIndexVideoModel mMIndexVideoModel : list) {
                        arrayList.add(new CommonIndexSectionModel(true, new MMCollectionModel(mMIndexVideoModel.getId(), mMIndexVideoModel.getImage(), mMIndexVideoModel.getName(), mMIndexVideoModel.getDescribe())));
                        for (MMVideo mMVideo : mMIndexVideoModel.getVideos()) {
                            arrayList.add(new CommonIndexSectionModel(false, mMVideo));
                            hVar.f22653j0.put(Integer.valueOf(mMVideo.getId()), mMIndexVideoModel.getName());
                        }
                    }
                    return arrayList;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.vi.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MMIndexFragment hVar = MMIndexFragment.this;
                    List list = (List) obj;
                    int i = MMIndexFragment.f22650l0;
                    C5964j.m2153e(hVar, "this$0");
                    C5964j.m2154d(list, "it");
                    ((SmartRefreshLayout) hVar.m2200e1(R.id.refreshLayout)).m11329q();
                    hVar.f22652i0.m8735r(list);
                }
            }, C6840a.f25597d, C6840a.f25595b, C6840a.f25596c));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f22651h0.clear();
    }
}
