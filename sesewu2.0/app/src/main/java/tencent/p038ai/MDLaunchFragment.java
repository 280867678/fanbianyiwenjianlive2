package tencent.p038ai;

import android.content.Intent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.madou.api.model.request.MDCommonRequest;
import com.qq.ssw.v2.nidongde.madou.api.model.request.MDLoginRequest;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDConfig;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDConfigType;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDNavInfo;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDResponse;
import com.qq.ssw.v2.nidongde.madou.main.MDMainActivity;
import com.qq.ssw6.R;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1553s;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.BaseFragment;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p455ns.Unit;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;
import tencent.p785yh.MDApi;

/* renamed from: tencent.ai.k */
/* loaded from: classes.dex */
public final class MDLaunchFragment extends BaseFragment {

    /* renamed from: i0 */
    public static final /* synthetic */ int f5526i0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f5527f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public final List<MDNavInfo> f5528g0 = new ArrayList();

    /* renamed from: h0 */
    public final OkHttpClient f5529h0;

    public MDLaunchFragment() {
        OkHttpClient.C2775b bVar = new OkHttpClient.C2775b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.m7673c(5L, timeUnit);
        bVar.m7672d(5L, timeUnit);
        bVar.m7670f(5L, timeUnit);
        bVar.f12077w = true;
        this.f5529h0 = new OkHttpClient(bVar);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Map<Integer, View> map = this.f5527f0;
        View view = map.get(Integer.valueOf((int) R.id.root));
        view = null;
        if (view == null) {
            View view2 = this.f25994P;
            if (view2 != null && (view = view2.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view);
            }
        }
        ((ConstraintLayout) view).setBackgroundResource(R.drawable.md_launch);
        this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.ai.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                MDLaunchFragment kVar = MDLaunchFragment.this;
                int i = MDLaunchFragment.f5526i0;
                C5964j.m2153e(kVar, "this$0");
                Request.C2780a aVar = new Request.C2780a();
                aVar.m7657f(C1553s.f7706a);
                C2793i0 b = ((RealCall) kVar.f5529h0.mo7644a(aVar.m7662a())).m7667b();
                AbstractC2797k0 k0Var = b.f12177g;
                C5964j.m2155c(k0Var);
                try {
                    str = LSJUtil.m6740t(k0Var.m7634W());
                } catch (Exception unused) {
                    str = "";
                }
                b.close();
                MDConfig mDConfig = (MDConfig) ((MDResponse) GsonUtil.m2230b(str, new MDConfigType().getType())).getData();
                C1553s.f7708c = mDConfig.getApi();
                C1553s.f7709d = mDConfig.getImage();
                C1553s.f7707b = mDConfig.getKey();
                C1553s.f7714i = mDConfig.getVideo();
                MDApi.C7014a aVar2 = MDApi.f26534a;
                String str2 = C1553s.f7708c;
                C5964j.m2154d(str2, "API_URL");
                Objects.requireNonNull(aVar2);
                C5964j.m2153e(str2, "baseUrl");
                Retrofit.C1167b value = MDApi.C7014a.f26537c.getValue();
                C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
                Retrofit.C1167b bVar = value;
                bVar.m9605a(str2);
                MDApi.C7014a.f26536b = (MDApi) bVar.m9604b().m9610b(MDApi.class);
                return Unit.f15028a;
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ai.e
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                final MDLaunchFragment kVar = MDLaunchFragment.this;
                Unit mVar = (Unit) obj;
                int i = MDLaunchFragment.f5526i0;
                C5964j.m2153e(kVar, "this$0");
                Objects.requireNonNull(MDApi.f26534a);
                MDApi eVar = MDApi.C7014a.f26536b;
                if (eVar != null) {
                    kVar.f9200e0.mo1729c(eVar.m531e(C5964j.m2149i(C1553s.f7708c, "home/nav"), OkHttpUtils.m3795G(new MDCommonRequest(null, null, null, null, 15, null))).m3712c(C0900c.f5518a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ai.d
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            final MDLaunchFragment kVar2 = MDLaunchFragment.this;
                            List list = (List) obj2;
                            int i2 = MDLaunchFragment.f5526i0;
                            C5964j.m2153e(kVar2, "this$0");
                            kVar2.f5528g0.clear();
                            List<MDNavInfo> list2 = kVar2.f5528g0;
                            C5964j.m2154d(list, "it");
                            list2.addAll(list);
                            Objects.requireNonNull(SPRepo.m1193e());
                            String str = "";
                            String string = SPRepo.f25592c.f6189a.getString("sp_md_device_id_v2", str);
                            C5964j.m2154d(string, "deviceID");
                            if (string.length() == 0) {
                                StringBuffer stringBuffer = new StringBuffer();
                                stringBuffer.append(UUID.randomUUID().toString().replace("-", str));
                                StringBuilder sb = new StringBuilder();
                                try {
                                    byte[] digest = MessageDigest.getInstance("MD5").digest(stringBuffer.toString().getBytes());
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    for (int i3 = 0; i3 < digest.length; i3++) {
                                        int i4 = digest[i3];
                                        if (i4 < 0) {
                                            i4 += 256;
                                        }
                                        if (i4 < 16) {
                                            stringBuffer2.append("0");
                                        }
                                        stringBuffer2.append(Integer.toHexString(i4));
                                    }
                                    str = stringBuffer2.toString().toLowerCase();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                sb.append(str);
                                sb.append(System.currentTimeMillis());
                                string = sb.toString();
                            }
                            C5964j.m2154d(string, "deviceID");
                            Objects.requireNonNull(MDApi.f26534a);
                            MDApi eVar2 = MDApi.C7014a.f26536b;
                            if (eVar2 != null) {
                                kVar2.f9200e0.mo1729c(eVar2.m535a(C5964j.m2149i(C1553s.f7708c, "home/login"), OkHttpUtils.m3795G(new MDLoginRequest(null, string, 1, null))).m3712c(C0899b.f5517a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ai.f
                                    @Override // tencent.p702vr.AbstractC5960c
                                    public final void accept(Object obj3) {
                                        MDLaunchFragment kVar3 = MDLaunchFragment.this;
                                        Unit mVar2 = (Unit) obj3;
                                        int i5 = MDLaunchFragment.f5526i0;
                                        C5964j.m2153e(kVar3, "this$0");
                                        ActivityC6903p K0 = kVar3.m950K0();
                                        C5964j.m2154d(K0, "requireActivity()");
                                        List<MDNavInfo> list3 = kVar3.f5528g0;
                                        C5964j.m2153e(K0, "activity");
                                        C5964j.m2153e(list3, "navInfoData");
                                        Intent intent = new Intent(K0, MDMainActivity.class);
                                        intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(list3));
                                        kVar3.m926W0(intent);
                                        kVar3.m950K0().finish();
                                    }
                                }, new AbstractC5960c() { // from class: tencent.ai.h
                                    @Override // tencent.p702vr.AbstractC5960c
                                    public final void accept(Object obj3) {
                                        MDLaunchFragment kVar3 = MDLaunchFragment.this;
                                        int i5 = MDLaunchFragment.f5526i0;
                                        C5964j.m2153e(kVar3, "this$0");
                                        ((Throwable) obj3).printStackTrace();
                                        kVar3.m9876c1();
                                    }
                                }));
                            }
                        }
                    }, new AbstractC5960c() { // from class: tencent.ai.i
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            MDLaunchFragment kVar2 = MDLaunchFragment.this;
                            int i2 = MDLaunchFragment.f5526i0;
                            C5964j.m2153e(kVar2, "this$0");
                            ((Throwable) obj2).printStackTrace();
                            kVar2.m9876c1();
                        }
                    }));
                }
            }
        }, new AbstractC5960c() { // from class: tencent.ai.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                MDLaunchFragment kVar = MDLaunchFragment.this;
                int i = MDLaunchFragment.f5526i0;
                C5964j.m2153e(kVar, "this$0");
                ((Throwable) obj).printStackTrace();
                kVar.m9876c1();
            }
        }));
    }

    /* renamed from: c1 */
    public final void m9876c1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f5527f0.clear();
    }
}
