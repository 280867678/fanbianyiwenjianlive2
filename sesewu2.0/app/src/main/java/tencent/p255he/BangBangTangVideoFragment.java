package tencent.p255he;

import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangTabConfig;
import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p095cc.CommonVideoGridSpacingItemDecoration;
import tencent.p129de.BangBangTangApi;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.he.g */
/* loaded from: classes.dex */
public final class BangBangTangVideoFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f10255o0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f10256k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public BangBangTangVideosListAdapter f10257l0;

    /* renamed from: m0 */
    public int f10258m0;

    /* renamed from: n0 */
    public BangBangTangTabConfig f10259n0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f10256k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Parcelable parcelable = m948L0().getParcelable("key_activity_param_1");
        C5964j.m2155c(parcelable);
        C5964j.m2154d(parcelable, "requireArguments().getPa…e(KEY_ACTIVITY_PARAM_1)!!");
        this.f10259n0 = (BangBangTangTabConfig) parcelable;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10256k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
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
        return new GridLayoutManager(m946M0(), 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f10258m0 = 0;
        m8279o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        BangBangTangVideosListAdapter kVar = this.f10257l0;
        if (kVar != null) {
            return kVar;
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f10256k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        BangBangTangVideosListAdapter kVar = new BangBangTangVideosListAdapter(this, R.layout.common_video_item);
        this.f10257l0 = kVar;
        if (kVar != null) {
            kVar.m8741i().m9960i(true);
            BangBangTangVideosListAdapter kVar2 = this.f10257l0;
            if (kVar2 != null) {
                LoadMoreModule i = kVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.he.d
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        BangBangTangVideoFragment gVar = BangBangTangVideoFragment.this;
                        int i2 = BangBangTangVideoFragment.f10255o0;
                        C5964j.m2153e(gVar, "this$0");
                        gVar.m8279o1();
                    }
                };
                i.m9960i(true);
                BangBangTangVideosListAdapter kVar3 = this.f10257l0;
                if (kVar3 != null) {
                    kVar3.f8760i = new AbstractC2229c() { // from class: tencent.he.b
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            BangBangTangVideoFragment gVar = BangBangTangVideoFragment.this;
                            int i3 = BangBangTangVideoFragment.f10255o0;
                            C5964j.m2153e(gVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            BangBangVideo bangBangVideo = obj instanceof BangBangVideo ? (BangBangVideo) obj : null;
                            if (bangBangVideo != null) {
                                VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(String.valueOf(bangBangVideo.getFilm_id()), bangBangVideo.getTitle(), bangBangVideo.getImgUrl(), bangBangVideo.getVideoUrl(), EnumC4689a.BangBangTang.serviceName, String.valueOf(bangBangVideo.getFilm_id())), Boolean.FALSE, null);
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m8279o1() {
        int i;
        String encode;
        BangBangTangApi.C1572a aVar = BangBangTangApi.f7807a;
        Objects.requireNonNull(aVar);
        if (BangBangTangApi.C1572a.f7809b != null) {
            final int i2 = this.f10258m0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            BangBangTangApi dVar = BangBangTangApi.C1572a.f7809b;
            C5964j.m2155c(dVar);
            BangBangTangTabConfig bangBangTangTabConfig = this.f10259n0;
            if (bangBangTangTabConfig != null) {
                int requestType = bangBangTangTabConfig.getRequestType();
                BangBangTangTabConfig bangBangTangTabConfig2 = this.f10259n0;
                if (bangBangTangTabConfig2 != null) {
                    if (bangBangTangTabConfig2.getRequestType() == 2) {
                        BangBangTangTabConfig bangBangTangTabConfig3 = this.f10259n0;
                        if (bangBangTangTabConfig3 != null) {
                            i = bangBangTangTabConfig3.getId();
                        } else {
                            C5964j.m2147k("navInfo");
                            throw null;
                        }
                    } else {
                        i = 0;
                    }
                    BangBangTangTabConfig bangBangTangTabConfig4 = this.f10259n0;
                    if (bangBangTangTabConfig4 != null) {
                        if (bangBangTangTabConfig4.getRequestType() == 2) {
                            encode = "";
                        } else {
                            BangBangTangTabConfig bangBangTangTabConfig5 = this.f10259n0;
                            if (bangBangTangTabConfig5 != null) {
                                encode = URLEncoder.encode(bangBangTangTabConfig5.getName());
                            } else {
                                C5964j.m2147k("navInfo");
                                throw null;
                            }
                        }
                        String str = encode;
                        C5964j.m2154d(str, "if (navInfo.requestType …oder.encode(navInfo.name)");
                        Single<R> c = dVar.m9079c(requestType, i, str, 0, i2, 1).m3712c(C2269e.f10252a);
                        C5964j.m2154d(c, "BangBangTangApi.api!!.fe…       it.films\n        }");
                        aVar2.mo1729c(c.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.he.a
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj) {
                                BangBangTangVideoFragment gVar = BangBangTangVideoFragment.this;
                                int i3 = i2;
                                List list = (List) obj;
                                int i4 = BangBangTangVideoFragment.f10255o0;
                                C5964j.m2153e(gVar, "this$0");
                                ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                                BangBangTangVideosListAdapter kVar = gVar.f10257l0;
                                if (kVar != null) {
                                    kVar.m8741i().m9963f();
                                    C5964j.m2154d(list, "it");
                                    if (list.isEmpty()) {
                                        BangBangTangVideosListAdapter kVar2 = gVar.f10257l0;
                                        if (kVar2 != null) {
                                            LoadMoreModule.m9962g(kVar2.m8741i(), false, 1, null);
                                        } else {
                                            C5964j.m2147k("adapter");
                                            throw null;
                                        }
                                    } else {
                                        if (i3 == 1) {
                                            BangBangTangVideosListAdapter kVar3 = gVar.f10257l0;
                                            if (kVar3 != null) {
                                                kVar3.m8735r(list);
                                            } else {
                                                C5964j.m2147k("adapter");
                                                throw null;
                                            }
                                        } else {
                                            BangBangTangVideosListAdapter kVar4 = gVar.f10257l0;
                                            if (kVar4 != null) {
                                                kVar4.m8747b(list);
                                            } else {
                                                C5964j.m2147k("adapter");
                                                throw null;
                                            }
                                        }
                                        gVar.f10258m0 = i3;
                                    }
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                        }, new AbstractC5960c() { // from class: tencent.he.c
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj) {
                                BangBangTangVideoFragment gVar = BangBangTangVideoFragment.this;
                                Throwable th = (Throwable) obj;
                                int i3 = BangBangTangVideoFragment.f10255o0;
                                C5964j.m2153e(gVar, "this$0");
                                ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                                BangBangTangVideosListAdapter kVar = gVar.f10257l0;
                                if (kVar != null) {
                                    kVar.m8741i().m9963f();
                                    BangBangTangVideosListAdapter kVar2 = gVar.f10257l0;
                                    if (kVar2 != null) {
                                        LoadMoreModule.m9962g(kVar2.m8741i(), false, 1, null);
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
                        return;
                    }
                    C5964j.m2147k("navInfo");
                    throw null;
                }
                C5964j.m2147k("navInfo");
                throw null;
            }
            C5964j.m2147k("navInfo");
            throw null;
        }
    }
}
