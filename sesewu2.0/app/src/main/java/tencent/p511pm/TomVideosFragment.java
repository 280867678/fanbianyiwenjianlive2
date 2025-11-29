package tencent.p511pm;

import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1540l0;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p356km.TomApi;
import tencent.p362ks.Schedulers;
import tencent.p418mm.TomCategoryWrapper;
import tencent.p455ns.Tuples;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.pm.k */
/* loaded from: classes.dex */
public final class TomVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f17283o0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f17284k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public int f17285l0;

    /* renamed from: m0 */
    public TomVideosAdapter f17286m0;

    /* renamed from: n0 */
    public TomCategoryWrapper f17287n0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.common_fragment_video_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f17284k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Parcelable parcelable = m948L0().getParcelable("key_activity_param_1");
        C5964j.m2155c(parcelable);
        C5964j.m2154d(parcelable, "requireArguments().getPa…e(KEY_ACTIVITY_PARAM_1)!!");
        this.f17287n0 = (TomCategoryWrapper) parcelable;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f17284k0;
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
        return new GridLayoutManager(m946M0(), 1);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f17285l0 = 0;
        m4900o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        TomVideosAdapter jVar = this.f17286m0;
        if (jVar != null) {
            return jVar;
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
        this.f17284k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        TomVideosAdapter jVar = new TomVideosAdapter(this, R.layout.lt_gc_video_item);
        this.f17286m0 = jVar;
        LoadMoreModule i = jVar.m8741i();
        i.f5110a = new OnLoadMoreListener() { // from class: tencent.pm.f
            @Override // tencent.p244h3.OnLoadMoreListener
            /* renamed from: a */
            public final void mo82a() {
                TomVideosFragment kVar = TomVideosFragment.this;
                int i2 = TomVideosFragment.f17283o0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m4900o1();
            }
        };
        i.m9960i(true);
        TomVideosAdapter jVar2 = this.f17286m0;
        if (jVar2 != null) {
            jVar2.f8760i = new AbstractC2229c() { // from class: tencent.pm.a
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                    TomVideosFragment kVar = TomVideosFragment.this;
                    int i3 = TomVideosFragment.f17283o0;
                    C5964j.m2153e(kVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    TomVideo tomVideo = obj instanceof TomVideo ? (TomVideo) obj : null;
                    if (tomVideo != null) {
                        EnumC4689a aVar = EnumC4689a.TOM;
                        int i4 = aVar.type;
                        String title = tomVideo.getTitle();
                        String titlepic = tomVideo.getTitlepic();
                        String valueOf = String.valueOf(tomVideo.getId());
                        TomCategoryWrapper aVar2 = kVar.f17287n0;
                        if (aVar2 != null) {
                            VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(tomVideo.getId()), tomVideo.getTitle(), tomVideo.getTitlepic(), "", aVar.serviceName, String.valueOf(tomVideo.getId())), Boolean.FALSE, new Report.VideoTrackingModel(i4, title, titlepic, valueOf, "", aVar2.f13913b));
                            return;
                        }
                        C5964j.m2147k("data");
                        throw null;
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
    public final void m4900o1() {
        Single kVar;
        TomApi.C2972a aVar = TomApi.f12924a;
        Objects.requireNonNull(aVar);
        if (TomApi.C2972a.f12926b != null) {
            final int i = this.f17285l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("condition", "2");
            linkedHashMap.put("page", String.valueOf(i));
            linkedHashMap.putAll(C4211b.m5265f(new Tuples("deviceId", C1540l0.f7640b), new Tuples("plat", "1")));
            TomCategoryWrapper aVar3 = this.f17287n0;
            if (aVar3 != null) {
                if (aVar3.f13914c) {
                    linkedHashMap.put("categoryId", String.valueOf(aVar3.f13912a));
                    Objects.requireNonNull(aVar);
                    TomApi iVar = TomApi.C2972a.f12926b;
                    C5964j.m2155c(iVar);
                    kVar = iVar.m7343a(linkedHashMap).m3712c(C4358c.f17274a);
                    C5964j.m2154d(kVar, "{\n            param[\"cat…s\n            }\n        }");
                } else {
                    linkedHashMap.put("tagIds", String.valueOf(aVar3.f13912a));
                    Objects.requireNonNull(aVar);
                    TomApi iVar2 = TomApi.C2972a.f12926b;
                    C5964j.m2155c(iVar2);
                    kVar = iVar2.m7339e(linkedHashMap).m3712c(C4359d.f17275a);
                    C5964j.m2154d(kVar, "{\n            param[\"tag…s\n            }\n        }");
                }
                aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.pm.b
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        TomVideosFragment kVar2 = TomVideosFragment.this;
                        int i2 = i;
                        List list = (List) obj;
                        int i3 = TomVideosFragment.f17283o0;
                        C5964j.m2153e(kVar2, "this$0");
                        ((SmartRefreshLayout) kVar2.mo59e1(R.id.refreshLayout)).m11329q();
                        TomVideosAdapter jVar = kVar2.f17286m0;
                        if (jVar != null) {
                            jVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                TomVideosAdapter jVar2 = kVar2.f17286m0;
                                if (jVar2 != null) {
                                    LoadMoreModule.m9962g(jVar2.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            if (i2 == 1) {
                                TomVideosAdapter jVar3 = kVar2.f17286m0;
                                if (jVar3 != null) {
                                    jVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                TomVideosAdapter jVar4 = kVar2.f17286m0;
                                if (jVar4 != null) {
                                    jVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            kVar2.f17285l0 = i2;
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }, new AbstractC5960c() { // from class: tencent.pm.e
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        TomVideosFragment kVar2 = TomVideosFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = TomVideosFragment.f17283o0;
                        C5964j.m2153e(kVar2, "this$0");
                        ((SmartRefreshLayout) kVar2.mo59e1(R.id.refreshLayout)).m11329q();
                        TomVideosAdapter jVar = kVar2.f17286m0;
                        if (jVar != null) {
                            jVar.m8741i().m9963f();
                            TomVideosAdapter jVar2 = kVar2.f17286m0;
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
                }));
                return;
            }
            C5964j.m2147k("data");
            throw null;
        }
    }
}
