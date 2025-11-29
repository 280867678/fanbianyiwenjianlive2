package tencent.p192fd;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p141dq.DividerItemDecoration;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p453nq.RefreshLayout;
import tencent.p546qq.OnRefreshListener;
import tencent.p578rr.SingleSource;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.fd.h0 */
/* loaded from: classes.dex */
public final class InviteUserListFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f9234m0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f9235k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public InviteUserListAdapter f9236l0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f9235k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9235k0;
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
        recyclerView.setBackgroundResource(R.color.black);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.black);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.fd.y
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                InviteUserListFragment h0Var = InviteUserListFragment.this;
                int i = InviteUserListFragment.f9234m0;
                C5964j.m2153e(h0Var, "this$0");
                C5964j.m2153e(fVar, "it");
                h0Var.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.black));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new LinearLayoutManager(m946M0());
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        CompositeDisposable aVar = this.f9200e0;
        AppApiService.C1054a aVar2 = AppApiService.f6004a;
        Objects.requireNonNull(aVar2);
        AppApiService dVar = AppApiService.C1054a.f6006b;
        C5964j.m2155c(dVar);
        SingleSource c = dVar.m9688h(AppApiRequestBuilder.f6002a.m9701a()).m3712c(C1977v.f9253a);
        C5964j.m2154d(c, "AppApiService.api!!\n    …it.data\n                }");
        aVar.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.fd.w
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                InviteUserListFragment h0Var = InviteUserListFragment.this;
                List list = (List) obj;
                int i = InviteUserListFragment.f9234m0;
                C5964j.m2153e(h0Var, "this$0");
                C5964j.m2154d(list, "it");
                InviteUserListAdapter g0Var = h0Var.f9236l0;
                if (g0Var != null) {
                    g0Var.m8735r(list);
                    ((SmartRefreshLayout) h0Var.mo59e1(R.id.refreshLayout)).m11329q();
                    return;
                }
                C5964j.m2147k("adapter");
                throw null;
            }
        }, new AbstractC5960c() { // from class: tencent.fd.x
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                InviteUserListFragment h0Var = InviteUserListFragment.this;
                Throwable th = (Throwable) obj;
                int i = InviteUserListFragment.f9234m0;
                C5964j.m2153e(h0Var, "this$0");
                ((SmartRefreshLayout) h0Var.mo59e1(R.id.refreshLayout)).m11329q();
                AnimatorSetCompat.m2317s0("查询失败");
            }
        }));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        InviteUserListAdapter g0Var = this.f9236l0;
        if (g0Var != null) {
            return g0Var;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        Context M0 = m946M0();
        C5964j.m2154d(M0, "requireContext()");
        return new DividerItemDecoration(M0, R.drawable.line_divider);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f9235k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f9236l0 = new InviteUserListAdapter(this, R.layout.fragment_invite_users_item);
    }
}
