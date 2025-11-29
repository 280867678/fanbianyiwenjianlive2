package tencent.p321ji;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.request.ManManLuRegisterRequest;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuDomain;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuHostsResponse;
import com.qq.ssw.v2.nidongde.manmanlu.main.ManManLuMainActivity;
import com.qq.ssw.v2.nidongde.manmanlu.novel.ManManLuNovelActivity;
import com.qq.ssw6.R;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1557u;
import tencent.p127dc.C1565y;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.BaseFragment;
import tencent.p228gi.ManManLuApi;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p455ns.Tuples;
import tencent.p455ns.Unit;
import tencent.p507pi.ManManLuHandler;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.ji.o */
/* loaded from: classes.dex */
public final class ManManLuLaunchFragment extends BaseFragment {

    /* renamed from: j0 */
    public static final /* synthetic */ int f11933j0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f11934f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public final String f11935g0;

    /* renamed from: h0 */
    public int f11936h0;

    /* renamed from: i0 */
    public final OkHttpClient f11937i0;

    public ManManLuLaunchFragment() {
        String simpleName = ManManLuLaunchFragment.class.getSimpleName();
        C5964j.m2154d(simpleName, "ManManLuLaunchFragment::class.java.simpleName");
        this.f11935g0 = simpleName;
        OkHttpClient.C2775b bVar = new OkHttpClient.C2775b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.m7673c(5L, timeUnit);
        bVar.m7672d(10L, timeUnit);
        bVar.m7670f(5L, timeUnit);
        bVar.f12077w = true;
        bVar.m7674b(null);
        bVar.m7671e(OkHttpUtils.m3800B());
        this.f11937i0 = new OkHttpClient(bVar);
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        if (!LSJUtil.m6764B(this.f11936h0)) {
            ((ConstraintLayout) m7704c1(R.id.root)).setBackgroundResource(R.drawable.nana_launch);
        } else {
            ((ConstraintLayout) m7704c1(R.id.root)).setBackgroundResource(R.drawable.man_man_lu_launch);
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.ji.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                String str2;
                String str3;
                ManManLuLaunchFragment oVar = ManManLuLaunchFragment.this;
                int i = ManManLuLaunchFragment.f11933j0;
                C5964j.m2153e(oVar, "this$0");
                Request.C2780a aVar = new Request.C2780a();
                ManManLuHandler aVar2 = ManManLuHandler.f17258a;
                if (LSJUtil.m6764B(ManManLuHandler.f17259b.type)) {
                    str2 = C1557u.f7727b;
                    str = "FETCH_HOST_URL";
                } else {
                    str2 = C1565y.f7785c;
                    str = "HOST_URL";
                }
                C5964j.m2154d(str2, str);
                aVar.m7657f(str2);
                for (Map.Entry entry : ((LinkedHashMap) ManManLuHandler.m4902c("host.txt")).entrySet()) {
                    aVar.f12106c.m7598a((String) entry.getKey(), (String) entry.getValue());
                }
                C2793i0 b = ((RealCall) oVar.f11937i0.mo7644a(aVar.m7662a())).m7667b();
                AbstractC2797k0 k0Var = b.f12177g;
                C5964j.m2155c(k0Var);
                try {
                    String b2 = LSJUtil.m6758b(new IvParameterSpec(LSJUtil.m6757c("TNzGV5P8ikpnNZOnK5Z3XA==")), new SecretKeySpec(LSJUtil.m6757c("Kp0YhE24edXfJySdI4U/naedvDbWvXQKAlUp5zpVCh4="), "AES"), k0Var.m7634W());
                    str3 = b2.substring(32, b2.length() - 32);
                } catch (Exception e) {
                    e.printStackTrace();
                    str3 = "";
                }
                b.close();
                C5964j.m2154d(str3, "decryptContent");
                return (ManManLuHostsResponse) GsonUtil.m2231a(str3, ManManLuHostsResponse.class);
            }
        }).m3712c(new AbstractC5961d() { // from class: tencent.ji.g
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                String str;
                String str2;
                final ManManLuLaunchFragment oVar = ManManLuLaunchFragment.this;
                ManManLuHostsResponse manManLuHostsResponse = (ManManLuHostsResponse) obj;
                int i = ManManLuLaunchFragment.f11933j0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(manManLuHostsResponse, "it");
                Log.d(oVar.f11935g0, C5964j.m2149i("start test api, api size ", Integer.valueOf(manManLuHostsResponse.getApi().size())));
                oVar.m950K0().runOnUiThread(new Runnable() { // from class: tencent.ji.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ManManLuLaunchFragment oVar2 = ManManLuLaunchFragment.this;
                        String str3 = r2;
                        int i2 = ManManLuLaunchFragment.f11933j0;
                        C5964j.m2153e(oVar2, "this$0");
                        C5964j.m2153e(str3, "$tips");
                        if (oVar2.m8582b1()) {
                            ((TextView) oVar2.m7704c1(R.id.loading_tips)).setText(str3);
                        }
                    }
                });
                String c = oVar.m7703d1("api", manManLuHostsResponse.getApi()).m6700c();
                Log.d(oVar.f11935g0, C5964j.m2149i("api use ", c));
                Log.d(oVar.f11935g0, C5964j.m2149i("start test comic,comic size ", Integer.valueOf(manManLuHostsResponse.getComic().size())));
                if (oVar.f11936h0 == EnumC4689a.ManManLu.type) {
                    oVar.m950K0().runOnUiThread(new Runnable() { // from class: tencent.ji.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            ManManLuLaunchFragment oVar2 = ManManLuLaunchFragment.this;
                            String str3 = r2;
                            int i2 = ManManLuLaunchFragment.f11933j0;
                            C5964j.m2153e(oVar2, "this$0");
                            C5964j.m2153e(str3, "$tips");
                            if (oVar2.m8582b1()) {
                                ((TextView) oVar2.m7704c1(R.id.loading_tips)).setText(str3);
                            }
                        }
                    });
                    str = oVar.m7703d1("comic", manManLuHostsResponse.getComic()).m6700c();
                } else {
                    str = "http://127.0.0.1";
                }
                Log.d(oVar.f11935g0, C5964j.m2149i("comic use ", str));
                Log.d(oVar.f11935g0, "start test fiction");
                Log.d(oVar.f11935g0, C5964j.m2149i("start test fiction,fiction size ", Integer.valueOf(manManLuHostsResponse.getFiction().size())));
                if (oVar.f11936h0 == EnumC4689a.ManManLu_Novel.type) {
                    oVar.m950K0().runOnUiThread(new Runnable() { // from class: tencent.ji.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            ManManLuLaunchFragment oVar2 = ManManLuLaunchFragment.this;
                            String str3 = r2;
                            int i2 = ManManLuLaunchFragment.f11933j0;
                            C5964j.m2153e(oVar2, "this$0");
                            C5964j.m2153e(str3, "$tips");
                            if (oVar2.m8582b1()) {
                                ((TextView) oVar2.m7704c1(R.id.loading_tips)).setText(str3);
                            }
                        }
                    });
                    str2 = oVar.m7703d1("fiction", manManLuHostsResponse.getFiction()).m6700c();
                } else {
                    str2 = "http://127.0.0.1";
                }
                Log.d(oVar.f11935g0, C5964j.m2149i("fiction use ", str2));
                Log.d(oVar.f11935g0, C5964j.m2149i("stream use ", "http://127.0.0.1"));
                oVar.m950K0().runOnUiThread(new Runnable() { // from class: tencent.ji.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ManManLuLaunchFragment oVar2 = ManManLuLaunchFragment.this;
                        String str3 = r2;
                        int i2 = ManManLuLaunchFragment.f11933j0;
                        C5964j.m2153e(oVar2, "this$0");
                        C5964j.m2153e(str3, "$tips");
                        if (oVar2.m8582b1()) {
                            ((TextView) oVar2.m7704c1(R.id.loading_tips)).setText(str3);
                        }
                    }
                });
                return new String[]{c, str, str2, "http://127.0.0.1"};
            }
        }).m3712c(new AbstractC5961d() { // from class: tencent.ji.f
            @Override // tencent.p702vr.AbstractC5961d
            public final Object apply(Object obj) {
                ManManLuLaunchFragment oVar = ManManLuLaunchFragment.this;
                String[] strArr = (String[]) obj;
                int i = ManManLuLaunchFragment.f11933j0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(strArr, "it");
                if (LSJUtil.m6764B(oVar.f11936h0)) {
                    C1557u.f7728c = strArr[0];
                    C1557u.f7729d = strArr[1];
                    C1557u.f7730e = strArr[2];
                    String str = strArr[3];
                    RequestOptions fVar = C1557u.f7726a;
                }
                ManManLuApi.C2165a aVar = ManManLuApi.f9900a;
                String str2 = strArr[0];
                Objects.requireNonNull(aVar);
                C5964j.m2153e(str2, "baseUrl");
                Retrofit.C1167b value = ManManLuApi.C2165a.f9903c.getValue();
                C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
                Retrofit.C1167b bVar = value;
                bVar.m9605a(str2);
                ManManLuApi.C2165a.f9902b = (ManManLuApi) bVar.m9604b().m9610b(ManManLuApi.class);
                return Unit.f15028a;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ji.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                String str;
                String str2;
                final ManManLuLaunchFragment oVar = ManManLuLaunchFragment.this;
                Unit mVar = (Unit) obj;
                int i = ManManLuLaunchFragment.f11933j0;
                C5964j.m2153e(oVar, "this$0");
                String str3 = "";
                if (LSJUtil.m6764B(oVar.f11936h0)) {
                    Objects.requireNonNull(SPRepo.m1193e());
                    String string = SPRepo.f25592c.f6189a.getString("sp_man_man_lu_device_id", str3);
                    C5964j.m2154d(string, "getInstance().fetchManManLuDeviceId()");
                    if (string.length() == 0) {
                        SPRepo e = SPRepo.m1193e();
                        String uuid = UUID.randomUUID().toString();
                        Objects.requireNonNull(e);
                        SharedPreferencesUtil dVar = SPRepo.f25592c;
                        dVar.f6190b.putString("sp_man_man_lu_device_id", uuid);
                        dVar.f6190b.apply();
                    }
                    Objects.requireNonNull(SPRepo.m1193e());
                    str = SPRepo.f25592c.f6189a.getString("sp_man_man_lu_device_id", str3);
                    C1557u.f7735j = str;
                    C5964j.m2154d(str, "{\n            if (SPRepo…onfig.DEVICE_ID\n        }");
                } else {
                    Objects.requireNonNull(SPRepo.m1193e());
                    String string2 = SPRepo.f25592c.f6189a.getString("sp_mi_mei_device_id", str3);
                    C5964j.m2154d(string2, "getInstance().fetchMiMeiDeviceId()");
                    if (string2.length() == 0) {
                        SPRepo e2 = SPRepo.m1193e();
                        String uuid2 = UUID.randomUUID().toString();
                        Objects.requireNonNull(e2);
                        SharedPreferencesUtil dVar2 = SPRepo.f25592c;
                        dVar2.f6190b.putString("sp_mi_mei_device_id", uuid2);
                        dVar2.f6190b.apply();
                    }
                    Objects.requireNonNull(SPRepo.m1193e());
                    str = SPRepo.f25592c.f6189a.getString("sp_mi_mei_device_id", str3);
                    C5964j.m2154d(str, "{\n            if (SPRepo…MiMeiDeviceId()\n        }");
                }
                String str4 = str;
                if (LSJUtil.m6764B(oVar.f11936h0)) {
                    Objects.requireNonNull(SPRepo.m1193e());
                    str2 = SPRepo.f25592c.f6189a.getString("sp_man_man_lu_token", str3);
                    C1557u.f7733h = str2;
                } else {
                    Objects.requireNonNull(SPRepo.m1193e());
                    str2 = SPRepo.f25592c.f6189a.getString("sp_man_man_lu_token", str3);
                    C1557u.f7733h = str2;
                }
                C5964j.m2154d(str2, "token");
                if (str2.length() == 0) {
                    Objects.requireNonNull(ManManLuApi.f9900a);
                    if (ManManLuApi.C2165a.f9902b == null) {
                        oVar.m7702e1();
                        return;
                    }
                    try {
                        byte[] digest = MessageDigest.getInstance("SHA-256").digest(("hcg" + str4 + "hcg").getBytes(Charset.forName("UTF-8")));
                        StringBuilder sb = new StringBuilder();
                        sb.append((CharSequence) str3);
                        int length = digest.length;
                        int i2 = 0;
                        for (int i3 = 0; i3 < length; i3++) {
                            byte b = digest[i3];
                            i2++;
                            if (i2 > 1) {
                                sb.append((CharSequence) str3);
                            }
                            sb.append((CharSequence) String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(Byte.valueOf(b).byteValue())}, 1)));
                        }
                        sb.append((CharSequence) str3);
                        str3 = sb.toString();
                    } catch (Exception unused) {
                    }
                    String str5 = str3;
                    C5964j.m2154d(str5, "generateRegisterKey(deviceId)");
                    ManManLuRegisterRequest manManLuRegisterRequest = new ManManLuRegisterRequest(null, str5, Build.BRAND + '_' + ((Object) Build.MODEL), 0, str4, 9, null);
                    CompositeDisposable aVar = oVar.f9200e0;
                    Objects.requireNonNull(ManManLuApi.f9900a);
                    ManManLuApi aVar2 = ManManLuApi.C2165a.f9902b;
                    C5964j.m2155c(aVar2);
                    aVar.mo1729c(aVar2.m8417a(manManLuRegisterRequest).m3712c(C2743n.f11932a).m3712c(C2733d.f11921a).m3712c(new AbstractC5961d() { // from class: tencent.ji.m
                        @Override // tencent.p702vr.AbstractC5961d
                        public final Object apply(Object obj2) {
                            ManManLuLaunchFragment oVar2 = ManManLuLaunchFragment.this;
                            String str6 = (String) obj2;
                            int i4 = ManManLuLaunchFragment.f11933j0;
                            C5964j.m2153e(oVar2, "this$0");
                            C5964j.m2153e(str6, "it");
                            if (LSJUtil.m6764B(oVar2.f11936h0)) {
                                Objects.requireNonNull(SPRepo.m1193e());
                                SharedPreferencesUtil dVar3 = SPRepo.f25592c;
                                dVar3.f6190b.putString("sp_man_man_lu_token", str6);
                                dVar3.f6190b.apply();
                                C1557u.f7733h = str6;
                            }
                            return Unit.f15028a;
                        }
                    }).m3712c(C2739j.f11927a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ji.l
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            ManManLuLaunchFragment oVar2 = ManManLuLaunchFragment.this;
                            AbstractC2797k0 k0Var = (AbstractC2797k0) obj2;
                            int i4 = ManManLuLaunchFragment.f11933j0;
                            C5964j.m2153e(oVar2, "this$0");
                            oVar2.m7701f1();
                        }
                    }, new AbstractC5960c() { // from class: tencent.ji.e
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            ManManLuLaunchFragment oVar2 = ManManLuLaunchFragment.this;
                            int i4 = ManManLuLaunchFragment.f11933j0;
                            C5964j.m2153e(oVar2, "this$0");
                            ((Throwable) obj2).printStackTrace();
                            oVar2.m7702e1();
                        }
                    }));
                    return;
                }
                oVar.m7701f1();
            }
        }, new AbstractC5960c() { // from class: tencent.ji.h
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                ManManLuLaunchFragment oVar = ManManLuLaunchFragment.this;
                int i = ManManLuLaunchFragment.f11933j0;
                C5964j.m2153e(oVar, "this$0");
                ((Throwable) obj).printStackTrace();
                oVar.m7702e1();
            }
        }));
    }

    /* renamed from: c1 */
    public View m7704c1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f11934f0;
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

    /* renamed from: d1 */
    public final Tuples<String, Boolean> m7703d1(final String str, List<ManManLuDomain> list) {
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (final ManManLuDomain manManLuDomain : list) {
            arrayList.add(new SingleFromCallable(new Callable() { // from class: tencent.ji.c
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ManManLuLaunchFragment oVar = ManManLuLaunchFragment.this;
                    String str2 = str;
                    ManManLuDomain manManLuDomain2 = manManLuDomain;
                    int i = ManManLuLaunchFragment.f11933j0;
                    C5964j.m2153e(oVar, "this$0");
                    C5964j.m2153e(str2, "$jobName");
                    C5964j.m2153e(manManLuDomain2, "$it");
                    String url = manManLuDomain2.getUrl();
                    String str3 = oVar.f11935g0;
                    Log.d(str3, str2 + ' ' + url + " start test");
                    Request.C2780a aVar = new Request.C2780a();
                    aVar.m7657f(C5964j.m2149i(url, "/speed.html"));
                    aVar.f12106c.m7598a("x-method", str2);
                    ManManLuHandler aVar2 = ManManLuHandler.f17258a;
                    for (Map.Entry entry : ((LinkedHashMap) ManManLuHandler.m4902c("speed.html")).entrySet()) {
                        aVar.f12106c.m7598a((String) entry.getKey(), (String) entry.getValue());
                    }
                    boolean z = false;
                    try {
                        C2793i0 b = ((RealCall) oVar.f11937i0.mo7644a(aVar.m7662a())).m7667b();
                        String str4 = oVar.f11935g0;
                        Log.d(str4, str2 + ' ' + url + " code " + b.f12173c);
                        if (b.f12173c == 200) {
                            z = true;
                        }
                        b.close();
                    } catch (Exception e) {
                        String str5 = oVar.f11935g0;
                        Log.e(str5, str2 + ' ' + url + " test error ", e);
                    }
                    String str6 = oVar.f11935g0;
                    Log.d(str6, str2 + ' ' + url + " end test");
                    return new Tuples(url, Boolean.valueOf(z));
                }
            }).m3707h(Schedulers.f12965b));
        }
        Object b = Single.m3711d(arrayList).m3727c(C2738i.f11926a).m3728b();
        C5964j.m2154d(b, "mergeDelayError(\n       …        }.blockingFirst()");
        return (Tuples) b;
    }

    /* renamed from: e1 */
    public final void m7702e1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f11936h0 = m948L0().getInt("key_activity_param_platform");
    }

    /* renamed from: f1 */
    public final void m7701f1() {
        Intent intent;
        if (this.f11936h0 == EnumC4689a.ManManLu.type) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            int i = this.f11936h0;
            C5964j.m2153e(K0, "activity");
            intent = new Intent(K0, ManManLuMainActivity.class);
            intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(i));
        } else {
            ActivityC6903p K02 = m950K0();
            C5964j.m2154d(K02, "requireActivity()");
            int i2 = this.f11936h0;
            C5964j.m2153e(K02, "activity");
            intent = new Intent(K02, ManManLuNovelActivity.class);
            intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(i2));
        }
        m926W0(intent);
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f11934f0.clear();
    }
}
