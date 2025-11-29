package tencent.p628tf;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXHotRequest;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p473of.HXApi;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.tf.o */
/* loaded from: classes.dex */
public final class HXReDianListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f20652o0 = 0;

    /* renamed from: l0 */
    public HXReDianListAdapter f20654l0;

    /* renamed from: m0 */
    public int f20655m0;

    /* renamed from: k0 */
    public Map<Integer, View> f20653k0 = new LinkedHashMap();

    /* renamed from: n0 */
    public int f20656n0 = 2;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20653k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f20656n0 = m948L0().getInt("key_activity_param_1");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20653k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.xj_bg));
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
        if (XJUtil.m3482D(m946M0())) {
            return new GridLayoutManager(m946M0(), 2);
        }
        return new LinearLayoutManager(m946M0());
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 1.0f, true);
        }
        this.f20655m0 = 0;
        m3341o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        HXReDianListAdapter nVar = this.f20654l0;
        if (nVar != null) {
            return nVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        if (XJUtil.m3482D(m946M0())) {
            return new GridSpacingItemDecoration((int) OkHttpUtils.m3769z(8), false, 0, 0, 14);
        }
        return new VerticalLinearLayoutSpaceItemDecoration(0, 0, (int) OkHttpUtils.m3777r(8.0f));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20653k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        HXReDianListAdapter nVar = new HXReDianListAdapter(this, R.layout.xj_video_item);
        this.f20654l0 = nVar;
        if (nVar != null) {
            nVar.m8741i().m9960i(true);
            HXReDianListAdapter nVar2 = this.f20654l0;
            if (nVar2 != null) {
                LoadMoreModule i = nVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.tf.g
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        HXReDianListFragment oVar = HXReDianListFragment.this;
                        int i2 = HXReDianListFragment.f20652o0;
                        C5964j.m2153e(oVar, "this$0");
                        oVar.m3341o1();
                    }
                };
                i.m9960i(true);
                HXReDianListAdapter nVar3 = this.f20654l0;
                if (nVar3 != null) {
                    nVar3.f8760i = new AbstractC2229c() { // from class: tencent.tf.h
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            String str;
                            HXReDianListFragment oVar = HXReDianListFragment.this;
                            int i3 = HXReDianListFragment.f20652o0;
                            C5964j.m2153e(oVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            HXVideo hXVideo = obj instanceof HXVideo ? (HXVideo) obj : null;
                            if (hXVideo != null) {
                                EnumC4689a aVar = EnumC4689a.Hong_Xing_Shi_Pin;
                                int i4 = aVar.type;
                                String title = hXVideo.getTitle();
                                String thumb = hXVideo.getThumb();
                                String valueOf = String.valueOf(hXVideo.getId());
                                int i5 = oVar.f20656n0;
                                Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(i4, title, thumb, valueOf, "", i5 != 0 ? i5 != 1 ? "最新" : "热点" : "推荐");
                                String b = RandomKeywords.m9085b();
                                List<String> video_tag = hXVideo.getVideo_tag();
                                VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(String.valueOf(hXVideo.getId()), hXVideo.getTitle(), hXVideo.getThumb(), "", aVar.serviceName, (video_tag == null || (str = (String) C4211b.m5269b(video_tag)) == null) ? b : str), Boolean.FALSE, videoTrackingModel);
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

    /* renamed from: o1 */
    public final void m3341o1() {
        HXApi.C4133a aVar = HXApi.f16417a;
        Objects.requireNonNull(aVar);
        if (HXApi.C4133a.f16419b != null) {
            final int i = this.f20655m0 + 1;
            HXHotRequest hXHotRequest = new HXHotRequest(String.valueOf(i), null, null, 6, null);
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            HXApi mVar = HXApi.C4133a.f16419b;
            C5964j.m2155c(mVar);
            aVar2.mo1729c(mVar.m5337e(hXHotRequest).m3723h(C5469j.f20643a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.tf.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HXReDianListFragment oVar = HXReDianListFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = HXReDianListFragment.f20652o0;
                    C5964j.m2153e(oVar, "this$0");
                    ((SmartRefreshLayout) oVar.mo59e1(R.id.refreshLayout)).m11329q();
                    HXReDianListAdapter nVar = oVar.f20654l0;
                    if (nVar != null) {
                        nVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            HXReDianListAdapter nVar2 = oVar.f20654l0;
                            if (nVar2 != null) {
                                LoadMoreModule.m9962g(nVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i2 == 1) {
                                HXReDianListAdapter nVar3 = oVar.f20654l0;
                                if (nVar3 != null) {
                                    nVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                HXReDianListAdapter nVar4 = oVar.f20654l0;
                                if (nVar4 != null) {
                                    nVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            oVar.f20655m0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.tf.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HXReDianListFragment oVar = HXReDianListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = HXReDianListFragment.f20652o0;
                    C5964j.m2153e(oVar, "this$0");
                    ((SmartRefreshLayout) oVar.mo59e1(R.id.refreshLayout)).m11329q();
                    HXReDianListAdapter nVar = oVar.f20654l0;
                    if (nVar != null) {
                        nVar.m8741i().m9963f();
                        HXReDianListAdapter nVar2 = oVar.f20654l0;
                        if (nVar2 != null) {
                            LoadMoreModule.m9962g(nVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
