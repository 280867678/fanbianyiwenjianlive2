package tencent.p196fh;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
import com.qq.ssw.v2.nidongde.lailiao.main.LaiLiaoDSPActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p037ah.LaiLiaoApi;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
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

/* renamed from: tencent.fh.j */
/* loaded from: classes.dex */
public final class LaiLiaoDSPVideoListFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f9293r0 = 0;

    /* renamed from: m0 */
    public int f9295m0;

    /* renamed from: p0 */
    public LaiLiaoDSPVideosListAdapter f9298p0;

    /* renamed from: q0 */
    public int f9299q0;

    /* renamed from: l0 */
    public Map<Integer, View> f9294l0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f9296n0 = "";

    /* renamed from: o0 */
    public String f9297o0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f9294l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f9295m0 = bundle.getInt("key_activity_param_1", 0);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f9296n0 = string;
            String string2 = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f9297o0 = string2;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9294l0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.fh.d
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                LaiLiaoDSPVideoListFragment jVar = LaiLiaoDSPVideoListFragment.this;
                int i = LaiLiaoDSPVideoListFragment.f9293r0;
                C5964j.m2153e(jVar, "this$0");
                C5964j.m2153e(fVar, "it");
                jVar.mo55i1(false);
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
        this.f9299q0 = 0;
        m8561p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        LaiLiaoDSPVideosListAdapter kVar = this.f9298p0;
        if (kVar != null) {
            return kVar;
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
        this.f9294l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        LaiLiaoDSPVideosListAdapter kVar = new LaiLiaoDSPVideosListAdapter(this, R.layout.xiong_mao_video_list_item);
        this.f9298p0 = kVar;
        if (kVar != null) {
            kVar.m8741i().m9960i(true);
            LaiLiaoDSPVideosListAdapter kVar2 = this.f9298p0;
            if (kVar2 != null) {
                LoadMoreModule i = kVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.fh.a
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        LaiLiaoDSPVideoListFragment jVar = LaiLiaoDSPVideoListFragment.this;
                        int i2 = LaiLiaoDSPVideoListFragment.f9293r0;
                        C5964j.m2153e(jVar, "this$0");
                        jVar.m8561p1();
                    }
                };
                i.m9960i(true);
                LaiLiaoDSPVideosListAdapter kVar3 = this.f9298p0;
                if (kVar3 != null) {
                    kVar3.f8760i = new AbstractC2229c() { // from class: tencent.fh.c
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            LaiLiaoDSPVideoListFragment jVar = LaiLiaoDSPVideoListFragment.this;
                            int i3 = LaiLiaoDSPVideoListFragment.f9293r0;
                            C5964j.m2153e(jVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            LaiLiaoVideo laiLiaoVideo = obj instanceof LaiLiaoVideo ? (LaiLiaoVideo) obj : null;
                            if (laiLiaoVideo != null) {
                                LaiLiaoDSPActivity.C0495a aVar = LaiLiaoDSPActivity.f2821s;
                                ActivityC6903p K0 = jVar.m950K0();
                                C5964j.m2154d(K0, "requireActivity()");
                                jVar.m926W0(aVar.m11557a(K0, EnumC4689a.LAI_LIAO.type, jVar.f9295m0, jVar.f9296n0, laiLiaoVideo.getId(), laiLiaoVideo.getVideoPage()));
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
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.fh.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LaiLiaoDSPVideoListFragment jVar = LaiLiaoDSPVideoListFragment.this;
                int i = LaiLiaoDSPVideoListFragment.f9293r0;
                C5964j.m2153e(jVar, "this$0");
                jVar.m950K0().finish();
            }
        });
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f9297o0);
        if (this.f9295m0 == 2) {
            mo59e1(R.id.app_bar).setVisibility(8);
        }
    }

    /* renamed from: p1 */
    public final void m8561p1() {
        LaiLiaoApi.C0896a aVar = LaiLiaoApi.f5511a;
        Objects.requireNonNull(aVar);
        if (LaiLiaoApi.C0896a.f5513b != null) {
            final int i = this.f9299q0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            LaiLiaoApi aVar3 = LaiLiaoApi.C0896a.f5513b;
            C5964j.m2155c(aVar3);
            Single c = OkHttpUtils.m3798D(aVar3, null, null, null, this.f9296n0, i, 7, null).m3712c(C1998g.f9290a);
            C5964j.m2154d(c, "LaiLiaoApi.api!!\n       …   ).map { it.data.info }");
            aVar2.mo1729c(c.m3712c(new AbstractC5961d() { // from class: tencent.fh.h
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    int i2 = i;
                    List<LaiLiaoVideo> list = (List) obj;
                    int i3 = LaiLiaoDSPVideoListFragment.f9293r0;
                    C5964j.m2153e(list, "it");
                    for (LaiLiaoVideo laiLiaoVideo : list) {
                        laiLiaoVideo.setVideoPage(i2);
                    }
                    return list;
                }
            }).m3712c(C1996e.f9287a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.fh.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LaiLiaoDSPVideoListFragment jVar = LaiLiaoDSPVideoListFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = LaiLiaoDSPVideoListFragment.f9293r0;
                    C5964j.m2153e(jVar, "this$0");
                    ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                    LaiLiaoDSPVideosListAdapter kVar = jVar.f9298p0;
                    if (kVar != null) {
                        kVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            LaiLiaoDSPVideosListAdapter kVar2 = jVar.f9298p0;
                            if (kVar2 != null) {
                                kVar2.m8741i().m9963f();
                                LaiLiaoDSPVideosListAdapter kVar3 = jVar.f9298p0;
                                if (kVar3 != null) {
                                    LoadMoreModule.m9962g(kVar3.m8741i(), false, 1, null);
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
                                LaiLiaoDSPVideosListAdapter kVar4 = jVar.f9298p0;
                                if (kVar4 != null) {
                                    kVar4.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                LaiLiaoDSPVideosListAdapter kVar5 = jVar.f9298p0;
                                if (kVar5 != null) {
                                    kVar5.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            jVar.f9299q0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.fh.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LaiLiaoDSPVideoListFragment jVar = LaiLiaoDSPVideoListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = LaiLiaoDSPVideoListFragment.f9293r0;
                    C5964j.m2153e(jVar, "this$0");
                    ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                    LaiLiaoDSPVideosListAdapter kVar = jVar.f9298p0;
                    if (kVar != null) {
                        kVar.m8741i().m9963f();
                        LaiLiaoDSPVideosListAdapter kVar2 = jVar.f9298p0;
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
