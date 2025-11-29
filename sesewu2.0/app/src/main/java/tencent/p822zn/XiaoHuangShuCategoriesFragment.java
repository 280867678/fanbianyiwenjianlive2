package tencent.p822zn;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuCategory;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuCategoryResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.video.XiaoHuangShuDSPActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p171eo.XiaoHuangShuRequestHelper;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;
import tencent.p791yn.XiaoHuangShuApi;

/* renamed from: tencent.zn.e */
/* loaded from: classes.dex */
public final class XiaoHuangShuCategoriesFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f27576m0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f27577k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final XiaoHuangShuCategoryAdapter f27578l0 = new XiaoHuangShuCategoryAdapter(R.layout.fg_style_item);

    public XiaoHuangShuCategoriesFragment() {
        EnumC4689a aVar = EnumC4689a.XiaoHuangShu;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f27577k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        m948L0().getInt("key_activity_param_1");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f27577k0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.zn.a
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                XiaoHuangShuCategoriesFragment eVar = XiaoHuangShuCategoriesFragment.this;
                int i = XiaoHuangShuCategoriesFragment.f27576m0;
                C5964j.m2153e(eVar, "this$0");
                C5964j.m2153e(fVar, "it");
                eVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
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
        Objects.requireNonNull(XiaoHuangShuApi.f26622a);
        XiaoHuangShuApi aVar = XiaoHuangShuApi.C7068a.f26624b;
        if (aVar != null) {
            CompositeDisposable aVar2 = this.f9200e0;
            XiaoHuangShuRequestHelper bVar = XiaoHuangShuRequestHelper.f8562a;
            aVar2.mo1729c(aVar.m504e(XiaoHuangShuRequestHelper.m8870a()).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zn.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XiaoHuangShuCategoriesFragment eVar = XiaoHuangShuCategoriesFragment.this;
                    int i = XiaoHuangShuCategoriesFragment.f27576m0;
                    C5964j.m2153e(eVar, "this$0");
                    eVar.f27578l0.m8735r(((XiaoHuangShuCategoryResponse) ((XiaoHuangShuResponse) obj).getData()).getList());
                    ((SmartRefreshLayout) eVar.mo59e1(R.id.refreshLayout)).m11329q();
                    eVar.f27578l0.m8741i().m9963f();
                }
            }, C7274d.f27575a));
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f27578l0;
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
        this.f27577k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f27578l0.f8760i = new AbstractC2229c() { // from class: tencent.zn.c
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                XiaoHuangShuCategoriesFragment eVar = XiaoHuangShuCategoriesFragment.this;
                int i2 = XiaoHuangShuCategoriesFragment.f27576m0;
                C5964j.m2153e(eVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                XiaoHuangShuCategory xiaoHuangShuCategory = obj instanceof XiaoHuangShuCategory ? (XiaoHuangShuCategory) obj : null;
                if (xiaoHuangShuCategory != null) {
                    XiaoHuangShuDSPActivity.C0527a aVar = XiaoHuangShuDSPActivity.f3044s;
                    ActivityC6903p K0 = eVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    eVar.m926W0(aVar.m11407a(K0, EnumC4689a.XiaoHuangShu.type, 2, String.valueOf(xiaoHuangShuCategory.getId()), -1, -1));
                }
            }
        };
    }
}
