package tencent.p384lj;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.p014mt.api.model.response.MTV2Video;
import com.qq.ssw.v2.nidongde.p014mt.search.MTSearchActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1555t;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p291ij.MTApi;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tencent.p768y0.ActivityC6903p;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.lj.l */
/* loaded from: classes.dex */
public final class MTVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final C3135a f13452p0 = new C3135a(null);

    /* renamed from: l0 */
    public int f13454l0;

    /* renamed from: m0 */
    public int f13455m0;

    /* renamed from: n0 */
    public MTVideosAdapter f13456n0;

    /* renamed from: k0 */
    public Map<Integer, View> f13453k0 = new LinkedHashMap();

    /* renamed from: o0 */
    public String f13457o0 = "";

    /* compiled from: MTVideosFragment.kt */
    /* renamed from: tencent.lj.l$a */
    /* loaded from: classes.dex */
    public static final class C3135a {
        public C3135a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public final MTVideosFragment m7143a(int i, String str) {
            C5964j.m2153e(str, "extraParam");
            MTVideosFragment lVar = new MTVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("LT_VIDEOS_PATH_KEY", i);
            bundle.putString("key_activity_param_2", str);
            lVar.m936R0(bundle);
            return lVar;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f13453k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f13455m0 = m948L0().getInt("LT_VIDEOS_PATH_KEY");
        String string = m948L0().getString("key_activity_param_2", "");
        C5964j.m2154d(string, "requireArguments().getSt…KEY_ACTIVITY_PARAM_2, \"\")");
        this.f13457o0 = string;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13453k0;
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
        return new LinearLayoutManager(m946M0());
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(0, IjkMediaCodecInfo.RANK_SECURE, 2.0f, true);
        }
        this.f13454l0 = 0;
        m7144o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        MTVideosAdapter kVar = this.f13456n0;
        if (kVar != null) {
            return kVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), 0, 0, 6);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f13453k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        MTVideosAdapter kVar = new MTVideosAdapter(this, R.layout.lt_av_video_item);
        this.f13456n0 = kVar;
        kVar.m8741i().m9960i(true);
        MTVideosAdapter kVar2 = this.f13456n0;
        if (kVar2 != null) {
            LoadMoreModule i = kVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.lj.a
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    MTVideosFragment lVar = MTVideosFragment.this;
                    MTVideosFragment.C3135a aVar = MTVideosFragment.f13452p0;
                    C5964j.m2153e(lVar, "this$0");
                    lVar.m7144o1();
                }
            };
            i.m9960i(true);
            MTVideosAdapter kVar3 = this.f13456n0;
            if (kVar3 != null) {
                kVar3.f8760i = new AbstractC2229c() { // from class: tencent.lj.f
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        MTVideosFragment lVar = MTVideosFragment.this;
                        MTVideosFragment.C3135a aVar = MTVideosFragment.f13452p0;
                        C5964j.m2153e(lVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        MTV2Video mTV2Video = obj instanceof MTV2Video ? (MTV2Video) obj : null;
                        if (mTV2Video != null) {
                            EnumC4689a aVar2 = EnumC4689a.MT_AV;
                            VideoDetailsActivityV2.m11432D(lVar.m946M0(), new Video(String.valueOf(mTV2Video.getVoid_id()), mTV2Video.getVod_name(), mTV2Video.getVod_pic(), mTV2Video.getVod_play_url(), aVar2.serviceName, mTV2Video.getKw()), Boolean.FALSE, new Report.VideoTrackingModel(aVar2.type, mTV2Video.getVod_name(), mTV2Video.getVod_pic(), String.valueOf(mTV2Video.getVoid_id()), mTV2Video.getVod_play_url(), ""));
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
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: m1 */
    public void mo1237m1() {
        if (this.f13455m0 != -901) {
            MTVideosAdapter kVar = this.f13456n0;
            if (kVar != null) {
                View inflate = m955I().inflate(R.layout.lt_search_input_layout, (ViewGroup) ((RecyclerView) mo59e1(R.id.rv_content)), false);
                View findViewById = inflate.findViewById(R.id.lt_search_cover_view);
                findViewById.setVisibility(0);
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: tencent.lj.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MTVideosFragment lVar = MTVideosFragment.this;
                        MTVideosFragment.C3135a aVar = MTVideosFragment.f13452p0;
                        C5964j.m2153e(lVar, "this$0");
                        ActivityC6903p K0 = lVar.m950K0();
                        C5964j.m2154d(K0, "requireActivity()");
                        C5964j.m2153e(K0, "activity");
                        lVar.m926W0(new Intent(K0, MTSearchActivity.class));
                    }
                });
                C5964j.m2154d(inflate, "searchView");
                BaseQuickAdapter.m8736q(kVar, inflate, 0, 0, 6, null);
                return;
            }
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
    public final void m7144o1() {
        String str;
        MTApi.C2458a aVar = MTApi.f10918a;
        Objects.requireNonNull(aVar);
        if (MTApi.C2458a.f10920b != null) {
            final int i = this.f13454l0 + 1;
            String str2 = C1555t.f7718a;
            if (this.f13455m0 == -901) {
                StringBuilder T = outline.m3646T("/api.php//provide/vod/?ac=detail&st=");
                T.append(this.f13457o0);
                T.append("&pg=");
                T.append(i);
                str = T.toString();
            } else {
                StringBuilder T2 = outline.m3646T("/api.php/provide/vod/?ac=detail&t=");
                T2.append(this.f13455m0);
                T2.append("&pg=");
                T2.append(i);
                str = T2.toString();
            }
            String i2 = C5964j.m2149i(str2, str);
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            MTApi eVar = MTApi.C2458a.f10920b;
            C5964j.m2155c(eVar);
            aVar2.mo1729c(eVar.m8106c(i2).m3712c(C3129e.f13444a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.lj.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MTVideosFragment lVar = MTVideosFragment.this;
                    int i3 = i;
                    List list = (List) obj;
                    MTVideosFragment.C3135a aVar3 = MTVideosFragment.f13452p0;
                    C5964j.m2153e(lVar, "this$0");
                    ((SmartRefreshLayout) lVar.mo59e1(R.id.refreshLayout)).m11329q();
                    MTVideosAdapter kVar = lVar.f13456n0;
                    if (kVar != null) {
                        kVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            MTVideosAdapter kVar2 = lVar.f13456n0;
                            if (kVar2 != null) {
                                LoadMoreModule.m9962g(kVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i3 == 1) {
                                MTVideosAdapter kVar3 = lVar.f13456n0;
                                if (kVar3 != null) {
                                    kVar3.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                MTVideosAdapter kVar4 = lVar.f13456n0;
                                if (kVar4 != null) {
                                    kVar4.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            lVar.f13454l0 = i3;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.lj.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MTVideosFragment lVar = MTVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    MTVideosFragment.C3135a aVar3 = MTVideosFragment.f13452p0;
                    C5964j.m2153e(lVar, "this$0");
                    ((SmartRefreshLayout) lVar.mo59e1(R.id.refreshLayout)).m11329q();
                    MTVideosAdapter kVar = lVar.f13456n0;
                    if (kVar != null) {
                        kVar.m8741i().m9963f();
                        MTVideosAdapter kVar2 = lVar.f13456n0;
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
        }
    }
}
