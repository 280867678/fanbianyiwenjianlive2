package tencent.p036ag;

import android.util.Log;
import android.view.View;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCommonRequest;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHToken;
import com.qq.ssw.v2.nidongde.p010kh.main.KHMainActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1541m;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p191fc.BaseFragment;
import tencent.p195fg.KHUtil;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p690vf.KHApi;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;

/* renamed from: tencent.ag.f */
/* loaded from: classes.dex */
public final class KHLaunchFragment extends BaseFragment {

    /* renamed from: h0 */
    public static final /* synthetic */ int f5508h0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f5509f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public final String f5510g0;

    public KHLaunchFragment() {
        String simpleName = KHLaunchFragment.class.getSimpleName();
        C5964j.m2154d(simpleName, "KHLaunchFragment::class.java.simpleName");
        this.f5510g0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_kh_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f9200e0.mo1729c(new SingleFromCallable(CallableC0892b.f5504a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ag.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                final KHLaunchFragment fVar = KHLaunchFragment.this;
                Boolean bool = (Boolean) obj;
                int i = KHLaunchFragment.f5508h0;
                C5964j.m2153e(fVar, "this$0");
                C5964j.m2154d(bool, "initKeySuccess");
                if (bool.booleanValue()) {
                    Objects.requireNonNull(SPRepo.m1193e());
                    String string = SPRepo.f25592c.f6189a.getString("sp_kh_device_id", "");
                    Objects.requireNonNull(SPRepo.m1193e());
                    Tuples fVar2 = new Tuples(string, SPRepo.f25592c.f6189a.getString("sp_kh_token", ""));
                    String str = (String) fVar2.m6702a();
                    String str2 = (String) fVar2.m6701b();
                    boolean z = true;
                    if (!(str.length() == 0)) {
                        if (str2.length() != 0) {
                            z = false;
                        }
                        if (!z) {
                            Log.d(fVar.f5510g0, "fetch token from local cache");
                            fVar.m9882c1(str, str2);
                            return;
                        }
                    }
                    Log.d(fVar.f5510g0, "fetch token from server");
                    String str3 = KHUtil.f9281a;
                    final String x = XJUtil.m3454x(16);
                    C1541m.f7648h = x;
                    Map<String, String> b = KHUtil.m8564b();
                    KHCommonRequest a = KHUtil.m8565a(null);
                    Objects.requireNonNull(KHApi.f22597a);
                    KHApi aVar = KHApi.C5871a.f22599b;
                    if (aVar != null && a != null) {
                        CompositeDisposable aVar2 = fVar.f9200e0;
                        C5964j.m2155c(aVar);
                        C5964j.m2154d(b, "headers");
                        aVar2.mo1729c(aVar.m2208n(b, a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ag.a
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj2) {
                                KHLaunchFragment fVar3 = KHLaunchFragment.this;
                                String str4 = x;
                                KHResponse kHResponse = (KHResponse) obj2;
                                int i2 = KHLaunchFragment.f5508h0;
                                C5964j.m2153e(fVar3, "this$0");
                                if (((KHToken) kHResponse.getData()).getToken().length() > 0) {
                                    C5964j.m2154d(str4, "deviceId");
                                    String token = ((KHToken) kHResponse.getData()).getToken();
                                    Objects.requireNonNull(SPRepo.m1193e());
                                    SharedPreferencesUtil dVar = SPRepo.f25592c;
                                    dVar.f6190b.putString("sp_kh_device_id", str4);
                                    dVar.f6190b.apply();
                                    Objects.requireNonNull(SPRepo.m1193e());
                                    SharedPreferencesUtil dVar2 = SPRepo.f25592c;
                                    dVar2.f6190b.putString("sp_kh_token", token);
                                    dVar2.f6190b.apply();
                                    fVar3.m9882c1(str4, token);
                                    return;
                                }
                                fVar3.m9881d1();
                            }
                        }, new AbstractC5960c() { // from class: tencent.ag.e
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj2) {
                                KHLaunchFragment fVar3 = KHLaunchFragment.this;
                                Throwable th = (Throwable) obj2;
                                int i2 = KHLaunchFragment.f5508h0;
                                C5964j.m2153e(fVar3, "this$0");
                                fVar3.m9881d1();
                            }
                        }));
                        return;
                    }
                    return;
                }
                fVar.m9881d1();
            }
        }, new AbstractC5960c() { // from class: tencent.ag.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                KHLaunchFragment fVar = KHLaunchFragment.this;
                Throwable th = (Throwable) obj;
                int i = KHLaunchFragment.f5508h0;
                C5964j.m2153e(fVar, "this$0");
                fVar.m9881d1();
            }
        }));
    }

    /* renamed from: c1 */
    public final void m9882c1(String str, String str2) {
        C1541m.f7648h = str;
        C1541m.f7649i = str2;
        m926W0(AbstractActivityC1950f.m8584G(m950K0(), "快活视频", KHMainActivity.class));
        m950K0().finish();
    }

    /* renamed from: d1 */
    public final void m9881d1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f5509f0.clear();
    }
}
