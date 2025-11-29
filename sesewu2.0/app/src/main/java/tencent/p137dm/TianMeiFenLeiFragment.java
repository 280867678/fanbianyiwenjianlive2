package tencent.p137dm;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeFenLei;
import com.qq.ssw.v2.nidongde.tianmei_fake.video.videolist.TianMeiFakeVideoListActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p105cm.TianMeiFakeHandler;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p486os.C4211b;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p820zl.TianMeiFakeApi;

/* renamed from: tencent.dm.f */
/* loaded from: classes.dex */
public final class TianMeiFenLeiFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f8010n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f8011k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public int f8012l0;

    /* renamed from: m0 */
    public TianMeiFenLeiAdapter f8013m0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f8011k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("LT_VIDEOS_PATH_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f8011k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.you_shou_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), 3);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f8012l0 = 0;
        Objects.requireNonNull(TianMeiFakeApi.f27558a);
        TianMeiFakeApi iVar = TianMeiFakeApi.C7263a.f27560b;
        if (iVar != null) {
            final int i = this.f8012l0 + 1;
            CompositeDisposable aVar = this.f9200e0;
            C5964j.m2155c(iVar);
            aVar.mo1729c(iVar.m73i(TianMeiFakeHandler.f6988a.m9342a(C4211b.m5263h(new Tuples("type", "1")))).m3712c(C1639a.f8004a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.dm.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    TianMeiFenLeiFragment fVar = TianMeiFenLeiFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = TianMeiFenLeiFragment.f8010n0;
                    C5964j.m2153e(fVar, "this$0");
                    ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                    TianMeiFenLeiAdapter eVar = fVar.f8013m0;
                    if (eVar != null) {
                        eVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            TianMeiFenLeiAdapter eVar2 = fVar.f8013m0;
                            if (eVar2 != null) {
                                LoadMoreModule.m9962g(eVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        if (i2 == 1) {
                            TianMeiFenLeiAdapter eVar3 = fVar.f8013m0;
                            if (eVar3 != null) {
                                eVar3.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            TianMeiFenLeiAdapter eVar4 = fVar.f8013m0;
                            if (eVar4 != null) {
                                eVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        fVar.f8012l0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.dm.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    TianMeiFenLeiFragment fVar = TianMeiFenLeiFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = TianMeiFenLeiFragment.f8010n0;
                    C5964j.m2153e(fVar, "this$0");
                    ((SmartRefreshLayout) fVar.mo59e1(R.id.refreshLayout)).m11329q();
                    TianMeiFenLeiAdapter eVar = fVar.f8013m0;
                    if (eVar != null) {
                        eVar.m8741i().m9963f();
                        TianMeiFenLeiAdapter eVar2 = fVar.f8013m0;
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        TianMeiFenLeiAdapter eVar = this.f8013m0;
        if (eVar != null) {
            return eVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), true, (int) OkHttpUtils.m3777r(4.0f), 0, 8);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f8011k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        TianMeiFenLeiAdapter eVar = new TianMeiFenLeiAdapter(this, R.layout.tian_mei_fake_fen_lei_item);
        this.f8013m0 = eVar;
        eVar.f8760i = new AbstractC2229c() { // from class: tencent.dm.d
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                TianMeiFenLeiFragment fVar = TianMeiFenLeiFragment.this;
                int i2 = TianMeiFenLeiFragment.f8010n0;
                C5964j.m2153e(fVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                TianMeiFakeFenLei tianMeiFakeFenLei = obj instanceof TianMeiFakeFenLei ? (TianMeiFakeFenLei) obj : null;
                if (tianMeiFakeFenLei != null) {
                    Context M0 = fVar.m946M0();
                    C5964j.m2154d(M0, "requireContext()");
                    fVar.m926W0(TianMeiFakeVideoListActivity.m11444C(M0, "DATA_FROM_ZHUAN_TI_AND_FEN_LEI", tianMeiFakeFenLei.getId()));
                }
            }
        };
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }
}
