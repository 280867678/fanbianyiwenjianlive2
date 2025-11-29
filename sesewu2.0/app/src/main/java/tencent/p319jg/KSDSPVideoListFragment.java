package tencent.p319jg;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideo;
import com.qq.ssw.v2.nidongde.p012ks.dsp.play.KSDSPActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment;
import tencent.p226gg.KSApi;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p474og.KSHandler;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.jg.k */
/* loaded from: classes.dex */
public final class KSDSPVideoListFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f11895r0 = 0;

    /* renamed from: m0 */
    public int f11897m0;

    /* renamed from: p0 */
    public KSDSPVideosListAdapter f11900p0;

    /* renamed from: q0 */
    public int f11901q0;

    /* renamed from: l0 */
    public Map<Integer, View> f11896l0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f11898n0 = "";

    /* renamed from: o0 */
    public String f11899o0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f11896l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f11897m0 = bundle.getInt("key_activity_param_1", 0);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f11898n0 = string;
            String string2 = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f11899o0 = string2;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f11896l0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.fg_action_bar_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.jg.f
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                KSDSPVideoListFragment kVar = KSDSPVideoListFragment.this;
                int i = KSDSPVideoListFragment.f11895r0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(fVar, "it");
                kVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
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
        this.f11901q0 = 0;
        m7707p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        KSDSPVideosListAdapter lVar = this.f11900p0;
        if (lVar != null) {
            return lVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3769z(2), false, 0, 0, 12);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f11896l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        KSDSPVideosListAdapter lVar = new KSDSPVideosListAdapter(this, R.layout.ks_dsp_video_list_item);
        this.f11900p0 = lVar;
        if (lVar != null) {
            lVar.m8741i().m9960i(true);
            KSDSPVideosListAdapter lVar2 = this.f11900p0;
            if (lVar2 != null) {
                LoadMoreModule i = lVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.jg.d
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        KSDSPVideoListFragment kVar = KSDSPVideoListFragment.this;
                        int i2 = KSDSPVideoListFragment.f11895r0;
                        C5964j.m2153e(kVar, "this$0");
                        kVar.m7707p1();
                    }
                };
                i.m9960i(true);
                KSDSPVideosListAdapter lVar3 = this.f11900p0;
                if (lVar3 != null) {
                    lVar3.f8760i = new AbstractC2229c() { // from class: tencent.jg.a
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            KSDSPVideoListFragment kVar = KSDSPVideoListFragment.this;
                            int i3 = KSDSPVideoListFragment.f11895r0;
                            C5964j.m2153e(kVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            KSVideo kSVideo = obj instanceof KSVideo ? (KSVideo) obj : null;
                            if (kSVideo != null) {
                                ActivityC6903p K0 = kVar.m950K0();
                                C5964j.m2154d(K0, "requireActivity()");
                                kVar.m926W0(KSDSPActivity.m11562C(K0, EnumC4689a.KS_DSP.type, kVar.f11897m0, kVar.f11898n0, kSVideo.getId(), kSVideo.getVideoPage()));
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: o1 */
    public void mo92o1() {
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jg.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KSDSPVideoListFragment kVar = KSDSPVideoListFragment.this;
                int i = KSDSPVideoListFragment.f11895r0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f11899o0);
        if (this.f11897m0 == 2) {
            mo59e1(R.id.app_bar).setVisibility(8);
        }
    }

    /* renamed from: p1 */
    public final void m7707p1() {
        Single kVar;
        Single i;
        Single k;
        Single f;
        KSApi.C2158a aVar = KSApi.f9886a;
        Objects.requireNonNull(aVar);
        if (KSApi.C2158a.f9888b != null) {
            final int i2 = this.f11901q0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            int i3 = this.f11897m0;
            if (i3 == 1) {
                KSRequest b = KSHandler.m5331b(i2, this.f11898n0);
                Objects.requireNonNull(aVar);
                KSApi iVar = KSApi.C2158a.f9888b;
                C5964j.m2155c(iVar);
                f = iVar.m8423f(b.getTimestamp(), b.getData(), b.getSign(), (r12 & 8) != 0 ? "v1" : null);
                kVar = f.m3712c(C2719i.f11893a);
                C5964j.m2154d(kVar, "{\n            //点击tag跳转过…map { it.data }\n        }");
            } else if (i3 == 2) {
                KSRequest a = KSHandler.m5332a(i2);
                Objects.requireNonNull(aVar);
                KSApi iVar2 = KSApi.C2158a.f9888b;
                C5964j.m2155c(iVar2);
                k = iVar2.m8418k(a.getTimestamp(), a.getData(), a.getSign(), (r12 & 8) != 0 ? "v1" : null);
                kVar = k.m3712c(C2715e.f11889a);
                C5964j.m2154d(kVar, "{\n            val reques… it.data.list }\n        }");
            } else {
                KSRequest c = KSHandler.m5330c(i2, this.f11898n0);
                Objects.requireNonNull(aVar);
                KSApi iVar3 = KSApi.C2158a.f9888b;
                C5964j.m2155c(iVar3);
                i = iVar3.m8420i(c.getTimestamp(), c.getData(), c.getSign(), (r12 & 8) != 0 ? "v1" : null);
                kVar = i.m3712c(C2712b.f11885a);
                C5964j.m2154d(kVar, "{\n            //点击用户头像跳转…map { it.data }\n        }");
            }
            aVar2.mo1729c(kVar.m3712c(new AbstractC5961d() { // from class: tencent.jg.j
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    int i4 = i2;
                    List<KSVideo> list = (List) obj;
                    int i5 = KSDSPVideoListFragment.f11895r0;
                    C5964j.m2153e(list, "it");
                    for (KSVideo kSVideo : list) {
                        kSVideo.setVideoPage(i4);
                    }
                    return list;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.jg.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KSDSPVideoListFragment kVar2 = KSDSPVideoListFragment.this;
                    int i4 = i2;
                    List list = (List) obj;
                    int i5 = KSDSPVideoListFragment.f11895r0;
                    C5964j.m2153e(kVar2, "this$0");
                    ((SmartRefreshLayout) kVar2.mo59e1(R.id.refreshLayout)).m11329q();
                    KSDSPVideosListAdapter lVar = kVar2.f11900p0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            KSDSPVideosListAdapter lVar2 = kVar2.f11900p0;
                            if (lVar2 != null) {
                                lVar2.m8741i().m9963f();
                                KSDSPVideosListAdapter lVar3 = kVar2.f11900p0;
                                if (lVar3 != null) {
                                    LoadMoreModule.m9962g(lVar3.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i4 == 1) {
                                KSDSPVideosListAdapter lVar4 = kVar2.f11900p0;
                                if (lVar4 != null) {
                                    lVar4.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                KSDSPVideosListAdapter lVar5 = kVar2.f11900p0;
                                if (lVar5 != null) {
                                    lVar5.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            kVar2.f11901q0 = i4;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.jg.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KSDSPVideoListFragment kVar2 = KSDSPVideoListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i4 = KSDSPVideoListFragment.f11895r0;
                    C5964j.m2153e(kVar2, "this$0");
                    ((SmartRefreshLayout) kVar2.mo59e1(R.id.refreshLayout)).m11329q();
                    KSDSPVideosListAdapter lVar = kVar2.f11900p0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        KSDSPVideosListAdapter lVar2 = kVar2.f11900p0;
                        if (lVar2 != null) {
                            LoadMoreModule.m9962g(lVar2.m8741i(), false, 1, null);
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
