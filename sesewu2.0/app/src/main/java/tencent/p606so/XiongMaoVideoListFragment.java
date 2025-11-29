package tencent.p606so;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.qq.ssw.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPActivity;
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
import tencent.p358ko.XiongMaoApi;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.so.m */
/* loaded from: classes.dex */
public final class XiongMaoVideoListFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f20373r0 = 0;

    /* renamed from: m0 */
    public int f20375m0;

    /* renamed from: p0 */
    public XiongMaoDSPVideosListAdapter f20378p0;

    /* renamed from: q0 */
    public int f20379q0;

    /* renamed from: l0 */
    public Map<Integer, View> f20374l0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f20376n0 = "";

    /* renamed from: o0 */
    public String f20377o0 = "";

    /* renamed from: q1 */
    public static final XiongMaoVideoListFragment m3450q1(int i, String str, String str2) {
        C5964j.m2153e(str, "param");
        C5964j.m2153e(str2, "navTitle");
        XiongMaoVideoListFragment mVar = new XiongMaoVideoListFragment();
        Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
        e.putString("key_activity_param_3", str2);
        mVar.m936R0(e);
        return mVar;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20374l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f20375m0 = bundle.getInt("key_activity_param_1", 0);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f20376n0 = string;
            String string2 = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f20377o0 = string2;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20374l0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.so.h
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                XiongMaoVideoListFragment mVar = XiongMaoVideoListFragment.this;
                int i = XiongMaoVideoListFragment.f20373r0;
                C5964j.m2153e(mVar, "this$0");
                C5964j.m2153e(fVar, "it");
                mVar.mo55i1(false);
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
        this.f20379q0 = 0;
        m3451p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        XiongMaoDSPVideosListAdapter lVar = this.f20378p0;
        if (lVar != null) {
            return lVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration(1, false, 0, 0, 12);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20374l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        XiongMaoDSPVideosListAdapter lVar = new XiongMaoDSPVideosListAdapter(this, R.layout.xiong_mao_video_list_item);
        this.f20378p0 = lVar;
        if (lVar != null) {
            lVar.m8741i().m9960i(true);
            XiongMaoDSPVideosListAdapter lVar2 = this.f20378p0;
            if (lVar2 != null) {
                LoadMoreModule i = lVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.so.k
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        XiongMaoVideoListFragment mVar = XiongMaoVideoListFragment.this;
                        int i2 = XiongMaoVideoListFragment.f20373r0;
                        C5964j.m2153e(mVar, "this$0");
                        mVar.m3451p1();
                    }
                };
                i.m9960i(true);
                XiongMaoDSPVideosListAdapter lVar3 = this.f20378p0;
                if (lVar3 != null) {
                    lVar3.f8760i = new AbstractC2229c() { // from class: tencent.so.d
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            XiongMaoVideoListFragment mVar = XiongMaoVideoListFragment.this;
                            int i3 = XiongMaoVideoListFragment.f20373r0;
                            C5964j.m2153e(mVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            XiongMaoVideo xiongMaoVideo = obj instanceof XiongMaoVideo ? (XiongMaoVideo) obj : null;
                            if (xiongMaoVideo != null) {
                                ActivityC6903p K0 = mVar.m950K0();
                                C5964j.m2154d(K0, "requireActivity()");
                                int i4 = EnumC4689a.XiongMaoDSP.type;
                                int i5 = mVar.f20375m0;
                                mVar.m926W0(XiongMaoDSPActivity.m11401C(K0, i4, (i5 == 0 || i5 == 1) ? 1 : 2, mVar.f20376n0, xiongMaoVideo.getId(), xiongMaoVideo.getVideoPage()));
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
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.so.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiongMaoVideoListFragment mVar = XiongMaoVideoListFragment.this;
                int i = XiongMaoVideoListFragment.f20373r0;
                C5964j.m2153e(mVar, "this$0");
                mVar.m950K0().finish();
            }
        });
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f20377o0);
        if (this.f20375m0 == 2) {
            mo59e1(R.id.app_bar).setVisibility(8);
        }
    }

    /* renamed from: p1 */
    public final void m3451p1() {
        Single kVar;
        XiongMaoApi.C2979a aVar = XiongMaoApi.f12943a;
        Objects.requireNonNull(aVar);
        if (XiongMaoApi.C2979a.f12945b != null) {
            final int i = this.f20379q0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            int i2 = this.f20375m0;
            if (i2 == 0) {
                Objects.requireNonNull(aVar);
                XiongMaoApi aVar3 = XiongMaoApi.C2979a.f12945b;
                C5964j.m2155c(aVar3);
                kVar = aVar3.m7333d(i, this.f20376n0).m3712c(C5363i.f20368a);
                C5964j.m2154d(kVar, "{\n            //点击tag跳转过…}\n            }\n        }");
            } else if (i2 == 2) {
                Objects.requireNonNull(aVar);
                XiongMaoApi aVar4 = XiongMaoApi.C2979a.f12945b;
                C5964j.m2155c(aVar4);
                kVar = XJUtil.m3464n(aVar4, i, 0, 2, null).m3712c(C5361g.f20366a).m3712c(C5359e.f20364a);
                C5964j.m2154d(kVar, "{\n            XiongMaoAp…}\n            }\n        }");
            } else {
                Objects.requireNonNull(aVar);
                XiongMaoApi aVar5 = XiongMaoApi.C2979a.f12945b;
                C5964j.m2155c(aVar5);
                kVar = aVar5.m7334c(this.f20376n0, -1, i).m3712c(C5356b.f20361a);
                C5964j.m2154d(kVar, "{\n            //点击用户头像跳转…}\n            }\n        }");
            }
            aVar2.mo1729c(kVar.m3712c(new AbstractC5961d() { // from class: tencent.so.a
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    int i3 = i;
                    List<XiongMaoVideo> list = (List) obj;
                    int i4 = XiongMaoVideoListFragment.f20373r0;
                    C5964j.m2153e(list, "it");
                    for (XiongMaoVideo xiongMaoVideo : list) {
                        xiongMaoVideo.setVideoPage(i3);
                    }
                    return list;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.so.j
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XiongMaoVideoListFragment mVar = XiongMaoVideoListFragment.this;
                    int i3 = i;
                    List list = (List) obj;
                    int i4 = XiongMaoVideoListFragment.f20373r0;
                    C5964j.m2153e(mVar, "this$0");
                    ((SmartRefreshLayout) mVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XiongMaoDSPVideosListAdapter lVar = mVar.f20378p0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            XiongMaoDSPVideosListAdapter lVar2 = mVar.f20378p0;
                            if (lVar2 != null) {
                                lVar2.m8741i().m9963f();
                                XiongMaoDSPVideosListAdapter lVar3 = mVar.f20378p0;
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
                            if (i3 == 1) {
                                XiongMaoDSPVideosListAdapter lVar4 = mVar.f20378p0;
                                if (lVar4 != null) {
                                    lVar4.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                XiongMaoDSPVideosListAdapter lVar5 = mVar.f20378p0;
                                if (lVar5 != null) {
                                    lVar5.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            mVar.f20379q0 = i3;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.so.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XiongMaoVideoListFragment mVar = XiongMaoVideoListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i3 = XiongMaoVideoListFragment.f20373r0;
                    C5964j.m2153e(mVar, "this$0");
                    ((SmartRefreshLayout) mVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XiongMaoDSPVideosListAdapter lVar = mVar.f20378p0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        XiongMaoDSPVideosListAdapter lVar2 = mVar.f20378p0;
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
