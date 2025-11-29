package tencent.p383li;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuNovel;
import com.qq.ssw.v2.nidongde.novel_reader.NovelReaderActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p228gi.ManManLuApi;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.li.p */
/* loaded from: classes.dex */
public final class ManManLuNovelListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f13434o0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f13435k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final ManManLuNovellListAdapter f13436l0 = new ManManLuNovellListAdapter(this, R.layout.man_man_lu_novel_item);

    /* renamed from: m0 */
    public int f13437m0;

    /* renamed from: n0 */
    public int f13438n0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f13435k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f13438n0 = m948L0().getInt("NOVEL_TYPE_KEY");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13435k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.white));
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
        return new LinearLayoutManager(m946M0());
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f13437m0 = 0;
        m7145o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f13436l0;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f13435k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f13436l0.m8741i().m9960i(true);
        LoadMoreModule i = this.f13436l0.m8741i();
        i.f5110a = new OnLoadMoreListener() { // from class: tencent.li.f
            @Override // tencent.p244h3.OnLoadMoreListener
            /* renamed from: a */
            public final void mo82a() {
                ManManLuNovelListFragment pVar = ManManLuNovelListFragment.this;
                int i2 = ManManLuNovelListFragment.f13434o0;
                C5964j.m2153e(pVar, "this$0");
                pVar.m7145o1();
            }
        };
        i.m9960i(true);
        this.f13436l0.f8760i = new AbstractC2229c() { // from class: tencent.li.i
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                ManManLuNovelListFragment pVar = ManManLuNovelListFragment.this;
                int i3 = ManManLuNovelListFragment.f13434o0;
                C5964j.m2153e(pVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                ManManLuNovel manManLuNovel = obj instanceof ManManLuNovel ? (ManManLuNovel) obj : null;
                if (manManLuNovel != null) {
                    ActivityC6903p K0 = pVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    pVar.m926W0(NovelReaderActivity.m11504C(K0, EnumC4689a.ManManLu_Novel.type, manManLuNovel.getNovelUrl()));
                }
            }
        };
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m7145o1() {
        ManManLuApi.C2165a aVar = ManManLuApi.f9900a;
        Objects.requireNonNull(aVar);
        if (ManManLuApi.C2165a.f9902b != null) {
            final int i = this.f13437m0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            ManManLuApi aVar3 = ManManLuApi.C2165a.f9902b;
            C5964j.m2155c(aVar3);
            aVar2.mo1729c(aVar3.m8406l(0, this.f13438n0, 1, 16, i).m3712c(C3119h.f13424a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.li.j
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ManManLuNovelListFragment pVar = ManManLuNovelListFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = ManManLuNovelListFragment.f13434o0;
                    C5964j.m2153e(pVar, "this$0");
                    ((SmartRefreshLayout) pVar.mo59e1(R.id.refreshLayout)).m11329q();
                    pVar.f13436l0.m8741i().m9963f();
                    C5964j.m2154d(list, "it");
                    if (i2 == 1) {
                        pVar.f13436l0.m8735r(list);
                    } else {
                        pVar.f13436l0.m8747b(list);
                    }
                    pVar.f13437m0 = i2;
                }
            }, new AbstractC5960c() { // from class: tencent.li.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ManManLuNovelListFragment pVar = ManManLuNovelListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = ManManLuNovelListFragment.f13434o0;
                    C5964j.m2153e(pVar, "this$0");
                    ((SmartRefreshLayout) pVar.mo59e1(R.id.refreshLayout)).m11329q();
                    pVar.f13436l0.m8741i().m9963f();
                    LoadMoreModule.m9962g(pVar.f13436l0.m8741i(), false, 1, null);
                    AnimatorSetCompat.m2317s0("无更多更数据");
                }
            }));
        }
    }
}
