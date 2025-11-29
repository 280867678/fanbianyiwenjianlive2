package tencent.p599sh;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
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
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p523q3.Video;
import tencent.p537qh.LTApi;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p568rh.LTVideosListAdapter;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.sh.z */
/* loaded from: classes.dex */
public final class LTCategoryDetailVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: s0 */
    public static final /* synthetic */ int f20324s0 = 0;

    /* renamed from: l0 */
    public LTVideosListAdapter f20326l0;

    /* renamed from: m0 */
    public String f20327m0;

    /* renamed from: n0 */
    public int f20328n0;

    /* renamed from: r0 */
    public int f20332r0;

    /* renamed from: k0 */
    public Map<Integer, View> f20325k0 = new LinkedHashMap();

    /* renamed from: o0 */
    public String f20329o0 = "";

    /* renamed from: p0 */
    public String f20330p0 = "";

    /* renamed from: q0 */
    public boolean f20331q0 = true;

    /* renamed from: p1 */
    public static final LTCategoryDetailVideosFragment m3504p1(String str, String str2, String str3, int i) {
        C5964j.m2153e(str, "categoryId");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "orderType");
        LTCategoryDetailVideosFragment zVar = new LTCategoryDetailVideosFragment();
        Bundle f = outline.m3629f("key_activity_param_1", str, "key_activity_param_title", str2);
        f.putString("key_activity_param_order_type", str3);
        f.putInt("key_activity_param_platform", i);
        zVar.m936R0(f);
        return zVar;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20325k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f20327m0 = string;
        String string2 = m948L0().getString("key_activity_param_title");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getSt…Y_ACTIVITY_PARAM_TITLE)!!");
        this.f20329o0 = string2;
        String string3 = m948L0().getString("key_activity_param_order_type");
        C5964j.m2155c(string3);
        C5964j.m2154d(string3, "requireArguments().getSt…IVITY_PARAM_ORDER_TYPE)!!");
        this.f20330p0 = string3;
        int i = m948L0().getInt("key_activity_param_platform");
        this.f20332r0 = i;
        this.f20331q0 = LSJUtil.m6734z(i);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20325k0;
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
        if (!this.f20331q0) {
            recyclerView.setBackgroundResource(R.color.nana_common_bg);
        }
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
        return new GridLayoutManager(m946M0(), 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(0, IjkMediaCodecInfo.RANK_SECURE, 2.0f, true);
        }
        this.f20328n0 = 0;
        m3505o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        LTVideosListAdapter hVar = this.f20326l0;
        if (hVar != null) {
            return hVar;
        }
        C5964j.m2147k("listAdapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(8.0f), true, 0, 0, 12);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20325k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        LutubeHandler bVar = LutubeHandler.f23749a;
        LTVideosListAdapter hVar = new LTVideosListAdapter(this, this.f20331q0, LutubeHandler.f23750b == EnumC4689a.LuTubeAv ? R.layout.lt_av_actor_videos_item : R.layout.lt_gc_video_item);
        this.f20326l0 = hVar;
        hVar.m8741i().m9960i(true);
        LTVideosListAdapter hVar2 = this.f20326l0;
        if (hVar2 != null) {
            LoadMoreModule i = hVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.sh.n
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    LTCategoryDetailVideosFragment zVar = LTCategoryDetailVideosFragment.this;
                    int i2 = LTCategoryDetailVideosFragment.f20324s0;
                    C5964j.m2153e(zVar, "this$0");
                    zVar.m3505o1();
                }
            };
            i.m9960i(true);
            LTVideosListAdapter hVar3 = this.f20326l0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.sh.m
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar2, View view, int i2) {
                        LTCategoryDetailVideosFragment zVar = LTCategoryDetailVideosFragment.this;
                        int i3 = LTCategoryDetailVideosFragment.f20324s0;
                        C5964j.m2153e(zVar, "this$0");
                        C5964j.m2153e(bVar2, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar2.f8752a.get(i2);
                        LTVideoModel lTVideoModel = obj instanceof LTVideoModel ? (LTVideoModel) obj : null;
                        if (lTVideoModel != null) {
                            EnumC4689a aVar = EnumC4689a.LuTubeAv;
                            VideoDetailsActivityV2.m11432D(zVar.m946M0(), new Video(lTVideoModel.getVideo_id(), lTVideoModel.getVideo_title(), lTVideoModel.getThumb(), "", aVar.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, lTVideoModel.getVideo_title(), lTVideoModel.getThumb(), lTVideoModel.getVideo_id(), "", zVar.f20329o0));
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

    /* renamed from: o1 */
    public final void m3505o1() {
        LTApi.C4641a aVar = LTApi.f18183a;
        Objects.requireNonNull(aVar);
        if (LTApi.C4641a.f18185b != null) {
            final int i = this.f20328n0 + 1;
            LutubeHandler bVar = LutubeHandler.f23749a;
            String str = this.f20327m0;
            if (str != null) {
                String str2 = this.f20330p0;
                C5964j.m2153e(str, "category");
                C5964j.m2153e(str2, "order");
                Map<String, String> i2 = LutubeHandler.m1777i(bVar, C5964j.m2149i(LSJUtil.m6765A(LutubeHandler.f23750b) ? "v2" : "v1", "/videos/menu/0"), String.valueOf(i), str2, null, 8);
                i2.put("category", str);
                i2.put("menu_id", "0");
                String j = bVar.m1776j(i2);
                CompositeDisposable aVar2 = this.f9200e0;
                Objects.requireNonNull(aVar);
                LTApi rVar = LTApi.C4641a.f18185b;
                C5964j.m2155c(rVar);
                aVar2.mo1729c(rVar.m4523k(bVar.m1779g(), j).m3723h(C5321l.f20297a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.sh.k
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        LTCategoryDetailVideosFragment zVar = LTCategoryDetailVideosFragment.this;
                        int i3 = i;
                        List list = (List) obj;
                        int i4 = LTCategoryDetailVideosFragment.f20324s0;
                        C5964j.m2153e(zVar, "this$0");
                        ((SmartRefreshLayout) zVar.mo59e1(R.id.refreshLayout)).m11329q();
                        LTVideosListAdapter hVar = zVar.f20326l0;
                        if (hVar != null) {
                            hVar.m8741i().m9963f();
                            if (list.isEmpty()) {
                                LTVideosListAdapter hVar2 = zVar.f20326l0;
                                if (hVar2 != null) {
                                    LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("listAdapter");
                                    throw null;
                                }
                            } else {
                                C5964j.m2154d(list, "it");
                                if (i3 == 1) {
                                    LTVideosListAdapter hVar3 = zVar.f20326l0;
                                    if (hVar3 != null) {
                                        hVar3.m8735r(list);
                                    } else {
                                        C5964j.m2147k("listAdapter");
                                        throw null;
                                    }
                                } else {
                                    LTVideosListAdapter hVar4 = zVar.f20326l0;
                                    if (hVar4 != null) {
                                        hVar4.m8747b(list);
                                    } else {
                                        C5964j.m2147k("listAdapter");
                                        throw null;
                                    }
                                }
                                zVar.f20328n0 = i3;
                            }
                        } else {
                            C5964j.m2147k("listAdapter");
                            throw null;
                        }
                    }
                }, new AbstractC5960c() { // from class: tencent.sh.j
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        LTCategoryDetailVideosFragment zVar = LTCategoryDetailVideosFragment.this;
                        Throwable th = (Throwable) obj;
                        int i3 = LTCategoryDetailVideosFragment.f20324s0;
                        C5964j.m2153e(zVar, "this$0");
                        ((SmartRefreshLayout) zVar.mo59e1(R.id.refreshLayout)).m11329q();
                        LTVideosListAdapter hVar = zVar.f20326l0;
                        if (hVar != null) {
                            hVar.m8741i().m9963f();
                            LTVideosListAdapter hVar2 = zVar.f20326l0;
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
            C5964j.m2147k("categoryId");
            throw null;
        }
    }
}
