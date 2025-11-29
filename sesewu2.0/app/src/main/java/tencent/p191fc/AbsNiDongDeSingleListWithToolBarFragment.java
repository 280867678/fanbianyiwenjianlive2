package tencent.p191fc;

import android.view.View;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: tencent.fc.h */
/* loaded from: classes.dex */
public abstract class AbsNiDongDeSingleListWithToolBarFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: k0 */
    public Map<Integer, View> f9199k0 = new LinkedHashMap();

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_ni_dong_de_common_single_list_with_toolbar;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        mo92o1();
        super.mo47a1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f9199k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9199k0;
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public /* synthetic */ void mo39l0() {
        super.mo39l0();
        mo45c1();
    }

    /* renamed from: o1 */
    public void mo92o1() {
    }
}
