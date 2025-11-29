package tencent.p568rh;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTAvActorVideosResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoModel;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p523q3.Video;
import tencent.p537qh.LTApi;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Observable;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.rh.g */
/* loaded from: classes.dex */
public final class LTAVActorVideosFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f19924q0 = 0;

    /* renamed from: m0 */
    public LTVideosListAdapter f19926m0;

    /* renamed from: n0 */
    public String f19927n0;

    /* renamed from: o0 */
    public int f19928o0;

    /* renamed from: l0 */
    public Map<Integer, View> f19925l0 = new LinkedHashMap();

    /* renamed from: p0 */
    public String f19929p0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f19925l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f19927n0 = string;
        String string2 = m948L0().getString("key_activity_param_title");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getSt…Y_ACTIVITY_PARAM_TITLE)!!");
        this.f19929p0 = string2;
        m948L0().getInt("key_activity_param_platform");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f19925l0;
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
        int i = R.color.white;
        if (LSJUtil.m6763C()) {
            i = R.color.nana_common_bg;
        }
        recyclerView.setBackgroundColor(m939Q().getColor(i));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m946M0());
        materialHeader.m11342j(R.color.mm_primary_color);
        smartRefreshLayout.m11341A(materialHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor((LSJUtil.m6735y() || LSJUtil.m6737w()) ? R.color.mm_default_bg_color : R.color.nana_common_bg));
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
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(0, IjkMediaCodecInfo.RANK_SECURE, 2.0f, true);
        }
        this.f19928o0 = 0;
        m3751p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        LTVideosListAdapter hVar = this.f19926m0;
        if (hVar != null) {
            return hVar;
        }
        C5964j.m2147k("listAdapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(8.0f), false, 0, 0, 12);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f19925l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        LTVideosListAdapter hVar = new LTVideosListAdapter(this, LSJUtil.m6735y() || LSJUtil.m6737w(), R.layout.lt_av_actor_videos_item);
        this.f19926m0 = hVar;
        hVar.m8741i().m9960i(true);
        LTVideosListAdapter hVar2 = this.f19926m0;
        if (hVar2 != null) {
            LoadMoreModule i = hVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.rh.c
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    LTAVActorVideosFragment gVar = LTAVActorVideosFragment.this;
                    int i2 = LTAVActorVideosFragment.f19924q0;
                    C5964j.m2153e(gVar, "this$0");
                    gVar.m3751p1();
                }
            };
            i.m9960i(true);
            LTVideosListAdapter hVar3 = this.f19926m0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.rh.f
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        LTAVActorVideosFragment gVar = LTAVActorVideosFragment.this;
                        int i3 = LTAVActorVideosFragment.f19924q0;
                        C5964j.m2153e(gVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        LTVideoModel lTVideoModel = obj instanceof LTVideoModel ? (LTVideoModel) obj : null;
                        if (lTVideoModel != null) {
                            EnumC4689a aVar = EnumC4689a.LuTubeAv;
                            VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(lTVideoModel.getVideo_id(), lTVideoModel.getVideo_title(), lTVideoModel.getThumb(), "", aVar.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, lTVideoModel.getVideo_title(), lTVideoModel.getThumb(), lTVideoModel.getVideo_id(), "", gVar.f19929p0));
                        }
                    }
                };
            } else {
                C5964j.m2147k("listAdapter");
                throw null;
            }
        } else {
            C5964j.m2147k("listAdapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: o1 */
    public void mo92o1() {
        boolean y = LSJUtil.m6735y();
        int i = R.color.white;
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor((y || LSJUtil.m6737w()) ? R.color.white : R.color.nana_action_bar_bg));
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f19929p0);
        ((TextView) mo59e1(R.id.nav_title)).setTextColor(m939Q().getColor((LSJUtil.m6735y() || LSJUtil.m6737w()) ? R.color.black : R.color.white));
        ImageView imageView = (ImageView) mo59e1(R.id.nav_back);
        Resources Q = m939Q();
        if (LSJUtil.m6735y() || LSJUtil.m6737w()) {
            i = R.color.black;
        }
        imageView.setImageTintList(ColorStateList.valueOf(Q.getColor(i)));
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.rh.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LTAVActorVideosFragment gVar = LTAVActorVideosFragment.this;
                int i2 = LTAVActorVideosFragment.f19924q0;
                C5964j.m2153e(gVar, "this$0");
                gVar.m950K0().finish();
            }
        });
    }

    /* renamed from: p1 */
    public final void m3751p1() {
        Observable<LTResponse<LTAvActorVideosResponse>> gVar;
        LTApi.C4641a aVar = LTApi.f18183a;
        Objects.requireNonNull(aVar);
        if (LTApi.C4641a.f18185b != null) {
            final int i = this.f19928o0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            LutubeHandler bVar = LutubeHandler.f23749a;
            String str = this.f19927n0;
            if (str != null) {
                C5964j.m2153e(str, "actorId");
                Map<String, String> i2 = LutubeHandler.m1777i(bVar, C5964j.m2149i("v1/actor/", str), String.valueOf(i), null, null, 12);
                i2.remove("order");
                i2.remove("video_type");
                if (LSJUtil.m6737w()) {
                    i2.remove("method");
                }
                String j = bVar.m1776j(i2);
                if (LSJUtil.m6737w()) {
                    Objects.requireNonNull(aVar);
                    LTApi rVar = LTApi.C4641a.f18185b;
                    C5964j.m2155c(rVar);
                    String str2 = this.f19927n0;
                    if (str2 != null) {
                        gVar = rVar.m4530d(str2, j);
                    } else {
                        C5964j.m2147k("actorId");
                        throw null;
                    }
                } else {
                    Objects.requireNonNull(aVar);
                    LTApi rVar2 = LTApi.C4641a.f18185b;
                    C5964j.m2155c(rVar2);
                    gVar = rVar2.m4518p(bVar.m1779g(), j);
                }
                aVar2.mo1729c(gVar.m3723h(C5168e.f19922a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.rh.a
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        LTAVActorVideosFragment gVar2 = LTAVActorVideosFragment.this;
                        int i3 = i;
                        List list = (List) obj;
                        int i4 = LTAVActorVideosFragment.f19924q0;
                        C5964j.m2153e(gVar2, "this$0");
                        ((SmartRefreshLayout) gVar2.mo59e1(R.id.refreshLayout)).m11329q();
                        LTVideosListAdapter hVar = gVar2.f19926m0;
                        if (hVar != null) {
                            hVar.m8741i().m9963f();
                            if (list.isEmpty()) {
                                LTVideosListAdapter hVar2 = gVar2.f19926m0;
                                if (hVar2 != null) {
                                    LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("listAdapter");
                                    throw null;
                                }
                            } else {
                                C5964j.m2154d(list, "it");
                                if (i3 == 1) {
                                    LTVideosListAdapter hVar3 = gVar2.f19926m0;
                                    if (hVar3 != null) {
                                        hVar3.m8735r(list);
                                    } else {
                                        C5964j.m2147k("listAdapter");
                                        throw null;
                                    }
                                } else {
                                    LTVideosListAdapter hVar4 = gVar2.f19926m0;
                                    if (hVar4 != null) {
                                        hVar4.m8747b(list);
                                    } else {
                                        C5964j.m2147k("listAdapter");
                                        throw null;
                                    }
                                }
                                gVar2.f19928o0 = i3;
                            }
                        } else {
                            C5964j.m2147k("listAdapter");
                            throw null;
                        }
                    }
                }, new AbstractC5960c() { // from class: tencent.rh.d
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        LTAVActorVideosFragment gVar2 = LTAVActorVideosFragment.this;
                        Throwable th = (Throwable) obj;
                        int i3 = LTAVActorVideosFragment.f19924q0;
                        C5964j.m2153e(gVar2, "this$0");
                        ((SmartRefreshLayout) gVar2.mo59e1(R.id.refreshLayout)).m11329q();
                        LTVideosListAdapter hVar = gVar2.f19926m0;
                        if (hVar != null) {
                            hVar.m8741i().m9963f();
                            LTVideosListAdapter hVar2 = gVar2.f19926m0;
                            if (hVar2 != null) {
                                LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                                AnimatorSetCompat.m2317s0("无更多更数据");
                                return;
                            }
                            C5964j.m2147k("listAdapter");
                            throw null;
                        }
                        C5964j.m2147k("listAdapter");
                        throw null;
                    }
                }, C6840a.f25595b, C6840a.f25596c));
                return;
            }
            C5964j.m2147k("actorId");
            throw null;
        }
    }
}
