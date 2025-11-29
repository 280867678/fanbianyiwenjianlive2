package tencent.p535qf;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.api.model.ADModel;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXHomeIndexModel;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXHomeIndexModuleModel;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.youth.banner.Banner;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p127dc.RandomKeywords;
import tencent.p173eq.ADBanner;
import tencent.p173eq.ADBannerAdapter;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p331js.RxJavaPlugins;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p473of.HXApi;
import tencent.p486os.C4211b;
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
import tencent.p762xp.ADRepo;
import tencent.p764xr.C6840a;

/* renamed from: tencent.qf.g */
/* loaded from: classes.dex */
public final class HXIndexFragment extends BaseNiDongDeFragment {

    /* renamed from: l0 */
    public static final /* synthetic */ int f18153l0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f18154h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final HXIndexAdapter f18155i0 = new HXIndexAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: j0 */
    public final Map<Integer, String> f18156j0 = new LinkedHashMap();

    /* renamed from: k0 */
    public ADBannerAdapter f18157k0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.xj_index_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((SmartRefreshLayout) m4540e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.qf.b
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                HXIndexFragment gVar = HXIndexFragment.this;
                int i = HXIndexFragment.f18153l0;
                C5964j.m2153e(gVar, "this$0");
                C5964j.m2153e(fVar, "it");
                gVar.m4539f1();
            }
        };
        int i = 2;
        this.f18157k0 = new ADBannerAdapter(this, null, 2);
        Banner banner = (Banner) m4540e1(R.id.adContainer);
        if (!(banner instanceof Banner)) {
            banner = null;
        }
        if (banner != null) {
            ADBannerAdapter dVar = this.f18157k0;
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
            ADBannerAdapter dVar2 = this.f18157k0;
            if (dVar2 != null) {
                dVar2.setDatas(arrayList);
            } else {
                C5964j.m2147k("bannerAdapter");
                throw null;
            }
        }
        HXIndexAdapter fVar = this.f18155i0;
        fVar.f8760i = new AbstractC2229c() { // from class: tencent.qf.e
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                String str;
                HXIndexFragment gVar = HXIndexFragment.this;
                int i3 = HXIndexFragment.f18153l0;
                C5964j.m2153e(gVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                HXVideo hXVideo = null;
                CommonIndexSectionModel aVar2 = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar2 != null && !aVar2.f9905a) {
                    Object obj2 = aVar2.f9906b;
                    if (obj2 instanceof HXVideo) {
                        hXVideo = (HXVideo) obj2;
                    }
                    if (hXVideo != null) {
                        EnumC4689a aVar3 = EnumC4689a.Hong_Xing_Shi_Pin;
                        Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(aVar3.type, hXVideo.getTitle(), hXVideo.getThumb(), String.valueOf(hXVideo.getId()), "", gVar.f18156j0.get(Integer.valueOf(hXVideo.getId())));
                        String b = RandomKeywords.m9085b();
                        List<String> video_tag = hXVideo.getVideo_tag();
                        VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(String.valueOf(hXVideo.getId()), hXVideo.getTitle(), hXVideo.getThumb(), "", aVar3.serviceName, (video_tag == null || (str = (String) C4211b.m5269b(video_tag)) == null) ? b : str), Boolean.FALSE, videoTrackingModel);
                    }
                }
            }
        };
        fVar.f8761j = C4614a.f18147a;
        if (XJUtil.m3482D(m946M0())) {
            i = 3;
        }
        ((RecyclerView) m4540e1(R.id.recycler_view)).setLayoutManager(new GridLayoutManager(m946M0(), i));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m4540e1(R.id.recycler_view));
        ((RecyclerView) m4540e1(R.id.recycler_view)).setAdapter(this.f18155i0);
        ((SmartRefreshLayout) m4540e1(R.id.swipe_refresh_layout)).m11331l();
        m4539f1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f18154h0.clear();
    }

    /* renamed from: e1 */
    public View m4540e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f18154h0;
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
    public final void m4539f1() {
        HXApi.C4133a aVar = HXApi.f16417a;
        Objects.requireNonNull(aVar);
        if (HXApi.C4133a.f16419b != null) {
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            HXApi mVar = HXApi.C4133a.f16419b;
            C5964j.m2155c(mVar);
            aVar2.mo1729c(mVar.m5341a().m3723h(new AbstractC5961d() { // from class: tencent.qf.c
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    HXIndexFragment gVar = HXIndexFragment.this;
                    HXResponse hXResponse = (HXResponse) obj;
                    int i = HXIndexFragment.f18153l0;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2153e(hXResponse, "it");
                    gVar.f18156j0.clear();
                    HXHomeIndexModel hXHomeIndexModel = (HXHomeIndexModel) hXResponse.getData();
                    ArrayList arrayList = new ArrayList();
                    if (hXHomeIndexModel.getHead().getLists() != null && (!hXHomeIndexModel.getHead().getLists().isEmpty())) {
                        arrayList.add(new CommonIndexSectionModel(true, "红杏头条"));
                        for (HXVideo hXVideo : hXHomeIndexModel.getHead().getLists()) {
                            arrayList.add(new CommonIndexSectionModel(false, hXVideo));
                            gVar.f18156j0.put(Integer.valueOf(hXVideo.getId()), "红杏头条");
                        }
                    }
                    if (hXHomeIndexModel.getMay().getLists() != null && (!hXHomeIndexModel.getMay().getLists().isEmpty())) {
                        arrayList.add(new CommonIndexSectionModel(true, "猜你喜欢"));
                        for (HXVideo hXVideo2 : hXHomeIndexModel.getMay().getLists()) {
                            arrayList.add(new CommonIndexSectionModel(false, hXVideo2));
                            gVar.f18156j0.put(Integer.valueOf(hXVideo2.getId()), "猜你喜欢");
                        }
                    }
                    for (HXHomeIndexModuleModel hXHomeIndexModuleModel : hXHomeIndexModel.getModule()) {
                        arrayList.add(new CommonIndexSectionModel(true, hXHomeIndexModuleModel.getTitle()));
                        List<HXVideo> lists = hXHomeIndexModuleModel.getLists();
                        if (lists != null) {
                            for (HXVideo hXVideo3 : lists) {
                                arrayList.add(new CommonIndexSectionModel(false, hXVideo3));
                                gVar.f18156j0.put(Integer.valueOf(hXVideo3.getId()), hXHomeIndexModuleModel.getTitle());
                            }
                        }
                    }
                    return arrayList;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.qf.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HXIndexFragment gVar = HXIndexFragment.this;
                    List list = (List) obj;
                    int i = HXIndexFragment.f18153l0;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2154d(list, "it");
                    ((SmartRefreshLayout) gVar.m4540e1(R.id.swipe_refresh_layout)).m11328r(500);
                    gVar.f18155i0.m8735r(list);
                }
            }, C6840a.f25597d, C6840a.f25595b, C6840a.f25596c));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f18154h0.clear();
    }
}
