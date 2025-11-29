package tencent.p571rk;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import com.qq.ssw.v2.nidongde.regou.dsp.video.ReGouDSPActivity;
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
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p453nq.RefreshLayout;
import tencent.p478ok.ReGouApi;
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

/* renamed from: tencent.rk.k */
/* loaded from: classes.dex */
public final class ReGouDSPVideoListFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f19981r0 = 0;

    /* renamed from: m0 */
    public int f19983m0;

    /* renamed from: p0 */
    public ReGouDSPVideosListAdapter f19986p0;

    /* renamed from: q0 */
    public int f19987q0;

    /* renamed from: l0 */
    public Map<Integer, View> f19982l0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f19984n0 = "";

    /* renamed from: o0 */
    public String f19985o0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f19982l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f19983m0 = bundle.getInt("key_activity_param_1", 0);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f19984n0 = string;
            String string2 = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f19985o0 = string2;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f19982l0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.rk.e
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                ReGouDSPVideoListFragment kVar = ReGouDSPVideoListFragment.this;
                int i = ReGouDSPVideoListFragment.f19981r0;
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
        this.f19987q0 = 0;
        m3746p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        ReGouDSPVideosListAdapter lVar = this.f19986p0;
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
        this.f19982l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        ReGouDSPVideosListAdapter lVar = new ReGouDSPVideosListAdapter(this, R.layout.xiong_mao_video_list_item);
        this.f19986p0 = lVar;
        if (lVar != null) {
            lVar.m8741i().m9960i(true);
            ReGouDSPVideosListAdapter lVar2 = this.f19986p0;
            if (lVar2 != null) {
                LoadMoreModule i = lVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.rk.g
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        ReGouDSPVideoListFragment kVar = ReGouDSPVideoListFragment.this;
                        int i2 = ReGouDSPVideoListFragment.f19981r0;
                        C5964j.m2153e(kVar, "this$0");
                        kVar.m3746p1();
                    }
                };
                i.m9960i(true);
                ReGouDSPVideosListAdapter lVar3 = this.f19986p0;
                if (lVar3 != null) {
                    lVar3.f8760i = new AbstractC2229c() { // from class: tencent.rk.d
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            ReGouDSPVideoListFragment kVar = ReGouDSPVideoListFragment.this;
                            int i3 = ReGouDSPVideoListFragment.f19981r0;
                            C5964j.m2153e(kVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            ReGouDSPVideo reGouDSPVideo = obj instanceof ReGouDSPVideo ? (ReGouDSPVideo) obj : null;
                            if (reGouDSPVideo != null) {
                                ActivityC6903p K0 = kVar.m950K0();
                                C5964j.m2154d(K0, "requireActivity()");
                                int i4 = EnumC4689a.ReGouDSP.type;
                                int i5 = kVar.f19983m0;
                                String str = kVar.f19984n0;
                                int id = reGouDSPVideo.getId();
                                int videoPage = reGouDSPVideo.getVideoPage();
                                C5964j.m2153e(K0, "activity");
                                C5964j.m2153e(str, "requestParams");
                                Intent intent = new Intent(K0, ReGouDSPActivity.class);
                                intent.putExtra("key_activity_param_1", i4);
                                intent.putExtra("key_activity_param_2", i5);
                                intent.putExtra("key_activity_param_3", str);
                                intent.putExtra("key_activity_param_4", id);
                                intent.putExtra("key_activity_param_5", videoPage);
                                kVar.m926W0(intent);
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
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.rk.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReGouDSPVideoListFragment kVar = ReGouDSPVideoListFragment.this;
                int i = ReGouDSPVideoListFragment.f19981r0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f19985o0);
        if (this.f19983m0 == 2) {
            mo59e1(R.id.app_bar).setVisibility(8);
        }
    }

    /* renamed from: p1 */
    public final void m3746p1() {
        Single kVar;
        ReGouApi.C4179a aVar = ReGouApi.f16492a;
        Objects.requireNonNull(aVar);
        if (ReGouApi.C4179a.f16494b != null) {
            final int i = this.f19987q0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            if (this.f19983m0 == 1) {
                Objects.requireNonNull(aVar);
                ReGouApi nVar = ReGouApi.C4179a.f16494b;
                C5964j.m2155c(nVar);
                kVar = LSJUtil.m6753g(nVar, Integer.parseInt(this.f19984n0), 0, i, 0, 10, null).m3712c(C5197j.f19980a);
                C5964j.m2154d(kVar, "{\n            //点击tag跳转过…a\n            }\n        }");
            } else {
                Objects.requireNonNull(aVar);
                ReGouApi nVar2 = ReGouApi.C4179a.f16494b;
                C5964j.m2155c(nVar2);
                kVar = LSJUtil.m6752h(nVar2, Integer.parseInt(this.f19984n0), 0, 0, i, 0, 22, null).m3712c(C5189b.f19971a);
                C5964j.m2154d(kVar, "{\n            //点击用户头像跳转…a\n            }\n        }");
            }
            aVar2.mo1729c(kVar.m3712c(C5193f.f19976a).m3712c(new AbstractC5961d() { // from class: tencent.rk.h
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    int i2 = i;
                    List<ReGouDSPVideo> list = (List) obj;
                    int i3 = ReGouDSPVideoListFragment.f19981r0;
                    C5964j.m2153e(list, "it");
                    for (ReGouDSPVideo reGouDSPVideo : list) {
                        reGouDSPVideo.setVideoPage(i2);
                    }
                    return list;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.rk.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ReGouDSPVideoListFragment kVar2 = ReGouDSPVideoListFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = ReGouDSPVideoListFragment.f19981r0;
                    C5964j.m2153e(kVar2, "this$0");
                    ((SmartRefreshLayout) kVar2.mo59e1(R.id.refreshLayout)).m11329q();
                    ReGouDSPVideosListAdapter lVar = kVar2.f19986p0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            ReGouDSPVideosListAdapter lVar2 = kVar2.f19986p0;
                            if (lVar2 != null) {
                                lVar2.m8741i().m9963f();
                                ReGouDSPVideosListAdapter lVar3 = kVar2.f19986p0;
                                if (lVar3 != null) {
                                    LoadMoreModule.m9962g(lVar3.m8741i(), false, 1, null);
                                    AnimatorSetCompat.m2317s0("无更多更数据");
                                    return;
                                }
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                        if (i2 == 1) {
                            ReGouDSPVideosListAdapter lVar4 = kVar2.f19986p0;
                            if (lVar4 != null) {
                                lVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            ReGouDSPVideosListAdapter lVar5 = kVar2.f19986p0;
                            if (lVar5 != null) {
                                lVar5.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        kVar2.f19987q0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.rk.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ReGouDSPVideoListFragment kVar2 = ReGouDSPVideoListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = ReGouDSPVideoListFragment.f19981r0;
                    C5964j.m2153e(kVar2, "this$0");
                    ((SmartRefreshLayout) kVar2.mo59e1(R.id.refreshLayout)).m11329q();
                    ReGouDSPVideosListAdapter lVar = kVar2.f19986p0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        ReGouDSPVideosListAdapter lVar2 = kVar2.f19986p0;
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
