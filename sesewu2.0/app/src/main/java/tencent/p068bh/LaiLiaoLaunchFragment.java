package tencent.p068bh;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.lailiao.main.LaiLiaoDSPActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p037ah.LaiLiaoApi;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1549q;
import tencent.p164eh.LaiLiaoHeaderEncryptUtil;
import tencent.p164eh.LaiLiaoLoginKeyEncryptUtil;
import tencent.p191fc.BaseFragment;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Unit;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.bh.d */
/* loaded from: classes.dex */
public final class LaiLiaoLaunchFragment extends BaseFragment {

    /* renamed from: h0 */
    public static final /* synthetic */ int f6063h0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f6064f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public int f6065g0 = EnumC4689a.LAI_LIAO.type;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Map<Integer, View> map = this.f6064f0;
        View view = map.get(Integer.valueOf((int) R.id.root));
        view = null;
        if (view == null) {
            View view2 = this.f25994P;
            if (view2 != null && (view = view2.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view);
            }
        }
        ((ConstraintLayout) view).setBackgroundResource(R.drawable.lai_liao_launch);
        Objects.requireNonNull(SPRepo.m1193e());
        String string = SPRepo.f25592c.f6189a.getString("sp_lai_liao_device_id", "");
        C5964j.m2154d(string, "deviceID");
        if (string.length() == 0) {
            string = XJUtil.m3454x(16);
            Objects.requireNonNull(SPRepo.m1193e());
            SharedPreferencesUtil dVar = SPRepo.f25592c;
            dVar.f6190b.putString("sp_lai_liao_device_id", string);
            dVar.f6190b.apply();
        }
        C1549q.f7685b = string;
        Objects.requireNonNull(LaiLiaoApi.f5511a);
        LaiLiaoApi aVar = LaiLiaoApi.C0896a.f5513b;
        if (aVar != null) {
            String str = C1549q.f7685b;
            String a = LaiLiaoLoginKeyEncryptUtil.m8880a(LaiLiaoLoginKeyEncryptUtil.m8880a("android") + LaiLiaoLoginKeyEncryptUtil.m8880a(str) + LaiLiaoLoginKeyEncryptUtil.m8880a(""));
            StringBuilder V = outline.m3644V("10001", "-");
            V.append(System.currentTimeMillis() / 1000);
            V.append("-#15gaesdaswqAsadsa$eqerk");
            C1549q.f7689f = LaiLiaoHeaderEncryptUtil.m8881a(V.toString());
            CompositeDisposable aVar2 = this.f9200e0;
            String str2 = C1549q.f7685b;
            C5964j.m2154d(str2, "DEVICE_ID");
            C5964j.m2154d(a, "key");
            aVar2.mo1729c(aVar.m9880a("Login.TemUserLogin", "android", str2, "", a).m3712c(C1087c.f6062a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.bh.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LaiLiaoLaunchFragment dVar2 = LaiLiaoLaunchFragment.this;
                    Unit mVar = (Unit) obj;
                    int i = LaiLiaoLaunchFragment.f6063h0;
                    C5964j.m2153e(dVar2, "this$0");
                    LaiLiaoDSPActivity.C0495a aVar3 = LaiLiaoDSPActivity.f2821s;
                    ActivityC6903p K0 = dVar2.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    dVar2.m926W0(aVar3.m11557a(K0, dVar2.f6065g0, -1, "", "", -1));
                    dVar2.m950K0().finish();
                }
            }, new AbstractC5960c() { // from class: tencent.bh.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LaiLiaoLaunchFragment dVar2 = LaiLiaoLaunchFragment.this;
                    int i = LaiLiaoLaunchFragment.f6063h0;
                    C5964j.m2153e(dVar2, "this$0");
                    ((Throwable) obj).printStackTrace();
                    AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
                    dVar2.m950K0().finish();
                }
            }));
        }
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f6065g0 = m948L0().getInt("key_activity_param_1");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f6064f0.clear();
    }
}
