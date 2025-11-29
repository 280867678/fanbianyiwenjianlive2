package tencent.p032ac;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.qq.ssw.v2.account.AccountActivity;
import com.qq.ssw.v2.model.account.Account;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p703vs.C5964j;
import tencent.p717wb.AbsAccountFragment;
import tencent.p762xp.AccountRepo;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.ac.c */
/* loaded from: classes.dex */
public final class ShowAccountFragment extends AbsAccountFragment {

    /* renamed from: i0 */
    public static final /* synthetic */ int f5459i0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f5460h0 = new LinkedHashMap();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_show_temp_account;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Account j = AccountRepo.m1210d().m1204j();
        ((AppCompatTextView) m9887f1(R.id.temp_account)).setText(j.userName);
        ((AppCompatTextView) m9887f1(R.id.temp_pw)).setText(j.password);
        ((Button) m9887f1(R.id.submit_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ac.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShowAccountFragment cVar = ShowAccountFragment.this;
                int i = ShowAccountFragment.f5459i0;
                C5964j.m2153e(cVar, "this$0");
                cVar.m950K0().finish();
            }
        });
        ((TextView) m9887f1(R.id.redirect)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ac.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShowAccountFragment cVar = ShowAccountFragment.this;
                int i = ShowAccountFragment.f5459i0;
                C5964j.m2153e(cVar, "this$0");
                ActivityC6903p K0 = cVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                cVar.m926W0(AccountActivity.m11621E(K0, 2));
                cVar.m950K0().finish();
            }
        });
    }

    @Override // tencent.p717wb.AbsAccountFragment
    /* renamed from: c1 */
    public void mo105c1() {
        this.f5460h0.clear();
    }

    /* renamed from: f1 */
    public View m9887f1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f5460h0;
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

    @Override // tencent.p717wb.AbsAccountFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f5460h0.clear();
    }
}
