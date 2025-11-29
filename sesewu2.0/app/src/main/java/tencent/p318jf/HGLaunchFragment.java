package tencent.p318jf;

import android.content.Intent;
import android.os.Parcelable;
import android.view.View;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGResponse;
import com.qq.ssw.v2.nidongde.p009hg.main.HGMainActivity;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p191fc.BaseFragment;
import tencent.p256hf.HGApi;
import tencent.p362ks.Schedulers;
import tencent.p411mf.HGRequestType;
import tencent.p411mf.HGUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.jf.c */
/* loaded from: classes.dex */
public final class HGLaunchFragment extends BaseFragment {

    /* renamed from: g0 */
    public static final /* synthetic */ int f11882g0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f11883f0 = new LinkedHashMap();

    public HGLaunchFragment() {
        C5964j.m2154d(HGLaunchFragment.class.getSimpleName(), "HGLaunchFragment::class.java.simpleName");
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_hg_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Objects.requireNonNull(HGApi.f10264a);
        HGApi aVar = HGApi.C2273a.f10266b;
        if (aVar != null) {
            HGRequestType aVar2 = HGRequestType.HG_GET;
            TreeMap treeMap = new TreeMap();
            HGUtil.m7051a(aVar2, "/home/defaultchannels", treeMap);
            CompositeDisposable aVar3 = this.f9200e0;
            C5964j.m2154d(treeMap, "params");
            aVar3.mo1729c(aVar.m8274d(treeMap).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.jf.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HGLaunchFragment cVar = HGLaunchFragment.this;
                    HGResponse hGResponse = (HGResponse) obj;
                    int i = HGLaunchFragment.f11882g0;
                    C5964j.m2153e(cVar, "this$0");
                    if (!((Collection) hGResponse.getData()).isEmpty()) {
                        ActivityC6903p K0 = cVar.m950K0();
                        C5964j.m2154d(K0, "requireActivity()");
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>((Collection) hGResponse.getData());
                        C5964j.m2153e(K0, UContent.f3484Q);
                        C5964j.m2153e(arrayList, "params");
                        Intent intent = new Intent(K0, HGMainActivity.class);
                        intent.putParcelableArrayListExtra("key_activity_param_1", arrayList);
                        cVar.m926W0(intent);
                        cVar.m950K0().finish();
                        return;
                    }
                    AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
                    cVar.m950K0().finish();
                }
            }, new AbstractC5960c() { // from class: tencent.jf.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    HGLaunchFragment cVar = HGLaunchFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = HGLaunchFragment.f11882g0;
                    C5964j.m2153e(cVar, "this$0");
                    AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
                    cVar.m950K0().finish();
                }
            }));
        }
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f11883f0.clear();
    }
}
