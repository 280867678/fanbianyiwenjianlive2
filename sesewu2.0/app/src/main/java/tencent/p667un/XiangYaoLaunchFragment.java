package tencent.p667un;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.xiangyao.main.XiangYaoDSPMainActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1554s0;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.BaseFragment;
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
import tencent.p636tn.XiangYaoApi;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.un.h */
/* loaded from: classes.dex */
public final class XiangYaoLaunchFragment extends BaseFragment {

    /* renamed from: g0 */
    public static final /* synthetic */ int f21542g0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f21543f0 = new LinkedHashMap();

    public XiangYaoLaunchFragment() {
        C5964j.m2154d(XiangYaoLaunchFragment.class.getSimpleName(), "XiangYaoLaunchFragment::class.java.simpleName");
        EnumC4689a aVar = EnumC4689a.XiangYao;
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f21543f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.xiang_yao_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.un.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                final XiangYaoLaunchFragment hVar = XiangYaoLaunchFragment.this;
                int i = XiangYaoLaunchFragment.f21542g0;
                C5964j.m2153e(hVar, "this$0");
                List<String> list = C1554s0.f7716b;
                C5964j.m2154d(list, "hostContent");
                ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
                for (final String str : list) {
                    arrayList.add(new SingleFromCallable(new Callable() { // from class: tencent.un.e
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            XiangYaoLaunchFragment hVar2 = XiangYaoLaunchFragment.this;
                            String str2 = r2;
                            String str3 = str;
                            int i2 = XiangYaoLaunchFragment.f21542g0;
                            C5964j.m2153e(hVar2, "this$0");
                            C5964j.m2153e(str2, "$jobName");
                            C5964j.m2153e(str3, "$it");
                            Request.C2780a aVar = new Request.C2780a();
                            aVar.m7657f(C5964j.m2149i(str3, "/api"));
                            String str4 = C1554s0.f7715a;
                            aVar.f12106c.m7598a("User-Agent", "okhttp/3.9.1");
                            boolean z = false;
                            try {
                                z = true;
                                ((RealCall) OkHttpUtils.m3801A().mo7644a(aVar.m7662a())).m7667b().close();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            return new Tuples(str3, Boolean.valueOf(z));
                        }
                    }).m3707h(Schedulers.f12965b));
                }
                Object b = Single.m3711d(arrayList).m3727c(C5644c.f21535a).m3728b();
                C5964j.m2154d(b, "mergeDelayError(\n       …        }.blockingFirst()");
                return (String) ((Tuples) b).m6700c();
            }
        }).m3712c(C5642a.f21533a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.un.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                XiangYaoLaunchFragment hVar = XiangYaoLaunchFragment.this;
                Unit mVar = (Unit) obj;
                int i = XiangYaoLaunchFragment.f21542g0;
                C5964j.m2153e(hVar, "this$0");
                Objects.requireNonNull(XiangYaoApi.f20847a);
                if (XiangYaoApi.C5520a.f20849b == null) {
                    AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
                    hVar.m950K0().finish();
                    return;
                }
                Objects.requireNonNull(SPRepo.m1193e());
                String string = SPRepo.f25592c.f6189a.getString("sp_xiang_yao_device_id", "");
                C5964j.m2154d(string, "deviceID");
                if (string.length() == 0) {
                    string = UUID.randomUUID().toString();
                    Objects.requireNonNull(SPRepo.m1193e());
                    SharedPreferencesUtil dVar = SPRepo.f25592c;
                    dVar.f6190b.putString("sp_xiang_yao_device_id", string);
                    dVar.f6190b.apply();
                }
                C1554s0.f7715a = string;
                ActivityC6903p K0 = hVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                int i2 = EnumC4689a.XiangYao.type;
                C5964j.m2153e(K0, "activity");
                Intent intent = new Intent(K0, XiangYaoDSPMainActivity.class);
                intent.putExtra("key_activity_param_1", i2);
                hVar.m926W0(intent);
                hVar.m950K0().finish();
            }
        }, new AbstractC5960c() { // from class: tencent.un.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                XiangYaoLaunchFragment hVar = XiangYaoLaunchFragment.this;
                int i = XiangYaoLaunchFragment.f21542g0;
                C5964j.m2153e(hVar, "this$0");
                ((Throwable) obj).printStackTrace();
                AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
                hVar.m950K0().finish();
            }
        }));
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
        this.f21543f0.clear();
    }
}
