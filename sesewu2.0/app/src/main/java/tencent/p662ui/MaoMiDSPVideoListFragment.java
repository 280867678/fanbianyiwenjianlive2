package tencent.p662ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.maomi.dsp.video.MaoMiDSPActivity;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPVideo;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiUserDSPRequest;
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
import tencent.p453nq.RefreshLayout;
import tencent.p538qi.MMApi;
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

/* renamed from: tencent.ui.j */
/* loaded from: classes.dex */
public final class MaoMiDSPVideoListFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f21478r0 = 0;

    /* renamed from: m0 */
    public int f21480m0;

    /* renamed from: p0 */
    public MaoMiDSPVideosListAdapter f21483p0;

    /* renamed from: q0 */
    public int f21484q0;

    /* renamed from: l0 */
    public Map<Integer, View> f21479l0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f21481n0 = "";

    /* renamed from: o0 */
    public String f21482o0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f21479l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f21480m0 = bundle.getInt("key_activity_param_1", 0);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f21481n0 = string;
            String string2 = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f21482o0 = string2;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f21479l0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.ui.f
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                MaoMiDSPVideoListFragment jVar = MaoMiDSPVideoListFragment.this;
                int i = MaoMiDSPVideoListFragment.f21478r0;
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
        this.f21484q0 = 0;
        m3018p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        MaoMiDSPVideosListAdapter kVar = this.f21483p0;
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
        this.f21479l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        MaoMiDSPVideosListAdapter kVar = new MaoMiDSPVideosListAdapter(this, R.layout.xiong_mao_video_list_item);
        this.f21483p0 = kVar;
        if (kVar != null) {
            kVar.m8741i().m9960i(true);
            MaoMiDSPVideosListAdapter kVar2 = this.f21483p0;
            if (kVar2 != null) {
                LoadMoreModule i = kVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.ui.h
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        MaoMiDSPVideoListFragment jVar = MaoMiDSPVideoListFragment.this;
                        int i2 = MaoMiDSPVideoListFragment.f21478r0;
                        C5964j.m2153e(jVar, "this$0");
                        jVar.m3018p1();
                    }
                };
                i.m9960i(true);
                MaoMiDSPVideosListAdapter kVar3 = this.f21483p0;
                if (kVar3 != null) {
                    kVar3.f8760i = new AbstractC2229c() { // from class: tencent.ui.b
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            MaoMiDSPVideoListFragment jVar = MaoMiDSPVideoListFragment.this;
                            int i3 = MaoMiDSPVideoListFragment.f21478r0;
                            C5964j.m2153e(jVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            MaoMiDSPVideo maoMiDSPVideo = obj instanceof MaoMiDSPVideo ? (MaoMiDSPVideo) obj : null;
                            if (maoMiDSPVideo != null) {
                                ActivityC6903p K0 = jVar.m950K0();
                                C5964j.m2154d(K0, "requireActivity()");
                                int i4 = EnumC4689a.ReGouDSP.type;
                                int i5 = jVar.f21480m0;
                                String str = jVar.f21481n0;
                                int id = maoMiDSPVideo.getId();
                                int videoPage = maoMiDSPVideo.getVideoPage();
                                C5964j.m2153e(K0, "activity");
                                C5964j.m2153e(str, "requestParams");
                                Intent intent = new Intent(K0, MaoMiDSPActivity.class);
                                intent.putExtra("key_activity_param_1", i4);
                                intent.putExtra("key_activity_param_2", i5);
                                intent.putExtra("key_activity_param_3", str);
                                intent.putExtra("key_activity_param_4", id);
                                intent.putExtra("key_activity_param_5", videoPage);
                                jVar.m926W0(intent);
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
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ui.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MaoMiDSPVideoListFragment jVar = MaoMiDSPVideoListFragment.this;
                int i = MaoMiDSPVideoListFragment.f21478r0;
                C5964j.m2153e(jVar, "this$0");
                jVar.m950K0().finish();
            }
        });
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f21482o0);
        if (this.f21480m0 == 2) {
            mo59e1(R.id.app_bar).setVisibility(8);
        }
    }

    /* renamed from: p1 */
    public final void m3018p1() {
        MMApi.C4647a aVar = MMApi.f18193a;
        Objects.requireNonNull(aVar);
        if (MMApi.C4647a.f18195b != null) {
            final int i = this.f21484q0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            MaoMiUserDSPRequest maoMiUserDSPRequest = new MaoMiUserDSPRequest(null, null, 0, i, 0, 0, Integer.parseInt(this.f21481n0), 55, null);
            Objects.requireNonNull(aVar);
            MMApi eVar = MMApi.C4647a.f18195b;
            C5964j.m2155c(eVar);
            String s = OkHttpUtils.m3776s(this.f9202g0.m5363h(maoMiUserDSPRequest));
            C5964j.m2154d(s, "encrypt(gson.toJson(request))");
            Single<R> c = eVar.m4507g(s).m3712c(C5607d.f21472a);
            C5964j.m2154d(c, "MMApi.api!!.fetchUserDSP…   it.data.data\n        }");
            aVar2.mo1729c(c.m3712c(C5608e.f21473a).m3712c(new AbstractC5961d() { // from class: tencent.ui.a
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    int i2 = i;
                    List<MaoMiDSPVideo> list = (List) obj;
                    int i3 = MaoMiDSPVideoListFragment.f21478r0;
                    C5964j.m2153e(list, "it");
                    for (MaoMiDSPVideo maoMiDSPVideo : list) {
                        maoMiDSPVideo.setVideoPage(i2);
                    }
                    return list;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ui.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MaoMiDSPVideoListFragment jVar = MaoMiDSPVideoListFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = MaoMiDSPVideoListFragment.f21478r0;
                    C5964j.m2153e(jVar, "this$0");
                    ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                    MaoMiDSPVideosListAdapter kVar = jVar.f21483p0;
                    if (kVar != null) {
                        kVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            MaoMiDSPVideosListAdapter kVar2 = jVar.f21483p0;
                            if (kVar2 != null) {
                                kVar2.m8741i().m9963f();
                                MaoMiDSPVideosListAdapter kVar3 = jVar.f21483p0;
                                if (kVar3 != null) {
                                    LoadMoreModule.m9962g(kVar3.m8741i(), false, 1, null);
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
                            MaoMiDSPVideosListAdapter kVar4 = jVar.f21483p0;
                            if (kVar4 != null) {
                                kVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            MaoMiDSPVideosListAdapter kVar5 = jVar.f21483p0;
                            if (kVar5 != null) {
                                kVar5.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        jVar.f21484q0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.ui.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MaoMiDSPVideoListFragment jVar = MaoMiDSPVideoListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = MaoMiDSPVideoListFragment.f21478r0;
                    C5964j.m2153e(jVar, "this$0");
                    ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                    MaoMiDSPVideosListAdapter kVar = jVar.f21483p0;
                    if (kVar != null) {
                        kVar.m8741i().m9963f();
                        MaoMiDSPVideosListAdapter kVar2 = jVar.f21483p0;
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
