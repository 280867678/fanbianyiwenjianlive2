package tencent.p191fc;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p453nq.RefreshLayout;
import tencent.p546qq.OnRefreshListener;
import tencent.p703vs.C5964j;

/* renamed from: tencent.fc.g */
/* loaded from: classes.dex */
public abstract class AbsNiDongDeSingleListFragment extends BaseNiDongDeFragment {

    /* renamed from: j0 */
    public static final /* synthetic */ int f9196j0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f9197h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public boolean f9198i0 = true;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_ni_dong_de_common_single_list;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        mo52l1();
        RecyclerView recyclerView = (RecyclerView) mo59e1(R.id.rv_content);
        C5964j.m2154d(recyclerView, "rv_content");
        mo58f1(recyclerView);
        ((RecyclerView) mo59e1(R.id.rv_content)).setLayoutManager(mo56h1());
        RecyclerView.AbstractC0168n k1 = mo53k1();
        if (k1 != null) {
            ((RecyclerView) mo59e1(R.id.rv_content)).addItemDecoration(k1);
        }
        ((RecyclerView) mo59e1(R.id.rv_content)).setAdapter((RecyclerView.AbstractC0158g) mo54j1());
        mo1237m1();
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) mo59e1(R.id.refreshLayout);
        C5964j.m2154d(smartRefreshLayout, "refreshLayout");
        mo57g1(smartRefreshLayout);
        ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).f3321l0 = new OnRefreshListener() { // from class: tencent.fc.a
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                AbsNiDongDeSingleListFragment gVar = AbsNiDongDeSingleListFragment.this;
                int i = AbsNiDongDeSingleListFragment.f9196j0;
                C5964j.m2153e(gVar, "this$0");
                C5964j.m2153e(fVar, "it");
                gVar.mo55i1(false);
            }
        };
        if (!mo81n1()) {
            mo55i1(true);
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f9197h0.clear();
    }

    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9197h0;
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

    /* renamed from: f1 */
    public void mo58f1(RecyclerView recyclerView) {
        C5964j.m2153e(recyclerView, "recyclerView");
    }

    /* renamed from: g1 */
    public abstract void mo57g1(SmartRefreshLayout smartRefreshLayout);

    /* renamed from: h1 */
    public abstract RecyclerView.AbstractC0169o mo56h1();

    /* renamed from: i1 */
    public abstract void mo55i1(boolean z);

    /* renamed from: j1 */
    public abstract Object mo54j1();

    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public /* synthetic */ void mo39l0() {
        super.mo39l0();
        mo45c1();
    }

    /* renamed from: l1 */
    public abstract void mo52l1();

    /* renamed from: m1 */
    public void mo1237m1() {
    }

    /* renamed from: n1 */
    public boolean mo81n1() {
        return false;
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        if (this.f9198i0) {
            this.f9198i0 = false;
            if (mo81n1()) {
                mo55i1(true);
            }
        }
    }
}
