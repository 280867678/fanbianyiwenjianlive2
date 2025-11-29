package tencent.p471od;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.api.model.ADModel;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuHomeCategoryModel;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuResponse;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import com.qq.ssw.v2.nidongde.aiqu.collection.AiQuCollectionActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.pro.UContent;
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
import tencent.p244h3.OnItemChildClickListener;
import tencent.p331js.RxJavaPlugins;
import tencent.p347kd.AiQuApi;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p762xp.ADRepo;
import tencent.p764xr.C6840a;
import tencent.p768y0.ActivityC6903p;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.od.g */
/* loaded from: classes.dex */
public final class AiQuIndexFragment extends BaseNiDongDeFragment {

    /* renamed from: l0 */
    public static final /* synthetic */ int f16387l0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f16388h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final AiQuIndexAdapter f16389i0 = new AiQuIndexAdapter(this, R.layout.xj_index_item_header, R.layout.ai_qu_video_item);

    /* renamed from: j0 */
    public final Map<String, String> f16390j0 = new LinkedHashMap();

    /* renamed from: k0 */
    public ADBannerAdapter f16391k0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.aiqu_index_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((SmartRefreshLayout) m5347e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.od.c
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                AiQuIndexFragment gVar = AiQuIndexFragment.this;
                int i = AiQuIndexFragment.f16387l0;
                C5964j.m2153e(gVar, "this$0");
                C5964j.m2153e(fVar, "it");
                gVar.m5346f1();
            }
        };
        this.f16391k0 = new ADBannerAdapter(this, null, 2);
        Banner banner = (Banner) m5347e1(R.id.adContainer);
        if (!(banner instanceof Banner)) {
            banner = null;
        }
        if (banner != null) {
            ADBannerAdapter dVar = this.f16391k0;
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
            ADBannerAdapter dVar2 = this.f16391k0;
            if (dVar2 != null) {
                dVar2.setDatas(arrayList);
            } else {
                C5964j.m2147k("bannerAdapter");
                throw null;
            }
        }
        AiQuIndexAdapter fVar = this.f16389i0;
        fVar.f8760i = new AbstractC2229c() { // from class: tencent.od.e
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                AiQuIndexFragment gVar = AiQuIndexFragment.this;
                int i2 = AiQuIndexFragment.f16387l0;
                C5964j.m2153e(gVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                AiQuVideoModel aiQuVideoModel = null;
                CommonIndexSectionModel aVar2 = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar2 != null && !aVar2.f9905a) {
                    Object obj2 = aVar2.f9906b;
                    if (obj2 instanceof AiQuVideoModel) {
                        aiQuVideoModel = (AiQuVideoModel) obj2;
                    }
                    if (aiQuVideoModel != null) {
                        EnumC4689a aVar3 = EnumC4689a.AI_QU_SHI_PIN;
                        VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getName(), aiQuVideoModel.getCover(), aiQuVideoModel.getVideo_url(), aVar3.serviceName, RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar3.type, aiQuVideoModel.getName(), aiQuVideoModel.getCover(), String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getVideo_url(), gVar.f16390j0.get(aiQuVideoModel.getVideo_url())));
                    }
                }
            }
        };
        fVar.f8761j = new OnItemChildClickListener() { // from class: tencent.od.b
            @Override // tencent.p244h3.OnItemChildClickListener
            /* renamed from: a */
            public final void mo89a(BaseQuickAdapter bVar, View view, int i) {
                AiQuIndexFragment gVar = AiQuIndexFragment.this;
                int i2 = AiQuIndexFragment.f16387l0;
                C5964j.m2153e(gVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                AiQuHomeCategoryModel aiQuHomeCategoryModel = null;
                CommonIndexSectionModel aVar2 = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar2 != null && aVar2.f9905a) {
                    Object obj2 = aVar2.f9906b;
                    if (obj2 instanceof AiQuHomeCategoryModel) {
                        aiQuHomeCategoryModel = (AiQuHomeCategoryModel) obj2;
                    }
                    if (aiQuHomeCategoryModel != null) {
                        ActivityC6903p K0 = gVar.m950K0();
                        C5964j.m2154d(K0, "requireActivity()");
                        String valueOf = String.valueOf(aiQuHomeCategoryModel.getId());
                        C5964j.m2153e(K0, UContent.f3484Q);
                        C5964j.m2153e(valueOf, "spid");
                        Intent intent = new Intent(K0, AiQuCollectionActivity.class);
                        intent.putExtra("KEY_NI_DONG_DE_PARAM_COLLECTION_ID", valueOf);
                        gVar.m926W0(intent);
                    }
                }
            }
        };
        ((RecyclerView) m5347e1(R.id.recycler_view)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m5347e1(R.id.recycler_view));
        ((RecyclerView) m5347e1(R.id.recycler_view)).setAdapter(this.f16389i0);
        ((SmartRefreshLayout) m5347e1(R.id.swipe_refresh_layout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 1.0f, true);
        m5346f1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f16388h0.clear();
    }

    /* renamed from: e1 */
    public View m5347e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f16388h0;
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
    public final void m5346f1() {
        AiQuApi.C2892a aVar = AiQuApi.f12791a;
        Objects.requireNonNull(aVar);
        if (AiQuApi.C2892a.f12793b != null) {
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            AiQuApi eVar = AiQuApi.C2892a.f12793b;
            C5964j.m2155c(eVar);
            aVar2.mo1729c(eVar.m7372a().m3723h(new AbstractC5961d() { // from class: tencent.od.a
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    AiQuIndexFragment gVar = AiQuIndexFragment.this;
                    AiQuResponse aiQuResponse = (AiQuResponse) obj;
                    int i = AiQuIndexFragment.f16387l0;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2153e(aiQuResponse, "it");
                    gVar.f16390j0.clear();
                    ArrayList arrayList = new ArrayList();
                    for (AiQuHomeCategoryModel aiQuHomeCategoryModel : (List) aiQuResponse.getData()) {
                        arrayList.add(new CommonIndexSectionModel(true, aiQuHomeCategoryModel));
                        for (AiQuVideoModel aiQuVideoModel : aiQuHomeCategoryModel.getMovies()) {
                            arrayList.add(new CommonIndexSectionModel(false, aiQuVideoModel));
                            Map<String, String> map = gVar.f16390j0;
                            String video_url = aiQuVideoModel.getVideo_url();
                            C5964j.m2155c(video_url);
                            map.put(video_url, aiQuHomeCategoryModel.getName());
                        }
                    }
                    return arrayList;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.od.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    AiQuIndexFragment gVar = AiQuIndexFragment.this;
                    List list = (List) obj;
                    int i = AiQuIndexFragment.f16387l0;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2154d(list, "it");
                    ((SmartRefreshLayout) gVar.m5347e1(R.id.swipe_refresh_layout)).m11328r(500);
                    gVar.f16389i0.m8735r(list);
                }
            }, C6840a.f25597d, C6840a.f25595b, C6840a.f25596c));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f16388h0.clear();
    }
}
