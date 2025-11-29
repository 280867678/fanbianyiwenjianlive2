package tencent.p724wi;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.engine.maomi.model.novel.MaoMiNovelHomeRequest;
import com.qq.ssw.v2.nidongde.maomi.model.MMNovelModel;
import com.qq.ssw.v2.nidongde.novel_reader.NovelReaderActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p538qi.MMApi;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tencent.p768y0.ActivityC6903p;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.wi.j */
/* loaded from: classes.dex */
public final class NovelListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f23761o0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f23762k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final NovelListAdapter f23763l0 = new NovelListAdapter(this, R.layout.mm_novel_item);

    /* renamed from: m0 */
    public int f23764m0;

    /* renamed from: n0 */
    public int f23765n0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f23762k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f23765n0 = m948L0().getInt("NOVEL_TYPE_KEY");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f23762k0;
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
        return new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 4 : 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 2.0f, true);
        }
        this.f23764m0 = 0;
        m1773o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f23763l0;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(15.0f), false, 0, 0, 14);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f23762k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f23763l0.m8741i().m9960i(true);
        LoadMoreModule i = this.f23763l0.m8741i();
        i.f5110a = new OnLoadMoreListener() { // from class: tencent.wi.f
            @Override // tencent.p244h3.OnLoadMoreListener
            /* renamed from: a */
            public final void mo82a() {
                NovelListFragment jVar = NovelListFragment.this;
                int i2 = NovelListFragment.f23761o0;
                C5964j.m2153e(jVar, "this$0");
                jVar.m1773o1();
            }
        };
        i.m9960i(true);
        this.f23763l0.f8760i = new AbstractC2229c() { // from class: tencent.wi.c
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                NovelListFragment jVar = NovelListFragment.this;
                int i3 = NovelListFragment.f23761o0;
                C5964j.m2153e(jVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                MMNovelModel mMNovelModel = obj instanceof MMNovelModel ? (MMNovelModel) obj : null;
                if (mMNovelModel != null) {
                    ActivityC6903p K0 = jVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    jVar.m926W0(NovelReaderActivity.m11504C(K0, EnumC4689a.MaoMiNovel.type, mMNovelModel.getUrl()));
                }
            }
        };
    }

    /* renamed from: o1 */
    public final void m1773o1() {
        MMApi.C4647a aVar = MMApi.f18193a;
        Objects.requireNonNull(aVar);
        if (MMApi.C4647a.f18195b != null) {
            final int i = this.f23764m0 + 1;
            MaoMiNovelHomeRequest maoMiNovelHomeRequest = new MaoMiNovelHomeRequest(this.f23765n0, i);
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            MMApi eVar = MMApi.C4647a.f18195b;
            C5964j.m2155c(eVar);
            String s = OkHttpUtils.m3776s(this.f9202g0.m5363h(maoMiNovelHomeRequest));
            C5964j.m2154d(s, "encrypt(gson.toJson(request))");
            aVar2.mo1729c(eVar.m4508f(s).m3723h(C6216g.f23759a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.wi.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    NovelListFragment jVar = NovelListFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = NovelListFragment.f23761o0;
                    C5964j.m2153e(jVar, "this$0");
                    ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                    jVar.f23763l0.m8741i().m9963f();
                    C5964j.m2154d(list, "it");
                    if (i2 == 1) {
                        jVar.f23763l0.m8735r(list);
                    } else {
                        jVar.f23763l0.m8747b(list);
                    }
                    jVar.f23764m0 = i2;
                }
            }, new AbstractC5960c() { // from class: tencent.wi.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    NovelListFragment jVar = NovelListFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = NovelListFragment.f23761o0;
                    C5964j.m2153e(jVar, "this$0");
                    ((SmartRefreshLayout) jVar.mo59e1(R.id.refreshLayout)).m11329q();
                    jVar.f23763l0.m8741i().m9963f();
                    LoadMoreModule.m9962g(jVar.f23763l0.m8741i(), false, 1, null);
                    AnimatorSetCompat.m2317s0("无更多更数据");
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }
}
