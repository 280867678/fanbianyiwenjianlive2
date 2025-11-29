package tencent.p448nl;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.p016sg.api.model.SGVideoWrapper;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import tencent.p019a.LoadMoreModule;
import tencent.p095cc.CommonVideoGridSpacingItemDecoration;
import tencent.p127dc.RandomKeywords;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p417ml.C3270a;
import tencent.p417ml.C3271b;
import tencent.p417ml.C3275f;
import tencent.p417ml.C3277h;
import tencent.p417ml.SGHandler;
import tencent.p461o3.AbstractApplicationC3661k;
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

/* renamed from: tencent.nl.f */
/* loaded from: classes.dex */
public final class SGVideoFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f14935q0 = 0;

    /* renamed from: l0 */
    public int f14937l0;

    /* renamed from: n0 */
    public SGVideoAdapter f14939n0;

    /* renamed from: o0 */
    public int f14940o0;

    /* renamed from: k0 */
    public Map<Integer, View> f14936k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f14938m0 = "";

    /* renamed from: p0 */
    public String f14941p0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f14936k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f14938m0 = string;
        int i = m948L0().getInt("key_activity_param_platform");
        this.f14940o0 = i;
        String str = EnumC4689a.m4489b(i).serviceName;
        C5964j.m2154d(str, "of(platform).serviceName");
        this.f14941p0 = str;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14936k0;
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
        return new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f14937l0 = 0;
        m6722o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        SGVideoAdapter eVar = this.f14939n0;
        if (eVar != null) {
            return eVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        int z = (int) OkHttpUtils.m3769z(4);
        return new CommonVideoGridSpacingItemDecoration(z, true, z, z);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f14936k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        SGVideoAdapter eVar = new SGVideoAdapter(this, R.layout.wowo_video_item);
        this.f14939n0 = eVar;
        if (eVar != null) {
            eVar.m8741i().m9960i(true);
            SGVideoAdapter eVar2 = this.f14939n0;
            if (eVar2 != null) {
                LoadMoreModule i = eVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.nl.d
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        SGVideoFragment fVar = SGVideoFragment.this;
                        int i2 = SGVideoFragment.f14935q0;
                        C5964j.m2153e(fVar, "this$0");
                        fVar.m6722o1();
                    }
                };
                i.m9960i(true);
                SGVideoAdapter eVar3 = this.f14939n0;
                if (eVar3 != null) {
                    eVar3.f8760i = new AbstractC2229c() { // from class: tencent.nl.b
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            SGVideoFragment fVar = SGVideoFragment.this;
                            int i3 = SGVideoFragment.f14935q0;
                            C5964j.m2153e(fVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            SGVideoWrapper sGVideoWrapper = obj instanceof SGVideoWrapper ? (SGVideoWrapper) obj : null;
                            if (sGVideoWrapper != null) {
                                SGHandler iVar = SGHandler.f13909a;
                                VideoDetailsActivityV2.m11432D(fVar.m946M0(), new Video(String.valueOf(sGVideoWrapper.getId()), sGVideoWrapper.getVideoName(), sGVideoWrapper.getCover(), SGHandler.m7003b(sGVideoWrapper.getUrl()), fVar.f14941p0, RandomKeywords.m9084c()), Boolean.FALSE, null);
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
    public final void m6722o1() {
        Single kVar;
        final int i = this.f14937l0 + 1;
        CompositeDisposable aVar = this.f9200e0;
        SGHandler iVar = SGHandler.f13909a;
        String str = this.f14938m0;
        C5964j.m2153e(str, "sortId");
        int ordinal = SGHandler.f13910b.ordinal();
        if (ordinal == 28) {
            kVar = AbstractApplicationC3661k.m6427g().mo8102c(str, 50, i * 50).m3712c(C3275f.f13906a);
            C5964j.m2154d(kVar, "fetchSGDao().fetchXRKVid…          }\n            }");
        } else if (ordinal == 30) {
            kVar = AbstractApplicationC3661k.m6427g().mo8101d(str, 50, i * 50).m3712c(C3270a.f13901a);
            C5964j.m2154d(kVar, "fetchSGDao().fetchQKVide…          }\n            }");
        } else if (ordinal != 33) {
            kVar = AbstractApplicationC3661k.m6427g().mo8097h(str, 50, i * 50).m3712c(C3271b.f13902a);
            C5964j.m2154d(kVar, "fetchSGDao().fetchSGVide…          }\n            }");
        } else {
            kVar = AbstractApplicationC3661k.m6427g().mo8103b(str, 50, i * 50).m3712c(C3277h.f13908a);
            C5964j.m2154d(kVar, "fetchSGDao().fetchYTBVid…          }\n            }");
        }
        aVar.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.nl.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                SGVideoFragment fVar = SGVideoFragment.this;
                int i2 = i;
                List list = (List) obj;
                int i3 = SGVideoFragment.f14935q0;
                C5964j.m2153e(fVar, "this$0");
                ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                SGVideoAdapter eVar = fVar.f14939n0;
                if (eVar != null) {
                    eVar.m8741i().m9963f();
                    C5964j.m2154d(list, "it");
                    if (list.isEmpty()) {
                        SGVideoAdapter eVar2 = fVar.f14939n0;
                        if (eVar2 != null) {
                            LoadMoreModule.m9962g(eVar2.m8741i(), false, 1, null);
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }
                    if (i2 == 1) {
                        SGVideoAdapter eVar3 = fVar.f14939n0;
                        if (eVar3 != null) {
                            eVar3.m8735r(list);
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    } else {
                        SGVideoAdapter eVar4 = fVar.f14939n0;
                        if (eVar4 != null) {
                            eVar4.m8747b(list);
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }
                    fVar.f14937l0 = i2;
                    return;
                }
                C5964j.m2147k("adapter");
                throw null;
            }
        }, new AbstractC5960c() { // from class: tencent.nl.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                SGVideoFragment fVar = SGVideoFragment.this;
                Throwable th = (Throwable) obj;
                int i2 = SGVideoFragment.f14935q0;
                C5964j.m2153e(fVar, "this$0");
                ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                SGVideoAdapter eVar = fVar.f14939n0;
                if (eVar != null) {
                    eVar.m8741i().m9963f();
                    SGVideoAdapter eVar2 = fVar.f14939n0;
                    if (eVar2 != null) {
                        LoadMoreModule.m9962g(eVar2.m8741i(), false, 1, null);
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
