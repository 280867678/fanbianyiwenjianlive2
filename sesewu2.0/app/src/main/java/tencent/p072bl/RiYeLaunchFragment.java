package tencent.p072bl;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeUserInfo;
import com.qq.ssw.v2.nidongde.riye.main.RiYeMainActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p127dc.C1528f0;
import tencent.p143ds.SingleFromCallable;
import tencent.p159ec.InMemoryRepo;
import tencent.p191fc.BaseFragment;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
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
import tencent.p768y0.ActivityC6903p;
import tencent.p788yk.RiYeApi;

/* renamed from: tencent.bl.j */
/* loaded from: classes.dex */
public final class RiYeLaunchFragment extends BaseFragment {

    /* renamed from: g0 */
    public static final /* synthetic */ int f6105g0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f6106f0 = new LinkedHashMap();

    public RiYeLaunchFragment() {
        C5964j.m2154d(RiYeLaunchFragment.class.getSimpleName(), "RiYeLaunchFragment::class.java.simpleName");
        EnumC4689a aVar = EnumC4689a.YouShou;
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f6106f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.ri_ye_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.bl.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                final RiYeLaunchFragment jVar = RiYeLaunchFragment.this;
                int i = RiYeLaunchFragment.f6105g0;
                C5964j.m2153e(jVar, "this$0");
                List<String> list = C1528f0.f7575g;
                C5964j.m2154d(list, "hostContent");
                ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
                for (final String str : list) {
                    arrayList.add(new SingleFromCallable(new Callable() { // from class: tencent.bl.i
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            RiYeLaunchFragment jVar2 = RiYeLaunchFragment.this;
                            String str2 = r2;
                            String str3 = str;
                            int i2 = RiYeLaunchFragment.f6105g0;
                            C5964j.m2153e(jVar2, "this$0");
                            C5964j.m2153e(str2, "$jobName");
                            C5964j.m2153e(str3, "$it");
                            Request.C2780a aVar = new Request.C2780a();
                            aVar.m7657f(str3);
                            aVar.f12106c.m7598a("User-Agent", InMemoryRepo.m8890a().f8449a);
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
                Object b = Single.m3711d(arrayList).m3727c(C1111f.f6099a).m3728b();
                C5964j.m2154d(b, "mergeDelayError(\n       …        }.blockingFirst()");
                return Uri.parse((String) ((Tuples) b).m6700c());
            }
        }).m3712c(C1112g.f6100a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.bl.h
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                final RiYeLaunchFragment jVar = RiYeLaunchFragment.this;
                Unit mVar = (Unit) obj;
                int i = RiYeLaunchFragment.f6105g0;
                C5964j.m2153e(jVar, "this$0");
                Objects.requireNonNull(RiYeApi.f26581a);
                if (RiYeApi.C7046a.f26583b == null) {
                    jVar.m9656c1();
                    return;
                }
                final String n = LSJUtil.m6746n();
                C1528f0.f7571c = n;
                RiYeApi iVar = RiYeApi.C7046a.f26583b;
                if (iVar != null) {
                    CompositeDisposable aVar = jVar.f9200e0;
                    C5964j.m2154d(n, "deviceId");
                    aVar.mo1729c(iVar.m521e(n).m3712c(C1108c.f6096a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.bl.b
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            String str = n;
                            RiYeLaunchFragment jVar2 = jVar;
                            RiYeUserInfo riYeUserInfo = (RiYeUserInfo) obj2;
                            int i2 = RiYeLaunchFragment.f6105g0;
                            C5964j.m2153e(jVar2, "this$0");
                            if (riYeUserInfo.getUser_id() == null || riYeUserInfo.getToken() == null) {
                                jVar2.m9656c1();
                                return;
                            }
                            C1528f0.f7571c = str;
                            C1528f0.f7572d = riYeUserInfo.getUser_id();
                            C1528f0.f7573e = riYeUserInfo.getToken();
                            ActivityC6903p K0 = jVar2.m950K0();
                            C5964j.m2154d(K0, "requireActivity()");
                            C5964j.m2153e(K0, "activity");
                            jVar2.m926W0(new Intent(K0, RiYeMainActivity.class));
                            jVar2.m950K0().finish();
                        }
                    }, new AbstractC5960c() { // from class: tencent.bl.a
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            RiYeLaunchFragment jVar2 = RiYeLaunchFragment.this;
                            Throwable th = (Throwable) obj2;
                            int i2 = RiYeLaunchFragment.f6105g0;
                            C5964j.m2153e(jVar2, "this$0");
                            jVar2.m9656c1();
                        }
                    }));
                }
            }
        }, new AbstractC5960c() { // from class: tencent.bl.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                RiYeLaunchFragment jVar = RiYeLaunchFragment.this;
                Throwable th = (Throwable) obj;
                int i = RiYeLaunchFragment.f6105g0;
                C5964j.m2153e(jVar, "this$0");
                jVar.m9656c1();
            }
        }));
    }

    /* renamed from: c1 */
    public final void m9656c1() {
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
        this.f6106f0.clear();
    }
}
