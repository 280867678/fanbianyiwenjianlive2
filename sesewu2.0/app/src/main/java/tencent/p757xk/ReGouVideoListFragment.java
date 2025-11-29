package tencent.p757xk;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p478ok.ReGouApi;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.xk.i */
/* loaded from: classes.dex */
public final class ReGouVideoListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f25505p0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f25506k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public ReGouVideoListAdapter f25507l0;

    /* renamed from: m0 */
    public int f25508m0;

    /* renamed from: n0 */
    public String f25509n0;

    /* renamed from: o0 */
    public String f25510o0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f25506k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f25509n0 = string;
        if (string == null) {
            C5964j.m2147k("navInfo");
            throw null;
        } else if (!C5964j.m2157a(string, "%E6%8E%92%E8%A1%8C")) {
            String str = this.f25509n0;
            if (str == null) {
                C5964j.m2147k("navInfo");
                throw null;
            } else if (!C5964j.m2157a(str, "%E6%9C%80%E6%96%B0")) {
                String str2 = this.f25509n0;
                if (str2 != null) {
                    List p = C0969e.m9836p(str2, new String[]{","}, false, 0, 6);
                    this.f25509n0 = (String) p.get(0);
                    this.f25510o0 = (String) p.get(1);
                    return;
                }
                C5964j.m2147k("navInfo");
                throw null;
            }
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f25506k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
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
        return new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 4 : 3);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f25508m0 = 0;
        m1227o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        ReGouVideoListAdapter hVar = this.f25507l0;
        if (hVar != null) {
            return hVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), true, 0, 0, 12);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f25506k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        ReGouVideoListAdapter hVar = new ReGouVideoListAdapter(this, R.layout.re_gou_index_video_item);
        this.f25507l0 = hVar;
        if (hVar != null) {
            hVar.m8741i().m9960i(true);
            ReGouVideoListAdapter hVar2 = this.f25507l0;
            if (hVar2 != null) {
                LoadMoreModule i = hVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.xk.c
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        ReGouVideoListFragment iVar = ReGouVideoListFragment.this;
                        int i2 = ReGouVideoListFragment.f25505p0;
                        C5964j.m2153e(iVar, "this$0");
                        iVar.m1227o1();
                    }
                };
                i.m9960i(true);
                ReGouVideoListAdapter hVar3 = this.f25507l0;
                if (hVar3 != null) {
                    hVar3.f8760i = new AbstractC2229c() { // from class: tencent.xk.f
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            ReGouVideoListFragment iVar = ReGouVideoListFragment.this;
                            int i3 = ReGouVideoListFragment.f25505p0;
                            C5964j.m2153e(iVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            ReGouDSPVideo reGouDSPVideo = obj instanceof ReGouDSPVideo ? (ReGouDSPVideo) obj : null;
                            if (reGouDSPVideo != null) {
                                VideoDetailsActivityV2.m11432D(iVar.m946M0(), new Video(reGouDSPVideo.getCode(), reGouDSPVideo.getName(), reGouDSPVideo.getPoster(), reGouDSPVideo.getPlayUrl(), EnumC4689a.ReGouGuoNei.serviceName, reGouDSPVideo.getKw()), Boolean.FALSE, null);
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m1227o1() {
        Single kVar;
        ReGouApi.C4179a aVar = ReGouApi.f16492a;
        Objects.requireNonNull(aVar);
        if (ReGouApi.C4179a.f16494b != null) {
            final int i = this.f25508m0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            String str = this.f25509n0;
            if (str != null) {
                if (C5964j.m2157a(str, "%E6%9C%80%E6%96%B0") ? true : C5964j.m2157a(str, "%E6%8E%92%E8%A1%8C")) {
                    Objects.requireNonNull(aVar);
                    ReGouApi nVar = ReGouApi.C4179a.f16494b;
                    C5964j.m2155c(nVar);
                    String str2 = this.f25509n0;
                    if (str2 != null) {
                        kVar = nVar.m5310f(1 ^ (C5964j.m2157a(str2, "%E6%9C%80%E6%96%B0") ? 1 : 0), i, 20).m3712c(C6800e.f25501a);
                        C5964j.m2154d(kVar, "{\n                ReGouA…          }\n            }");
                    } else {
                        C5964j.m2147k("navInfo");
                        throw null;
                    }
                } else {
                    Objects.requireNonNull(aVar);
                    ReGouApi nVar2 = ReGouApi.C4179a.f16494b;
                    C5964j.m2155c(nVar2);
                    String str3 = this.f25510o0;
                    if (str3 != null) {
                        kVar = nVar2.m5312d(str3, i, 20).m3712c(C6797b.f25497a);
                        C5964j.m2154d(kVar, "{\n                ReGouA…          }\n            }");
                    } else {
                        C5964j.m2147k("tuiJianDetailRequestParam");
                        throw null;
                    }
                }
                aVar2.mo1729c(kVar.m3712c(C6802g.f25503a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.xk.d
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ReGouVideoListFragment iVar = ReGouVideoListFragment.this;
                        int i2 = i;
                        List list = (List) obj;
                        int i3 = ReGouVideoListFragment.f25505p0;
                        C5964j.m2153e(iVar, "this$0");
                        ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ReGouVideoListAdapter hVar = iVar.f25507l0;
                        if (hVar != null) {
                            hVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            if (list.isEmpty()) {
                                ReGouVideoListAdapter hVar2 = iVar.f25507l0;
                                if (hVar2 != null) {
                                    LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                if (i2 == 1) {
                                    ReGouVideoListAdapter hVar3 = iVar.f25507l0;
                                    if (hVar3 != null) {
                                        hVar3.m8735r(list);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                } else {
                                    ReGouVideoListAdapter hVar4 = iVar.f25507l0;
                                    if (hVar4 != null) {
                                        hVar4.m8747b(list);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                }
                                iVar.f25508m0 = i2;
                            }
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }
                }, new AbstractC5960c() { // from class: tencent.xk.a
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        ReGouVideoListFragment iVar = ReGouVideoListFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = ReGouVideoListFragment.f25505p0;
                        C5964j.m2153e(iVar, "this$0");
                        ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                        ReGouVideoListAdapter hVar = iVar.f25507l0;
                        if (hVar != null) {
                            hVar.m8741i().m9963f();
                            ReGouVideoListAdapter hVar2 = iVar.f25507l0;
                            if (hVar2 != null) {
                                LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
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
                return;
            }
            C5964j.m2147k("navInfo");
            throw null;
        }
    }
}
