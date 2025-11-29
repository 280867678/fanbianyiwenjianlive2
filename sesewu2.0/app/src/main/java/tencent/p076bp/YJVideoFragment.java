package tencent.p076bp;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJVideo;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p019a.LoadMoreModule;
import tencent.p095cc.CommonVideoGridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p792yo.YJApi;

/* renamed from: tencent.bp.g */
/* loaded from: classes.dex */
public final class YJVideoFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f6179r0 = 0;

    /* renamed from: l0 */
    public int f6181l0;

    /* renamed from: n0 */
    public YJVideoAdapter f6183n0;

    /* renamed from: o0 */
    public int f6184o0;

    /* renamed from: k0 */
    public Map<Integer, View> f6180k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f6182m0 = "";

    /* renamed from: p0 */
    public String f6185p0 = "";

    /* renamed from: q0 */
    public String f6186q0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f6180k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f6182m0 = string;
        int i = m948L0().getInt("key_activity_param_platform");
        this.f6184o0 = i;
        String str = EnumC4689a.m4489b(i).serviceName;
        C5964j.m2154d(str, "of(platform).serviceName");
        this.f6185p0 = str;
        String string2 = m948L0().getString("key_activity_param_3");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getSt…t.KEY_ACTIVITY_PARAM_3)!!");
        this.f6186q0 = string2;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f6180k0;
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
        materialHeader.m11342j(R.color.mm_primary_color);
        smartRefreshLayout.m11341A(materialHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.mm_default_bg_color));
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
        this.f6181l0 = 0;
        m9646o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        YJVideoAdapter fVar = this.f6183n0;
        if (fVar != null) {
            return fVar;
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
        this.f6180k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        YJVideoAdapter fVar = new YJVideoAdapter(this, R.layout.wowo_video_item);
        this.f6183n0 = fVar;
        if (fVar != null) {
            fVar.m8741i().m9960i(true);
            YJVideoAdapter fVar2 = this.f6183n0;
            if (fVar2 != null) {
                LoadMoreModule i = fVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.bp.c
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        YJVideoFragment gVar = YJVideoFragment.this;
                        int i2 = YJVideoFragment.f6179r0;
                        C5964j.m2153e(gVar, "this$0");
                        gVar.m9646o1();
                    }
                };
                i.m9960i(true);
                YJVideoAdapter fVar3 = this.f6183n0;
                if (fVar3 != null) {
                    fVar3.f8760i = new AbstractC2229c() { // from class: tencent.bp.b
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            YJVideoFragment gVar = YJVideoFragment.this;
                            int i3 = YJVideoFragment.f6179r0;
                            C5964j.m2153e(gVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            YJVideo yJVideo = obj instanceof YJVideo ? (YJVideo) obj : null;
                            if (yJVideo != null) {
                                VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(yJVideo.getParam(), yJVideo.getTitle(), yJVideo.getCover(), "", gVar.f6185p0, gVar.f6182m0), Boolean.FALSE, new Report.VideoTrackingModel(gVar.f6184o0, yJVideo.getTitle(), yJVideo.getCover(), yJVideo.getParam(), "", gVar.f6186q0));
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
    public final void m9646o1() {
        YJApi.C7078a aVar = YJApi.f26635a;
        Objects.requireNonNull(aVar);
        if (YJApi.C7078a.f26637b != null) {
            final int i = this.f6181l0 + 1;
            TreeMap treeMap = new TreeMap();
            treeMap.put("cid", this.f6182m0);
            treeMap.put("page", String.valueOf(i));
            treeMap.put("type", "vod");
            XJUtil.m3474d(treeMap);
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            YJApi iVar = YJApi.C7078a.f26637b;
            C5964j.m2155c(iVar);
            C5964j.m2154d(treeMap, "param");
            aVar2.mo1729c(iVar.m499a(treeMap).m3712c(C1150d.f6176a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.bp.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YJVideoFragment gVar = YJVideoFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = YJVideoFragment.f6179r0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    YJVideoAdapter fVar = gVar.f6183n0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            YJVideoAdapter fVar2 = gVar.f6183n0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        if (i2 == 1) {
                            YJVideoAdapter fVar3 = gVar.f6183n0;
                            if (fVar3 != null) {
                                fVar3.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            YJVideoAdapter fVar4 = gVar.f6183n0;
                            if (fVar4 != null) {
                                fVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        gVar.f6181l0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.bp.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YJVideoFragment gVar = YJVideoFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = YJVideoFragment.f6179r0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    YJVideoAdapter fVar = gVar.f6183n0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        YJVideoAdapter fVar2 = gVar.f6183n0;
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
