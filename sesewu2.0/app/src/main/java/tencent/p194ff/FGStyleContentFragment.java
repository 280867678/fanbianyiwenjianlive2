package tencent.p194ff;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGStyle;
import com.qq.ssw.v2.nidongde.fiftygrey.style.FGStyleDetailActivity;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p453nq.RefreshLayout;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.ff.i */
/* loaded from: classes.dex */
public final class FGStyleContentFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f9268n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f9269k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final FGStyleContentAdapter f9270l0 = new FGStyleContentAdapter(R.layout.fg_style_item);

    /* renamed from: m0 */
    public ArrayList<FGStyle> f9271m0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f9269k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f9271m0 = m948L0().getParcelableArrayList("key_activity_param_1");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9269k0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.ff.a
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                FGStyleContentFragment iVar = FGStyleContentFragment.this;
                int i = FGStyleContentFragment.f9268n0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(fVar, "it");
                iVar.mo55i1(false);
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
        ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11329q();
        this.f9270l0.m8741i().m9963f();
        ArrayList<FGStyle> arrayList = this.f9271m0;
        if (arrayList != null) {
            this.f9270l0.m8735r(arrayList);
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f9270l0;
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
        this.f9269k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f9270l0.f8760i = new AbstractC2229c() { // from class: tencent.ff.b
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                FGStyleContentFragment iVar = FGStyleContentFragment.this;
                int i2 = FGStyleContentFragment.f9268n0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                FGStyle fGStyle = obj instanceof FGStyle ? (FGStyle) obj : null;
                if (fGStyle != null) {
                    ActivityC6903p K0 = iVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    String i3 = C5964j.m2149i("FGStyle716", Integer.valueOf(fGStyle.getId()));
                    String name = fGStyle.getName();
                    C5964j.m2153e(K0, "activity");
                    C5964j.m2153e(i3, "path");
                    C5964j.m2153e(name, "categoryTitle");
                    Intent intent = new Intent(K0, FGStyleDetailActivity.class);
                    intent.putExtra("key_activity_param_1", i3);
                    intent.putExtra("key_activity_param_2", name);
                    iVar.m926W0(intent);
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
