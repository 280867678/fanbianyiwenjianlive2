package tencent.p810zb;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.qq.ssw.v2.account.AccountActivity;
import com.qq.ssw.v2.api.model.AccountV2Response;
import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.model.account.Account;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p159ec.InMemoryRepo;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p686vb.MD5;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p717wb.AbsAccountFragment;
import tencent.p762xp.AccountRepo;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.zb.e */
/* loaded from: classes.dex */
public final class RegisterFragmentV2 extends AbsAccountFragment {

    /* renamed from: i0 */
    public static final /* synthetic */ int f27444i0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f27445h0 = new LinkedHashMap();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_register_v2;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((AppCompatEditText) m104f1(R.id.account_invite_code)).setVisibility(InMemoryRepo.m8890a().f8454f.isEmpty() ^ true ? 0 : 8);
        ((Button) m104f1(R.id.submit_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.zb.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final RegisterFragmentV2 eVar = RegisterFragmentV2.this;
                int i = RegisterFragmentV2.f27444i0;
                C5964j.m2153e(eVar, "this$0");
                final String valueOf = String.valueOf(((AppCompatEditText) eVar.m104f1(R.id.account_name)).getText());
                final String valueOf2 = String.valueOf(((AppCompatEditText) eVar.m104f1(R.id.account_password_repeat)).getText());
                String valueOf3 = String.valueOf(((AppCompatEditText) eVar.m104f1(R.id.account_repeat_password)).getText());
                boolean z = true;
                if (valueOf.length() == 0) {
                    AnimatorSetCompat.m2317s0("请输入帐号");
                } else if (valueOf.length() < 6) {
                    AnimatorSetCompat.m2317s0("帐号长度需要大于6位");
                } else {
                    if (!(valueOf2.length() == 0)) {
                        if (valueOf3.length() != 0) {
                            z = false;
                        }
                        if (!z) {
                            if (valueOf2.length() < 6) {
                                AnimatorSetCompat.m2317s0("密码长度需要大于6位");
                                return;
                            } else if (!C5964j.m2157a(valueOf2, valueOf3)) {
                                AnimatorSetCompat.m2317s0("两次密码输入不一致");
                                return;
                            } else {
                                String valueOf4 = String.valueOf(((AppCompatEditText) eVar.m104f1(R.id.account_invite_code)).getText());
                                eVar.m1797e1();
                                CompositeDisposable aVar = eVar.f9200e0;
                                AppApiService.C1054a aVar2 = AppApiService.f6004a;
                                Objects.requireNonNull(aVar2);
                                AppApiService dVar = AppApiService.C1054a.f6006b;
                                C5964j.m2155c(dVar);
                                AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
                                String a = MD5.m2228a(valueOf2);
                                C5964j.m2154d(a, "encrypt(password)");
                                aVar.mo1729c(aVar2.m9673a(dVar.m9692d(AppApiRequestBuilder.m9699c(cVar, valueOf, a, false, valueOf4, 4))).m3709f(new AbstractC5960c() { // from class: tencent.zb.a
                                    @Override // tencent.p702vr.AbstractC5960c
                                    public final void accept(Object obj) {
                                        String str = valueOf;
                                        String str2 = valueOf2;
                                        RegisterFragmentV2 eVar2 = eVar;
                                        AppApiResponse appApiResponse = (AppApiResponse) obj;
                                        int i2 = RegisterFragmentV2.f27444i0;
                                        C5964j.m2153e(str, "$accountName");
                                        C5964j.m2153e(str2, "$password");
                                        C5964j.m2153e(eVar2, "this$0");
                                        if (appApiResponse.getCode() != 200) {
                                            AnimatorSetCompat.m2317s0(appApiResponse.getMsg());
                                        } else {
                                            AccountRepo.m1210d().m1211c(new Account(str, MD5.m2228a(str2), str));
                                            AccountRepo.m1210d().m1199o((AccountV2Response) appApiResponse.getData());
                                            AnimatorSetCompat.m2317s0("注册成功");
                                            eVar2.m950K0().finish();
                                        }
                                        eVar2.m1798d1();
                                    }
                                }, new AbstractC5960c() { // from class: tencent.zb.b
                                    @Override // tencent.p702vr.AbstractC5960c
                                    public final void accept(Object obj) {
                                        RegisterFragmentV2 eVar2 = RegisterFragmentV2.this;
                                        Throwable th = (Throwable) obj;
                                        int i2 = RegisterFragmentV2.f27444i0;
                                        C5964j.m2153e(eVar2, "this$0");
                                        AnimatorSetCompat.m2317s0("注册失败");
                                        eVar2.m1798d1();
                                    }
                                }));
                                return;
                            }
                        }
                    }
                    AnimatorSetCompat.m2317s0("请输入密码");
                }
            }
        });
        ((TextView) m104f1(R.id.redirect)).setOnClickListener(new View.OnClickListener() { // from class: tencent.zb.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterFragmentV2 eVar = RegisterFragmentV2.this;
                int i = RegisterFragmentV2.f27444i0;
                C5964j.m2153e(eVar, "this$0");
                ActivityC6903p K0 = eVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                eVar.m926W0(AccountActivity.m11621E(K0, 1));
                eVar.m950K0().finish();
            }
        });
    }

    @Override // tencent.p717wb.AbsAccountFragment
    /* renamed from: c1 */
    public void mo105c1() {
        this.f27445h0.clear();
    }

    /* renamed from: f1 */
    public View m104f1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f27445h0;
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
        this.f27445h0.clear();
    }
}
