package tencent.p135dk;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p071bk.QiuKuiApi;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* renamed from: tencent.dk.g */
/* loaded from: classes.dex */
public final class QiuKuiHotFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f7977o0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f7978k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public QiuKuiVideoAdapter f7979l0;

    /* renamed from: m0 */
    public int f7980m0;

    /* renamed from: n0 */
    public EnumC4689a f7981n0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f7978k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            EnumC4689a b = EnumC4689a.m4489b(bundle.getInt("key_activity_param_platform", EnumC4689a.CM.type));
            C5964j.m2154d(b, "of(getInt(AppConst.KEY_A…TFORM, Platform.CM.type))");
            this.f7981n0 = b;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f7978k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.qk_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.aq_toolbar);
        classicsHeader.m11347k(R.color.white);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.dk.f
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                QiuKuiHotFragment gVar = QiuKuiHotFragment.this;
                int i = QiuKuiHotFragment.f7977o0;
                C5964j.m2153e(gVar, "this$0");
                C5964j.m2153e(fVar, "it");
                gVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.aq_bg));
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
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f7980m0 = 0;
        m9037o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        QiuKuiVideoAdapter hVar = this.f7979l0;
        if (hVar != null) {
            return hVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(8.0f), false, 0, 0, 8);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f7978k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        QiuKuiVideoAdapter hVar = new QiuKuiVideoAdapter(this, R.layout.qk_video_item);
        this.f7979l0 = hVar;
        if (hVar != null) {
            hVar.m8741i().m9960i(true);
            QiuKuiVideoAdapter hVar2 = this.f7979l0;
            if (hVar2 != null) {
                LoadMoreModule i = hVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.dk.c
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        QiuKuiHotFragment gVar = QiuKuiHotFragment.this;
                        int i2 = QiuKuiHotFragment.f7977o0;
                        C5964j.m2153e(gVar, "this$0");
                        gVar.m9037o1();
                    }
                };
                i.m9960i(true);
                QiuKuiVideoAdapter hVar3 = this.f7979l0;
                if (hVar3 != null) {
                    hVar3.f8760i = new AbstractC2229c() { // from class: tencent.dk.b
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            QiuKuiHotFragment gVar = QiuKuiHotFragment.this;
                            int i3 = QiuKuiHotFragment.f7977o0;
                            C5964j.m2153e(gVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            QiuKuiVideo qiuKuiVideo = obj instanceof QiuKuiVideo ? (QiuKuiVideo) obj : null;
                            if (qiuKuiVideo != null) {
                                EnumC4689a aVar = gVar.f7981n0;
                                if (aVar != null) {
                                    Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(aVar.type, qiuKuiVideo.getTitle(), qiuKuiVideo.getImg(), String.valueOf(qiuKuiVideo.getId()), "", "推荐");
                                    String b = RandomKeywords.m9085b();
                                    String valueOf = String.valueOf(qiuKuiVideo.getId());
                                    String title = qiuKuiVideo.getTitle();
                                    String img = qiuKuiVideo.getImg();
                                    EnumC4689a aVar2 = gVar.f7981n0;
                                    if (aVar2 != null) {
                                        VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(valueOf, title, img, "", aVar2.serviceName, b), Boolean.FALSE, videoTrackingModel);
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
    public final void m9037o1() {
        Objects.requireNonNull(QiuKuiApi.f6088a);
        QiuKuiApi iVar = QiuKuiApi.C1104a.f6090b;
        if (iVar != null) {
            final int i = this.f7980m0 + 1;
            this.f9200e0.mo1729c(iVar.m9659f(i).m3723h(C1619a.f7970a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.dk.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    QiuKuiHotFragment gVar = QiuKuiHotFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = QiuKuiHotFragment.f7977o0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    QiuKuiVideoAdapter hVar = gVar.f7979l0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (true) {
                            boolean z = false;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((QiuKuiVideo) next).is_ad() == 0) {
                                z = true;
                            }
                            if (z) {
                                arrayList.add(next);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            QiuKuiVideoAdapter hVar2 = gVar.f7979l0;
                            if (hVar2 != null) {
                                LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        if (i2 == 1) {
                            QiuKuiVideoAdapter hVar3 = gVar.f7979l0;
                            if (hVar3 != null) {
                                hVar3.m8735r(arrayList);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            QiuKuiVideoAdapter hVar4 = gVar.f7979l0;
                            if (hVar4 != null) {
                                hVar4.m8747b(arrayList);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        gVar.f7980m0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.dk.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    QiuKuiHotFragment gVar = QiuKuiHotFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = QiuKuiHotFragment.f7977o0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    QiuKuiVideoAdapter hVar = gVar.f7979l0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        QiuKuiVideoAdapter hVar2 = gVar.f7979l0;
                        if (hVar2 != null) {
                            LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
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
