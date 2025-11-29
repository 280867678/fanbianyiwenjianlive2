package tencent.p263hm;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeCommonVideosResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p105cm.TianMeiFakeHandler;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p486os.C4211b;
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
import tencent.p820zl.TianMeiFakeApi;

/* renamed from: tencent.hm.g */
/* loaded from: classes.dex */
public final class TianMeiFakeVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f10371p0 = 0;

    /* renamed from: l0 */
    public int f10373l0;

    /* renamed from: m0 */
    public int f10374m0;

    /* renamed from: o0 */
    public TianMeiFakeVideoAdapter f10376o0;

    /* renamed from: k0 */
    public Map<Integer, View> f10372k0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f10375n0 = "DATA_FROM_XI_LIE";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.common_fragment_video_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f10372k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f10375n0 = string;
        this.f10374m0 = m948L0().getInt("key_activity_param_2", 0);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10372k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.you_shou_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.you_shou_bg));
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
        this.f10373l0 = 0;
        m8243o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        TianMeiFakeVideoAdapter fVar = this.f10376o0;
        if (fVar != null) {
            return fVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), false, 0, (int) OkHttpUtils.m3777r(8.0f), 6);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f10372k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        TianMeiFakeVideoAdapter fVar = new TianMeiFakeVideoAdapter(this, R.layout.you_shou_video_item);
        this.f10376o0 = fVar;
        LoadMoreModule i = fVar.m8741i();
        i.f5110a = new OnLoadMoreListener() { // from class: tencent.hm.c
            @Override // tencent.p244h3.OnLoadMoreListener
            /* renamed from: a */
            public final void mo82a() {
                TianMeiFakeVideosFragment gVar = TianMeiFakeVideosFragment.this;
                int i2 = TianMeiFakeVideosFragment.f10371p0;
                C5964j.m2153e(gVar, "this$0");
                gVar.m8243o1();
            }
        };
        i.m9960i(true);
        TianMeiFakeVideoAdapter fVar2 = this.f10376o0;
        if (fVar2 != null) {
            fVar2.f8760i = new AbstractC2229c() { // from class: tencent.hm.a
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                    TianMeiFakeVideosFragment gVar = TianMeiFakeVideosFragment.this;
                    int i3 = TianMeiFakeVideosFragment.f10371p0;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    TianMeiFakeVideo tianMeiFakeVideo = obj instanceof TianMeiFakeVideo ? (TianMeiFakeVideo) obj : null;
                    if (tianMeiFakeVideo != null) {
                        VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(String.valueOf(tianMeiFakeVideo.getId()), tianMeiFakeVideo.getTitle(), tianMeiFakeVideo.getImage(), "", EnumC4689a.TianMeiFake.serviceName, ""), Boolean.FALSE, null);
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
    public final void m8243o1() {
        Single<TianMeiFakeResponse<TianMeiFakeCommonVideosResponse>> kVar;
        TianMeiFakeApi.C7263a aVar = TianMeiFakeApi.f27558a;
        Objects.requireNonNull(aVar);
        if (TianMeiFakeApi.C7263a.f27560b != null) {
            final int i = this.f10373l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            if (C5964j.m2157a(this.f10375n0, "DATA_FROM_XI_LIE")) {
                Objects.requireNonNull(aVar);
                TianMeiFakeApi iVar = TianMeiFakeApi.C7263a.f27560b;
                C5964j.m2155c(iVar);
                kVar = iVar.m70l(TianMeiFakeHandler.f6988a.m9342a(C4211b.m5263h(new Tuples("id", String.valueOf(this.f10374m0)), new Tuples("page", String.valueOf(i)))));
            } else {
                Objects.requireNonNull(aVar);
                TianMeiFakeApi iVar2 = TianMeiFakeApi.C7263a.f27560b;
                C5964j.m2155c(iVar2);
                kVar = iVar2.m74h(TianMeiFakeHandler.f6988a.m9342a(C4211b.m5263h(new Tuples("id", String.valueOf(this.f10374m0)), new Tuples("page", String.valueOf(i)))));
            }
            aVar2.mo1729c(kVar.m3712c(C2324b.f10365a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.hm.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    TianMeiFakeVideosFragment gVar = TianMeiFakeVideosFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = TianMeiFakeVideosFragment.f10371p0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    TianMeiFakeVideoAdapter fVar = gVar.f10376o0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            TianMeiFakeVideoAdapter fVar2 = gVar.f10376o0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        if (i2 == 1) {
                            TianMeiFakeVideoAdapter fVar3 = gVar.f10376o0;
                            if (fVar3 != null) {
                                fVar3.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            TianMeiFakeVideoAdapter fVar4 = gVar.f10376o0;
                            if (fVar4 != null) {
                                fVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        gVar.f10373l0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.hm.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    TianMeiFakeVideosFragment gVar = TianMeiFakeVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = TianMeiFakeVideosFragment.f10371p0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    TianMeiFakeVideoAdapter fVar = gVar.f10376o0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        TianMeiFakeVideoAdapter fVar2 = gVar.f10376o0;
                        if (fVar2 != null) {
                            LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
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
