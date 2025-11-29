package tencent.p626td;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.avfan.main.AVFMainActivity;
import com.qq.ssw6.R;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.AppConst;
import tencent.p127dc.C1547p;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.BaseFragment;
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
import tencent.p564rd.AVFApi;
import tencent.p578rr.Single;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.td.o */
/* loaded from: classes.dex */
public final class AVFLaunchFragment extends BaseFragment {

    /* renamed from: i0 */
    public static final /* synthetic */ int f20626i0 = 0;

    /* renamed from: g0 */
    public final String f20628g0;

    /* renamed from: f0 */
    public Map<Integer, View> f20627f0 = new LinkedHashMap();

    /* renamed from: h0 */
    public int f20629h0 = EnumC4689a.AVF.type;

    /* compiled from: AVFLaunchFragment.kt */
    /* renamed from: tencent.td.o$a */
    /* loaded from: classes.dex */
    public static final class C5458a {
    }

    public AVFLaunchFragment() {
        String simpleName = C5458a.class.getSimpleName();
        C5964j.m2154d(simpleName, "AVFLaunchFragment.javaClass.simpleName");
        this.f20628g0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Map<Integer, View> map = this.f20627f0;
        View view = map.get(Integer.valueOf((int) R.id.root));
        view = null;
        if (view == null) {
            View view2 = this.f25994P;
            if (view2 != null && (view = view2.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view);
            }
        }
        ((ConstraintLayout) view).setBackgroundResource(this.f20629h0 == EnumC4689a.AVF.type ? R.drawable.avf_splash : R.drawable.tjj_splash);
        this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.td.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                final AVFLaunchFragment oVar = AVFLaunchFragment.this;
                int i = AVFLaunchFragment.f20626i0;
                C5964j.m2153e(oVar, "this$0");
                List<String> list = AppConst.f7509i;
                C5964j.m2154d(list, "APIs");
                ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
                for (String str : list) {
                    arrayList.add(C5964j.m2149i(str, "/api/sys/live"));
                }
                ArrayList arrayList2 = new ArrayList(RxJavaPlugins.m7689b(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    final String str2 = (String) it.next();
                    arrayList2.add(new SingleFromCallable(new Callable() { // from class: tencent.td.g
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            AVFLaunchFragment oVar2 = AVFLaunchFragment.this;
                            String str3 = r2;
                            String str4 = str2;
                            int i2 = AVFLaunchFragment.f20626i0;
                            C5964j.m2153e(oVar2, "this$0");
                            C5964j.m2153e(str3, "$jobName");
                            C5964j.m2153e(str4, "$it");
                            String str5 = oVar2.f20628g0;
                            Log.d(str5, str3 + ' ' + str4 + " start test");
                            Request.C2780a aVar = new Request.C2780a();
                            aVar.m7657f(str4);
                            aVar.f12106c.m7598a("User-Agent", C1547p.m9082a());
                            boolean z = false;
                            try {
                                C2793i0 b = ((RealCall) OkHttpUtils.m3801A().mo7644a(aVar.m7662a())).m7667b();
                                String str6 = oVar2.f20628g0;
                                Log.d(str6, str3 + ' ' + str4 + " code " + b.f12173c);
                                if (b.f12173c == 200) {
                                    z = true;
                                }
                                b.close();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            String str7 = oVar2.f20628g0;
                            Log.d(str7, str3 + ' ' + str4 + " end test");
                            return new Tuples(str4, Boolean.valueOf(z));
                        }
                    }).m3707h(Schedulers.f12965b));
                }
                Object b = Single.m3711d(arrayList2).m3727c(C5449e.f20614a).m3728b();
                C5964j.m2154d(b, "mergeDelayError(\n       …        }.blockingFirst()");
                return Uri.parse((String) ((Tuples) b).m6700c());
            }
        }).m3712c(C5453i.f20620a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.td.h
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                final AVFLaunchFragment oVar = AVFLaunchFragment.this;
                Unit mVar = (Unit) obj;
                int i = AVFLaunchFragment.f20626i0;
                C5964j.m2153e(oVar, "this$0");
                Objects.requireNonNull(AVFApi.f19867a);
                if (AVFApi.C5149a.f19869b == null) {
                    oVar.m3344c1();
                } else {
                    oVar.f9200e0.mo1729c(new SingleFromCallable(CallableC5446b.f20611a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.td.a
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            final AVFLaunchFragment oVar2 = AVFLaunchFragment.this;
                            Boolean bool = (Boolean) obj2;
                            int i2 = AVFLaunchFragment.f20626i0;
                            C5964j.m2153e(oVar2, "this$0");
                            C5964j.m2154d(bool, "initKeySuccess");
                            if (bool.booleanValue()) {
                                Objects.requireNonNull(SPRepo.m1193e());
                                String string = SPRepo.f25592c.f6189a.getString("sp_avf_device_id", "");
                                Objects.requireNonNull(SPRepo.m1193e());
                                String string2 = SPRepo.f25592c.f6189a.getString("sp_avf_token", "");
                                C5964j.m2154d(string, "deviceID");
                                boolean z = true;
                                if (!(string.length() == 0)) {
                                    C5964j.m2154d(string2, "token");
                                    if (string2.length() != 0) {
                                        z = false;
                                    }
                                    if (!z) {
                                        oVar2.m3343d1(string, string2);
                                        return;
                                    }
                                }
                                Objects.requireNonNull(AVFApi.f19867a);
                                if (AVFApi.C5149a.f19869b == null) {
                                    oVar2.m3344c1();
                                } else {
                                    oVar2.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.td.c
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            String str;
                                            AVFLaunchFragment oVar3 = AVFLaunchFragment.this;
                                            int i3 = AVFLaunchFragment.f20626i0;
                                            C5964j.m2153e(oVar3, "this$0");
                                            Tuples fVar = new Tuples("", "");
                                            for (String str2 : AppConst.f7508h) {
                                                for (Integer num : AppConst.f7507g) {
                                                    C5964j.m2154d(str2, "key");
                                                    C5964j.m2154d(num, UMCommonContent.f4354aq);
                                                    int intValue = num.intValue();
                                                    String m = LSJUtil.m6747m();
                                                    AppConst.f7502b = m;
                                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                    C5964j.m2154d(m, "deviceID");
                                                    linkedHashMap.put("deviceId", m);
                                                    String x = XJUtil.m3454x(intValue);
                                                    C5964j.m2154d(x, "get(randomNumSize)");
                                                    linkedHashMap.put(str2, x);
                                                    try {
                                                        Objects.requireNonNull(AVFApi.f19867a);
                                                        AVFApi aVar = AVFApi.C5149a.f19869b;
                                                        C5964j.m2155c(aVar);
                                                        Object b = aVar.m3766e(linkedHashMap).m3712c(C5457m.f20624a).m3713b();
                                                        C5964j.m2154d(b, "AVFApi.api!!\n           …          }.blockingGet()");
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
                                    }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.td.j
                                        @Override // tencent.p702vr.AbstractC5960c
                                        public final void accept(Object obj3) {
                                            AVFLaunchFragment oVar3 = AVFLaunchFragment.this;
                                            Tuples fVar = (Tuples) obj3;
                                            int i3 = AVFLaunchFragment.f20626i0;
                                            C5964j.m2153e(oVar3, "this$0");
                                            if (((CharSequence) fVar.m6700c()).length() > 0) {
                                                Objects.requireNonNull(SPRepo.m1193e());
                                                SharedPreferencesUtil dVar = SPRepo.f25592c;
                                                dVar.f6190b.putString("sp_avf_device_id", (String) fVar.m6699d());
                                                dVar.f6190b.apply();
                                                Objects.requireNonNull(SPRepo.m1193e());
                                                SharedPreferencesUtil dVar2 = SPRepo.f25592c;
                                                dVar2.f6190b.putString("sp_avf_token", (String) fVar.m6700c());
                                                dVar2.f6190b.apply();
                                                oVar3.m3343d1((String) fVar.m6699d(), (String) fVar.m6700c());
                                                return;
                                            }
                                            oVar3.m3344c1();
                                        }
                                    }, new AbstractC5960c() { // from class: tencent.td.l
                                        @Override // tencent.p702vr.AbstractC5960c
                                        public final void accept(Object obj3) {
                                            AVFLaunchFragment oVar3 = AVFLaunchFragment.this;
                                            Throwable th = (Throwable) obj3;
                                            int i3 = AVFLaunchFragment.f20626i0;
                                            C5964j.m2153e(oVar3, "this$0");
                                            oVar3.m3344c1();
                                        }
                                    }));
                                }
                            } else {
                                oVar2.m3344c1();
                            }
                        }
                    }, new AbstractC5960c() { // from class: tencent.td.d
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            AVFLaunchFragment oVar2 = AVFLaunchFragment.this;
                            Throwable th = (Throwable) obj2;
                            int i2 = AVFLaunchFragment.f20626i0;
                            C5964j.m2153e(oVar2, "this$0");
                            oVar2.m3344c1();
                        }
                    }));
                }
            }
        }, new AbstractC5960c() { // from class: tencent.td.f
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                AVFLaunchFragment oVar = AVFLaunchFragment.this;
                int i = AVFLaunchFragment.f20626i0;
                C5964j.m2153e(oVar, "this$0");
                ((Throwable) obj).printStackTrace();
                oVar.m3344c1();
            }
        }));
    }

    /* renamed from: c1 */
    public final void m3344c1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
    }

    /* renamed from: d1 */
    public final void m3343d1(String str, String str2) {
        AppConst.f7502b = str;
        AppConst.f7504d = str2;
        ActivityC6903p K0 = m950K0();
        C5964j.m2154d(K0, "requireActivity()");
        int i = this.f20629h0;
        String str3 = i == EnumC4689a.AVF.type ? "AV范 " : "淘鸡鸡";
        C5964j.m2153e(K0, "activity");
        C5964j.m2153e(str3, "title");
        Intent intent = new Intent(K0, AVFMainActivity.class);
        intent.putExtra("key_toolbar_title", str3);
        intent.putExtra("key_activity_param_1", i);
        m926W0(intent);
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f20629h0 = m948L0().getInt("key_activity_param_platform");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20627f0.clear();
    }
}
