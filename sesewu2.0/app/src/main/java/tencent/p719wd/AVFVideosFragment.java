package tencent.p719wd;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.avfan.api.model.request.TJJFetchVideoByStyleRequest;
import com.qq.ssw.v2.nidongde.avfan.api.model.request.TJJFetchZhuanTiRequest;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p095cc.CommonVideoGridSpacingItemDecoration;
import tencent.p127dc.AppConst;
import tencent.p127dc.C1536j0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p331js.RxJavaPlugins;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p564rd.AVFApi;
import tencent.p578rr.Single;
import tencent.p595sd.AVFVideoAdapter;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.wd.q */
/* loaded from: classes.dex */
public final class AVFVideosFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f23719r0 = 0;

    /* renamed from: m0 */
    public int f23721m0;

    /* renamed from: o0 */
    public AVFVideoAdapter f23723o0;

    /* renamed from: p0 */
    public int f23724p0;

    /* renamed from: q0 */
    public int f23725q0;

    /* renamed from: l0 */
    public Map<Integer, View> f23720l0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f23722n0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.avf_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.avf_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f23720l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f23721m0 = bundle.getInt("key_activity_param_1", 0);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f23722n0 = string;
            this.f23725q0 = bundle.getInt("key_activity_param_3", 0);
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f23720l0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.avf_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.avf_bg);
        classicsHeader.m11347k(R.color.white);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.wd.h
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                AVFVideosFragment qVar = AVFVideosFragment.this;
                int i = AVFVideosFragment.f23719r0;
                C5964j.m2153e(qVar, "this$0");
                C5964j.m2153e(fVar, "it");
                qVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.avf_bg));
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
        this.f23724p0 = 0;
        m1794q1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        AVFVideoAdapter wVar = this.f23723o0;
        if (wVar != null) {
            return wVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        int z = (int) OkHttpUtils.m3769z(4);
        return new CommonVideoGridSpacingItemDecoration(z, true, z, z);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f23720l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        RequestOptions fVar;
        if (this.f23725q0 == 0) {
            fVar = AppConst.f7501a;
        } else {
            fVar = C1536j0.f7615a;
        }
        C5964j.m2154d(fVar, "if (dataFrom == AVF_VIDE…ig.TJJ_IMAGE_LOAD_OPTIONS");
        AVFVideoAdapter wVar = new AVFVideoAdapter(this, R.layout.avf_video_item, fVar);
        this.f23723o0 = wVar;
        if (wVar != null) {
            wVar.m8741i().m9960i(true);
            AVFVideoAdapter wVar2 = this.f23723o0;
            if (wVar2 != null) {
                LoadMoreModule i = wVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.wd.b
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        AVFVideosFragment qVar = AVFVideosFragment.this;
                        int i2 = AVFVideosFragment.f23719r0;
                        C5964j.m2153e(qVar, "this$0");
                        qVar.m1794q1();
                    }
                };
                i.m9960i(true);
                AVFVideoAdapter wVar3 = this.f23723o0;
                if (wVar3 != null) {
                    wVar3.f8760i = new AbstractC2229c() { // from class: tencent.wd.d
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            AVFVideosFragment qVar = AVFVideosFragment.this;
                            int i3 = AVFVideosFragment.f23719r0;
                            C5964j.m2153e(qVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            AVFVideo aVFVideo = obj instanceof AVFVideo ? (AVFVideo) obj : null;
                            if (aVFVideo != null) {
                                VideoDetailsActivityV2.m11432D(qVar.m946M0(), new Video(aVFVideo.getId(), aVFVideo.getTitle(), aVFVideo.getVideoImg(), aVFVideo.getPlayUrl(), EnumC4689a.AVF.serviceName, aVFVideo.getKw()), Boolean.FALSE, null);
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
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.wd.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AVFVideosFragment qVar = AVFVideosFragment.this;
                int i = AVFVideosFragment.f23719r0;
                C5964j.m2153e(qVar, "this$0");
                qVar.m950K0().finish();
            }
        });
    }

    /* renamed from: p1 */
    public final void m1795p1() {
        ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11329q();
        AVFVideoAdapter wVar = this.f23723o0;
        if (wVar != null) {
            wVar.m8741i().m9963f();
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    /* renamed from: q1 */
    public final void m1794q1() {
        int videoId;
        Single kVar;
        AVFApi.C5149a aVar = AVFApi.f19867a;
        Objects.requireNonNull(aVar);
        if (AVFApi.C5149a.f19869b != null) {
            final int i = this.f23724p0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            if (i == 1) {
                videoId = 0;
            } else {
                AVFVideoAdapter wVar = this.f23723o0;
                if (wVar != null) {
                    videoId = ((AVFVideo) C4211b.m5267d(wVar.f8752a)).getVideoId();
                } else {
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }
            int i2 = videoId;
            int i3 = this.f23725q0;
            if (i3 == 0) {
                Objects.requireNonNull(aVar);
                AVFApi aVar3 = AVFApi.C5149a.f19869b;
                C5964j.m2155c(aVar3);
                kVar = aVar3.m3757n(this.f23721m0, i2, 30).m3712c(C6189c.f23703a);
                C5964j.m2154d(kVar, "AVFApi.api!!.fetchYuanCh…ype()).list\n            }");
            } else if (i3 == 2) {
                Objects.requireNonNull(aVar);
                AVFApi aVar4 = AVFApi.C5149a.f19869b;
                C5964j.m2155c(aVar4);
                kVar = aVar4.m3758m(new TJJFetchZhuanTiRequest(this.f23721m0, 0, i2, 0, 8, null)).m3712c(C6191e.f23705a);
                C5964j.m2154d(kVar, "AVFApi.api!!.fetchZhuanT…ype()).list\n            }");
            } else if (i3 != 3) {
                Objects.requireNonNull(aVar);
                AVFApi aVar5 = AVFApi.C5149a.f19869b;
                C5964j.m2155c(aVar5);
                kVar = aVar5.m3762i(this.f23721m0, i2, 30).m3712c(C6187a.f23701a);
                C5964j.m2154d(kVar, "AVFApi.api!!.fetchHomeMo…ype()).list\n            }");
            } else {
                Objects.requireNonNull(aVar);
                AVFApi aVar6 = AVFApi.C5149a.f19869b;
                C5964j.m2155c(aVar6);
                kVar = aVar6.m3760k(new TJJFetchVideoByStyleRequest(i, 0, 0, RxJavaPlugins.m7681j(this.f23722n0), 6, null)).m3712c(C6193g.f23708a);
                C5964j.m2154d(kVar, "AVFApi.api!!.fetchVideoB…     result\n            }");
            }
            aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.wd.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    AVFVideosFragment qVar = AVFVideosFragment.this;
                    int i4 = i;
                    List list = (List) obj;
                    int i5 = AVFVideosFragment.f23719r0;
                    C5964j.m2153e(qVar, "this$0");
                    qVar.m1795p1();
                    C5964j.m2154d(list, "it");
                    ((TextView) qVar.mo59e1(R.id.nav_title)).setText(qVar.f23722n0);
                    if (list.isEmpty()) {
                        AVFVideoAdapter wVar2 = qVar.f23723o0;
                        if (wVar2 != null) {
                            LoadMoreModule.m9962g(wVar2.m8741i(), false, 1, null);
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    } else {
                        if (i4 == 1) {
                            AVFVideoAdapter wVar3 = qVar.f23723o0;
                            if (wVar3 != null) {
                                wVar3.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            AVFVideoAdapter wVar4 = qVar.f23723o0;
                            if (wVar4 != null) {
                                wVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        qVar.f23724p0 = i4;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.wd.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    AVFVideosFragment qVar = AVFVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    int i4 = AVFVideosFragment.f23719r0;
                    C5964j.m2153e(qVar, "this$0");
                    qVar.m1795p1();
                    AnimatorSetCompat.m2317s0("无更多更数据");
                }
            }));
        }
    }
}
