package tencent.p192fd;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatEditText;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p191fc.BaseFragment;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;

/* renamed from: tencent.fd.z */
/* loaded from: classes.dex */
public final class BindInviteCodeFragment extends BaseFragment {

    /* renamed from: g0 */
    public static final /* synthetic */ int f9257g0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f9258f0 = new LinkedHashMap();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_bind_invite_code;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((Button) m8573c1(R.id.submit_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.fd.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindInviteCodeFragment zVar = BindInviteCodeFragment.this;
                int i = BindInviteCodeFragment.f9257g0;
                C5964j.m2153e(zVar, "this$0");
                String valueOf = String.valueOf(((AppCompatEditText) zVar.m8573c1(R.id.invite_code)).getText());
                if (valueOf.length() == 0) {
                    AnimatorSetCompat.m2317s0("请输入邀请码");
                    return;
                }
                CompositeDisposable aVar = zVar.f9200e0;
                AppApiService.C1054a aVar2 = AppApiService.f6004a;
                Objects.requireNonNull(aVar2);
                AppApiService dVar = AppApiService.C1054a.f6006b;
                C5964j.m2155c(dVar);
                AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
                C5964j.m2153e(valueOf, "inviteCode");
                JSONObject d = cVar.m9698d();
                d.put("inviteCode", valueOf);
                aVar.mo1729c(aVar2.m9673a(dVar.m9676t(cVar.m9697e(d))).m3709f(C1952a.f9207a, C1955c.f9210a));
            }
        });
    }

    /* renamed from: c1 */
    public View m8573c1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9258f0;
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

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f9258f0.clear();
    }
}
