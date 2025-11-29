package tencent.p167ek;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.api.model.ADModel;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiHomeCategoryModel;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.youth.banner.Banner;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p071bk.QiuKuiApi;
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
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p762xp.ADRepo;
import tencent.p764xr.C6840a;

/* renamed from: tencent.ek.h */
/* loaded from: classes.dex */
public final class QiuKuiIndexFragment extends BaseNiDongDeFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f8517m0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f8518h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final QiuKuiIndexAdapter f8519i0 = new QiuKuiIndexAdapter(this, R.layout.xj_index_item_header, R.layout.qk_video_item);

    /* renamed from: j0 */
    public final Map<Integer, String> f8520j0 = new LinkedHashMap();

    /* renamed from: k0 */
    public EnumC4689a f8521k0;

    /* renamed from: l0 */
    public ADBannerAdapter f8522l0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.aiqu_index_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ClassicsHeader) m8879e1(R.id.refreshHeader)).m11345m(R.color.qk_toolbar);
        ((SmartRefreshLayout) m8879e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.ek.c
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                QiuKuiIndexFragment hVar = QiuKuiIndexFragment.this;
                int i = QiuKuiIndexFragment.f8517m0;
                C5964j.m2153e(hVar, "this$0");
                C5964j.m2153e(fVar, "it");
                hVar.m8878f1();
            }
        };
        ((CollapsingToolbarLayout) m8879e1(R.id.toolbar_layout)).setBackgroundColor(XJUtil.m3453y(R.color.qk_toolbar));
        this.f8522l0 = new ADBannerAdapter(this, null, 2);
        Banner banner = (Banner) m8879e1(R.id.adContainer);
        if (!(banner instanceof Banner)) {
            banner = null;
        }
        if (banner != null) {
            ADBannerAdapter dVar = this.f8522l0;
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
            ADBannerAdapter dVar2 = this.f8522l0;
            if (dVar2 != null) {
                dVar2.setDatas(arrayList);
            } else {
                C5964j.m2147k("bannerAdapter");
                throw null;
            }
        }
        QiuKuiIndexAdapter gVar = this.f8519i0;
        gVar.f8760i = new AbstractC2229c() { // from class: tencent.ek.a
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                QiuKuiIndexFragment hVar = QiuKuiIndexFragment.this;
                int i2 = QiuKuiIndexFragment.f8517m0;
                C5964j.m2153e(hVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                CommonIndexSectionModel aVar2 = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar2 != null && !aVar2.f9905a) {
                    Object obj2 = aVar2.f9906b;
                    QiuKuiVideo qiuKuiVideo = obj2 instanceof QiuKuiVideo ? (QiuKuiVideo) obj2 : null;
                    if (qiuKuiVideo != null) {
                        EnumC4689a aVar3 = hVar.f8521k0;
                        if (aVar3 != null) {
                            Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(aVar3.type, qiuKuiVideo.getTitle(), qiuKuiVideo.getImg(), String.valueOf(qiuKuiVideo.getId()), "", hVar.f8520j0.get(Integer.valueOf(qiuKuiVideo.getId())));
                            String b = RandomKeywords.m9085b();
                            String valueOf = String.valueOf(qiuKuiVideo.getId());
                            String title = qiuKuiVideo.getTitle();
                            String img = qiuKuiVideo.getImg();
                            EnumC4689a aVar4 = hVar.f8521k0;
                            if (aVar4 != null) {
                                VideoDetailsActivityV2.m11432D(hVar.m946M0(), new Video(valueOf, title, img, "", aVar4.serviceName, b), Boolean.FALSE, videoTrackingModel);
                            } else {
                                C5964j.m2147k("currentPlatform");
                                throw null;
                            }
                        } else {
                            C5964j.m2147k("currentPlatform");
                            throw null;
                        }
                    }
                }
            }
        };
        gVar.f8761j = C1766f.f8515a;
        ((RecyclerView) m8879e1(R.id.recycler_view)).setBackgroundResource(R.color.qk_bg);
        ((RecyclerView) m8879e1(R.id.recycler_view)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m8879e1(R.id.recycler_view));
        ((RecyclerView) m8879e1(R.id.recycler_view)).setAdapter(this.f8519i0);
        ((SmartRefreshLayout) m8879e1(R.id.swipe_refresh_layout)).m11331l();
        m8878f1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f8518h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            EnumC4689a b = EnumC4689a.m4489b(bundle.getInt("key_activity_param_platform", EnumC4689a.CM.type));
            C5964j.m2154d(b, "of(getInt(AppConst.KEY_A…TFORM, Platform.CM.type))");
            this.f8521k0 = b;
        }
    }

    /* renamed from: e1 */
    public View m8879e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f8518h0;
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
    public final void m8878f1() {
        QiuKuiApi.C1104a aVar = QiuKuiApi.f6088a;
        Objects.requireNonNull(aVar);
        if (QiuKuiApi.C1104a.f6090b != null) {
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            QiuKuiApi iVar = QiuKuiApi.C1104a.f6090b;
            C5964j.m2155c(iVar);
            aVar2.mo1729c(iVar.m9664a().m3723h(C1764d.f8513a).m3723h(new AbstractC5961d() { // from class: tencent.ek.e
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    QiuKuiIndexFragment hVar = QiuKuiIndexFragment.this;
                    List<QiuKuiHomeCategoryModel> list = (List) obj;
                    int i = QiuKuiIndexFragment.f8517m0;
                    C5964j.m2153e(hVar, "this$0");
                    C5964j.m2153e(list, "homeCategoryModels");
                    ArrayList Z = outline.m3640Z(hVar.f8520j0);
                    for (QiuKuiHomeCategoryModel qiuKuiHomeCategoryModel : list) {
                        Z.add(new CommonIndexSectionModel(true, qiuKuiHomeCategoryModel));
                        for (QiuKuiVideo qiuKuiVideo : qiuKuiHomeCategoryModel.getList()) {
                            Z.add(new CommonIndexSectionModel(false, qiuKuiVideo));
                            hVar.f8520j0.put(Integer.valueOf(qiuKuiVideo.getId()), qiuKuiHomeCategoryModel.getName());
                        }
                    }
                    return Z;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ek.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    QiuKuiIndexFragment hVar = QiuKuiIndexFragment.this;
                    List list = (List) obj;
                    int i = QiuKuiIndexFragment.f8517m0;
                    C5964j.m2153e(hVar, "this$0");
                    C5964j.m2154d(list, "it");
                    ((SmartRefreshLayout) hVar.m8879e1(R.id.swipe_refresh_layout)).m11328r(500);
                    hVar.f8519i0.m8735r(list);
                }
            }, C6840a.f25597d, C6840a.f25595b, C6840a.f25596c));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f8518h0.clear();
    }
}
