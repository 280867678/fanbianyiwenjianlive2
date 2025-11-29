package tencent.p073bm;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.tianmei_fake.dsp.TianMeiFakeDSPActivity;
import com.qq.ssw.v2.nidongde.tianmei_fake.video.main.TianMeiFakeMainActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p081bu.Retrofit;
import tencent.p105cm.TianMeiFakeHandler;
import tencent.p127dc.C1538k0;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.BaseFragment;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p455ns.Unit;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;
import tencent.p820zl.TianMeiFakeApi;

/* renamed from: tencent.bm.k */
/* loaded from: classes.dex */
public final class TianMeiFakeLaunchFragment extends BaseFragment {

    /* renamed from: i0 */
    public static final /* synthetic */ int f6117i0 = 0;

    /* renamed from: g0 */
    public final String f6119g0;

    /* renamed from: f0 */
    public Map<Integer, View> f6118f0 = new LinkedHashMap();

    /* renamed from: h0 */
    public int f6120h0 = EnumC4689a.TianMeiFakeShortVideo.type;

    public TianMeiFakeLaunchFragment() {
        String simpleName = TianMeiFakeLaunchFragment.class.getSimpleName();
        C5964j.m2154d(simpleName, "TianMeiFakeLaunchFragment::class.java.simpleName");
        this.f6119g0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f6118f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(this.f6120h0 == EnumC4689a.TianMeiFakeShortVideo.type ? R.drawable.bixin_launch : R.drawable.tian_mei_fake_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.bm.e
            /* JADX WARN: Removed duplicated region for block: B:32:0x0148  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x014a  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x014d  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x015b  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object call() {
                /*
                    Method dump skipped, instructions count: 355
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: tencent.p073bm.CallableC1119e.call():java.lang.Object");
            }
        }).m3712c(new AbstractC5961d() { // from class: tencent.bm.h
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                TianMeiFakeLaunchFragment kVar = TianMeiFakeLaunchFragment.this;
                String str = (String) obj;
                int i = TianMeiFakeLaunchFragment.f6117i0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(str, "it");
                Log.d(kVar.f6119g0, C5964j.m2149i("tian mei use api-> ", str));
                C1538k0.f7635j = str;
                TianMeiFakeApi.C7263a aVar = TianMeiFakeApi.f27558a;
                String str2 = C1538k0.f7635j;
                C5964j.m2154d(str2, "fetchAvailableAPI()");
                Objects.requireNonNull(aVar);
                C5964j.m2153e(str2, "baseUrl");
                Retrofit.C1167b value = TianMeiFakeApi.C7263a.f27561c.getValue();
                C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
                Retrofit.C1167b bVar = value;
                bVar.m9605a(str2);
                TianMeiFakeApi.C7263a.f27560b = (TianMeiFakeApi) bVar.m9604b().m9610b(TianMeiFakeApi.class);
                return Unit.f15028a;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.bm.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                final TianMeiFakeLaunchFragment kVar = TianMeiFakeLaunchFragment.this;
                Unit mVar = (Unit) obj;
                int i = TianMeiFakeLaunchFragment.f6117i0;
                C5964j.m2153e(kVar, "this$0");
                Objects.requireNonNull(TianMeiFakeApi.f27558a);
                if (TianMeiFakeApi.C7263a.f27560b == null) {
                    kVar.m9655c1();
                    return;
                }
                Objects.requireNonNull(SPRepo.m1193e());
                String string = SPRepo.f25592c.f6189a.getString("sp_tian_mei_device_id", "");
                C5964j.m2154d(string, "deviceId");
                if (string.length() == 0) {
                    kVar.m946M0();
                    String x = XJUtil.m3454x(16);
                    string = new UUID(x.hashCode(), (x.hashCode() << 32) | XJUtil.m3452z(20).hashCode()).toString();
                    Objects.requireNonNull(SPRepo.m1193e());
                    SharedPreferencesUtil dVar = SPRepo.f25592c;
                    dVar.f6190b.putString("sp_tian_mei_device_id", string);
                    dVar.f6190b.apply();
                }
                C5964j.m2154d(string, "deviceId");
                C1538k0.f7628c = string;
                TianMeiFakeApi iVar = TianMeiFakeApi.C7263a.f27560b;
                if (iVar != null) {
                    CompositeDisposable aVar = kVar.f9200e0;
                    TianMeiFakeHandler aVar2 = TianMeiFakeHandler.f6988a;
                    String str = C1538k0.f7628c;
                    C5964j.m2154d(str, "DEVICE_ID");
                    C5964j.m2153e(str, "device_code");
                    aVar.mo1729c(iVar.m77e(aVar2.m9342a(C4211b.m5265f(new Tuples("other_info", "{\"agent_code\":" + ((Object) C1538k0.f7632g) + '}'), new Tuples("client_type", "android"), new Tuples("device_code", str), new Tuples("and_ver", C1538k0.f7631f)))).m3712c(C1118d.f6110a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.bm.a
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            Map<String, String> a;
                            final TianMeiFakeLaunchFragment kVar2 = TianMeiFakeLaunchFragment.this;
                            int i2 = TianMeiFakeLaunchFragment.f6117i0;
                            C5964j.m2153e(kVar2, "this$0");
                            C1538k0.f7626a = (String) obj2;
                            Objects.requireNonNull(TianMeiFakeApi.f27558a);
                            TianMeiFakeApi iVar2 = TianMeiFakeApi.C7263a.f27560b;
                            if (iVar2 != null) {
                                CompositeDisposable aVar3 = kVar2.f9200e0;
                                a = TianMeiFakeHandler.f6988a.m9342a((r2 & 1) != 0 ? new LinkedHashMap() : null);
                                aVar3.mo1729c(iVar2.m72j(a).m3712c(C1123i.f6115a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.bm.g
                                    @Override // tencent.p702vr.AbstractC5960c
                                    public final void accept(Object obj3) {
                                        Intent intent;
                                        TianMeiFakeLaunchFragment kVar3 = TianMeiFakeLaunchFragment.this;
                                        int i3 = TianMeiFakeLaunchFragment.f6117i0;
                                        C5964j.m2153e(kVar3, "this$0");
                                        C1538k0.f7627b = String.valueOf((Integer) obj3);
                                        if (kVar3.f6120h0 == EnumC4689a.TianMeiFakeShortVideo.type) {
                                            TianMeiFakeDSPActivity.C0514a aVar4 = TianMeiFakeDSPActivity.f2973s;
                                            ActivityC6903p K0 = kVar3.m950K0();
                                            C5964j.m2154d(K0, "requireActivity()");
                                            int i4 = kVar3.f6120h0;
                                            C5964j.m2153e(K0, "activity");
                                            C5964j.m2153e("", "requestParams");
                                            intent = new Intent(K0, TianMeiFakeDSPActivity.class);
                                            intent.putExtra("key_activity_param_1", i4);
                                            intent.putExtra("key_activity_param_2", -1);
                                            intent.putExtra("key_activity_param_3", "");
                                            intent.putExtra("key_activity_param_4", -1);
                                            intent.putExtra("key_activity_param_5", -1);
                                        } else {
                                            ActivityC6903p K02 = kVar3.m950K0();
                                            C5964j.m2154d(K02, "requireActivity()");
                                            C5964j.m2153e(K02, "activity");
                                            intent = new Intent(K02, TianMeiFakeMainActivity.class);
                                        }
                                        kVar3.m926W0(intent);
                                        kVar3.m950K0().finish();
                                    }
                                }, new AbstractC5960c() { // from class: tencent.bm.b
                                    @Override // tencent.p702vr.AbstractC5960c
                                    public final void accept(Object obj3) {
                                        TianMeiFakeLaunchFragment kVar3 = TianMeiFakeLaunchFragment.this;
                                        Throwable th = (Throwable) obj3;
                                        int i3 = TianMeiFakeLaunchFragment.f6117i0;
                                        C5964j.m2153e(kVar3, "this$0");
                                        kVar3.m9655c1();
                                    }
                                }));
                            }
                        }
                    }, new AbstractC5960c() { // from class: tencent.bm.f
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            TianMeiFakeLaunchFragment kVar2 = TianMeiFakeLaunchFragment.this;
                            Throwable th = (Throwable) obj2;
                            int i2 = TianMeiFakeLaunchFragment.f6117i0;
                            C5964j.m2153e(kVar2, "this$0");
                            kVar2.m9655c1();
                        }
                    }));
                }
            }
        }, new AbstractC5960c() { // from class: tencent.bm.j
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                TianMeiFakeLaunchFragment kVar = TianMeiFakeLaunchFragment.this;
                int i = TianMeiFakeLaunchFragment.f6117i0;
                C5964j.m2153e(kVar, "this$0");
                ((Throwable) obj).printStackTrace();
                kVar.m9655c1();
            }
        }));
    }

    /* renamed from: c1 */
    public final void m9655c1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f6120h0 = m948L0().getInt("key_activity_param_platform");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f6118f0.clear();
    }
}
