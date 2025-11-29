package com.hex.wanshiwu.v2.nidongde.smt.launch;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSDeviceUtil;
import com.hex.wanshiwu.v2.nidongde.smt.api.SMTApi;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTUserInfo;
import com.hex.wanshiwu.v2.nidongde.smt.main.SMTMainActivity;
import com.hex.wanshiwu.v2.nidongde.smt.util.SMTHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p082B.p084b.C1116b;
import p013c.p059c.p060a.p072g.p077c.p082B.p084b.C1118d;
import us.ljj.vip01.C5413R;

/* compiled from: SMTLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.launch.SMTLaunchFragment */
/* loaded from: classes2.dex */
public final class SMTLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f31328da = new Companion(null);

    /* renamed from: ea */
    public int f31329ea = Platform.KS.f31561ua;

    /* compiled from: SMTLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.smt.launch.SMTLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SMTLaunchFragment m11141a(int i) {
            SMTLaunchFragment sMTLaunchFragment = new SMTLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            sMTLaunchFragment.m38703m(bundle);
            return sMTLaunchFragment;
        }
    }

    /* renamed from: a */
    public static final void m11145a(SMTLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11153La();
    }

    /* renamed from: b */
    public static final Unit m11143b(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        SPRepo.m9034S().m9066A(AppConst.SMTConfig.f28911c);
        AppConst.SMTConfig.f28912d = ((SMTUserInfo) it.getData()).getToken();
        return Unit.f40224a;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_common_launch;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        View R = m38794R();
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.smt_launch);
        m11150Oa();
        m11152Ma();
    }

    /* renamed from: La */
    public final void m11153La() {
        SMTApi a = SMTApi.f31310a.m11173a();
        if (a != null) {
            KSRequest a2 = SMTHandler.f31349a.m11075a();
            this.f29027ca.mo5602b(a.m11181b(a2.getTimestamp(), a2.getData(), a2.getSign()).m5665a(C1118d.f7093a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.B.b.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTLaunchFragment.m11146a(SMTLaunchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.B.b.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTLaunchFragment.m11147a(SMTLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Ma */
    public final void m11152Ma() {
        SMTApi a = SMTApi.f31310a.m11173a();
        if (a != null) {
            KSRequest a2 = SMTHandler.f31349a.m11075a();
            this.f29027ca.mo5602b(a.m11177f(a2.getTimestamp(), a2.getData(), a2.getSign()).m5665a(C1116b.f7091a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.B.b.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTLaunchFragment.m11145a(SMTLaunchFragment.this, (Unit) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.B.b.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTLaunchFragment.m11142b(SMTLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Na */
    public final void m11151Na() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Oa */
    public final void m11150Oa() {
        String deviceID = SPRepo.m9034S().m9061D();
        Intrinsics.m3926b(deviceID, "deviceID");
        if (deviceID.length() == 0) {
            deviceID = KSDeviceUtil.m12829a();
        }
        AppConst.SMTConfig.f28911c = deviceID;
    }

    /* renamed from: Pa */
    public final void m11149Pa() {
        this.f31329ea = m38812Da().getInt("key_activity_param_1");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m11149Pa();
    }

    /* renamed from: a */
    public static final List m11148a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m11146a(SMTLaunchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m11144a(it);
    }

    /* renamed from: a */
    public static final void m11147a(SMTLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m11151Na();
    }

    /* renamed from: b */
    public static final void m11142b(SMTLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m11151Na();
    }

    /* renamed from: a */
    public final void m11144a(List<KSTab> list) {
        SMTMainActivity.Companion companion = SMTMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m11138a(Ca, list, this.f31329ea));
        m38814Ca().finish();
    }
}
