package tencent.p450nn;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJPinDaoContentModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p362ks.Schedulers;
import tencent.p388ln.XJApi;
import tencent.p419mn.XJCategoryListAdapter;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.nn.m */
/* loaded from: classes.dex */
public final class XJPinDaoContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f14971o0 = 0;

    /* renamed from: l0 */
    public Map<Integer, View> f14972l0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f14973m0 = "";

    /* renamed from: n0 */
    public XJCategoryListAdapter f14974n0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.xj_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.xj_toolbar));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f14972l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            String string = bundle.getString("XJ_PIN_DAO_ID_KEY", "");
            C5964j.m2154d(string, "getString(XJ_PIN_DAO_ID_KEY, \"\")");
            this.f14973m0 = string;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14972l0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.xj_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.xj_toolbar);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.nn.a
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                XJPinDaoContentFragment mVar = XJPinDaoContentFragment.this;
                int i = XJPinDaoContentFragment.f14971o0;
                C5964j.m2153e(mVar, "this$0");
                C5964j.m2153e(fVar, "it");
                mVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.xj_bg));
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
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 2.0f, true);
        }
        Objects.requireNonNull(XJApi.f13512a);
        XJApi iVar = XJApi.C3171a.f13514b;
        if (iVar != null) {
            this.f9200e0.mo1729c(iVar.m7130c(this.f14973m0).m3723h(C3524b.f14959a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.nn.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XJPinDaoContentFragment mVar = XJPinDaoContentFragment.this;
                    XJPinDaoContentModel xJPinDaoContentModel = (XJPinDaoContentModel) obj;
                    int i = XJPinDaoContentFragment.f14971o0;
                    C5964j.m2153e(mVar, "this$0");
                    ((SmartRefreshLayout) mVar.mo59e1(R.id.refreshLayout)).m11329q();
                    C5964j.m2154d(xJPinDaoContentModel, "it");
                    ((TextView) mVar.mo59e1(R.id.nav_title)).setText(xJPinDaoContentModel.getRow().getSpname());
                    XJCategoryListAdapter hVar = mVar.f14974n0;
                    if (hVar != null) {
                        List<XJVideoModel> vodrows = xJPinDaoContentModel.getVodrows();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : vodrows) {
                            if (!XJUtil.m3483C((XJVideoModel) obj2)) {
                                arrayList.add(obj2);
                            }
                        }
                        hVar.m8735r(arrayList);
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.nn.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XJPinDaoContentFragment mVar = XJPinDaoContentFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = XJPinDaoContentFragment.f14971o0;
                    C5964j.m2153e(mVar, "this$0");
                    ((SmartRefreshLayout) mVar.mo59e1(R.id.refreshLayout)).m11329q();
                    AnimatorSetCompat.m2317s0("无更多更数据");
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        XJCategoryListAdapter hVar = this.f14974n0;
        if (hVar != null) {
            return hVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f14972l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        XJCategoryListAdapter hVar = new XJCategoryListAdapter(this, R.layout.xj_video_item);
        this.f14974n0 = hVar;
        if (hVar != null) {
            hVar.m8741i().m9960i(false);
            XJCategoryListAdapter hVar2 = this.f14974n0;
            if (hVar2 != null) {
                hVar2.f8760i = new AbstractC2229c() { // from class: tencent.nn.c
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                        XJPinDaoContentFragment mVar = XJPinDaoContentFragment.this;
                        int i2 = XJPinDaoContentFragment.f14971o0;
                        C5964j.m2153e(mVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i);
                        XJVideoModel xJVideoModel = obj instanceof XJVideoModel ? (XJVideoModel) obj : null;
                        if (xJVideoModel != null) {
                            EnumC4689a aVar = EnumC4689a.XiangJiaoV2;
                            VideoDetailsActivityV2.m11432D(mVar.m946M0(), new Video(XJUtil.m3475c(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", aVar.serviceName, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), XJUtil.m3475c(xJVideoModel), "", xJVideoModel.getTitle()));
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
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: o1 */
    public void mo92o1() {
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.nn.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XJPinDaoContentFragment mVar = XJPinDaoContentFragment.this;
                int i = XJPinDaoContentFragment.f14971o0;
                C5964j.m2153e(mVar, "this$0");
                mVar.m950K0().finish();
            }
        });
    }
}
