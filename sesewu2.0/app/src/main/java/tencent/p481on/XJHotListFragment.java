package tencent.p481on;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1552r0;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p388ln.XJApi;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.on.h */
/* loaded from: classes.dex */
public final class XJHotListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f16515o0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f16516k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public XJHotListAdapter f16517l0;

    /* renamed from: m0 */
    public int f16518m0;

    /* renamed from: n0 */
    public int f16519n0;

    /* renamed from: p1 */
    public static final XJHotListFragment m5302p1(int i) {
        XJHotListFragment hVar = new XJHotListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_xj_hot_type", i);
        hVar.m936R0(bundle);
        return hVar;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f16516k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f16519n0 = m948L0().getInt("key_xj_hot_type");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f16516k0;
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
        smartRefreshLayout.m11341A(new ClassicsHeader(m946M0()));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        if (XJUtil.m3482D(m946M0())) {
            return new GridLayoutManager(m946M0(), 2);
        }
        return new LinearLayoutManager(m946M0());
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 1.0f, true);
        }
        this.f16518m0 = 0;
        m5303o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        XJHotListAdapter gVar = this.f16517l0;
        if (gVar != null) {
            return gVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        if (XJUtil.m3482D(m946M0())) {
            return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8);
        }
        return null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f16516k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        XJHotListAdapter gVar = new XJHotListAdapter(this, R.layout.xj_video_item);
        this.f16517l0 = gVar;
        if (gVar != null) {
            gVar.m8741i().m9960i(true);
            XJHotListAdapter gVar2 = this.f16517l0;
            if (gVar2 != null) {
                LoadMoreModule i = gVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.on.c
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        XJHotListFragment hVar = XJHotListFragment.this;
                        int i2 = XJHotListFragment.f16515o0;
                        C5964j.m2153e(hVar, "this$0");
                        hVar.m5303o1();
                    }
                };
                i.m9960i(true);
                XJHotListAdapter gVar3 = this.f16517l0;
                if (gVar3 != null) {
                    gVar3.f8760i = new AbstractC2229c() { // from class: tencent.on.b
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            XJHotListFragment hVar = XJHotListFragment.this;
                            int i3 = XJHotListFragment.f16515o0;
                            C5964j.m2153e(hVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            XJVideoModel xJVideoModel = obj instanceof XJVideoModel ? (XJVideoModel) obj : null;
                            if (xJVideoModel != null) {
                                EnumC4689a aVar = EnumC4689a.XiangJiaoV2;
                                int i4 = aVar.type;
                                String title = xJVideoModel.getTitle();
                                String coverpic = xJVideoModel.getCoverpic();
                                String c = XJUtil.m3475c(xJVideoModel);
                                int i5 = hVar.f16519n0;
                                VideoDetailsActivityV2.m11432D(hVar.m946M0(), new Video(XJUtil.m3475c(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", aVar.serviceName, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(i4, title, coverpic, c, "", i5 != 0 ? i5 != 1 ? "最新" : "热点" : "推荐"));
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
    }

    /* renamed from: o1 */
    public final void m5303o1() {
        XJApi.C3171a aVar = XJApi.f13512a;
        Objects.requireNonNull(aVar);
        if (XJApi.C3171a.f13514b != null) {
            final int i = this.f16518m0 + 1;
            int i2 = this.f16519n0;
            String str = ((Object) C1552r0.f7703b) + "/vod/" + (i2 != 0 ? i2 != 1 ? "latest" : "hot" : "recommend") + "-0-0-0-0-0-0-0-0-0-" + i + "?timestamp=" + System.currentTimeMillis();
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            XJApi iVar = XJApi.C3171a.f13514b;
            C5964j.m2155c(iVar);
            aVar2.mo1729c(iVar.m7129d(str).m3723h(C4190d.f16510a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.on.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XJHotListFragment hVar = XJHotListFragment.this;
                    int i3 = i;
                    List list = (List) obj;
                    int i4 = XJHotListFragment.f16515o0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XJHotListAdapter gVar = hVar.f16517l0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (i3 == 1) {
                            XJHotListAdapter gVar2 = hVar.f16517l0;
                            if (gVar2 != null) {
                                gVar2.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            XJHotListAdapter gVar3 = hVar.f16517l0;
                            if (gVar3 != null) {
                                gVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        hVar.f16518m0 = i3;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.on.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XJHotListFragment hVar = XJHotListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i3 = XJHotListFragment.f16515o0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XJHotListAdapter gVar = hVar.f16517l0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        XJHotListAdapter gVar2 = hVar.f16517l0;
                        if (gVar2 != null) {
                            LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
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
