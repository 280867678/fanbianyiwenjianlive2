package tencent.p638tp;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDCategoryVideosRequest;
import com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDVideosRequest;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDVideo;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p483op.ZYDApi;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.tp.j */
/* loaded from: classes.dex */
public final class ZYDVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f20871o0 = 0;

    /* renamed from: l0 */
    public int f20873l0;

    /* renamed from: n0 */
    public ZYDVideosAdapter f20875n0;

    /* renamed from: k0 */
    public Map<Integer, View> f20872k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f20874m0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.common_fragment_video_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20872k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("LT_VIDEOS_PATH_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f20874m0 = string;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20872k0;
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
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m946M0());
        materialHeader.m11342j(R.color.zyd_text_selected_color);
        smartRefreshLayout.m11341A(materialHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.zyd_text_selected_color));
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
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f20873l0 = 0;
        m3290o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        ZYDVideosAdapter iVar = this.f20875n0;
        if (iVar != null) {
            return iVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(8.0f), false, 0, 0, 14);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20872k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f20875n0 = new ZYDVideosAdapter(this, R.layout.lt_gc_video_item);
        if (!C5964j.m2157a(this.f20874m0, "%E6%8E%A8%E8%8D%90")) {
            ZYDVideosAdapter iVar = this.f20875n0;
            if (iVar != null) {
                LoadMoreModule i = iVar.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.tp.f
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        ZYDVideosFragment jVar = ZYDVideosFragment.this;
                        int i2 = ZYDVideosFragment.f20871o0;
                        C5964j.m2153e(jVar, "this$0");
                        jVar.m3290o1();
                    }
                };
                i.m9960i(true);
            } else {
                C5964j.m2147k("adapter");
                throw null;
            }
        }
        ZYDVideosAdapter iVar2 = this.f20875n0;
        if (iVar2 != null) {
            iVar2.f8760i = new AbstractC2229c() { // from class: tencent.tp.b
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                    ZYDVideosFragment jVar = ZYDVideosFragment.this;
                    int i3 = ZYDVideosFragment.f20871o0;
                    C5964j.m2153e(jVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    ZYDVideo zYDVideo = obj instanceof ZYDVideo ? (ZYDVideo) obj : null;
                    if (zYDVideo != null) {
                        EnumC4689a aVar = EnumC4689a.ZYD;
                        VideoDetailsActivityV2.m11432D(jVar.m946M0(), new Video(String.valueOf(zYDVideo.getId()), zYDVideo.getTitle(), zYDVideo.getThumb(), "", aVar.serviceName, String.valueOf(zYDVideo.getId())), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, zYDVideo.getTitle(), zYDVideo.getThumb(), String.valueOf(zYDVideo.getId()), zYDVideo.getPath(), RandomKeywords.m9086a(jVar.f20874m0)));
                    }
                }
            };
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m3290o1() {
        Single kVar;
        ZYDApi.C4205a aVar = ZYDApi.f16538a;
        Objects.requireNonNull(aVar);
        if (ZYDApi.C4205a.f16540b != null) {
            final int i = this.f20873l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            String str = this.f20874m0;
            int hashCode = str.hashCode();
            if (hashCode == -1495298863) {
                if (str.equals("%E6%8E%92%E8%A1%8C")) {
                    Objects.requireNonNull(aVar);
                    ZYDApi aVar3 = ZYDApi.C4205a.f16540b;
                    C5964j.m2155c(aVar3);
                    kVar = aVar3.m5291h(new ZYDVideosRequest(String.valueOf(i), null, 2, null)).m3712c(C5530c.f20863a);
                    C5964j.m2154d(kVar, "{\n                ZYDApi…          }\n            }");
                    aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.tp.d
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ZYDVideosFragment jVar = ZYDVideosFragment.this;
                            int i2 = i;
                            List list = (List) obj;
                            int i3 = ZYDVideosFragment.f20871o0;
                            C5964j.m2153e(jVar, "this$0");
                            ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                            ZYDVideosAdapter iVar = jVar.f20875n0;
                            if (iVar != null) {
                                iVar.m8741i().m9963f();
                                C5964j.m2154d(list, "it");
                                if (list.isEmpty()) {
                                    ZYDVideosAdapter iVar2 = jVar.f20875n0;
                                    if (iVar2 != null) {
                                        LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                }
                                if (i2 == 1) {
                                    ZYDVideosAdapter iVar3 = jVar.f20875n0;
                                    if (iVar3 != null) {
                                        iVar3.m8735r(list);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                } else {
                                    ZYDVideosAdapter iVar4 = jVar.f20875n0;
                                    if (iVar4 != null) {
                                        iVar4.m8747b(list);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                }
                                jVar.f20873l0 = i2;
                                return;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }, new AbstractC5960c() { // from class: tencent.tp.e
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ZYDVideosFragment jVar = ZYDVideosFragment.this;
                            Throwable th = (Throwable) obj;
                            int i2 = ZYDVideosFragment.f20871o0;
                            C5964j.m2153e(jVar, "this$0");
                            ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                            ZYDVideosAdapter iVar = jVar.f20875n0;
                            if (iVar != null) {
                                iVar.m8741i().m9963f();
                                ZYDVideosAdapter iVar2 = jVar.f20875n0;
                                if (iVar2 != null) {
                                    LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                    AnimatorSetCompat.m2317s0("无更多更数据");
                                    return;
                                }
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }));
                }
                Objects.requireNonNull(aVar);
                ZYDApi aVar4 = ZYDApi.C4205a.f16540b;
                C5964j.m2155c(aVar4);
                kVar = aVar4.m5292g(new ZYDCategoryVideosRequest(this.f20874m0, String.valueOf(i), null, 4, null)).m3712c(C5534g.f20868a);
                C5964j.m2154d(kVar, "{\n                ZYDApi…         }\n\n            }");
                aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.tp.d
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ZYDVideosFragment jVar = ZYDVideosFragment.this;
                        int i2 = i;
                        List list = (List) obj;
                        int i3 = ZYDVideosFragment.f20871o0;
                        C5964j.m2153e(jVar, "this$0");
                        ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ZYDVideosAdapter iVar = jVar.f20875n0;
                        if (iVar != null) {
                            iVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                ZYDVideosAdapter iVar2 = jVar.f20875n0;
                                if (iVar2 != null) {
                                    LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            if (i2 == 1) {
                                ZYDVideosAdapter iVar3 = jVar.f20875n0;
                                if (iVar3 != null) {
                                    iVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                ZYDVideosAdapter iVar4 = jVar.f20875n0;
                                if (iVar4 != null) {
                                    iVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            jVar.f20873l0 = i2;
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }, new AbstractC5960c() { // from class: tencent.tp.e
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ZYDVideosFragment jVar = ZYDVideosFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = ZYDVideosFragment.f20871o0;
                        C5964j.m2153e(jVar, "this$0");
                        ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ZYDVideosAdapter iVar = jVar.f20875n0;
                        if (iVar != null) {
                            iVar.m8741i().m9963f();
                            ZYDVideosAdapter iVar2 = jVar.f20875n0;
                            if (iVar2 != null) {
                                LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                AnimatorSetCompat.m2317s0("无更多更数据");
                                return;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }));
            } else if (hashCode != -1006319389) {
                if (hashCode == 122132771 && str.equals("%E6%8E%A8%E8%8D%90")) {
                    Objects.requireNonNull(aVar);
                    ZYDApi aVar5 = ZYDApi.C4205a.f16540b;
                    C5964j.m2155c(aVar5);
                    kVar = aVar5.m5295d().m3712c(C5528a.f20861a);
                    C5964j.m2154d(kVar, "{\n                ZYDApi…          }\n            }");
                    aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.tp.d
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ZYDVideosFragment jVar = ZYDVideosFragment.this;
                            int i2 = i;
                            List list = (List) obj;
                            int i3 = ZYDVideosFragment.f20871o0;
                            C5964j.m2153e(jVar, "this$0");
                            ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                            ZYDVideosAdapter iVar = jVar.f20875n0;
                            if (iVar != null) {
                                iVar.m8741i().m9963f();
                                C5964j.m2154d(list, "it");
                                if (list.isEmpty()) {
                                    ZYDVideosAdapter iVar2 = jVar.f20875n0;
                                    if (iVar2 != null) {
                                        LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                }
                                if (i2 == 1) {
                                    ZYDVideosAdapter iVar3 = jVar.f20875n0;
                                    if (iVar3 != null) {
                                        iVar3.m8735r(list);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                } else {
                                    ZYDVideosAdapter iVar4 = jVar.f20875n0;
                                    if (iVar4 != null) {
                                        iVar4.m8747b(list);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                }
                                jVar.f20873l0 = i2;
                                return;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }, new AbstractC5960c() { // from class: tencent.tp.e
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ZYDVideosFragment jVar = ZYDVideosFragment.this;
                            Throwable th = (Throwable) obj;
                            int i2 = ZYDVideosFragment.f20871o0;
                            C5964j.m2153e(jVar, "this$0");
                            ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                            ZYDVideosAdapter iVar = jVar.f20875n0;
                            if (iVar != null) {
                                iVar.m8741i().m9963f();
                                ZYDVideosAdapter iVar2 = jVar.f20875n0;
                                if (iVar2 != null) {
                                    LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                    AnimatorSetCompat.m2317s0("无更多更数据");
                                    return;
                                }
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }));
                }
                Objects.requireNonNull(aVar);
                ZYDApi aVar42 = ZYDApi.C4205a.f16540b;
                C5964j.m2155c(aVar42);
                kVar = aVar42.m5292g(new ZYDCategoryVideosRequest(this.f20874m0, String.valueOf(i), null, 4, null)).m3712c(C5534g.f20868a);
                C5964j.m2154d(kVar, "{\n                ZYDApi…         }\n\n            }");
                aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.tp.d
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ZYDVideosFragment jVar = ZYDVideosFragment.this;
                        int i2 = i;
                        List list = (List) obj;
                        int i3 = ZYDVideosFragment.f20871o0;
                        C5964j.m2153e(jVar, "this$0");
                        ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ZYDVideosAdapter iVar = jVar.f20875n0;
                        if (iVar != null) {
                            iVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                ZYDVideosAdapter iVar2 = jVar.f20875n0;
                                if (iVar2 != null) {
                                    LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            if (i2 == 1) {
                                ZYDVideosAdapter iVar3 = jVar.f20875n0;
                                if (iVar3 != null) {
                                    iVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                ZYDVideosAdapter iVar4 = jVar.f20875n0;
                                if (iVar4 != null) {
                                    iVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            jVar.f20873l0 = i2;
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }, new AbstractC5960c() { // from class: tencent.tp.e
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ZYDVideosFragment jVar = ZYDVideosFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = ZYDVideosFragment.f20871o0;
                        C5964j.m2153e(jVar, "this$0");
                        ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ZYDVideosAdapter iVar = jVar.f20875n0;
                        if (iVar != null) {
                            iVar.m8741i().m9963f();
                            ZYDVideosAdapter iVar2 = jVar.f20875n0;
                            if (iVar2 != null) {
                                LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                AnimatorSetCompat.m2317s0("无更多更数据");
                                return;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }));
            } else {
                if (str.equals("%E6%9C%80%E6%96%B0")) {
                    Objects.requireNonNull(aVar);
                    ZYDApi aVar6 = ZYDApi.C4205a.f16540b;
                    C5964j.m2155c(aVar6);
                    kVar = aVar6.m5290i(new ZYDVideosRequest(String.valueOf(i), null, 2, null)).m3712c(C5535h.f20869a);
                    C5964j.m2154d(kVar, "{\n                ZYDApi…          }\n            }");
                    aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.tp.d
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ZYDVideosFragment jVar = ZYDVideosFragment.this;
                            int i2 = i;
                            List list = (List) obj;
                            int i3 = ZYDVideosFragment.f20871o0;
                            C5964j.m2153e(jVar, "this$0");
                            ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                            ZYDVideosAdapter iVar = jVar.f20875n0;
                            if (iVar != null) {
                                iVar.m8741i().m9963f();
                                C5964j.m2154d(list, "it");
                                if (list.isEmpty()) {
                                    ZYDVideosAdapter iVar2 = jVar.f20875n0;
                                    if (iVar2 != null) {
                                        LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                }
                                if (i2 == 1) {
                                    ZYDVideosAdapter iVar3 = jVar.f20875n0;
                                    if (iVar3 != null) {
                                        iVar3.m8735r(list);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                } else {
                                    ZYDVideosAdapter iVar4 = jVar.f20875n0;
                                    if (iVar4 != null) {
                                        iVar4.m8747b(list);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                }
                                jVar.f20873l0 = i2;
                                return;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }, new AbstractC5960c() { // from class: tencent.tp.e
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ZYDVideosFragment jVar = ZYDVideosFragment.this;
                            Throwable th = (Throwable) obj;
                            int i2 = ZYDVideosFragment.f20871o0;
                            C5964j.m2153e(jVar, "this$0");
                            ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                            ZYDVideosAdapter iVar = jVar.f20875n0;
                            if (iVar != null) {
                                iVar.m8741i().m9963f();
                                ZYDVideosAdapter iVar2 = jVar.f20875n0;
                                if (iVar2 != null) {
                                    LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                    AnimatorSetCompat.m2317s0("无更多更数据");
                                    return;
                                }
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }));
                }
                Objects.requireNonNull(aVar);
                ZYDApi aVar422 = ZYDApi.C4205a.f16540b;
                C5964j.m2155c(aVar422);
                kVar = aVar422.m5292g(new ZYDCategoryVideosRequest(this.f20874m0, String.valueOf(i), null, 4, null)).m3712c(C5534g.f20868a);
                C5964j.m2154d(kVar, "{\n                ZYDApi…         }\n\n            }");
                aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.tp.d
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ZYDVideosFragment jVar = ZYDVideosFragment.this;
                        int i2 = i;
                        List list = (List) obj;
                        int i3 = ZYDVideosFragment.f20871o0;
                        C5964j.m2153e(jVar, "this$0");
                        ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ZYDVideosAdapter iVar = jVar.f20875n0;
                        if (iVar != null) {
                            iVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                ZYDVideosAdapter iVar2 = jVar.f20875n0;
                                if (iVar2 != null) {
                                    LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            if (i2 == 1) {
                                ZYDVideosAdapter iVar3 = jVar.f20875n0;
                                if (iVar3 != null) {
                                    iVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                ZYDVideosAdapter iVar4 = jVar.f20875n0;
                                if (iVar4 != null) {
                                    iVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            jVar.f20873l0 = i2;
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }, new AbstractC5960c() { // from class: tencent.tp.e
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ZYDVideosFragment jVar = ZYDVideosFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = ZYDVideosFragment.f20871o0;
                        C5964j.m2153e(jVar, "this$0");
                        ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ZYDVideosAdapter iVar = jVar.f20875n0;
                        if (iVar != null) {
                            iVar.m8741i().m9963f();
                            ZYDVideosAdapter iVar2 = jVar.f20875n0;
                            if (iVar2 != null) {
                                LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                AnimatorSetCompat.m2317s0("无更多更数据");
                                return;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }));
            }
        }
    }
}
