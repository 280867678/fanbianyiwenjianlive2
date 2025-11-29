package tencent.p235gp;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTVideo;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p108cp.YTApi;
import tencent.p141dq.GridSpacingItemDecoration;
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
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.gp.g */
/* loaded from: classes.dex */
public final class YTVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f9992o0 = 0;

    /* renamed from: l0 */
    public int f9994l0;

    /* renamed from: n0 */
    public YTVideosAdapter f9996n0;

    /* renamed from: k0 */
    public Map<Integer, View> f9993k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public int f9995m0 = -1;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.common_fragment_video_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f9993k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f9995m0 = m948L0().getInt("LT_VIDEOS_PATH_KEY", -1);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9993k0;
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
        this.f9994l0 = 0;
        m8393o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        YTVideosAdapter fVar = this.f9996n0;
        if (fVar != null) {
            return fVar;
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
        this.f9993k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        YTVideosAdapter fVar = new YTVideosAdapter(this, R.layout.lt_gc_video_item);
        this.f9996n0 = fVar;
        LoadMoreModule i = fVar.m8741i();
        i.f5110a = new OnLoadMoreListener() { // from class: tencent.gp.b
            @Override // tencent.p244h3.OnLoadMoreListener
            /* renamed from: a */
            public final void mo82a() {
                YTVideosFragment gVar = YTVideosFragment.this;
                int i2 = YTVideosFragment.f9992o0;
                C5964j.m2153e(gVar, "this$0");
                gVar.m8393o1();
            }
        };
        i.m9960i(true);
        YTVideosAdapter fVar2 = this.f9996n0;
        if (fVar2 != null) {
            fVar2.f8760i = new AbstractC2229c() { // from class: tencent.gp.c
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                    YTVideosFragment gVar = YTVideosFragment.this;
                    int i3 = YTVideosFragment.f9992o0;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    YTVideo yTVideo = obj instanceof YTVideo ? (YTVideo) obj : null;
                    if (yTVideo != null) {
                        EnumC4689a aVar = EnumC4689a.YT;
                        VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(String.valueOf(yTVideo.getId()), yTVideo.getTitle(), yTVideo.getImg(), "", aVar.serviceName, String.valueOf(yTVideo.getId())), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, yTVideo.getTitle(), yTVideo.getImg(), String.valueOf(yTVideo.getId()), "", ""));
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
    public final void m8393o1() {
        final int i = this.f9994l0 + 1;
        int i2 = this.f9995m0;
        String str = i2 == -1 ? "user_recommend" : "recommend";
        String valueOf = i2 == -1 ? "" : String.valueOf(i2);
        Objects.requireNonNull(YTApi.f7026a);
        YTApi iVar = YTApi.C1430a.f7028b;
        if (iVar != null) {
            this.f9200e0.mo1729c(XJUtil.m3457u(iVar, null, null, null, null, null, str, valueOf, String.valueOf(i), null, null, 799, null).m3712c(C2208a.f9985a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.gp.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YTVideosFragment gVar = YTVideosFragment.this;
                    int i3 = i;
                    List list = (List) obj;
                    int i4 = YTVideosFragment.f9992o0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    YTVideosAdapter fVar = gVar.f9996n0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            YTVideosAdapter fVar2 = gVar.f9996n0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        if (i3 == 1) {
                            YTVideosAdapter fVar3 = gVar.f9996n0;
                            if (fVar3 != null) {
                                fVar3.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            YTVideosAdapter fVar4 = gVar.f9996n0;
                            if (fVar4 != null) {
                                fVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        gVar.f9994l0 = i3;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.gp.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YTVideosFragment gVar = YTVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    int i3 = YTVideosFragment.f9992o0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    YTVideosAdapter fVar = gVar.f9996n0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        YTVideosAdapter fVar2 = gVar.f9996n0;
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
