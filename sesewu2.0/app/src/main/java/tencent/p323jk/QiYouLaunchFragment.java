package tencent.p323jk;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import com.qq.ssw.v2.nidongde.qiyou.main.QiYouMainActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p127dc.C1520c0;
import tencent.p191fc.BaseFragment;
import tencent.p261hk.QiYouApi;
import tencent.p362ks.Schedulers;
import tencent.p416mk.QiYouHandler;
import tencent.p542qm.EnumC4689a;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.jk.d */
/* loaded from: classes.dex */
public final class QiYouLaunchFragment extends BaseFragment {

    /* renamed from: g0 */
    public static final /* synthetic */ int f11942g0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f11943f0 = new LinkedHashMap();

    public QiYouLaunchFragment() {
        EnumC4689a aVar = EnumC4689a.QiYou;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Map<Integer, View> map = this.f11943f0;
        View view = map.get(Integer.valueOf((int) R.id.root));
        view = null;
        if (view == null) {
            View view2 = this.f25994P;
            if (view2 != null && (view = view2.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view);
            }
        }
        ((ConstraintLayout) view).setBackgroundResource(R.drawable.qi_you_lunch);
        C1520c0.f7537d = "924b2c7d229ca0cbfd34ecf7b8a2ff5b";
        Objects.requireNonNull(QiYouApi.f10354a);
        QiYouApi aVar = QiYouApi.C2318a.f10356b;
        if (aVar != null) {
            QiYouRequest a = QiYouHandler.f13900a.m7008a();
            this.f9200e0.mo1729c(aVar.m8244c(a.getTimestamp(), a.getData(), a.getSign()).m3712c(C2745a.f11939a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.jk.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    QiYouLaunchFragment dVar = QiYouLaunchFragment.this;
                    List list = (List) obj;
                    int i = QiYouLaunchFragment.f11942g0;
                    C5964j.m2153e(dVar, "this$0");
                    C5964j.m2154d(list, "it");
                    ActivityC6903p K0 = dVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    C5964j.m2153e(K0, "activity");
                    C5964j.m2153e(list, "navInfoData");
                    Intent intent = new Intent(K0, QiYouMainActivity.class);
                    intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(list));
                    dVar.m926W0(intent);
                    dVar.m950K0().finish();
                }
            }, new AbstractC5960c() { // from class: tencent.jk.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    QiYouLaunchFragment dVar = QiYouLaunchFragment.this;
                    int i = QiYouLaunchFragment.f11942g0;
                    C5964j.m2153e(dVar, "this$0");
                    ((Throwable) obj).printStackTrace();
                    AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
                    dVar.m950K0().finish();
                }
            }));
        }
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        m948L0().getInt("key_activity_param_1");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f11943f0.clear();
    }
}
