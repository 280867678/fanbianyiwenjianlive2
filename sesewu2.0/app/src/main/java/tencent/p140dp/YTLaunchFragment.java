package tencent.p140dp;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTLoginResponse;
import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTResponse;
import com.qq.ssw.v2.nidongde.yingtao.main.YTMainActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p108cp.YTApi;
import tencent.p127dc.C1564x0;
import tencent.p191fc.BaseFragment;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p455ns.Unit;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p542qm.EnumC4689a;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.dp.g */
/* loaded from: classes.dex */
public final class YTLaunchFragment extends BaseFragment {

    /* renamed from: g0 */
    public static final /* synthetic */ int f8048g0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f8049f0 = new LinkedHashMap();

    public YTLaunchFragment() {
        C5964j.m2154d(YTLaunchFragment.class.getSimpleName(), "YTLaunchFragment::class.java.simpleName");
        EnumC4689a aVar = EnumC4689a.YT;
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f8049f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.yt_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        YTApi.C1430a aVar = YTApi.f7026a;
        Objects.requireNonNull(aVar);
        if (YTApi.C1430a.f7028b == null) {
            m9028d1();
            return;
        }
        Objects.requireNonNull(SPRepo.m1193e());
        String string = SPRepo.f25592c.f6189a.getString("sp_yt_device_id", "");
        Objects.requireNonNull(SPRepo.m1193e());
        Tuples fVar = new Tuples(string, SPRepo.f25592c.f6189a.getString("sp_yt_device_token", ""));
        String str = (String) fVar.m6701b();
        int length = ((String) fVar.m6702a()).length();
        boolean z = true;
        if (!(length == 0)) {
            if (str.length() != 0) {
                z = false;
            }
            if (!z) {
                C1564x0.f7782g = str;
                m9029c1();
                return;
            }
        }
        final String uuid = UUID.nameUUIDFromBytes(Settings.System.getString(AbstractApplicationC3661k.f15444c.getContentResolver(), "android_id").getBytes()).toString();
        C5964j.m2154d(uuid, "generateDeviceId()");
        Objects.requireNonNull(aVar);
        YTApi iVar = YTApi.C1430a.f7028b;
        if (iVar == null) {
            m9028d1();
            return;
        }
        CompositeDisposable aVar2 = this.f9200e0;
        C5964j.m2155c(iVar);
        C5964j.m2154d("android", "XX_DEVICE_TYPE");
        aVar2.mo1729c(iVar.m9333b(uuid, "android").m3712c(new AbstractC5961d() { // from class: tencent.dp.a
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                String str2 = uuid;
                YTLaunchFragment gVar = this;
                YTResponse yTResponse = (YTResponse) obj;
                int i = YTLaunchFragment.f8048g0;
                C5964j.m2153e(str2, "$deviceId");
                C5964j.m2153e(gVar, "this$0");
                C5964j.m2153e(yTResponse, "it");
                Objects.requireNonNull(SPRepo.m1193e());
                SharedPreferencesUtil dVar = SPRepo.f25592c;
                dVar.f6190b.putString("sp_yt_device_id", str2);
                dVar.f6190b.apply();
                SPRepo e = SPRepo.m1193e();
                String token = ((YTLoginResponse) yTResponse.getData()).getToken();
                Objects.requireNonNull(e);
                SharedPreferencesUtil dVar2 = SPRepo.f25592c;
                dVar2.f6190b.putString("sp_yt_device_token", token);
                dVar2.f6190b.apply();
                String token2 = ((YTLoginResponse) yTResponse.getData()).getToken();
                if (token2 != null) {
                    C1564x0.f7782g = token2;
                }
                return Unit.f15028a;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.dp.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                YTLaunchFragment gVar = YTLaunchFragment.this;
                Unit mVar = (Unit) obj;
                int i = YTLaunchFragment.f8048g0;
                C5964j.m2153e(gVar, "this$0");
                gVar.m9029c1();
            }
        }, new AbstractC5960c() { // from class: tencent.dp.f
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                YTLaunchFragment gVar = YTLaunchFragment.this;
                Throwable th = (Throwable) obj;
                int i = YTLaunchFragment.f8048g0;
                C5964j.m2153e(gVar, "this$0");
                gVar.m9028d1();
            }
        }));
    }

    /* renamed from: c1 */
    public final void m9029c1() {
        YTApi.C1430a aVar = YTApi.f7026a;
        Objects.requireNonNull(aVar);
        if (YTApi.C1430a.f7028b == null) {
            m9028d1();
            return;
        }
        CompositeDisposable aVar2 = this.f9200e0;
        Objects.requireNonNull(aVar);
        YTApi iVar = YTApi.C1430a.f7028b;
        C5964j.m2155c(iVar);
        aVar2.mo1729c(iVar.m9331d().m3712c(C1660c.f8044a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.dp.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                YTLaunchFragment gVar = YTLaunchFragment.this;
                List list = (List) obj;
                int i = YTLaunchFragment.f8048g0;
                C5964j.m2153e(gVar, "this$0");
                if (list.isEmpty()) {
                    gVar.m9028d1();
                    return;
                }
                C5964j.m2154d(list, "it");
                ActivityC6903p K0 = gVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                C5964j.m2153e(list, "categories");
                Intent intent = new Intent(K0, YTMainActivity.class);
                intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(list));
                gVar.m926W0(intent);
                gVar.m950K0().finish();
            }
        }, new AbstractC5960c() { // from class: tencent.dp.e
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                YTLaunchFragment gVar = YTLaunchFragment.this;
                Throwable th = (Throwable) obj;
                int i = YTLaunchFragment.f8048g0;
                C5964j.m2153e(gVar, "this$0");
                gVar.m9028d1();
            }
        }));
    }

    /* renamed from: d1 */
    public final void m9028d1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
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
        this.f8049f0.clear();
    }
}
