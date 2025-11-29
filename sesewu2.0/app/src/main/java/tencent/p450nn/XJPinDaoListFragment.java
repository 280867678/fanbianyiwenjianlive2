package tencent.p450nn;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.xiangjiao.api.XJResponse;
import com.qq.ssw.v2.nidongde.xiangjiao.collection.XJPinDaoContentActivity;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJFenLeiListModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJFenLeiModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.pro.UContent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSectionAverageGapItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p388ln.XJApi;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.nn.o */
/* loaded from: classes.dex */
public final class XJPinDaoListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f14976o0 = 0;

    /* renamed from: l0 */
    public XJPinDaoListAdapter f14978l0;

    /* renamed from: m0 */
    public int f14979m0;

    /* renamed from: k0 */
    public Map<Integer, View> f14977k0 = new LinkedHashMap();

    /* renamed from: n0 */
    public final Map<String, String> f14980n0 = new LinkedHashMap();

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f14977k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14977k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.xj_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.xj_toolbar);
        smartRefreshLayout.m11341A(classicsHeader);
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
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 1.0f, true);
        }
        this.f14979m0 = 0;
        m6717o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        XJPinDaoListAdapter nVar = this.f14978l0;
        if (nVar != null) {
            return nVar;
        }
        C5964j.m2147k("adapter");
        throw null;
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
        this.f14977k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        XJPinDaoListAdapter nVar = new XJPinDaoListAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
        this.f14978l0 = nVar;
        if (nVar != null) {
            nVar.m8741i().m9960i(true);
            XJPinDaoListAdapter nVar2 = this.f14978l0;
            if (nVar2 != null) {
                LoadMoreModule i = nVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.nn.l
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        XJPinDaoListFragment oVar = XJPinDaoListFragment.this;
                        int i2 = XJPinDaoListFragment.f14976o0;
                        C5964j.m2153e(oVar, "this$0");
                        oVar.m6717o1();
                    }
                };
                i.m9960i(true);
                XJPinDaoListAdapter nVar3 = this.f14978l0;
                if (nVar3 != null) {
                    nVar3.f8760i = new AbstractC2229c() { // from class: tencent.nn.g
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            XJPinDaoListFragment oVar = XJPinDaoListFragment.this;
                            int i3 = XJPinDaoListFragment.f14976o0;
                            C5964j.m2153e(oVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            XJVideoModel xJVideoModel = null;
                            CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                            if (aVar != null && !aVar.f9905a) {
                                Object obj2 = aVar.f9906b;
                                if (obj2 instanceof XJVideoModel) {
                                    xJVideoModel = (XJVideoModel) obj2;
                                }
                                if (xJVideoModel != null) {
                                    EnumC4689a aVar2 = EnumC4689a.XiangJiaoV2;
                                    VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(XJUtil.m3475c(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", aVar2.serviceName, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar2.type, xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), XJUtil.m3475c(xJVideoModel), "", oVar.f14980n0.get(xJVideoModel.getPlay_url())));
                                }
                            }
                        }
                    };
                    if (nVar3 != null) {
                        nVar3.f8761j = new OnItemChildClickListener() { // from class: tencent.nn.j
                            @Override // tencent.p244h3.OnItemChildClickListener
                            /* renamed from: a */
                            public final void mo89a(BaseQuickAdapter bVar, View view, int i2) {
                                XJPinDaoListFragment oVar = XJPinDaoListFragment.this;
                                int i3 = XJPinDaoListFragment.f14976o0;
                                C5964j.m2153e(oVar, "this$0");
                                C5964j.m2153e(bVar, "adapter");
                                C5964j.m2153e(view, "view");
                                Object obj = bVar.f8752a.get(i2);
                                XJFenLeiModel xJFenLeiModel = null;
                                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                                if (aVar != null && aVar.f9905a) {
                                    Object obj2 = aVar.f9906b;
                                    if (obj2 instanceof XJFenLeiModel) {
                                        xJFenLeiModel = (XJFenLeiModel) obj2;
                                    }
                                    if (xJFenLeiModel != null) {
                                        Context M0 = oVar.m946M0();
                                        C5964j.m2154d(M0, "requireContext()");
                                        String spid = xJFenLeiModel.getSpid();
                                        C5964j.m2153e(M0, UContent.f3484Q);
                                        C5964j.m2153e(spid, "spid");
                                        Intent intent = new Intent(M0, XJPinDaoContentActivity.class);
                                        intent.putExtra("XJ_PIN_DAO_ID_KEY", spid);
                                        oVar.m926W0(intent);
                                    }
                                }
                            }
                        };
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                } else {
                    C5964j.m2147k("adapter");
                    throw null;
                }
            } else {
                C5964j.m2147k("adapter");
                throw null;
            }
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    /* renamed from: o1 */
    public final void m6717o1() {
        Objects.requireNonNull(XJApi.f13512a);
        XJApi iVar = XJApi.C3171a.f13514b;
        if (iVar != null) {
            final int i = this.f14979m0 + 1;
            this.f9200e0.mo1729c(iVar.m7125h(String.valueOf(i)).m3723h(new AbstractC5961d() { // from class: tencent.nn.i
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    XJPinDaoListFragment oVar = XJPinDaoListFragment.this;
                    XJResponse response = (XJResponse) obj;
                    int i2 = XJPinDaoListFragment.f14976o0;
                    C5964j.m2153e(oVar, "this$0");
                    C5964j.m2153e(response, "it");
                    ArrayList Z = outline.m3640Z(oVar.f14980n0);
                    for (XJFenLeiModel xJFenLeiModel : ((XJFenLeiListModel) response.getData()).getRows()) {
                        List<XJVideoModel> vodrows = xJFenLeiModel.getVodrows();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : vodrows) {
                            if (true ^ XJUtil.m3483C((XJVideoModel) obj2)) {
                                arrayList.add(obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            Z.add(new CommonIndexSectionModel(true, xJFenLeiModel));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                XJVideoModel xJVideoModel = (XJVideoModel) it.next();
                                outline.m3596v0(false, xJVideoModel, Z);
                                oVar.f14980n0.put(xJVideoModel.getPlay_url(), xJFenLeiModel.getSpname());
                            }
                        }
                    }
                    return Z;
                }
            }).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.nn.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XJPinDaoListFragment oVar = XJPinDaoListFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = XJPinDaoListFragment.f14976o0;
                    C5964j.m2153e(oVar, "this$0");
                    ((SmartRefreshLayout) oVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XJPinDaoListAdapter nVar = oVar.f14978l0;
                    if (nVar != null) {
                        nVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (i2 == 1) {
                            XJPinDaoListAdapter nVar2 = oVar.f14978l0;
                            if (nVar2 != null) {
                                nVar2.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            XJPinDaoListAdapter nVar3 = oVar.f14978l0;
                            if (nVar3 != null) {
                                nVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        oVar.f14979m0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.nn.k
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XJPinDaoListFragment oVar = XJPinDaoListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = XJPinDaoListFragment.f14976o0;
                    C5964j.m2153e(oVar, "this$0");
                    ((SmartRefreshLayout) oVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XJPinDaoListAdapter nVar = oVar.f14978l0;
                    if (nVar != null) {
                        nVar.m8741i().m9963f();
                        XJPinDaoListAdapter nVar2 = oVar.f14978l0;
                        if (nVar2 != null) {
                            LoadMoreModule.m9962g(nVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
