package tencent.p350kg;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.openssl.utils.EncryptUtil;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.p012ks.dsp.dsp_main.KSDSPMainActivity;
import com.qq.ssw.v2.nidongde.p012ks.main.KSMainActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import tencent.p049at.C0969e;
import tencent.p127dc.C1543n;
import tencent.p143ds.SingleFromCallable;
import tencent.p159ec.InMemoryRepo;
import tencent.p191fc.BaseFragment;
import tencent.p226gg.KSApi;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p455ns.Unit;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.kg.m */
/* loaded from: classes.dex */
public final class KSLaunchFragment extends BaseFragment {

    /* renamed from: h0 */
    public static final /* synthetic */ int f12842h0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f12843f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public int f12844g0 = EnumC4689a.KS.type;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Map<Integer, View> map = this.f12843f0;
        View view = map.get(Integer.valueOf((int) R.id.root));
        view = null;
        if (view == null) {
            View view2 = this.f25994P;
            if (view2 != null && (view = view2.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view);
            }
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = this.f12844g0;
        constraintLayout.setBackgroundResource((i == EnumC4689a.KS.type || i == EnumC4689a.KS_DSP.type) ? R.drawable.ks_launch : R.drawable.htt_launch);
        this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.kg.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                final KSLaunchFragment mVar = KSLaunchFragment.this;
                int i2 = KSLaunchFragment.f12842h0;
                C5964j.m2153e(mVar, "this$0");
                List<String> list = C1543n.f7657g;
                C5964j.m2154d(list, "APIs");
                ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
                for (String str : list) {
                    arrayList.add(C5964j.m2149i(str, "/api.php/api"));
                }
                ArrayList arrayList2 = new ArrayList(RxJavaPlugins.m7689b(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    final String str2 = (String) it.next();
                    arrayList2.add(new SingleFromCallable(new Callable() { // from class: tencent.kg.c
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            KSLaunchFragment mVar2 = KSLaunchFragment.this;
                            String str3 = r2;
                            String str4 = str2;
                            int i3 = KSLaunchFragment.f12842h0;
                            C5964j.m2153e(mVar2, "this$0");
                            C5964j.m2153e(str3, "$jobName");
                            C5964j.m2153e(str4, "$it");
                            Request.C2780a aVar = new Request.C2780a();
                            aVar.m7657f(str4);
                            aVar.f12106c.m7598a("User-Agent", InMemoryRepo.m8890a().f8449a);
                            boolean z = false;
                            try {
                                z = true;
                                ((RealCall) OkHttpUtils.m3801A().mo7644a(aVar.m7662a())).m7667b().close();
                            } catch (Exception unused) {
                            }
                            return new Tuples(str4, Boolean.valueOf(z));
                        }
                    }).m3707h(Schedulers.f12965b));
                }
                Object b = Single.m3711d(arrayList2).m3727c(C2911a.f12828a).m3728b();
                C5964j.m2154d(b, "mergeDelayError(\n       …        }.blockingFirst()");
                return Uri.parse((String) ((Tuples) b).m6700c());
            }
        }).m3712c(C2918h.f12837a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.kg.k
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                final KSLaunchFragment mVar = KSLaunchFragment.this;
                Unit mVar2 = (Unit) obj;
                int i2 = KSLaunchFragment.f12842h0;
                C5964j.m2153e(mVar, "this$0");
                Objects.requireNonNull(KSApi.f9886a);
                if (KSApi.C2158a.f9888b == null) {
                    mVar.m7352c1();
                    return;
                }
                Objects.requireNonNull(SPRepo.m1193e());
                String string = SPRepo.f25592c.f6189a.getString("sp_ks_device_id", "");
                C5964j.m2154d(string, "deviceID");
                if (string.length() == 0) {
                    string = OkHttpUtils.m3771x();
                }
                C1543n.f7652b = string;
                mVar.f9200e0.mo1729c(new SingleFromCallable(CallableC2920j.f12839a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.kg.d
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj2) {
                        String str;
                        final KSLaunchFragment mVar3 = KSLaunchFragment.this;
                        KSResponse kSResponse = (KSResponse) obj2;
                        int i3 = KSLaunchFragment.f12842h0;
                        C5964j.m2153e(mVar3, "this$0");
                        Objects.requireNonNull(KSApi.f9886a);
                        KSApi iVar = KSApi.C2158a.f9888b;
                        if (iVar != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("bundle_id", C1543n.f7655e);
                            jSONObject.put("new_player", C1543n.f7656f);
                            jSONObject.put("oauth_type", "android");
                            jSONObject.put("oauth_id", C1543n.f7652b);
                            jSONObject.put("theme", "kslive");
                            jSONObject.put("version", C1543n.f7653c);
                            jSONObject.put("token", "");
                            for (String str2 : C1543n.f7659i) {
                                C5964j.m2154d(str2, "crack_header");
                                List p = C0969e.m9836p(str2, new String[]{","}, false, 0, 6);
                                jSONObject.put((String) p.get(0), p.get(1));
                            }
                            String encode = EncryptUtil.encode(jSONObject.toString());
                            C5964j.m2154d(encode, "data");
                            KSRequest kSRequest = new KSRequest(encode, 0L, false, 6, null);
                            CompositeDisposable aVar = mVar3.f9200e0;
                            if (mVar3.f12844g0 == EnumC4689a.KS.type) {
                                str = C5964j.m2149i(C1543n.f7660j, "/api.php/v2/ChargeVideo/upIndex");
                            } else {
                                str = C5964j.m2149i(C1543n.f7660j, "/api.php/v2/ChargeVideo/vipIndex");
                            }
                            aVar.mo1729c(iVar.m8421h(str, kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1").m3712c(C2912b.f12829a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.kg.l
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj3) {
                                    Intent intent;
                                    KSLaunchFragment mVar4 = KSLaunchFragment.this;
                                    List list = (List) obj3;
                                    int i4 = KSLaunchFragment.f12842h0;
                                    C5964j.m2153e(mVar4, "this$0");
                                    C5964j.m2154d(list, "it");
                                    if (mVar4.f12844g0 == EnumC4689a.KS_DSP.type) {
                                        ActivityC6903p K0 = mVar4.m950K0();
                                        C5964j.m2154d(K0, "requireActivity()");
                                        int i5 = mVar4.f12844g0;
                                        C5964j.m2153e(K0, "activity");
                                        intent = new Intent(K0, KSDSPMainActivity.class);
                                        intent.putExtra("key_activity_param_1", i5);
                                    } else {
                                        ActivityC6903p K02 = mVar4.m950K0();
                                        C5964j.m2154d(K02, "requireActivity()");
                                        int i6 = mVar4.f12844g0;
                                        C5964j.m2153e(K02, "activity");
                                        C5964j.m2153e(list, "navInfoData");
                                        Intent intent2 = new Intent(K02, KSMainActivity.class);
                                        intent2.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(list));
                                        intent2.putExtra("key_activity_param_2", i6);
                                        intent = intent2;
                                    }
                                    mVar4.m926W0(intent);
                                    mVar4.m950K0().finish();
                                }
                            }, new AbstractC5960c() { // from class: tencent.kg.f
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj3) {
                                    KSLaunchFragment mVar4 = KSLaunchFragment.this;
                                    int i4 = KSLaunchFragment.f12842h0;
                                    C5964j.m2153e(mVar4, "this$0");
                                    ((Throwable) obj3).printStackTrace();
                                    mVar4.m7352c1();
                                }
                            }));
                        }
                    }
                }, new AbstractC5960c() { // from class: tencent.kg.g
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj2) {
                        KSLaunchFragment mVar3 = KSLaunchFragment.this;
                        int i3 = KSLaunchFragment.f12842h0;
                        C5964j.m2153e(mVar3, "this$0");
                        ((Throwable) obj2).printStackTrace();
                        mVar3.m7352c1();
                    }
                }));
            }
        }, new AbstractC5960c() { // from class: tencent.kg.i
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                KSLaunchFragment mVar = KSLaunchFragment.this;
                int i2 = KSLaunchFragment.f12842h0;
                C5964j.m2153e(mVar, "this$0");
                ((Throwable) obj).printStackTrace();
                mVar.m7352c1();
            }
        }));
    }

    /* renamed from: c1 */
    public final void m7352c1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f12844g0 = m948L0().getInt("key_activity_param_1");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f12843f0.clear();
    }
}
