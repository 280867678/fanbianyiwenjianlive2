package tencent.p160ed;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.api.model.GiftCard;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p141dq.DividerItemDecoration;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p453nq.RefreshLayout;
import tencent.p546qq.OnRefreshListener;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;

/* renamed from: tencent.ed.d */
/* loaded from: classes.dex */
public final class GiftCardFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f8462n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f8463k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public GiftCardAdapter f8464l0;

    /* renamed from: m0 */
    public ArrayList<GiftCard> f8465m0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f8463k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            ArrayList<GiftCard> parcelableArrayList = bundle.getParcelableArrayList("key_activity_param_1");
            C5964j.m2155c(parcelableArrayList);
            C5964j.m2154d(parcelableArrayList, "getParcelableArrayList(A…t.KEY_ACTIVITY_PARAM_1)!!");
            this.f8465m0 = parcelableArrayList;
        }
        ArrayList<GiftCard> arrayList = this.f8465m0;
        if (arrayList == null) {
            C5964j.m2147k("giftCards");
            throw null;
        } else if (arrayList.isEmpty()) {
            AnimatorSetCompat.m2317s0("配置获取失败,请稍后重试");
            m950K0().finish();
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f8463k0;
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
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.ed.b
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                GiftCardFragment dVar = GiftCardFragment.this;
                int i = GiftCardFragment.f8462n0;
                C5964j.m2153e(dVar, "this$0");
                C5964j.m2153e(fVar, "it");
                dVar.mo55i1(false);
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
        ArrayList<GiftCard> arrayList = this.f8465m0;
        if (arrayList != null) {
            GiftCardAdapter cVar = this.f8464l0;
            if (cVar != null) {
                cVar.m8735r(arrayList);
                ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11329q();
                return;
            }
            C5964j.m2147k("adapter");
            throw null;
        }
        C5964j.m2147k("giftCards");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        GiftCardAdapter cVar = this.f8464l0;
        if (cVar != null) {
            return cVar;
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
        this.f8463k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f8464l0 = new GiftCardAdapter(this, R.layout.fragment_gift_card_item);
    }
}
