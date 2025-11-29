package tencent.p328jp;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.youshou.main.YouShouMainActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1515a1;
import tencent.p191fc.BaseFragment;
import tencent.p266hp.YouShouApi;
import tencent.p542qm.EnumC4689a;
import tencent.p605sn.XJUtil;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.jp.a */
/* loaded from: classes.dex */
public final class YouShouLaunchFragment extends BaseFragment {

    /* renamed from: f0 */
    public Map<Integer, View> f12010f0 = new LinkedHashMap();

    public YouShouLaunchFragment() {
        C5964j.m2154d(YouShouLaunchFragment.class.getSimpleName(), "YouShouLaunchFragment::class.java.simpleName");
        EnumC4689a aVar = EnumC4689a.YouShou;
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f12010f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.wqsq_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        String str;
        Objects.requireNonNull(YouShouApi.f10406a);
        if (YouShouApi.C2342a.f10408b == null) {
            AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
            m950K0().finish();
            return;
        }
        Objects.requireNonNull(SPRepo.m1193e());
        String str2 = "";
        String string = SPRepo.f25592c.f6189a.getString("sp_you_shou_device_id", str2);
        C5964j.m2154d(string, "deviceId");
        if (string.length() == 0) {
            Context M0 = m946M0();
            try {
                str = Build.getSerial();
            } catch (Exception unused) {
                str = str2;
            }
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(Settings.Secure.getString(M0.getContentResolver(), "android_id"));
                sb.append(str);
                sb.append(Build.BRAND);
                sb.append(Build.MODEL);
                sb.append(Build.VERSION.SDK_INT);
                sb.append(Build.DISPLAY);
                sb.append(Build.DEVICE);
                sb.append(Build.PRODUCT);
                sb.append(Build.CPU_ABI);
                sb.append(Build.CPU_ABI2);
                sb.append(Build.HOST);
                sb.append(Build.ID);
                sb.append(Build.VERSION.INCREMENTAL);
                sb.append(XJUtil.m3455w());
                sb.append("d2f36ab1-d350-4f53-9703-e9b6fa735236");
                sb.append(System.currentTimeMillis());
                sb.append((System.currentTimeMillis() + str2).substring(2, 10));
                sb.append(' ');
                str2 = XJUtil.m3477a(sb.toString());
            } catch (Exception unused2) {
            }
            Objects.requireNonNull(SPRepo.m1193e());
            SharedPreferencesUtil dVar = SPRepo.f25592c;
            dVar.f6190b.putString("sp_you_shou_device_id", str2);
            dVar.f6190b.apply();
            string = str2;
        }
        C5964j.m2154d(string, "deviceId");
        C1515a1.f7523f = XJUtil.m3454x(16);
        C1515a1.f7520c = string;
        ActivityC6903p K0 = m950K0();
        C5964j.m2154d(K0, "requireActivity()");
        C5964j.m2153e(K0, "activity");
        m926W0(new Intent(K0, YouShouMainActivity.class));
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        m948L0().getInt("key_activity_param_platform");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f12010f0.clear();
    }
}
