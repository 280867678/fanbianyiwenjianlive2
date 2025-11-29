package tencent.p260hj;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.p014mt.api.model.response.MTV2Actor;
import com.qq.ssw.v2.nidongde.p014mt.video.MTVideoActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.C1555t;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p291ij.MTApi;
import tencent.p362ks.Schedulers;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.hj.g */
/* loaded from: classes.dex */
public final class MTActorsFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f10350n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f10351k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public int f10352l0;

    /* renamed from: m0 */
    public MTActorsAdapter f10353m0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f10351k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10351k0;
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
        return new GridLayoutManager(m946M0(), 4);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(0, IjkMediaCodecInfo.RANK_SECURE, 2.0f, true);
        }
        this.f10352l0 = 0;
        m8247o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        MTActorsAdapter fVar = this.f10353m0;
        if (fVar != null) {
            return fVar;
        }
        C5964j.m2147k("adapter");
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
        this.f10351k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        MTActorsAdapter fVar = new MTActorsAdapter(this, R.layout.mm_dashboard_item);
        this.f10353m0 = fVar;
        if (fVar != null) {
            fVar.m8741i().m9960i(true);
            MTActorsAdapter fVar2 = this.f10353m0;
            if (fVar2 != null) {
                LoadMoreModule i = fVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.hj.d
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        MTActorsFragment gVar = MTActorsFragment.this;
                        int i2 = MTActorsFragment.f10350n0;
                        C5964j.m2153e(gVar, "this$0");
                        gVar.m8247o1();
                    }
                };
                i.m9960i(true);
                MTActorsAdapter fVar3 = this.f10353m0;
                if (fVar3 != null) {
                    fVar3.f8760i = new AbstractC2229c() { // from class: tencent.hj.a
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            MTActorsFragment gVar = MTActorsFragment.this;
                            int i3 = MTActorsFragment.f10350n0;
                            C5964j.m2153e(gVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            MTV2Actor mTV2Actor = obj instanceof MTV2Actor ? (MTV2Actor) obj : null;
                            if (mTV2Actor != null) {
                                Context M0 = gVar.m946M0();
                                C5964j.m2154d(M0, "requireContext()");
                                String actor_name = mTV2Actor.getActor_name();
                                C5964j.m2153e(M0, UContent.f3484Q);
                                C5964j.m2153e(actor_name, "param");
                                Intent intent = new Intent(M0, MTVideoActivity.class);
                                intent.putExtra("key_activity_param_1", actor_name);
                                gVar.m926W0(intent);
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
    public final void m8247o1() {
        MTApi.C2458a aVar = MTApi.f10918a;
        Objects.requireNonNull(aVar);
        if (MTApi.C2458a.f10920b != null) {
            final int i = this.f10352l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            MTApi eVar = MTApi.C2458a.f10920b;
            C5964j.m2155c(eVar);
            aVar2.mo1729c(eVar.m8107b(C1555t.f7718a + "/api.php/provide/actor/?ac=detail&pg=" + i).m3712c(C2314b.f10344a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.hj.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MTActorsFragment gVar = MTActorsFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = MTActorsFragment.f10350n0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    MTActorsAdapter fVar = gVar.f10353m0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            MTActorsAdapter fVar2 = gVar.f10353m0;
                            if (fVar2 != null) {
                                fVar2.m8741i().m9963f();
                                MTActorsAdapter fVar3 = gVar.f10353m0;
                                if (fVar3 != null) {
                                    LoadMoreModule.m9962g(fVar3.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i2 == 1) {
                                MTActorsAdapter fVar4 = gVar.f10353m0;
                                if (fVar4 != null) {
                                    fVar4.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                MTActorsAdapter fVar5 = gVar.f10353m0;
                                if (fVar5 != null) {
                                    fVar5.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            gVar.f10352l0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.hj.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MTActorsFragment gVar = MTActorsFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = MTActorsFragment.f10350n0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    MTActorsAdapter fVar = gVar.f10353m0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        MTActorsAdapter fVar2 = gVar.f10353m0;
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
