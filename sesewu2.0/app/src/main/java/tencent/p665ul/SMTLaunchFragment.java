package tencent.p665ul;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.openssl.utils.EncryptUtil;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.smt.main.SMTMainActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p127dc.C1532h0;
import tencent.p191fc.BaseFragment;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Unit;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p603sl.SMTApi;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.ul.i */
/* loaded from: classes.dex */
public final class SMTLaunchFragment extends BaseFragment {

    /* renamed from: h0 */
    public static final /* synthetic */ int f21517h0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f21518f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public int f21519g0 = EnumC4689a.KS.type;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Map<Integer, View> map = this.f21518f0;
        View view = map.get(Integer.valueOf((int) R.id.root));
        view = null;
        if (view == null) {
            View view2 = this.f25994P;
            if (view2 != null && (view = view2.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view);
            }
        }
        ((ConstraintLayout) view).setBackgroundResource(R.drawable.smt_launch);
        Objects.requireNonNull(SPRepo.m1193e());
        String string = SPRepo.f25592c.f6189a.getString("sp_smt_device_id", "");
        C5964j.m2154d(string, "deviceID");
        if (string.length() == 0) {
            string = OkHttpUtils.m3771x();
        }
        C1532h0.f7587d = string;
        Objects.requireNonNull(SMTApi.f20345a);
        SMTApi hVar = SMTApi.C5340a.f20347b;
        if (hVar != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bundle_id", C1532h0.f7590g);
            jSONObject.put("new_player", C1532h0.f7589f);
            jSONObject.put("oauth_type", "android");
            jSONObject.put("oauth_id", C1532h0.f7587d);
            jSONObject.put("version", C1532h0.f7586c);
            jSONObject.put("token", C1532h0.f7588e);
            jSONObject.put("app_flag", "av");
            String encode = EncryptUtil.encode(jSONObject.toString());
            C5964j.m2154d(encode, "data");
            KSRequest kSRequest = new KSRequest(encode, System.currentTimeMillis(), true);
            this.f9200e0.mo1729c(hVar.m3501a(kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1").m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ul.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    final SMTLaunchFragment iVar = SMTLaunchFragment.this;
                    KSResponse kSResponse = (KSResponse) obj;
                    int i = SMTLaunchFragment.f21517h0;
                    C5964j.m2153e(iVar, "this$0");
                    Objects.requireNonNull(SMTApi.f20345a);
                    SMTApi hVar2 = SMTApi.C5340a.f20347b;
                    if (hVar2 != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("bundle_id", C1532h0.f7590g);
                        jSONObject2.put("new_player", C1532h0.f7589f);
                        jSONObject2.put("oauth_type", "android");
                        jSONObject2.put("oauth_id", C1532h0.f7587d);
                        jSONObject2.put("version", C1532h0.f7586c);
                        jSONObject2.put("token", C1532h0.f7588e);
                        jSONObject2.put("app_flag", "av");
                        String encode2 = EncryptUtil.encode(jSONObject2.toString());
                        C5964j.m2154d(encode2, "data");
                        KSRequest kSRequest2 = new KSRequest(encode2, System.currentTimeMillis(), true);
                        iVar.f9200e0.mo1729c(hVar2.m3499c(kSRequest2.getTimestamp(), kSRequest2.getData(), kSRequest2.getSign(), "v1").m3712c(C5624a.f21509a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ul.g
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj2) {
                                final SMTLaunchFragment iVar2 = SMTLaunchFragment.this;
                                Unit mVar = (Unit) obj2;
                                int i2 = SMTLaunchFragment.f21517h0;
                                C5964j.m2153e(iVar2, "this$0");
                                Objects.requireNonNull(SMTApi.f20345a);
                                SMTApi hVar3 = SMTApi.C5340a.f20347b;
                                if (hVar3 != null) {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("bundle_id", C1532h0.f7590g);
                                    jSONObject3.put("new_player", C1532h0.f7589f);
                                    jSONObject3.put("oauth_type", "android");
                                    jSONObject3.put("oauth_id", C1532h0.f7587d);
                                    jSONObject3.put("version", C1532h0.f7586c);
                                    jSONObject3.put("token", C1532h0.f7588e);
                                    jSONObject3.put("app_flag", "av");
                                    String encode3 = EncryptUtil.encode(jSONObject3.toString());
                                    C5964j.m2154d(encode3, "data");
                                    KSRequest kSRequest3 = new KSRequest(encode3, System.currentTimeMillis(), true);
                                    iVar2.f9200e0.mo1729c(hVar3.m3489m(kSRequest3.getTimestamp(), kSRequest3.getData(), kSRequest3.getSign(), "v1").m3712c(C5625b.f21510a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ul.d
                                        @Override // tencent.p702vr.AbstractC5960c
                                        public final void accept(Object obj3) {
                                            SMTLaunchFragment iVar3 = SMTLaunchFragment.this;
                                            List list = (List) obj3;
                                            int i3 = SMTLaunchFragment.f21517h0;
                                            C5964j.m2153e(iVar3, "this$0");
                                            C5964j.m2154d(list, "it");
                                            ActivityC6903p K0 = iVar3.m950K0();
                                            C5964j.m2154d(K0, "requireActivity()");
                                            int i4 = iVar3.f21519g0;
                                            C5964j.m2153e(K0, "activity");
                                            C5964j.m2153e(list, "navInfoData");
                                            Intent intent = new Intent(K0, SMTMainActivity.class);
                                            intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(list));
                                            intent.putExtra("key_activity_param_2", i4);
                                            iVar3.m926W0(intent);
                                            iVar3.m950K0().finish();
                                        }
                                    }, new AbstractC5960c() { // from class: tencent.ul.h
                                        @Override // tencent.p702vr.AbstractC5960c
                                        public final void accept(Object obj3) {
                                            SMTLaunchFragment iVar3 = SMTLaunchFragment.this;
                                            int i3 = SMTLaunchFragment.f21517h0;
                                            C5964j.m2153e(iVar3, "this$0");
                                            ((Throwable) obj3).printStackTrace();
                                            iVar3.m3013c1();
                                        }
                                    }));
                                }
                            }
                        }, new AbstractC5960c() { // from class: tencent.ul.e
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj2) {
                                SMTLaunchFragment iVar2 = SMTLaunchFragment.this;
                                int i2 = SMTLaunchFragment.f21517h0;
                                C5964j.m2153e(iVar2, "this$0");
                                ((Throwable) obj2).printStackTrace();
                                iVar2.m3013c1();
                            }
                        }));
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.ul.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    SMTLaunchFragment iVar = SMTLaunchFragment.this;
                    int i = SMTLaunchFragment.f21517h0;
                    C5964j.m2153e(iVar, "this$0");
                    ((Throwable) obj).printStackTrace();
                    iVar.m3013c1();
                }
            }));
        }
    }

    /* renamed from: c1 */
    public final void m3013c1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f21519g0 = m948L0().getInt("key_activity_param_1");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f21518f0.clear();
    }
}
