package tencent.p779yb;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatEditText;
import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.model.account.Account;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p686vb.MD5;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p717wb.AbsAccountFragment;
import tencent.p762xp.AccountRepo;

/* renamed from: tencent.yb.d */
/* loaded from: classes.dex */
public final class ResetPasswordFragmentV2 extends AbsAccountFragment {

    /* renamed from: i0 */
    public static final /* synthetic */ int f26451i0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f26452h0 = new LinkedHashMap();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_reset_pwd_v2;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((Button) m547f1(R.id.submit_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.yb.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final ResetPasswordFragmentV2 dVar = ResetPasswordFragmentV2.this;
                int i = ResetPasswordFragmentV2.f26451i0;
                C5964j.m2153e(dVar, "this$0");
                final String valueOf = String.valueOf(((AppCompatEditText) dVar.m547f1(R.id.account_password)).getText());
                String valueOf2 = String.valueOf(((AppCompatEditText) dVar.m547f1(R.id.account_password_repeat)).getText());
                if (valueOf.length() == 0) {
                    AnimatorSetCompat.m2317s0("请输入密码");
                } else if (valueOf.length() < 6) {
                    AnimatorSetCompat.m2317s0("密码长度需要大于6位");
                } else if (!C5964j.m2157a(valueOf2, valueOf)) {
                    AnimatorSetCompat.m2317s0("两次密码输入不一致");
                } else {
                    dVar.m1797e1();
                    final Account j = AccountRepo.m1210d().m1204j();
                    CompositeDisposable aVar = dVar.f9200e0;
                    AppApiService.C1054a aVar2 = AppApiService.f6004a;
                    Objects.requireNonNull(aVar2);
                    AppApiService dVar2 = AppApiService.C1054a.f6006b;
                    C5964j.m2155c(dVar2);
                    AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
                    String str = j.userName;
                    C5964j.m2154d(str, "account.userName");
                    int i2 = AccountRepo.m1210d().f25578a;
                    String str2 = j.password;
                    C5964j.m2154d(str2, "account.password");
                    String a = MD5.m2228a(valueOf);
                    C5964j.m2154d(a, "encrypt(password)");
                    C5964j.m2153e(str, "userName");
                    C5964j.m2153e(str2, "oldPwd");
                    C5964j.m2153e(a, "newPwd");
                    JSONObject d = cVar.m9698d();
                    d.put("userName", str);
                    d.put("userId", i2);
                    d.put("oldPwd", str2);
                    d.put("newPwd", a);
                    aVar.mo1729c(aVar2.m9673a(dVar2.m9681o(cVar.m9697e(d))).m3709f(new AbstractC5960c() { // from class: tencent.yb.b
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            Account account = Account.this;
                            String str3 = valueOf;
                            ResetPasswordFragmentV2 dVar3 = dVar;
                            AppApiResponse appApiResponse = (AppApiResponse) obj;
                            int i3 = ResetPasswordFragmentV2.f26451i0;
                            C5964j.m2153e(str3, "$password");
                            C5964j.m2153e(dVar3, "this$0");
                            if (appApiResponse.getCode() != 200) {
                                AnimatorSetCompat.m2317s0(appApiResponse.getMsg());
                            } else {
                                AccountRepo.m1210d().m1211c(new Account(account.userName, MD5.m2228a(str3), account.userName));
                                AnimatorSetCompat.m2317s0("密码修改成功");
                                dVar3.m950K0().finish();
                            }
                            dVar3.m1798d1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.yb.a
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            ResetPasswordFragmentV2 dVar3 = ResetPasswordFragmentV2.this;
                            Throwable th = (Throwable) obj;
                            int i3 = ResetPasswordFragmentV2.f26451i0;
                            C5964j.m2153e(dVar3, "this$0");
                            AnimatorSetCompat.m2317s0("密码修改失败");
                            dVar3.m1798d1();
                        }
                    }));
                }
            }
        });
    }

    @Override // tencent.p717wb.AbsAccountFragment
    /* renamed from: c1 */
    public void mo105c1() {
        this.f26452h0.clear();
    }

    /* renamed from: f1 */
    public View m547f1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f26452h0;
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
        this.f26452h0.clear();
    }
}
