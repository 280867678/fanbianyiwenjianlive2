package tencent.p139do;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.main.XiaoHuangShuDSPMainActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p127dc.C1556t0;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.BaseFragment;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.C2793i0;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.do.i */
/* loaded from: classes.dex */
public final class XiaoHuangShuLaunchFragment extends BaseFragment {

    /* renamed from: h0 */
    public static final /* synthetic */ int f8038h0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f8039f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public final OkHttpClient f8040g0;

    public XiaoHuangShuLaunchFragment() {
        C5964j.m2154d(XiaoHuangShuLaunchFragment.class.getSimpleName(), "XiaoHuangShuLaunchFragment::class.java.simpleName");
        EnumC4689a aVar = EnumC4689a.XiaoHuangShu;
        OkHttpClient A = OkHttpUtils.m3801A();
        Objects.requireNonNull(A);
        OkHttpClient.C2775b bVar = new OkHttpClient.C2775b(A);
        bVar.m7671e(OkHttpUtils.m3800B());
        this.f8040g0 = new OkHttpClient(bVar);
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f8039f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.xiao_huang_shu_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.do.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                final XiaoHuangShuLaunchFragment iVar = XiaoHuangShuLaunchFragment.this;
                int i = XiaoHuangShuLaunchFragment.f8038h0;
                C5964j.m2153e(iVar, "this$0");
                List<String> list = C1556t0.f7723e;
                C5964j.m2154d(list, "hostContent");
                ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
                for (final String str : list) {
                    arrayList.add(new SingleFromCallable(new Callable() { // from class: tencent.do.a
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            boolean z;
                            Exception e;
                            C2793i0 b;
                            XiaoHuangShuLaunchFragment iVar2 = XiaoHuangShuLaunchFragment.this;
                            String str2 = r2;
                            String str3 = str;
                            int i2 = XiaoHuangShuLaunchFragment.f8038h0;
                            C5964j.m2153e(iVar2, "this$0");
                            C5964j.m2153e(str2, "$jobName");
                            C5964j.m2153e(str3, "$it");
                            Request.C2780a aVar = new Request.C2780a();
                            aVar.m7657f(str3);
                            try {
                                b = ((RealCall) iVar2.f8040g0.mo7644a(aVar.m7662a())).m7667b();
                                z = true;
                            } catch (Exception e2) {
                                e = e2;
                                z = false;
                            }
                            try {
                                b.close();
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                                return new Tuples(str3, Boolean.valueOf(z));
                            }
                            return new Tuples(str3, Boolean.valueOf(z));
                        }
                    }).m3707h(Schedulers.f12965b));
                }
                Object b = Single.m3711d(arrayList).m3727c(C1654e.f8034a).m3728b();
                C5964j.m2154d(b, "mergeDelayError(\n       …        }.blockingFirst()");
                return (String) ((Tuples) b).m6700c();
            }
        }).m3712c(C1655f.f8035a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.do.g
            /* JADX WARN: Code restructure failed: missing block: B:34:0x00c0, code lost:
                r5 = r6.getHardwareAddress();
             */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x00c4, code lost:
                if (r5 != null) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x00c7, code lost:
                r6 = new java.lang.StringBuilder();
                r7 = r5.length;
                r8 = 0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x00ce, code lost:
                if (r8 >= r7) goto L90;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00d0, code lost:
                r6.append(java.lang.String.format("%02X:", java.lang.Byte.valueOf(r5[r8])));
                r8 = r8 + 1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:41:0x00ea, code lost:
                if (r6.length() <= 0) goto L43;
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x00ec, code lost:
                r6.deleteCharAt(r6.length() - 1);
             */
            /* JADX WARN: Code restructure failed: missing block: B:43:0x00f4, code lost:
                r5 = r6.toString();
             */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0104  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0147  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x014e  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0150  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0178  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x01ae  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x01b1  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x01e7  */
            @Override // tencent.p702vr.AbstractC5960c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void accept(java.lang.Object r13) {
                /*
                    Method dump skipped, instructions count: 491
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: tencent.p139do.C1656g.accept(java.lang.Object):void");
            }
        }, new AbstractC5960c() { // from class: tencent.do.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                XiaoHuangShuLaunchFragment iVar = XiaoHuangShuLaunchFragment.this;
                int i = XiaoHuangShuLaunchFragment.f8038h0;
                C5964j.m2153e(iVar, "this$0");
                ((Throwable) obj).printStackTrace();
                iVar.m9030d1();
            }
        }));
    }

    /* renamed from: c1 */
    public final void m9031c1() {
        ActivityC6903p K0 = m950K0();
        C5964j.m2154d(K0, "requireActivity()");
        int i = EnumC4689a.XiaoHuangShu.type;
        C5964j.m2153e(K0, "activity");
        Intent intent = new Intent(K0, XiaoHuangShuDSPMainActivity.class);
        intent.putExtra("key_activity_param_1", i);
        m926W0(intent);
        m950K0().finish();
    }

    /* renamed from: d1 */
    public final void m9030d1() {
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
        this.f8039f0.clear();
    }
}
