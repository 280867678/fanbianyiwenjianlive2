package tencent.p265ho;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuVideo;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1558u0;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment;
import tencent.p203fo.XiaoZhuApi;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.ho.i */
/* loaded from: classes.dex */
public final class XiaoZhuCollectionContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f10391q0 = 0;

    /* renamed from: m0 */
    public XiaoZhuCollectionContentListAdapter f10393m0;

    /* renamed from: n0 */
    public int f10394n0;

    /* renamed from: o0 */
    public int f10395o0;

    /* renamed from: l0 */
    public Map<Integer, View> f10392l0 = new LinkedHashMap();

    /* renamed from: p0 */
    public String f10396p0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f10392l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f10394n0 = Integer.parseInt(string);
        String string2 = m948L0().getString("key_toolbar_title");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getString(KEY_TOOLBAR_TITLE)!!");
        this.f10396p0 = string2;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10392l0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.xz_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.xz_bg));
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.xz_toolbar);
        classicsHeader.m11347k(R.color.white);
        smartRefreshLayout.m11341A(classicsHeader);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 2.0f, true);
        }
        this.f10395o0 = 0;
        m8240p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        XiaoZhuCollectionContentListAdapter jVar = this.f10393m0;
        if (jVar != null) {
            return jVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(8.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f10392l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        XiaoZhuCollectionContentListAdapter jVar = new XiaoZhuCollectionContentListAdapter(this, R.layout.xz_collection_cotent_item);
        this.f10393m0 = jVar;
        if (jVar != null) {
            jVar.m8741i().m9960i(true);
            XiaoZhuCollectionContentListAdapter jVar2 = this.f10393m0;
            if (jVar2 != null) {
                LoadMoreModule i = jVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.ho.a
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        XiaoZhuCollectionContentFragment iVar = XiaoZhuCollectionContentFragment.this;
                        int i2 = XiaoZhuCollectionContentFragment.f10391q0;
                        C5964j.m2153e(iVar, "this$0");
                        iVar.m8240p1();
                    }
                };
                i.m9960i(true);
                XiaoZhuCollectionContentListAdapter jVar3 = this.f10393m0;
                if (jVar3 != null) {
                    jVar3.f8760i = new AbstractC2229c() { // from class: tencent.ho.e
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            XiaoZhuCollectionContentFragment iVar = XiaoZhuCollectionContentFragment.this;
                            int i3 = XiaoZhuCollectionContentFragment.f10391q0;
                            C5964j.m2153e(iVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            XiaoZhuVideo xiaoZhuVideo = obj instanceof XiaoZhuVideo ? (XiaoZhuVideo) obj : null;
                            if (xiaoZhuVideo != null) {
                                EnumC4689a aVar = EnumC4689a.XIAO_ZHU_SHI_PIN;
                                VideoDetailsActivityV2.m11432D(iVar.m946M0(), new Video(String.valueOf(xiaoZhuVideo.getId()), xiaoZhuVideo.getTitle(), xiaoZhuVideo.getImgUrl_3_4(), C5964j.m2149i(C1558u0.f7741c, xiaoZhuVideo.getUploadedPath()), aVar.serviceName, RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, xiaoZhuVideo.getTitle(), xiaoZhuVideo.getImgUrl_3_4(), String.valueOf(xiaoZhuVideo.getId()), C5964j.m2149i(C1558u0.f7741c, xiaoZhuVideo.getUploadedPath()), iVar.f10396p0));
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: o1 */
    public void mo92o1() {
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.xz_toolbar));
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f10396p0);
        ((TextView) mo59e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.white));
        ((ImageView) mo59e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ho.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiaoZhuCollectionContentFragment iVar = XiaoZhuCollectionContentFragment.this;
                int i = XiaoZhuCollectionContentFragment.f10391q0;
                C5964j.m2153e(iVar, "this$0");
                iVar.m950K0().finish();
            }
        });
    }

    /* renamed from: p1 */
    public final void m8240p1() {
        XiaoZhuApi.C2034a aVar = XiaoZhuApi.f9366a;
        Objects.requireNonNull(aVar);
        if (XiaoZhuApi.C2034a.f9368b != null) {
            final int i = this.f10395o0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            XiaoZhuApi eVar = XiaoZhuApi.C2034a.f9368b;
            C5964j.m2155c(eVar);
            aVar2.mo1729c(eVar.m8542e(this.f10394n0, (i - 1) * 10, (i * 10) - 1, "valid", "latest").m3723h(C2335f.f10388a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ho.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XiaoZhuCollectionContentFragment iVar = XiaoZhuCollectionContentFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = XiaoZhuCollectionContentFragment.f10391q0;
                    C5964j.m2153e(iVar, "this$0");
                    ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XiaoZhuCollectionContentListAdapter jVar = iVar.f10393m0;
                    if (jVar != null) {
                        jVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            XiaoZhuCollectionContentListAdapter jVar2 = iVar.f10393m0;
                            if (jVar2 != null) {
                                LoadMoreModule.m9962g(jVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i2 == 1) {
                                XiaoZhuCollectionContentListAdapter jVar3 = iVar.f10393m0;
                                if (jVar3 != null) {
                                    jVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                XiaoZhuCollectionContentListAdapter jVar4 = iVar.f10393m0;
                                if (jVar4 != null) {
                                    jVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            iVar.f10395o0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.ho.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XiaoZhuCollectionContentFragment iVar = XiaoZhuCollectionContentFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = XiaoZhuCollectionContentFragment.f10391q0;
                    C5964j.m2153e(iVar, "this$0");
                    ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XiaoZhuCollectionContentListAdapter jVar = iVar.f10393m0;
                    if (jVar != null) {
                        jVar.m8741i().m9963f();
                        XiaoZhuCollectionContentListAdapter jVar2 = iVar.f10393m0;
                        if (jVar2 != null) {
                            LoadMoreModule.m9962g(jVar2.m8741i(), false, 1, null);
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
