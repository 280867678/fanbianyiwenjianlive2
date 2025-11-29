package tencent.p816zh;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.madou.api.model.request.MDFetchCategoryVideosRequest;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1553s;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment;
import tencent.p197fi.MDVideosListAdapter;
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
import tencent.p785yh.MDApi;

/* renamed from: tencent.zh.h */
/* loaded from: classes.dex */
public final class MDCollectionContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f27498q0 = 0;

    /* renamed from: m0 */
    public int f27500m0;

    /* renamed from: o0 */
    public MDVideosListAdapter f27502o0;

    /* renamed from: p0 */
    public int f27503p0;

    /* renamed from: l0 */
    public Map<Integer, View> f27499l0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f27501n0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f27499l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f27500m0 = bundle.getInt("key_activity_param_1", 0);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f27501n0 = string;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f27499l0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.zh.f
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                MDCollectionContentFragment hVar = MDCollectionContentFragment.this;
                int i = MDCollectionContentFragment.f27498q0;
                C5964j.m2153e(hVar, "this$0");
                C5964j.m2153e(fVar, "it");
                hVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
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
        this.f27503p0 = 0;
        m91p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        MDVideosListAdapter qVar = this.f27502o0;
        if (qVar != null) {
            return qVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f27499l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        MDVideosListAdapter qVar = new MDVideosListAdapter(this, R.layout.hg_index_video_item);
        this.f27502o0 = qVar;
        if (qVar != null) {
            qVar.m8741i().m9960i(true);
            MDVideosListAdapter qVar2 = this.f27502o0;
            if (qVar2 != null) {
                LoadMoreModule i = qVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.zh.e
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        MDCollectionContentFragment hVar = MDCollectionContentFragment.this;
                        int i2 = MDCollectionContentFragment.f27498q0;
                        C5964j.m2153e(hVar, "this$0");
                        hVar.m91p1();
                    }
                };
                i.m9960i(true);
                MDVideosListAdapter qVar3 = this.f27502o0;
                if (qVar3 != null) {
                    qVar3.f8760i = new AbstractC2229c() { // from class: tencent.zh.g
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            MDCollectionContentFragment hVar = MDCollectionContentFragment.this;
                            int i3 = MDCollectionContentFragment.f27498q0;
                            C5964j.m2153e(hVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            MDVideo mDVideo = obj instanceof MDVideo ? (MDVideo) obj : null;
                            if (mDVideo != null) {
                                EnumC4689a aVar = EnumC4689a.MD;
                                VideoDetailsActivityV2.m11432D(hVar.m946M0(), new Video(String.valueOf(mDVideo.getVoid_id()), mDVideo.getVod_name(), mDVideo.getImageUrl(), mDVideo.getVideoUrl(), aVar.serviceName, mDVideo.getKeyword()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, mDVideo.getVod_name(), mDVideo.getImageUrl(), String.valueOf(mDVideo.getVoid_id()), mDVideo.getVideoUrl(), ""));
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
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.zh.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MDCollectionContentFragment hVar = MDCollectionContentFragment.this;
                int i = MDCollectionContentFragment.f27498q0;
                C5964j.m2153e(hVar, "this$0");
                hVar.m950K0().finish();
            }
        });
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f27501n0);
        ((TextView) mo59e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.black));
        ((ImageView) mo59e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.black)));
    }

    /* renamed from: p1 */
    public final void m91p1() {
        Objects.requireNonNull(MDApi.f26534a);
        MDApi eVar = MDApi.C7014a.f26536b;
        if (eVar != null) {
            final int i = this.f27503p0 + 1;
            this.f9200e0.mo1729c(eVar.m534b(C5964j.m2149i(C1553s.f7708c, "home/video"), OkHttpUtils.m3795G(new MDFetchCategoryVideosRequest(this.f27500m0, i, 0, 4, null))).m3712c(C7230d.f27494a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zh.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MDCollectionContentFragment hVar = MDCollectionContentFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = MDCollectionContentFragment.f27498q0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    MDVideosListAdapter qVar = hVar.f27502o0;
                    if (qVar != null) {
                        qVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            MDVideosListAdapter qVar2 = hVar.f27502o0;
                            if (qVar2 != null) {
                                qVar2.m8741i().m9963f();
                                MDVideosListAdapter qVar3 = hVar.f27502o0;
                                if (qVar3 != null) {
                                    LoadMoreModule.m9962g(qVar3.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i2 == 1) {
                                MDVideosListAdapter qVar4 = hVar.f27502o0;
                                if (qVar4 != null) {
                                    qVar4.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                MDVideosListAdapter qVar5 = hVar.f27502o0;
                                if (qVar5 != null) {
                                    qVar5.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            hVar.f27503p0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.zh.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MDCollectionContentFragment hVar = MDCollectionContentFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = MDCollectionContentFragment.f27498q0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    MDVideosListAdapter qVar = hVar.f27502o0;
                    if (qVar != null) {
                        qVar.m8741i().m9963f();
                        MDVideosListAdapter qVar2 = hVar.f27502o0;
                        if (qVar2 != null) {
                            LoadMoreModule.m9962g(qVar2.m8741i(), false, 1, null);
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
