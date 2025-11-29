package tencent.p320jh;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.lsj.main.LSJMainActivity;
import com.qq.ssw.v2.nidongde.p007cl.main.CLMainActivity;
import com.qq.ssw6.R;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1547p;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.BaseFragment;
import tencent.p258hh.LSJApi;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.C2793i0;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p455ns.Tuples;
import tencent.p455ns.Unit;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.jh.j */
/* loaded from: classes.dex */
public final class LSJLaunchFragment extends BaseFragment {

    /* renamed from: i0 */
    public static final /* synthetic */ int f11912i0 = 0;

    /* renamed from: g0 */
    public final String f11914g0;

    /* renamed from: f0 */
    public Map<Integer, View> f11913f0 = new LinkedHashMap();

    /* renamed from: h0 */
    public int f11915h0 = EnumC4689a.LSJ.type;

    /* compiled from: LSJLaunchFragment.kt */
    /* renamed from: tencent.jh.j$a */
    /* loaded from: classes.dex */
    public static final class C2729a {
    }

    public LSJLaunchFragment() {
        String simpleName = C2729a.class.getSimpleName();
        C5964j.m2154d(simpleName, "LSJLaunchFragment.javaClass.simpleName");
        this.f11914g0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Map<Integer, View> map = this.f11913f0;
        View view = map.get(Integer.valueOf((int) R.id.root));
        view = null;
        if (view == null) {
            View view2 = this.f25994P;
            if (view2 != null && (view = view2.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view);
            }
        }
        ((ConstraintLayout) view).setBackgroundResource(this.f11915h0 == EnumC4689a.LSJ.type ? R.drawable.lsj_luanch : R.drawable.cl_launch);
        this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.jh.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                LSJLaunchFragment jVar = LSJLaunchFragment.this;
                int i = LSJLaunchFragment.f11912i0;
                C5964j.m2153e(jVar, "this$0");
                List<String> list = C1547p.f7681h;
                C5964j.m2154d(list, "APIs");
                ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
                for (String str : list) {
                    arrayList.add(C5964j.m2149i(str, "/api/sys/live"));
                }
                Iterator it = ((ArrayList) RxJavaPlugins.m7677n(arrayList)).iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    String str3 = jVar.f11914g0;
                    Log.d(str3, "api " + str2 + " start test");
                    Request.C2780a aVar = new Request.C2780a();
                    aVar.m7657f(str2);
                    aVar.f12106c.m7598a("User-Agent", C1547p.m9082a());
                    boolean z = false;
                    try {
                        C2793i0 b = ((RealCall) OkHttpUtils.m3801A().mo7644a(aVar.m7662a())).m7667b();
                        String str4 = jVar.f11914g0;
                        Log.d(str4, "api " + str2 + " code " + b.f12173c);
                        if (b.f12173c == 200) {
                            z = true;
                        }
                        b.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    String str5 = jVar.f11914g0;
                    Log.d(str5, "api " + str2 + " end test");
                    Tuples fVar = new Tuples(str2, Boolean.valueOf(z));
                    if (((Boolean) fVar.m6699d()).booleanValue()) {
                        return Uri.parse((String) fVar.m6700c());
                    }
                }
                throw new IllegalArgumentException("no avaliable for cl");
            }
        }).m3712c(C2724d.f11906a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.jh.f
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                final LSJLaunchFragment jVar = LSJLaunchFragment.this;
                Unit mVar = (Unit) obj;
                int i = LSJLaunchFragment.f11912i0;
                C5964j.m2153e(jVar, "this$0");
                Objects.requireNonNull(LSJApi.f10317a);
                if (LSJApi.C2298a.f10319b == null) {
                    jVar.m7706c1();
                    return;
                }
                Objects.requireNonNull(SPRepo.m1193e());
                String string = SPRepo.f25592c.f6189a.getString("sp_lsj_device_id", "");
                Objects.requireNonNull(SPRepo.m1193e());
                String string2 = SPRepo.f25592c.f6189a.getString("sp_lsj_token", "");
                C5964j.m2154d(string, "deviceID");
                boolean z = true;
                if (!(string.length() == 0)) {
                    C5964j.m2154d(string2, "token");
                    if (string2.length() != 0) {
                        z = false;
                    }
                    if (!z) {
                        jVar.m7705d1(string, string2);
                        return;
                    }
                }
                jVar.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.jh.e
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String str;
                        LSJLaunchFragment jVar2 = LSJLaunchFragment.this;
                        int i2 = LSJLaunchFragment.f11912i0;
                        C5964j.m2153e(jVar2, "this$0");
                        Tuples fVar = new Tuples("", "");
                        List<String> list = C1547p.f7680g;
                        C5964j.m2154d(list, "keyOfRandomVars");
                        Collections.shuffle(list);
                        for (String str2 : C1547p.f7680g) {
                            List<Integer> list2 = C1547p.f7678e;
                            C5964j.m2154d(list2, "tarvelerRequestDevRandomTimes");
                            Collections.shuffle(list2);
                            for (Integer num : C1547p.f7678e) {
                                C5964j.m2154d(str2, "key");
                                C5964j.m2154d(num, UMCommonContent.f4354aq);
                                int intValue = num.intValue();
                                String m = LSJUtil.m6747m();
                                C1547p.f7675b = m;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                C5964j.m2154d(m, "deviceID");
                                linkedHashMap.put("deviceId", m);
                                String v = XJUtil.m3456v(intValue, "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789");
                                C5964j.m2154d(v, "getLSJRandomStr(randomNumSize)");
                                linkedHashMap.put(str2, v);
                                linkedHashMap.put("code", "");
                                try {
                                    Objects.requireNonNull(LSJApi.f10317a);
                                    LSJApi eVar = LSJApi.C2298a.f10319b;
                                    C5964j.m2155c(eVar);
                                    Object b = eVar.m8259e(linkedHashMap).m3712c(C2723c.f11905a).m3713b();
                                    C5964j.m2154d(b, "LSJApi.api!!\n           …          }.blockingGet()");
                                    str = (String) b;
                                } catch (Exception unused) {
                                    str = "";
                                }
                                Tuples fVar2 = new Tuples(str, m);
                                if (((CharSequence) fVar2.m6700c()).length() > 0) {
                                    return fVar2;
                                }
                                fVar = fVar2;
                            }
                        }
                        return fVar;
                    }
                }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.jh.b
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj2) {
                        LSJLaunchFragment jVar2 = LSJLaunchFragment.this;
                        Tuples fVar = (Tuples) obj2;
                        int i2 = LSJLaunchFragment.f11912i0;
                        C5964j.m2153e(jVar2, "this$0");
                        if (((CharSequence) fVar.m6700c()).length() > 0) {
                            Objects.requireNonNull(SPRepo.m1193e());
                            SharedPreferencesUtil dVar = SPRepo.f25592c;
                            dVar.f6190b.putString("sp_lsj_device_id", (String) fVar.m6699d());
                            dVar.f6190b.apply();
                            Objects.requireNonNull(SPRepo.m1193e());
                            SharedPreferencesUtil dVar2 = SPRepo.f25592c;
                            dVar2.f6190b.putString("sp_lsj_token", (String) fVar.m6700c());
                            dVar2.f6190b.apply();
                            jVar2.m7705d1((String) fVar.m6699d(), (String) fVar.m6700c());
                            return;
                        }
                        jVar2.m7706c1();
                    }
                }, new AbstractC5960c() { // from class: tencent.jh.h
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj2) {
                        LSJLaunchFragment jVar2 = LSJLaunchFragment.this;
                        Throwable th = (Throwable) obj2;
                        int i2 = LSJLaunchFragment.f11912i0;
                        C5964j.m2153e(jVar2, "this$0");
                        jVar2.m7706c1();
                    }
                }));
            }
        }, new AbstractC5960c() { // from class: tencent.jh.g
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                LSJLaunchFragment jVar = LSJLaunchFragment.this;
                int i = LSJLaunchFragment.f11912i0;
                C5964j.m2153e(jVar, "this$0");
                ((Throwable) obj).printStackTrace();
                jVar.m7706c1();
            }
        }));
    }

    /* renamed from: c1 */
    public final void m7706c1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
    }

    /* renamed from: d1 */
    public final void m7705d1(String str, String str2) {
        Intent intent;
        C1547p.f7675b = str;
        C1547p.f7676c = str2;
        if (this.f11915h0 == EnumC4689a.LSJ.type) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            C5964j.m2153e(K0, "activity");
            C5964j.m2153e("佬司机", "title");
            intent = new Intent(K0, LSJMainActivity.class);
            intent.putExtra("key_toolbar_title", "佬司机");
        } else {
            ActivityC6903p K02 = m950K0();
            C5964j.m2154d(K02, "requireActivity()");
            C5964j.m2153e(K02, "activity");
            intent = new Intent(K02, CLMainActivity.class);
        }
        m926W0(intent);
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f11915h0 = m948L0().getInt("key_activity_param_platform");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f11913f0.clear();
    }
}
