package tencent.p197fi;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.madou.api.model.request.MDFetchVideosRequest;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDNavInfo;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideo;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideoWithCategory;
import com.qq.ssw.v2.nidongde.madou.collection.MDCollectionActivity;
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
import tencent.p049at.C0969e;
import tencent.p127dc.C1553s;
import tencent.p141dq.GridSectionAverageGapItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;
import tencent.p785yh.MDApi;

/* renamed from: tencent.fi.o */
/* loaded from: classes.dex */
public final class MDVideoWithCategoryFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f9321p0 = 0;

    /* renamed from: l0 */
    public MDNavInfo f9323l0;

    /* renamed from: m0 */
    public int f9324m0;

    /* renamed from: k0 */
    public Map<Integer, View> f9322k0 = new LinkedHashMap();

    /* renamed from: n0 */
    public final MDVideoWithCategoryListAdapter f9325n0 = new MDVideoWithCategoryListAdapter(this, R.layout.hg_index_item_header, R.layout.hg_index_video_item);

    /* renamed from: o0 */
    public final Map<Integer, String> f9326o0 = new LinkedHashMap();

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f9322k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("key_activity_param_1");
            C5964j.m2155c(parcelable);
            C5964j.m2154d(parcelable, "getParcelable(KEY_ACTIVITY_PARAM_1)!!");
            this.f9323l0 = (MDNavInfo) parcelable;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9322k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.hg_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.fi.f
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                MDVideoWithCategoryFragment oVar = MDVideoWithCategoryFragment.this;
                int i = MDVideoWithCategoryFragment.f9321p0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(fVar, "it");
                oVar.m8559o1();
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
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
        this.f9324m0 = 0;
        m8559o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f9325n0;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSectionAverageGapItemDecoration(4.0f, 4.0f, 4.0f, 8.0f);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f9322k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f9325n0.m8741i().m9960i(true);
        LoadMoreModule i = this.f9325n0.m8741i();
        i.f5110a = new OnLoadMoreListener() { // from class: tencent.fi.j
            @Override // tencent.p244h3.OnLoadMoreListener
            /* renamed from: a */
            public final void mo82a() {
                MDVideoWithCategoryFragment oVar = MDVideoWithCategoryFragment.this;
                int i2 = MDVideoWithCategoryFragment.f9321p0;
                C5964j.m2153e(oVar, "this$0");
                oVar.m8559o1();
            }
        };
        i.m9960i(true);
        MDVideoWithCategoryListAdapter pVar = this.f9325n0;
        pVar.f8760i = new AbstractC2229c() { // from class: tencent.fi.l
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                MDVideoWithCategoryFragment oVar = MDVideoWithCategoryFragment.this;
                int i3 = MDVideoWithCategoryFragment.f9321p0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                MDVideo mDVideo = null;
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    if (obj2 instanceof MDVideo) {
                        mDVideo = (MDVideo) obj2;
                    }
                    if (mDVideo != null) {
                        EnumC4689a aVar2 = EnumC4689a.MD;
                        VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(String.valueOf(mDVideo.getVoid_id()), mDVideo.getVod_name(), mDVideo.getImageUrl(), mDVideo.getVideoUrl(), aVar2.serviceName, mDVideo.getKeyword()), Boolean.FALSE, new Report.VideoTrackingModel(aVar2.type, mDVideo.getVod_name(), mDVideo.getImageUrl(), String.valueOf(mDVideo.getVoid_id()), mDVideo.getVideoUrl(), ""));
                    }
                }
            }
        };
        pVar.f8761j = new OnItemChildClickListener() { // from class: tencent.fi.k
            @Override // tencent.p244h3.OnItemChildClickListener
            /* renamed from: a */
            public final void mo89a(BaseQuickAdapter bVar, View view, int i2) {
                MDVideoWithCategoryFragment oVar = MDVideoWithCategoryFragment.this;
                int i3 = MDVideoWithCategoryFragment.f9321p0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && aVar.f9905a) {
                    MDVideoWithCategory mDVideoWithCategory = (MDVideoWithCategory) aVar.f9906b;
                    ActivityC6903p K0 = oVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    int nav_cid = mDVideoWithCategory.getNav_cid();
                    String nav_title = mDVideoWithCategory.getNav_title();
                    C5964j.m2153e(K0, "activity");
                    C5964j.m2153e(nav_title, "navTitle");
                    Intent intent = new Intent(K0, MDCollectionActivity.class);
                    intent.putExtra("key_activity_param_1", nav_cid);
                    intent.putExtra("key_activity_param_2", nav_title);
                    oVar.m926W0(intent);
                }
            }
        };
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m8559o1() {
        Objects.requireNonNull(MDApi.f26534a);
        MDApi eVar = MDApi.C7014a.f26536b;
        if (eVar != null) {
            final int i = this.f9324m0 + 1;
            CompositeDisposable aVar = this.f9200e0;
            C5964j.m2155c(eVar);
            String i2 = C5964j.m2149i(C1553s.f7708c, "home/vod");
            MDNavInfo mDNavInfo = this.f9323l0;
            if (mDNavInfo != null) {
                int nav_id = mDNavInfo.getNav_id();
                MDNavInfo mDNavInfo2 = this.f9323l0;
                if (mDNavInfo2 != null) {
                    int nav_state = mDNavInfo2.getNav_state();
                    MDNavInfo mDNavInfo3 = this.f9323l0;
                    if (mDNavInfo3 != null) {
                        int nav_random = mDNavInfo3.getNav_random();
                        Integer num = C1553s.f7713h;
                        C5964j.m2154d(num, "USER_ID");
                        int intValue = num.intValue();
                        MDNavInfo mDNavInfo4 = this.f9323l0;
                        if (mDNavInfo4 != null) {
                            aVar.mo1729c(eVar.m533c(i2, OkHttpUtils.m3795G(new MDFetchVideosRequest(nav_id, nav_state, nav_random, intValue, mDNavInfo4.getNav_cid(), i, 0, 64, null))).m3712c(C2013m.f9315a).m3712c(new AbstractC5961d() { // from class: tencent.fi.g
                                @Override // tencent.p702vr.AbstractC5961d
                                public final Object apply(Object obj) {
                                    MDVideoWithCategoryFragment oVar = MDVideoWithCategoryFragment.this;
                                    List<MDVideoWithCategory> list = (List) obj;
                                    int i3 = MDVideoWithCategoryFragment.f9321p0;
                                    C5964j.m2153e(oVar, "this$0");
                                    C5964j.m2153e(list, "it");
                                    ArrayList Z = outline.m3640Z(oVar.f9326o0);
                                    for (MDVideoWithCategory mDVideoWithCategory : list) {
                                        Z.add(new CommonIndexSectionModel(true, mDVideoWithCategory));
                                        List<MDVideo> fvod = mDVideoWithCategory.getFvod();
                                        ArrayList arrayList = new ArrayList();
                                        Iterator<T> it = fvod.iterator();
                                        while (true) {
                                            boolean z = false;
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            Object next = it.next();
                                            MDVideo mDVideo = (MDVideo) next;
                                            if (!C0969e.m9850b(mDVideo.getVod_name(), "更多", false, 2) || !C0969e.m9850b(mDVideo.getVod_name(), "精彩", false, 2) || !C0969e.m9850b(mDVideo.getVod_name(), "网址", false, 2)) {
                                                z = true;
                                            }
                                            if (z) {
                                                arrayList.add(next);
                                            }
                                        }
                                        Iterator it2 = arrayList.iterator();
                                        while (it2.hasNext()) {
                                            MDVideo mDVideo2 = (MDVideo) it2.next();
                                            Z.add(new CommonIndexSectionModel(false, mDVideo2));
                                            oVar.f9326o0.put(Integer.valueOf(mDVideo2.getVoid_id()), mDVideoWithCategory.getNav_title());
                                        }
                                    }
                                    return Z;
                                }
                            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.fi.i
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    MDVideoWithCategoryFragment oVar = MDVideoWithCategoryFragment.this;
                                    int i3 = i;
                                    List list = (List) obj;
                                    int i4 = MDVideoWithCategoryFragment.f9321p0;
                                    C5964j.m2153e(oVar, "this$0");
                                    C5964j.m2154d(list, "it");
                                    if (list.isEmpty()) {
                                        LoadMoreModule.m9962g(oVar.f9325n0.m8741i(), false, 1, null);
                                    } else {
                                        if (i3 == 1) {
                                            oVar.f9325n0.m8735r(list);
                                        } else {
                                            oVar.f9325n0.m8747b(list);
                                        }
                                        oVar.f9324m0 = i3;
                                    }
                                    ((SmartRefreshLayout) oVar.mo59e1(R.id.refreshLayout)).m11329q();
                                    oVar.f9325n0.m8741i().m9963f();
                                }
                            }, new AbstractC5960c() { // from class: tencent.fi.h
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    MDVideoWithCategoryFragment oVar = MDVideoWithCategoryFragment.this;
                                    Throwable th = (Throwable) obj;
                                    int i3 = MDVideoWithCategoryFragment.f9321p0;
                                    C5964j.m2153e(oVar, "this$0");
                                    ((SmartRefreshLayout) oVar.mo59e1(R.id.refreshLayout)).m11329q();
                                    oVar.f9325n0.m8741i().m9963f();
                                    LoadMoreModule.m9962g(oVar.f9325n0.m8741i(), false, 1, null);
                                    AnimatorSetCompat.m2317s0("无更多更数据");
                                }
                            }));
                        } else {
                            C5964j.m2147k("navInfo");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("navInfo");
                        throw null;
                    }
                } else {
                    C5964j.m2147k("navInfo");
                    throw null;
                }
            } else {
                C5964j.m2147k("navInfo");
                throw null;
            }
        }
    }
}
