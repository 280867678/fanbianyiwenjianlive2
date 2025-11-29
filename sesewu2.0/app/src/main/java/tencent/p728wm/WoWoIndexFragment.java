package tencent.p728wm;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.api.model.ADModel;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoClassifyCollectionContent;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoIndexData;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoVideo;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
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
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p666um.WoWoApi;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p762xp.ADRepo;
import tencent.p764xr.C6840a;

/* renamed from: tencent.wm.i */
/* loaded from: classes.dex */
public final class WoWoIndexFragment extends BaseNiDongDeFragment {

    /* renamed from: l0 */
    public static final /* synthetic */ int f23828l0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f23829h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final WoWoIndexAdapter f23830i0 = new WoWoIndexAdapter(this, R.layout.xj_index_item_header, R.layout.wowo_video_item);

    /* renamed from: j0 */
    public final Map<Integer, String> f23831j0 = new LinkedHashMap();

    /* renamed from: k0 */
    public ADBannerAdapter f23832k0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.aiqu_index_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ClassicsHeader) m1765e1(R.id.refreshHeader)).m11345m(R.color.white);
        ((ClassicsHeader) m1765e1(R.id.refreshHeader)).m11347k(R.color.black);
        ((SmartRefreshLayout) m1765e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.wm.c
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                WoWoIndexFragment iVar = WoWoIndexFragment.this;
                int i = WoWoIndexFragment.f23828l0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(fVar, "it");
                iVar.m1764f1();
            }
        };
        ((AppBarLayout) m1765e1(R.id.app_bar)).setBackgroundResource(R.color.comm_background_color);
        this.f23832k0 = new ADBannerAdapter(this, null, 2);
        Banner banner = (Banner) m1765e1(R.id.adContainer);
        if (!(banner instanceof Banner)) {
            banner = null;
        }
        if (banner != null) {
            ADBannerAdapter dVar = this.f23832k0;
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
            ADBannerAdapter dVar2 = this.f23832k0;
            if (dVar2 != null) {
                dVar2.setDatas(arrayList);
            } else {
                C5964j.m2147k("bannerAdapter");
                throw null;
            }
        }
        WoWoIndexAdapter hVar = this.f23830i0;
        hVar.f8760i = new AbstractC2229c() { // from class: tencent.wm.g
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                WoWoIndexFragment iVar = WoWoIndexFragment.this;
                int i2 = WoWoIndexFragment.f23828l0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                WoWoVideo woWoVideo = null;
                CommonIndexSectionModel aVar2 = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar2 != null && !aVar2.f9905a) {
                    Object obj2 = aVar2.f9906b;
                    if (obj2 instanceof WoWoVideo) {
                        woWoVideo = (WoWoVideo) obj2;
                    }
                    if (woWoVideo != null) {
                        EnumC4689a aVar3 = EnumC4689a.WO_WO_SHE_QU;
                        VideoDetailsActivityV2.m11432D(iVar.m946M0(), new Video(String.valueOf(woWoVideo.getId()), woWoVideo.getVideoName(), woWoVideo.getVideoCover(), "", aVar3.serviceName, RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar3.type, woWoVideo.getVideoName(), woWoVideo.getVideoCover(), String.valueOf(woWoVideo.getId()), "", iVar.f23831j0.get(Integer.valueOf(woWoVideo.getId()))));
                    }
                }
            }
        };
        hVar.f8761j = C6245a.f23820a;
        ((RecyclerView) m1765e1(R.id.recycler_view)).setBackgroundResource(R.color.comm_background_color);
        ((RecyclerView) m1765e1(R.id.recycler_view)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m1765e1(R.id.recycler_view));
        ((RecyclerView) m1765e1(R.id.recycler_view)).setAdapter(this.f23830i0);
        ((SmartRefreshLayout) m1765e1(R.id.swipe_refresh_layout)).m11331l();
        m1764f1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f23829h0.clear();
    }

    /* renamed from: e1 */
    public View m1765e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f23829h0;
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
    public final void m1764f1() {
        WoWoApi.C5640a aVar = WoWoApi.f21528a;
        Objects.requireNonNull(aVar);
        if (WoWoApi.C5640a.f21530b != null) {
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            WoWoApi iVar = WoWoApi.C5640a.f21530b;
            C5964j.m2155c(iVar);
            aVar2.mo1729c(iVar.m3011b().m3723h(C6248d.f23823a).m3723h(new AbstractC5961d() { // from class: tencent.wm.b
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    WoWoIndexFragment iVar2 = WoWoIndexFragment.this;
                    WoWoIndexData woWoIndexData = (WoWoIndexData) obj;
                    int i = WoWoIndexFragment.f23828l0;
                    C5964j.m2153e(iVar2, "this$0");
                    C5964j.m2153e(woWoIndexData, "it");
                    ArrayList Z = outline.m3640Z(iVar2.f23831j0);
                    Z.add(new CommonIndexSectionModel(true, "重磅热播"));
                    for (WoWoVideo woWoVideo : woWoIndexData.getMostVideoList()) {
                        Z.add(new CommonIndexSectionModel(false, woWoVideo));
                        iVar2.f23831j0.put(Integer.valueOf(woWoVideo.getId()), "重磅热播");
                    }
                    for (WoWoClassifyCollectionContent woWoClassifyCollectionContent : woWoIndexData.getClassifyListCollect()) {
                        Z.add(new CommonIndexSectionModel(true, woWoClassifyCollectionContent.getName()));
                        for (WoWoVideo woWoVideo2 : woWoClassifyCollectionContent.getVideoList()) {
                            Z.add(new CommonIndexSectionModel(false, woWoVideo2));
                            iVar2.f23831j0.put(Integer.valueOf(woWoVideo2.getId()), woWoClassifyCollectionContent.getName());
                        }
                    }
                    return Z;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.wm.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    WoWoIndexFragment iVar2 = WoWoIndexFragment.this;
                    List list = (List) obj;
                    int i = WoWoIndexFragment.f23828l0;
                    C5964j.m2153e(iVar2, "this$0");
                    C5964j.m2154d(list, "it");
                    ((SmartRefreshLayout) iVar2.m1765e1(R.id.swipe_refresh_layout)).m11328r(500);
                    iVar2.f23830i0.m8735r(list);
                }
            }, new AbstractC5960c() { // from class: tencent.wm.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    WoWoIndexFragment iVar2 = WoWoIndexFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = WoWoIndexFragment.f23828l0;
                    C5964j.m2153e(iVar2, "this$0");
                    ((SmartRefreshLayout) iVar2.m1765e1(R.id.swipe_refresh_layout)).m11328r(500);
                    AnimatorSetCompat.m2317s0("数据获取失败");
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f23829h0.clear();
    }
}
