package tencent.p387lm;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.tom.video.TomVideosTabActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1540l0;
import tencent.p191fc.BaseFragment;
import tencent.p356km.TomApi;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p578rr.Single;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* compiled from: TomLaunchFragment.kt */
/* renamed from: tencent.lm.d */
/* loaded from: classes.dex */
public final class C3162d extends BaseFragment {

    /* renamed from: g0 */
    public static final /* synthetic */ int f13501g0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f13502f0 = new LinkedHashMap();

    public C3162d() {
        C5964j.m2154d(C3162d.class.getSimpleName(), "TomLaunchFragment::class.java.simpleName");
        EnumC4689a aVar = EnumC4689a.TOM;
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f13502f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.tom_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        TomApi.C2972a aVar = TomApi.f12924a;
        Objects.requireNonNull(aVar);
        if (TomApi.C2972a.f12926b == null) {
            m7133c1();
            return;
        }
        Objects.requireNonNull(SPRepo.m1193e());
        String string = SPRepo.f25592c.f6189a.getString("sp_tom_device_id", "");
        C5964j.m2154d(string, "deviceId");
        if (string.length() == 0) {
            string = XJUtil.m3452z(15);
            Objects.requireNonNull(SPRepo.m1193e());
            SharedPreferencesUtil dVar = SPRepo.f25592c;
            dVar.f6190b.putString("sp_tom_device_id", string);
            dVar.f6190b.apply();
        }
        C5964j.m2154d(string, "deviceId");
        C1540l0.f7640b = string;
        C5964j.m2154d(string, "DEVICE_ID");
        Objects.requireNonNull(aVar);
        TomApi iVar = TomApi.C2972a.f12926b;
        if (iVar == null) {
            m7133c1();
        } else if (iVar != null) {
            this.f9200e0.mo1729c(Single.m3706i(iVar.m7340d(C4211b.m5265f(new Tuples("deviceId", C1540l0.f7640b), new Tuples("plat", "1"))), iVar.m7338f(C4211b.m5265f(new Tuples("deviceId", C1540l0.f7640b), new Tuples("plat", "1"))), new TomLaunchFragment()).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.lm.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3162d dVar2 = C3162d.this;
                    List list = (List) obj;
                    int i = C3162d.f13501g0;
                    C5964j.m2153e(dVar2, "this$0");
                    C5964j.m2154d(list, "it");
                    ActivityC6903p K0 = dVar2.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list);
                    C5964j.m2153e(K0, "activity");
                    C5964j.m2153e(arrayList, "data");
                    Intent intent = new Intent(K0, TomVideosTabActivity.class);
                    intent.putParcelableArrayListExtra("key_activity_param_1", arrayList);
                    dVar2.m926W0(intent);
                    dVar2.m950K0().finish();
                }
            }, new AbstractC5960c() { // from class: tencent.lm.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3162d dVar2 = C3162d.this;
                    Throwable th = (Throwable) obj;
                    int i = C3162d.f13501g0;
                    C5964j.m2153e(dVar2, "this$0");
                    dVar2.m7133c1();
                }
            }));
        }
    }

    /* renamed from: c1 */
    public final void m7133c1() {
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
        this.f13502f0.clear();
    }
}
