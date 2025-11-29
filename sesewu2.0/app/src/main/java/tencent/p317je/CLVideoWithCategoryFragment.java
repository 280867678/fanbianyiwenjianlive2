package tencent.p317je;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCategoryWrapper;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJNewVideoCategory;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.qq.ssw.v2.nidongde.p007cl.video.CLVideosActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.pro.UContent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p258hh.LSJApi;
import tencent.p331js.RxJavaPlugins;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p455ns.Tuples;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.je.t */
/* loaded from: classes.dex */
public final class CLVideoWithCategoryFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f11870r0 = 0;

    /* renamed from: l0 */
    public String f11872l0;

    /* renamed from: m0 */
    public int f11873m0;

    /* renamed from: k0 */
    public Map<Integer, View> f11871k0 = new LinkedHashMap();

    /* renamed from: n0 */
    public final DateTimeFormatter f11874n0 = DateTimeFormatter.ofPattern("M月dd推荐");

    /* renamed from: o0 */
    public final DateTimeFormatter f11875o0 = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSX");

    /* renamed from: p0 */
    public final CLVideoWithCategoryListAdapter f11876p0 = new CLVideoWithCategoryListAdapter(this, R.layout.cl_index_item_header, R.layout.cl_one_colum_item);

    /* renamed from: q0 */
    public final Map<Integer, String> f11877q0 = new LinkedHashMap();

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f11871k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            String string = bundle.getString("key_activity_param_1");
            C5964j.m2155c(string);
            C5964j.m2154d(string, "getString(KEY_ACTIVITY_PARAM_1)!!");
            this.f11872l0 = string;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f11871k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.lsg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.lsg_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.je.i
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                CLVideoWithCategoryFragment tVar = CLVideoWithCategoryFragment.this;
                int i = CLVideoWithCategoryFragment.f11870r0;
                C5964j.m2153e(tVar, "this$0");
                C5964j.m2153e(fVar, "it");
                tVar.m7708o1();
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.lsg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new LinearLayoutManager(m946M0());
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f11873m0 = 0;
        m7708o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f11876p0;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(12), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f11871k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        String str = this.f11872l0;
        if (str != null) {
            if (!C5964j.m2157a(str, "%E6%94%BE%E6%98%A0%E5%8E%85")) {
                String str2 = this.f11872l0;
                if (str2 == null) {
                    C5964j.m2147k("navInfo");
                    throw null;
                } else if (!C5964j.m2157a(str2, "%E6%96%B0%E7%89%87%E5%8C%BA")) {
                    this.f11876p0.m8741i().m9960i(true);
                    LoadMoreModule i = this.f11876p0.m8741i();
                    i.f5110a = new OnLoadMoreListener() { // from class: tencent.je.k
                        @Override // tencent.p244h3.OnLoadMoreListener
                        /* renamed from: a */
                        public final void mo82a() {
                            CLVideoWithCategoryFragment tVar = CLVideoWithCategoryFragment.this;
                            int i2 = CLVideoWithCategoryFragment.f11870r0;
                            C5964j.m2153e(tVar, "this$0");
                            tVar.m7708o1();
                        }
                    };
                    i.m9960i(true);
                }
            }
            CLVideoWithCategoryListAdapter uVar = this.f11876p0;
            uVar.f8760i = new AbstractC2229c() { // from class: tencent.je.l
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                    CLVideoWithCategoryFragment tVar = CLVideoWithCategoryFragment.this;
                    int i3 = CLVideoWithCategoryFragment.f11870r0;
                    C5964j.m2153e(tVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                    if (aVar != null && !aVar.f9905a) {
                        Object obj2 = aVar.f9906b;
                        LSJVideo lSJVideo = obj2 instanceof LSJVideo ? (LSJVideo) obj2 : null;
                        if (lSJVideo != null) {
                            VideoDetailsActivityV2.m11432D(tVar.m946M0(), new Video(lSJVideo.getId(), lSJVideo.getTitle(), lSJVideo.getVideoImg(), lSJVideo.getPlayUrl(), EnumC4689a.LSJ.serviceName, lSJVideo.getKw()), Boolean.FALSE, null);
                        }
                    }
                }
            };
            uVar.f8761j = new OnItemChildClickListener() { // from class: tencent.je.j
                @Override // tencent.p244h3.OnItemChildClickListener
                /* renamed from: a */
                public final void mo89a(BaseQuickAdapter bVar, View view, int i2) {
                    CLVideoWithCategoryFragment tVar = CLVideoWithCategoryFragment.this;
                    int i3 = CLVideoWithCategoryFragment.f11870r0;
                    C5964j.m2153e(tVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                    if (aVar != null && aVar.f9905a) {
                        LSJCategoryWrapper lSJCategoryWrapper = (LSJCategoryWrapper) aVar.f9906b;
                        ActivityC6903p K0 = tVar.m950K0();
                        C5964j.m2154d(K0, "requireActivity()");
                        String str3 = tVar.f11872l0;
                        if (str3 != null) {
                            String requestParam = lSJCategoryWrapper.getRequestParam();
                            C5964j.m2153e(K0, UContent.f3484Q);
                            C5964j.m2153e(str3, "fromTabNav");
                            C5964j.m2153e(requestParam, "requestParam");
                            Intent intent = new Intent(K0, CLVideosActivity.class);
                            intent.putExtra("key_activity_param_1", requestParam);
                            intent.putExtra("key_activity_param_3", str3);
                            tVar.m926W0(intent);
                            return;
                        }
                        C5964j.m2147k("navInfo");
                        throw null;
                    }
                }
            };
            return;
        }
        C5964j.m2147k("navInfo");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m7708o1() {
        LSJApi.C2298a aVar = LSJApi.f10317a;
        Objects.requireNonNull(aVar);
        if (LSJApi.C2298a.f10319b != null) {
            final int i = this.f11873m0 + 1;
            Objects.requireNonNull(aVar);
            LSJApi eVar = LSJApi.C2298a.f10319b;
            Single kVar = null;
            if (eVar != null) {
                String str = this.f11872l0;
                if (str == null) {
                    C5964j.m2147k("navInfo");
                    throw null;
                } else if (C5964j.m2157a(str, "%E6%94%BE%E6%98%A0%E5%8E%85")) {
                    kVar = eVar.m8258f().m3712c(C2703m.f11858a).m3712c(C2706p.f11861a);
                } else {
                    String str2 = this.f11872l0;
                    if (str2 == null) {
                        C5964j.m2147k("navInfo");
                        throw null;
                    } else if (C5964j.m2157a(str2, "%E6%96%B0%E7%89%87%E5%8C%BA")) {
                        kVar = eVar.m8250n().m3712c(C2707q.f11862a).m3712c(new AbstractC5961d() { // from class: tencent.je.o
                            @Override // tencent.p702vr.AbstractC5961d
                            public final Object apply(Object obj) {
                                CLVideoWithCategoryFragment tVar = CLVideoWithCategoryFragment.this;
                                List<LSJNewVideoCategory> list = (List) obj;
                                int i2 = CLVideoWithCategoryFragment.f11870r0;
                                C5964j.m2153e(tVar, "this$0");
                                C5964j.m2153e(list, "it");
                                ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
                                for (LSJNewVideoCategory lSJNewVideoCategory : list) {
                                    lSJNewVideoCategory.getRecommendDate();
                                    String format = LocalDate.parse(C0969e.m9838n(lSJNewVideoCategory.getRecommendDate(), "T", " ", false, 4), tVar.f11875o0).format(tVar.f11874n0);
                                    C5964j.m2154d(format, "localDate.format(dateShowPattern)");
                                    arrayList.add(new Tuples(new LSJCategoryWrapper(format, lSJNewVideoCategory.getRecommendDate()), lSJNewVideoCategory.getVideos()));
                                }
                                return arrayList;
                            }
                        });
                    }
                }
            }
            if (kVar != null) {
                this.f9200e0.mo1729c(kVar.m3712c(new AbstractC5961d() { // from class: tencent.je.n
                    @Override // tencent.p702vr.AbstractC5961d
                    public final Object apply(Object obj) {
                        CLVideoWithCategoryFragment tVar = CLVideoWithCategoryFragment.this;
                        List<Tuples> list = (List) obj;
                        int i2 = CLVideoWithCategoryFragment.f11870r0;
                        C5964j.m2153e(tVar, "this$0");
                        C5964j.m2153e(list, "it");
                        ArrayList Z = outline.m3640Z(tVar.f11877q0);
                        for (Tuples fVar : list) {
                            Z.add(new CommonIndexSectionModel(true, fVar.m6700c()));
                            for (LSJVideo lSJVideo : (Iterable) fVar.m6699d()) {
                                Z.add(new CommonIndexSectionModel(false, lSJVideo));
                                tVar.f11877q0.put(Integer.valueOf(lSJVideo.getVideoId()), ((LSJCategoryWrapper) fVar.m6700c()).getTitle());
                            }
                        }
                        return Z;
                    }
                }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.je.h
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        CLVideoWithCategoryFragment tVar = CLVideoWithCategoryFragment.this;
                        int i2 = i;
                        List list = (List) obj;
                        int i3 = CLVideoWithCategoryFragment.f11870r0;
                        C5964j.m2153e(tVar, "this$0");
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            LoadMoreModule.m9962g(tVar.f11876p0.m8741i(), false, 1, null);
                        } else {
                            if (i2 == 1) {
                                tVar.f11876p0.m8735r(list);
                            } else {
                                tVar.f11876p0.m8747b(list);
                            }
                            tVar.f11873m0 = i2;
                        }
                        ((SmartRefreshLayout) tVar.mo59e1(R.id.refreshLayout)).m11329q();
                        tVar.f11876p0.m8741i().m9963f();
                    }
                }, new AbstractC5960c() { // from class: tencent.je.r
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        CLVideoWithCategoryFragment tVar = CLVideoWithCategoryFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = CLVideoWithCategoryFragment.f11870r0;
                        C5964j.m2153e(tVar, "this$0");
                        ((SmartRefreshLayout) tVar.mo59e1(R.id.refreshLayout)).m11329q();
                        tVar.f11876p0.m8741i().m9963f();
                        LoadMoreModule.m9962g(tVar.f11876p0.m8741i(), false, 1, null);
                        AnimatorSetCompat.m2317s0("无更多更数据");
                    }
                }));
            }
        }
    }
}
