package tencent.p817zi;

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
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p095cc.CommonVideoGridSpacingItemDecoration;
import tencent.p127dc.RandomKeywords;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p417ml.SGHandler;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p755xi.MieHuoGuanApi;

/* renamed from: tencent.zi.g */
/* loaded from: classes.dex */
public final class MieHuoGuanVideoFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f27511q0 = 0;

    /* renamed from: l0 */
    public int f27513l0;

    /* renamed from: n0 */
    public MieHuoGuanVideoAdapter f27515n0;

    /* renamed from: o0 */
    public int f27516o0;

    /* renamed from: k0 */
    public Map<Integer, View> f27512k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f27514m0 = "";

    /* renamed from: p0 */
    public String f27517p0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f27512k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f27514m0 = string;
        int i = m948L0().getInt("key_activity_param_platform");
        this.f27516o0 = i;
        String str = EnumC4689a.m4489b(i).serviceName;
        C5964j.m2154d(str, "of(platform).serviceName");
        this.f27517p0 = str;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f27512k0;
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
        this.f27513l0 = 0;
        m90o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        MieHuoGuanVideoAdapter fVar = this.f27515n0;
        if (fVar != null) {
            return fVar;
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
        this.f27512k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        MieHuoGuanVideoAdapter fVar = new MieHuoGuanVideoAdapter(this, R.layout.wowo_video_item);
        this.f27515n0 = fVar;
        if (fVar != null) {
            fVar.m8741i().m9960i(true);
            MieHuoGuanVideoAdapter fVar2 = this.f27515n0;
            if (fVar2 != null) {
                LoadMoreModule i = fVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.zi.d
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        MieHuoGuanVideoFragment gVar = MieHuoGuanVideoFragment.this;
                        int i2 = MieHuoGuanVideoFragment.f27511q0;
                        C5964j.m2153e(gVar, "this$0");
                        gVar.m90o1();
                    }
                };
                i.m9960i(true);
                MieHuoGuanVideoAdapter fVar3 = this.f27515n0;
                if (fVar3 != null) {
                    fVar3.f8760i = new AbstractC2229c() { // from class: tencent.zi.a
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            MieHuoGuanVideoFragment gVar = MieHuoGuanVideoFragment.this;
                            int i3 = MieHuoGuanVideoFragment.f27511q0;
                            C5964j.m2153e(gVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            SGVideoWrapper sGVideoWrapper = obj instanceof SGVideoWrapper ? (SGVideoWrapper) obj : null;
                            if (sGVideoWrapper != null) {
                                SGHandler iVar = SGHandler.f13909a;
                                VideoDetailsActivityV2.m11432D(gVar.m946M0(), new Video(String.valueOf(sGVideoWrapper.getId()), sGVideoWrapper.getVideoName(), sGVideoWrapper.getCover(), SGHandler.m7003b(sGVideoWrapper.getUrl()), gVar.f27517p0, RandomKeywords.m9084c()), Boolean.FALSE, null);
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
    public final void m90o1() {
        final int i = this.f27513l0 + 1;
        Objects.requireNonNull(MieHuoGuanApi.f25461a);
        MieHuoGuanApi aVar = MieHuoGuanApi.C6785a.f25463b;
        if (aVar != null) {
            this.f9200e0.mo1729c(aVar.m1233a(this.f27514m0, i).m3712c(C7235b.f27505a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zi.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MieHuoGuanVideoFragment gVar = MieHuoGuanVideoFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = MieHuoGuanVideoFragment.f27511q0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    MieHuoGuanVideoAdapter fVar = gVar.f27515n0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            MieHuoGuanVideoAdapter fVar2 = gVar.f27515n0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        if (i2 == 1) {
                            MieHuoGuanVideoAdapter fVar3 = gVar.f27515n0;
                            if (fVar3 != null) {
                                fVar3.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            MieHuoGuanVideoAdapter fVar4 = gVar.f27515n0;
                            if (fVar4 != null) {
                                fVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        gVar.f27513l0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.zi.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    MieHuoGuanVideoFragment gVar = MieHuoGuanVideoFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = MieHuoGuanVideoFragment.f27511q0;
                    C5964j.m2153e(gVar, "this$0");
                    ((SmartRefreshLayout) gVar.mo59e1(R.id.refreshLayout)).m11329q();
                    MieHuoGuanVideoAdapter fVar = gVar.f27515n0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        MieHuoGuanVideoAdapter fVar2 = gVar.f27515n0;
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
