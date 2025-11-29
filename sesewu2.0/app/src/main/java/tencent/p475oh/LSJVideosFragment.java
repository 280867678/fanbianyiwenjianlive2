package tencent.p475oh;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.lsj.api.model.request.LSJFetchCategoryVideosRequest;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p081bu.HttpException;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p258hh.LSJApi;
import tencent.p331js.RxJavaPlugins;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tencent.p762xp.SPRepo;

/* renamed from: tencent.oh.o */
/* loaded from: classes.dex */
public final class LSJVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: q0 */
    public static final C4147a f16443q0 = new C4147a(null);

    /* renamed from: l0 */
    public int f16445l0;

    /* renamed from: n0 */
    public int f16447n0;

    /* renamed from: o0 */
    public int f16448o0;

    /* renamed from: p0 */
    public LSJVideosAdapter f16449p0;

    /* renamed from: k0 */
    public Map<Integer, View> f16444k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f16446m0 = "";

    /* compiled from: LSJVideosFragment.kt */
    /* renamed from: tencent.oh.o$a */
    /* loaded from: classes.dex */
    public static final class C4147a {
        public C4147a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public final LSJVideosFragment m5322a(String str, int i, int i2) {
            C5964j.m2153e(str, "type");
            LSJVideosFragment oVar = new LSJVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", str);
            bundle.putInt("key_activity_param_2", i);
            bundle.putInt("key_activity_param_3", i2);
            oVar.m936R0(bundle);
            return oVar;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.common_fragment_video_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f16444k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f16446m0 = string;
        this.f16447n0 = m948L0().getInt("key_activity_param_2");
        this.f16448o0 = m948L0().getInt("key_activity_param_3");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f16444k0;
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
        recyclerView.setBackgroundResource(R.color.lsg_bg);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.lsg_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.oh.h
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                LSJVideosFragment oVar = LSJVideosFragment.this;
                LSJVideosFragment.C4147a aVar = LSJVideosFragment.f16443q0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(fVar, "it");
                oVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.lsg_bg));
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
        this.f16445l0 = 0;
        m5323o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        LSJVideosAdapter nVar = this.f16449p0;
        if (nVar != null) {
            return nVar;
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
        this.f16444k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        LSJVideosAdapter nVar = new LSJVideosAdapter(EnumC4689a.LSJ.type, this, R.layout.lsj_video_item);
        this.f16449p0 = nVar;
        LoadMoreModule i = nVar.m8741i();
        i.f5110a = new OnLoadMoreListener() { // from class: tencent.oh.i
            @Override // tencent.p244h3.OnLoadMoreListener
            /* renamed from: a */
            public final void mo82a() {
                LSJVideosFragment oVar = LSJVideosFragment.this;
                LSJVideosFragment.C4147a aVar = LSJVideosFragment.f16443q0;
                C5964j.m2153e(oVar, "this$0");
                oVar.m5323o1();
            }
        };
        i.m9960i(true);
        LSJVideosAdapter nVar2 = this.f16449p0;
        if (nVar2 != null) {
            nVar2.f8760i = new AbstractC2229c() { // from class: tencent.oh.d
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                    LSJVideosFragment oVar = LSJVideosFragment.this;
                    LSJVideosFragment.C4147a aVar = LSJVideosFragment.f16443q0;
                    C5964j.m2153e(oVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    LSJVideo lSJVideo = obj instanceof LSJVideo ? (LSJVideo) obj : null;
                    if (lSJVideo != null) {
                        VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(lSJVideo.getId(), lSJVideo.getTitle(), lSJVideo.getVideoImg(), lSJVideo.getPlayUrl(), EnumC4689a.LSJ.serviceName, lSJVideo.getKw()), Boolean.FALSE, null);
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
    public final void m5323o1() {
        Single kVar;
        LSJApi.C2298a aVar = LSJApi.f10317a;
        Objects.requireNonNull(aVar);
        if (LSJApi.C2298a.f10319b != null) {
            final int i = this.f16445l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            String str = this.f16446m0;
            if (C5964j.m2157a(str, "LSJ_UP_OWNER_DETAIL_TYPE")) {
                Objects.requireNonNull(aVar);
                LSJApi eVar = LSJApi.C2298a.f10319b;
                C5964j.m2155c(eVar);
                kVar = eVar.m8260d(30, this.f16447n0, i).m3712c(C4141g.f16431a);
                C5964j.m2154d(kVar, "{\n                LSJApi…          }\n            }");
            } else if (C5964j.m2157a(str, "LSJ_CATEGORY_DETAIL_TYPE")) {
                ArrayList arrayList = new ArrayList();
                if (i > 1) {
                    LSJVideosAdapter nVar = this.f16449p0;
                    if (nVar == null) {
                        C5964j.m2147k("adapter");
                        throw null;
                    } else if (!nVar.f8752a.isEmpty()) {
                        LSJVideosAdapter nVar2 = this.f16449p0;
                        if (nVar2 != null) {
                            Collection<LSJVideo> collection = nVar2.f8752a;
                            ArrayList arrayList2 = new ArrayList(RxJavaPlugins.m7689b(collection, 10));
                            for (LSJVideo lSJVideo : collection) {
                                arrayList2.add(Integer.valueOf(lSJVideo.getVideoId()));
                            }
                            arrayList.addAll(arrayList2);
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }
                }
                LSJFetchCategoryVideosRequest lSJFetchCategoryVideosRequest = new LSJFetchCategoryVideosRequest(this.f16447n0, this.f16448o0, 0, 0, 30, arrayList);
                Objects.requireNonNull(LSJApi.f10317a);
                LSJApi eVar2 = LSJApi.C2298a.f10319b;
                C5964j.m2155c(eVar2);
                kVar = eVar2.m8256h(lSJFetchCategoryVideosRequest).m3712c(C4139e.f16428a);
                C5964j.m2154d(kVar, "{\n                val vi…          }\n            }");
            } else {
                Objects.requireNonNull(aVar);
                LSJApi eVar3 = LSJApi.C2298a.f10319b;
                C5964j.m2155c(eVar3);
                kVar = eVar3.m8251m().m3712c(C4137c.f16426a);
                C5964j.m2154d(kVar, "{\n                LSJApi…          }\n            }");
            }
            aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.oh.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LSJVideosFragment oVar = LSJVideosFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    LSJVideosFragment.C4147a aVar3 = LSJVideosFragment.f16443q0;
                    C5964j.m2153e(oVar, "this$0");
                    ((SmartRefreshLayout) oVar.mo59e1(R.id.refreshLayout)).m11329q();
                    LSJVideosAdapter nVar3 = oVar.f16449p0;
                    if (nVar3 != null) {
                        nVar3.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            LSJVideosAdapter nVar4 = oVar.f16449p0;
                            if (nVar4 != null) {
                                LoadMoreModule.m9962g(nVar4.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        if (i2 == 1) {
                            LSJVideosAdapter nVar5 = oVar.f16449p0;
                            if (nVar5 != null) {
                                nVar5.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            LSJVideosAdapter nVar6 = oVar.f16449p0;
                            if (nVar6 != null) {
                                nVar6.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        oVar.f16445l0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.oh.j
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LSJVideosFragment oVar = LSJVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    LSJVideosFragment.C4147a aVar3 = LSJVideosFragment.f16443q0;
                    C5964j.m2153e(oVar, "this$0");
                    if ((th instanceof HttpException) && ((HttpException) th).m9585a() == 400) {
                        Objects.requireNonNull(SPRepo.m1193e());
                        SharedPreferencesUtil dVar = SPRepo.f25592c;
                        dVar.f6190b.putString("sp_lsj_device_id", "");
                        dVar.f6190b.apply();
                        SharedPreferencesUtil dVar2 = SPRepo.f25592c;
                        dVar2.f6190b.putString("sp_lsj_token", "");
                        dVar2.f6190b.apply();
                    }
                    ((SmartRefreshLayout) oVar.mo59e1(R.id.refreshLayout)).m11329q();
                    LSJVideosAdapter nVar3 = oVar.f16449p0;
                    if (nVar3 != null) {
                        nVar3.m8741i().m9963f();
                        LSJVideosAdapter nVar4 = oVar.f16449p0;
                        if (nVar4 != null) {
                            LoadMoreModule.m9962g(nVar4.m8741i(), false, 1, null);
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
