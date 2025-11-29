package tencent.p637to;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.xiongmao.dsp.main.XiongMaoDSPMainActivity;
import com.qq.ssw.v2.nidongde.xiongmao.p018av.main.XiongMaoMainTabActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1560v0;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.BaseFragment;
import tencent.p358ko.XiongMaoApi;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Unit;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.to.g */
/* loaded from: classes.dex */
public final class XiongMaoLaunchFragment extends BaseFragment {

    /* renamed from: h0 */
    public static final /* synthetic */ int f20858h0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f20859f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public int f20860g0 = EnumC4689a.XiongMaoDSP.type;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Map<Integer, View> map = this.f20859f0;
        View view = map.get(Integer.valueOf((int) R.id.root));
        view = null;
        if (view == null) {
            View view2 = this.f25994P;
            if (view2 != null && (view = view2.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view);
            }
        }
        ((ConstraintLayout) view).setBackgroundResource(R.drawable.xiong_mao_launch);
        this.f9200e0.mo1729c(new SingleFromCallable(CallableC5526e.f20856a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.to.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                final XiongMaoLaunchFragment gVar = XiongMaoLaunchFragment.this;
                Unit mVar = (Unit) obj;
                int i = XiongMaoLaunchFragment.f20858h0;
                C5964j.m2153e(gVar, "this$0");
                Objects.requireNonNull(SPRepo.m1193e());
                String string = SPRepo.f25592c.f6189a.getString("sp_xiong_mao_unionid", "");
                C5964j.m2154d(string, "unionId");
                boolean z = true;
                if (string.length() == 0) {
                    string = UUID.randomUUID().toString().replace("-", "").toUpperCase();
                    Objects.requireNonNull(SPRepo.m1193e());
                    SharedPreferencesUtil dVar = SPRepo.f25592c;
                    dVar.f6190b.putString("sp_xiong_mao_unionid", string);
                    dVar.f6190b.apply();
                }
                Objects.requireNonNull(SPRepo.m1193e());
                String string2 = SPRepo.f25592c.f6189a.getString("sp_xiong_mao_unionid_1", "");
                C5964j.m2154d(string2, "unionId1");
                if (string2.length() == 0) {
                    string2 = XJUtil.m3456v(32, "0123456789abcdef");
                    Objects.requireNonNull(SPRepo.m1193e());
                    SharedPreferencesUtil dVar2 = SPRepo.f25592c;
                    dVar2.f6190b.putString("sp_xiong_mao_unionid_1", string2);
                    dVar2.f6190b.apply();
                }
                Objects.requireNonNull(SPRepo.m1193e());
                String string3 = SPRepo.f25592c.f6189a.getString("sp_xiong_mao_uuid", "");
                C5964j.m2154d(string3, "uuid");
                if (string3.length() == 0) {
                    string3 = XJUtil.m3456v(32, "0123456789abcdef") + System.currentTimeMillis();
                    Objects.requireNonNull(SPRepo.m1193e());
                    SharedPreferencesUtil dVar3 = SPRepo.f25592c;
                    dVar3.f6190b.putString("sp_xiong_mao_uuid", string3);
                    dVar3.f6190b.apply();
                }
                Objects.requireNonNull(SPRepo.m1193e());
                String string4 = SPRepo.f25592c.f6189a.getString("sp_xiong_mao_android_id", "");
                C5964j.m2154d(string4, "androidID");
                if (string4.length() != 0) {
                    z = false;
                }
                if (z) {
                    string4 = XJUtil.m3454x(16);
                    Objects.requireNonNull(SPRepo.m1193e());
                    SharedPreferencesUtil dVar4 = SPRepo.f25592c;
                    dVar4.f6190b.putString("sp_xiong_mao_android_id", string4);
                    dVar4.f6190b.apply();
                }
                C1560v0.f7754f = string;
                C1560v0.f7755g = string2;
                C1560v0.f7756h = string3;
                C1560v0.f7757i = string4;
                StringBuilder T = outline.m3646T("2");
                T.append(UUID.nameUUIDFromBytes(string4.getBytes()).toString().replace("-", ""));
                C1560v0.f7758j = T.toString();
                Objects.requireNonNull(XiongMaoApi.f12943a);
                XiongMaoApi aVar = XiongMaoApi.C2979a.f12945b;
                if (aVar != null) {
                    CompositeDisposable aVar2 = gVar.f9200e0;
                    String str = C1560v0.f7754f;
                    C5964j.m2154d(str, "UNION_ID");
                    String str2 = C1560v0.f7755g;
                    C5964j.m2154d(str2, "UNION_ID_1");
                    String str3 = C1560v0.f7759k;
                    C5964j.m2154d(str3, "DOWN_FROM");
                    String str4 = Build.MODEL;
                    C5964j.m2154d(str4, "MODEL");
                    String str5 = Build.DEVICE;
                    C5964j.m2154d(str5, "DEVICE");
                    int i2 = Build.VERSION.SDK_INT;
                    String str6 = C1560v0.f7757i;
                    C5964j.m2154d(str6, "ANDROID_ID");
                    String str7 = C1560v0.f7758j;
                    C5964j.m2154d(str7, "UNIQUE_DEVICE_ID");
                    String str8 = C1560v0.f7760l;
                    C5964j.m2154d(str8, "PKG_NAME");
                    String str9 = C1560v0.f7761m;
                    C5964j.m2154d(str9, "APP_SIG");
                    String str10 = C1560v0.f7756h;
                    C5964j.m2154d(str10, "UUID");
                    String str11 = C1560v0.f7762n;
                    C5964j.m2154d(str11, "APP_NAME");
                    aVar2.mo1729c(aVar.m7332e(str, str2, str3, str4, str5, true, 1, true, i2, str6, str7, str8, str9, false, false, str10, str11).m3712c(C5525d.f20855a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.to.b
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            Intent intent;
                            XiongMaoLaunchFragment gVar2 = XiongMaoLaunchFragment.this;
                            Unit mVar2 = (Unit) obj2;
                            int i3 = XiongMaoLaunchFragment.f20858h0;
                            C5964j.m2153e(gVar2, "this$0");
                            if (gVar2.f20860g0 == EnumC4689a.XiongMaoDSP.type) {
                                ActivityC6903p K0 = gVar2.m950K0();
                                C5964j.m2154d(K0, "requireActivity()");
                                int i4 = gVar2.f20860g0;
                                C5964j.m2153e(K0, "activity");
                                intent = new Intent(K0, XiongMaoDSPMainActivity.class);
                                intent.putExtra("key_activity_param_1", i4);
                            } else {
                                ActivityC6903p K02 = gVar2.m950K0();
                                C5964j.m2154d(K02, "requireActivity()");
                                C5964j.m2153e(K02, "activity");
                                intent = new Intent(K02, XiongMaoMainTabActivity.class);
                            }
                            gVar2.m926W0(intent);
                            gVar2.m950K0().finish();
                        }
                    }, new AbstractC5960c() { // from class: tencent.to.f
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            XiongMaoLaunchFragment gVar2 = XiongMaoLaunchFragment.this;
                            int i3 = XiongMaoLaunchFragment.f20858h0;
                            C5964j.m2153e(gVar2, "this$0");
                            ((Throwable) obj2).printStackTrace();
                            AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
                            gVar2.m950K0().finish();
                        }
                    }));
                }
            }
        }, new AbstractC5960c() { // from class: tencent.to.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                XiongMaoLaunchFragment gVar = XiongMaoLaunchFragment.this;
                int i = XiongMaoLaunchFragment.f20858h0;
                C5964j.m2153e(gVar, "this$0");
                ((Throwable) obj).printStackTrace();
                AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
                gVar.m950K0().finish();
            }
        }));
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f20860g0 = m948L0().getInt("key_activity_param_1");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20859f0.clear();
    }
}
