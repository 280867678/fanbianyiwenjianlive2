package tencent.p512pn;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.api.model.ADModel;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.xiangjiao.api.XJResponse;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJIndexVideoModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.youth.banner.Banner;
import java.util.ArrayList;
import java.util.Iterator;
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
import tencent.p388ln.XJApi;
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
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.pn.g */
/* loaded from: classes.dex */
public final class XJIndexFragment extends BaseNiDongDeFragment {

    /* renamed from: l0 */
    public static final /* synthetic */ int f17298l0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f17299h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final XJIndexAdapter f17300i0 = new XJIndexAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: j0 */
    public final Map<String, String> f17301j0 = new LinkedHashMap();

    /* renamed from: k0 */
    public ADBannerAdapter f17302k0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.xj_index_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((SmartRefreshLayout) m4898e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.pn.c
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                XJIndexFragment gVar = XJIndexFragment.this;
                int i = XJIndexFragment.f17298l0;
                C5964j.m2153e(gVar, "this$0");
                C5964j.m2153e(fVar, "it");
                gVar.m4897f1();
            }
        };
        int i = 2;
        this.f17302k0 = new ADBannerAdapter(this, null, 2);
        Banner banner = (Banner) m4898e1(R.id.adContainer);
        if (!(banner instanceof Banner)) {
            banner = null;
        }
        if (banner != null) {
            ADBannerAdapter dVar = this.f17302k0;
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
            ADBannerAdapter dVar2 = this.f17302k0;
            if (dVar2 != null) {
                dVar2.setDatas(arrayList);
            } else {
                C5964j.m2147k("bannerAdapter");
                throw null;
            }
        }
        XJIndexAdapter fVar = this.f17300i0;
        fVar.f8760i = new AbstractC2229c() { // from class: tencent.pn.e
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                XJIndexFragment gVar = XJIndexFragment.this;
                int i3 = XJIndexFragment.f17298l0;
                C5964j.m2153e(gVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                XJVideoModel xJVideoModel = null;
                CommonIndexSectionModel aVar2 = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar2 != null && !aVar2.f9905a) {
                    Object obj2 = aVar2.f9906b;
                    if (obj2 instanceof XJVideoModel) {
                        xJVideoModel = (XJVideoModel) obj2;
                    }
                    if (xJVideoModel != null) {
                        EnumC4689a aVar3 = EnumC4689a.XiangJiaoV2;
                        VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(XJUtil.m3475c(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", aVar3.serviceName, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar3.type, xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), XJUtil.m3475c(xJVideoModel), "", gVar.f17301j0.get(xJVideoModel.getPlay_url())));
                    }
                }
            }
        };
        fVar.f8761j = C4370d.f17295a;
        if (XJUtil.m3482D(m946M0())) {
            i = 3;
        }
        ((RecyclerView) m4898e1(R.id.recycler_view)).setLayoutManager(new GridLayoutManager(m946M0(), i));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m4898e1(R.id.recycler_view));
        ((RecyclerView) m4898e1(R.id.recycler_view)).setAdapter(this.f17300i0);
        ((SmartRefreshLayout) m4898e1(R.id.swipe_refresh_layout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 1.0f, true);
        m4897f1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f17299h0.clear();
    }

    /* renamed from: e1 */
    public View m4898e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f17299h0;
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
    public final void m4897f1() {
        XJApi.C3171a aVar = XJApi.f13512a;
        Objects.requireNonNull(aVar);
        if (XJApi.C3171a.f13514b != null) {
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            XJApi iVar = XJApi.C3171a.f13514b;
            C5964j.m2155c(iVar);
            aVar2.mo1729c(iVar.m7132a().m3723h(new AbstractC5961d() { // from class: tencent.pn.a
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    XJIndexFragment gVar = XJIndexFragment.this;
                    XJResponse response = (XJResponse) obj;
                    int i = XJIndexFragment.f17298l0;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2153e(response, "it");
                    gVar.f17301j0.clear();
                    XJIndexVideoModel xJIndexVideoModel = (XJIndexVideoModel) response.getData();
                    ArrayList arrayList = new ArrayList();
                    if (!xJIndexVideoModel.getDayrows().isEmpty()) {
                        List<XJVideoModel> dayrows = xJIndexVideoModel.getDayrows();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : dayrows) {
                            if (!XJUtil.m3483C((XJVideoModel) obj2)) {
                                arrayList2.add(obj2);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            Iterator b0 = outline.m3636b0(true, "香蕉头条", arrayList, arrayList2);
                            while (b0.hasNext()) {
                                XJVideoModel xJVideoModel = (XJVideoModel) b0.next();
                                outline.m3596v0(false, xJVideoModel, arrayList);
                                gVar.f17301j0.put(xJVideoModel.getPlay_url(), "香蕉头条");
                            }
                        }
                    }
                    if (!xJIndexVideoModel.getLatestrows().isEmpty()) {
                        List<XJVideoModel> latestrows = xJIndexVideoModel.getLatestrows();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : latestrows) {
                            if (!XJUtil.m3483C((XJVideoModel) obj3)) {
                                arrayList3.add(obj3);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            Iterator b02 = outline.m3636b0(true, "最新视频", arrayList, arrayList3);
                            while (b02.hasNext()) {
                                XJVideoModel xJVideoModel2 = (XJVideoModel) b02.next();
                                outline.m3596v0(false, xJVideoModel2, arrayList);
                                gVar.f17301j0.put(xJVideoModel2.getPlay_url(), "最新视频");
                            }
                        }
                    }
                    if (!xJIndexVideoModel.getLikerows().isEmpty()) {
                        List<XJVideoModel> likerows = xJIndexVideoModel.getLikerows();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj4 : likerows) {
                            if (!XJUtil.m3483C((XJVideoModel) obj4)) {
                                arrayList4.add(obj4);
                            }
                        }
                        if (!arrayList4.isEmpty()) {
                            Iterator b03 = outline.m3636b0(true, "猜你喜欢", arrayList, arrayList4);
                            while (b03.hasNext()) {
                                XJVideoModel xJVideoModel3 = (XJVideoModel) b03.next();
                                outline.m3596v0(false, xJVideoModel3, arrayList);
                                gVar.f17301j0.put(xJVideoModel3.getPlay_url(), "猜你喜欢");
                            }
                        }
                    }
                    if (!xJIndexVideoModel.getA_vodrows().isEmpty()) {
                        List<XJVideoModel> a_vodrows = xJIndexVideoModel.getA_vodrows();
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj5 : a_vodrows) {
                            if (!XJUtil.m3483C((XJVideoModel) obj5)) {
                                arrayList5.add(obj5);
                            }
                        }
                        if (!arrayList5.isEmpty()) {
                            Iterator b04 = outline.m3636b0(true, "偷拍自拍", arrayList, arrayList5);
                            while (b04.hasNext()) {
                                XJVideoModel xJVideoModel4 = (XJVideoModel) b04.next();
                                outline.m3596v0(false, xJVideoModel4, arrayList);
                                gVar.f17301j0.put(xJVideoModel4.getPlay_url(), "偷拍自拍");
                            }
                        }
                    }
                    if (!xJIndexVideoModel.getB_vodrows().isEmpty()) {
                        List<XJVideoModel> b_vodrows = xJIndexVideoModel.getB_vodrows();
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj6 : b_vodrows) {
                            if (!XJUtil.m3483C((XJVideoModel) obj6)) {
                                arrayList6.add(obj6);
                            }
                        }
                        if (!arrayList6.isEmpty()) {
                            Iterator b05 = outline.m3636b0(true, "成人动漫", arrayList, arrayList6);
                            while (b05.hasNext()) {
                                XJVideoModel xJVideoModel5 = (XJVideoModel) b05.next();
                                outline.m3596v0(false, xJVideoModel5, arrayList);
                                gVar.f17301j0.put(xJVideoModel5.getPlay_url(), "成人动漫");
                            }
                        }
                    }
                    if (!xJIndexVideoModel.getC_vodrows().isEmpty()) {
                        List<XJVideoModel> c_vodrows = xJIndexVideoModel.getC_vodrows();
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj7 : c_vodrows) {
                            if (!XJUtil.m3483C((XJVideoModel) obj7)) {
                                arrayList7.add(obj7);
                            }
                        }
                        if (!arrayList7.isEmpty()) {
                            Iterator b06 = outline.m3636b0(true, "经典伦理", arrayList, arrayList7);
                            while (b06.hasNext()) {
                                XJVideoModel xJVideoModel6 = (XJVideoModel) b06.next();
                                outline.m3596v0(false, xJVideoModel6, arrayList);
                                gVar.f17301j0.put(xJVideoModel6.getPlay_url(), "经典伦理");
                            }
                        }
                    }
                    if (!xJIndexVideoModel.getD_vodrows().isEmpty()) {
                        List<XJVideoModel> d_vodrows = xJIndexVideoModel.getD_vodrows();
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj8 : d_vodrows) {
                            if (!XJUtil.m3483C((XJVideoModel) obj8)) {
                                arrayList8.add(obj8);
                            }
                        }
                        if (!arrayList8.isEmpty()) {
                            Iterator b07 = outline.m3636b0(true, "中文字幕", arrayList, arrayList8);
                            while (b07.hasNext()) {
                                XJVideoModel xJVideoModel7 = (XJVideoModel) b07.next();
                                outline.m3596v0(false, xJVideoModel7, arrayList);
                                gVar.f17301j0.put(xJVideoModel7.getPlay_url(), "中文字幕");
                            }
                        }
                    }
                    if (!xJIndexVideoModel.getTagvodrows().isEmpty()) {
                        List<XJVideoModel> tagvodrows = xJIndexVideoModel.getTagvodrows();
                        ArrayList arrayList9 = new ArrayList();
                        for (Object obj9 : tagvodrows) {
                            if (!XJUtil.m3483C((XJVideoModel) obj9)) {
                                arrayList9.add(obj9);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            Iterator b08 = outline.m3636b0(true, "不雅视频", arrayList, arrayList9);
                            while (b08.hasNext()) {
                                XJVideoModel xJVideoModel8 = (XJVideoModel) b08.next();
                                outline.m3596v0(false, xJVideoModel8, arrayList);
                                gVar.f17301j0.put(xJVideoModel8.getPlay_url(), "不雅视频");
                            }
                        }
                    }
                    if (!xJIndexVideoModel.getHotrows().isEmpty()) {
                        List<XJVideoModel> hotrows = xJIndexVideoModel.getHotrows();
                        ArrayList arrayList10 = new ArrayList();
                        for (Object obj10 : hotrows) {
                            if (!XJUtil.m3483C((XJVideoModel) obj10)) {
                                arrayList10.add(obj10);
                            }
                        }
                        if (!arrayList10.isEmpty()) {
                            Iterator b09 = outline.m3636b0(true, "热门视频", arrayList, arrayList10);
                            while (b09.hasNext()) {
                                XJVideoModel xJVideoModel9 = (XJVideoModel) b09.next();
                                outline.m3596v0(false, xJVideoModel9, arrayList);
                                gVar.f17301j0.put(xJVideoModel9.getPlay_url(), "热门视频");
                            }
                        }
                    }
                    return arrayList;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.pn.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XJIndexFragment gVar = XJIndexFragment.this;
                    List list = (List) obj;
                    int i = XJIndexFragment.f17298l0;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2154d(list, "it");
                    ((SmartRefreshLayout) gVar.m4898e1(R.id.swipe_refresh_layout)).m11328r(500);
                    gVar.f17300i0.m8735r(list);
                }
            }, C6840a.f25597d, C6840a.f25595b, C6840a.f25596c));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f17299h0.clear();
    }
}
