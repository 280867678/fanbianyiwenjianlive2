package tencent.p787yj;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaNav;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaToken;
import com.qq.ssw.v2.nidongde.papa51.dsp.main.PaPa51DSPMainActivity;
import com.qq.ssw.v2.nidongde.papa51.main.PaPaMainActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import tencent.p063bc.AppApiService;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1514a0;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.BaseFragment;
import tencent.p332jt.OkHttpClient;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Unit;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.SingleSource;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p694vj.PaPa51Api;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.yj.p */
/* loaded from: classes.dex */
public final class PaPaLaunchFragment extends BaseFragment {

    /* renamed from: i0 */
    public static final /* synthetic */ int f26568i0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f26569f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public int f26570g0 = EnumC4689a.PaPa51.type;

    /* renamed from: h0 */
    public final OkHttpClient f26571h0;

    public PaPaLaunchFragment() {
        OkHttpClient.C2775b bVar = new OkHttpClient.C2775b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.m7673c(5L, timeUnit);
        bVar.m7672d(10L, timeUnit);
        bVar.m7670f(5L, timeUnit);
        bVar.f12077w = true;
        bVar.m7674b(null);
        bVar.m7671e(OkHttpUtils.m3800B());
        this.f26571h0 = new OkHttpClient(bVar);
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f26569f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.papa_51_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.yj.f
            /* JADX WARN: Removed duplicated region for block: B:24:0x0085 A[SYNTHETIC] */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object call() {
                /*
                    r9 = this;
                    tencent.yj.p r0 = tencent.p787yj.PaPaLaunchFragment.this
                    int r1 = tencent.p787yj.PaPaLaunchFragment.f26568i0
                    java.lang.String r1 = "this$0"
                    tencent.p703vs.C5964j.m2153e(r0, r1)
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.util.List<java.lang.String> r2 = tencent.p127dc.C1514a0.f7511a
                    java.lang.String r3 = "APIS"
                    tencent.p703vs.C5964j.m2154d(r2, r3)
                    r1.addAll(r2)
                    java.util.Collections.shuffle(r1)
                    java.util.Iterator r1 = r1.iterator()
                L1f:
                    boolean r2 = r1.hasNext()
                    r3 = 1
                    r4 = 0
                    if (r2 == 0) goto L87
                    java.lang.Object r2 = r1.next()
                    java.lang.String r2 = (java.lang.String) r2
                    tencent.jt.d0$a r5 = new tencent.jt.d0$a
                    r5.<init>()
                    java.lang.String r6 = "/api/video/getVideoClassTreePlate?channel_apk=1&platform=ANDROID&version="
                    java.lang.StringBuilder r6 = tencent.p583s1.outline.m3644V(r2, r6)
                    java.lang.String r7 = tencent.p127dc.C1514a0.f7516f
                    r6.append(r7)
                    java.lang.String r6 = r6.toString()
                    r5.m7657f(r6)
                    tencent.jt.v$a r6 = r5.f12106c
                    java.lang.String r7 = "User-Agent"
                    r6.m7594e(r7)
                    java.lang.String r6 = tencent.p127dc.C1514a0.f7513c
                    tencent.jt.v$a r8 = r5.f12106c
                    r8.m7598a(r7, r6)
                    tencent.jt.d0 r5 = r5.m7662a()
                    tencent.jt.a0 r6 = r0.f26571h0
                    tencent.jt.i r5 = r6.mo7644a(r5)
                    tencent.jt.c0 r5 = (tencent.p332jt.RealCall) r5     // Catch: java.lang.Exception -> L7e
                    tencent.jt.i0 r5 = r5.m7667b()     // Catch: java.lang.Exception -> L7e
                    tencent.jt.k0 r6 = r5.f12177g     // Catch: java.lang.Exception -> L7e
                    tencent.p703vs.C5964j.m2155c(r6)     // Catch: java.lang.Exception -> L7e
                    java.lang.String r6 = r6.m7634W()     // Catch: java.lang.Exception -> L7e
                    r5.close()     // Catch: java.lang.Exception -> L7e
                    java.lang.String r5 = "content"
                    tencent.p703vs.C5964j.m2154d(r6, r5)     // Catch: java.lang.Exception -> L7e
                    java.lang.String r5 = "vc_id"
                    r7 = 2
                    boolean r5 = tencent.p049at.C0969e.m9850b(r6, r5, r4, r7)     // Catch: java.lang.Exception -> L7e
                    if (r5 == 0) goto L82
                    r5 = r3
                    goto L83
                L7e:
                    r5 = move-exception
                    r5.printStackTrace()
                L82:
                    r5 = r4
                L83:
                    if (r5 == 0) goto L1f
                    tencent.p127dc.C1514a0.f7512b = r2
                L87:
                    java.lang.String r0 = tencent.p127dc.C1514a0.f7512b
                    java.lang.String r1 = "AVALABLE_API"
                    tencent.p703vs.C5964j.m2154d(r0, r1)
                    int r0 = r0.length()
                    if (r0 != 0) goto L95
                    goto L96
                L95:
                    r3 = r4
                L96:
                    if (r3 != 0) goto Lc8
                    tencent.vj.i$a r0 = tencent.p694vj.PaPa51Api.f22663a
                    java.lang.String r2 = tencent.p127dc.C1514a0.f7512b
                    tencent.p703vs.C5964j.m2154d(r2, r1)
                    java.util.Objects.requireNonNull(r0)
                    java.lang.String r0 = "baseUrl"
                    tencent.p703vs.C5964j.m2153e(r2, r0)
                    tencent.ns.e<tencent.bu.b0$b> r0 = tencent.p694vj.PaPa51Api.C5905a.f22666c
                    java.lang.Object r0 = r0.getValue()
                    java.lang.String r1 = "<get-retrofitBuilder>(...)"
                    tencent.p703vs.C5964j.m2154d(r0, r1)
                    tencent.bu.b0$b r0 = (tencent.p081bu.Retrofit.C1167b) r0
                    r0.m9605a(r2)
                    tencent.bu.b0 r0 = r0.m9604b()
                    java.lang.Class<tencent.vj.i> r1 = tencent.p694vj.PaPa51Api.class
                    java.lang.Object r0 = r0.m9610b(r1)
                    tencent.vj.i r0 = (tencent.p694vj.PaPa51Api) r0
                    tencent.p694vj.PaPa51Api.C5905a.f22665b = r0
                    tencent.ns.m r0 = tencent.p455ns.Unit.f15028a
                    return r0
                Lc8:
                    java.lang.RuntimeException r0 = new java.lang.RuntimeException
                    java.lang.String r1 = "51papa 域名测试失败"
                    r0.<init>(r1)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: tencent.p787yj.CallableC7029f.call():java.lang.Object");
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.yj.j
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                final PaPaLaunchFragment pVar = PaPaLaunchFragment.this;
                Unit mVar = (Unit) obj;
                int i = PaPaLaunchFragment.f26568i0;
                C5964j.m2153e(pVar, "this$0");
                Objects.requireNonNull(SPRepo.m1193e());
                String string = SPRepo.f25592c.f6189a.getString("sp_papa_token", "");
                C5964j.m2154d(string, "token");
                if (string.length() == 0) {
                    CompositeDisposable aVar = pVar.f9200e0;
                    AppApiService.C1054a aVar2 = AppApiService.f6004a;
                    Objects.requireNonNull(PaPa51Api.f22663a);
                    PaPa51Api iVar = PaPa51Api.C5905a.f22665b;
                    C5964j.m2155c(iVar);
                    String str = C1514a0.f7515e;
                    C5964j.m2154d(str, "PLATFORM");
                    String str2 = C1514a0.f7516f;
                    C5964j.m2154d(str2, "VERSION");
                    String str3 = C1514a0.f7514d;
                    C5964j.m2154d(str3, "CHANNEL_APK");
                    String str4 = C1514a0.f7515e;
                    C5964j.m2154d(str4, "PLATFORM");
                    String str5 = C1514a0.f7516f;
                    C5964j.m2154d(str5, "VERSION");
                    SingleSource c = iVar.m2197b("default", str, str2, str3, str4, str5).m3712c(C7034k.f26563a);
                    C5964j.m2154d(c, "PaPa51Api.api!!\n        …it.data\n                }");
                    aVar.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.yj.d
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            PaPaLaunchFragment pVar2 = PaPaLaunchFragment.this;
                            PaPaToken paPaToken = (PaPaToken) obj2;
                            int i2 = PaPaLaunchFragment.f26568i0;
                            C5964j.m2153e(pVar2, "this$0");
                            SPRepo e = SPRepo.m1193e();
                            String token = paPaToken.getToken();
                            Objects.requireNonNull(e);
                            SharedPreferencesUtil dVar = SPRepo.f25592c;
                            dVar.f6190b.putString("sp_papa_token", token);
                            dVar.f6190b.apply();
                            C1514a0.f7517g = paPaToken.getToken();
                            pVar2.m528c1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.yj.b
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            PaPaLaunchFragment pVar2 = PaPaLaunchFragment.this;
                            Throwable th = (Throwable) obj2;
                            int i2 = PaPaLaunchFragment.f26568i0;
                            C5964j.m2153e(pVar2, "this$0");
                            pVar2.m526e1();
                        }
                    }));
                    return;
                }
                C1514a0.f7517g = string;
                pVar.m528c1();
            }
        }, new AbstractC5960c() { // from class: tencent.yj.h
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                PaPaLaunchFragment pVar = PaPaLaunchFragment.this;
                int i = PaPaLaunchFragment.f26568i0;
                C5964j.m2153e(pVar, "this$0");
                ((Throwable) obj).printStackTrace();
                pVar.m526e1();
            }
        }));
    }

    /* renamed from: c1 */
    public final void m528c1() {
        Objects.requireNonNull(SPRepo.m1193e());
        String string = SPRepo.f25592c.f6189a.getString("sp_papa_device_id", "");
        C5964j.m2154d(string, "deviceID");
        if (string.length() == 0) {
            CompositeDisposable aVar = this.f9200e0;
            AppApiService.C1054a aVar2 = AppApiService.f6004a;
            SingleFromCallable bVar = new SingleFromCallable(CallableC7032i.f26561a);
            C5964j.m2154d(bVar, "fromCallable {\n         …evice_code)\n            }");
            aVar.mo1729c(aVar2.m9673a(bVar).m3709f(new AbstractC5960c() { // from class: tencent.yj.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    PaPaLaunchFragment pVar = PaPaLaunchFragment.this;
                    Unit mVar = (Unit) obj;
                    int i = PaPaLaunchFragment.f26568i0;
                    C5964j.m2153e(pVar, "this$0");
                    pVar.m527d1();
                }
            }, new AbstractC5960c() { // from class: tencent.yj.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    PaPaLaunchFragment pVar = PaPaLaunchFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = PaPaLaunchFragment.f26568i0;
                    C5964j.m2153e(pVar, "this$0");
                    pVar.m526e1();
                }
            }));
            return;
        }
        m527d1();
    }

    /* renamed from: d1 */
    public final void m527d1() {
        if (this.f26570g0 == EnumC4689a.PaPa51_DSP.type) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            int i = this.f26570g0;
            C5964j.m2153e(K0, "activity");
            Intent intent = new Intent(K0, PaPa51DSPMainActivity.class);
            intent.putExtra("key_activity_param_1", i);
            m926W0(intent);
            m950K0().finish();
            return;
        }
        CompositeDisposable aVar = this.f9200e0;
        AppApiService.C1054a aVar2 = AppApiService.f6004a;
        Objects.requireNonNull(PaPa51Api.f22663a);
        PaPa51Api iVar = PaPa51Api.C5905a.f22665b;
        C5964j.m2155c(iVar);
        String str = C1514a0.f7514d;
        C5964j.m2154d(str, "CHANNEL_APK");
        String str2 = C1514a0.f7515e;
        C5964j.m2154d(str2, "PLATFORM");
        String str3 = C1514a0.f7516f;
        C5964j.m2154d(str3, "VERSION");
        SingleSource c = iVar.m2191h(str, str2, str3).m3712c(C7035l.f26564a);
        C5964j.m2154d(c, "PaPa51Api.api!!\n        …ta.rows\n                }");
        aVar.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.yj.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                PaPaLaunchFragment pVar = PaPaLaunchFragment.this;
                List<PaPaNav> list = (List) obj;
                int i2 = PaPaLaunchFragment.f26568i0;
                C5964j.m2153e(pVar, "this$0");
                C5964j.m2154d(list, "it");
                ActivityC6903p K02 = pVar.m950K0();
                C5964j.m2154d(K02, "requireActivity()");
                C5964j.m2153e(K02, "activity");
                C5964j.m2153e(list, "nav");
                Intent intent2 = new Intent(K02, PaPaMainActivity.class);
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
                for (PaPaNav paPaNav : list) {
                    arrayList.add(paPaNav);
                }
                intent2.putParcelableArrayListExtra("key_activity_param_1", arrayList);
                pVar.m926W0(intent2);
                pVar.m950K0().finish();
            }
        }, new AbstractC5960c() { // from class: tencent.yj.e
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                PaPaLaunchFragment pVar = PaPaLaunchFragment.this;
                Throwable th = (Throwable) obj;
                int i2 = PaPaLaunchFragment.f26568i0;
                C5964j.m2153e(pVar, "this$0");
                pVar.m526e1();
            }
        }));
    }

    /* renamed from: e1 */
    public final void m526e1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        Bundle bundle2 = this.f26013f;
        if (bundle2 != null) {
            this.f26570g0 = bundle2.getInt("key_activity_param_1");
        }
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f26569f0.clear();
    }
}
