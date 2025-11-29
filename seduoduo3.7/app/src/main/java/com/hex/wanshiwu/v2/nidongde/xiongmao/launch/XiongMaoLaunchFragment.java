package com.hex.wanshiwu.v2.nidongde.xiongmao.launch;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoApi;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoFetchTokenResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.main.XiongMaoDSPMainActivity;
import com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.main.XiongMaoMainTabActivity;
import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoDeviceUtil;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p142N.p153c.C1489f;
import p013c.p059c.p060a.p072g.p077c.p142N.p153c.CallableC1485b;
import us.ljj.vip01.C5413R;

/* compiled from: XiongMaoLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.launch.XiongMaoLaunchFragment */
/* loaded from: classes2.dex */
public final class XiongMaoLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f31971da = new Companion(null);

    /* renamed from: ea */
    public int f31972ea = Platform.XiongMaoDSP.f31561ua;

    /* compiled from: XiongMaoLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.launch.XiongMaoLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiongMaoLaunchFragment m9764a(int i) {
            XiongMaoLaunchFragment xiongMaoLaunchFragment = new XiongMaoLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            xiongMaoLaunchFragment.m38703m(bundle);
            return xiongMaoLaunchFragment;
        }
    }

    /* renamed from: Na */
    public static final Unit m9775Na() {
        XiongMaoApi.Companion companion = XiongMaoApi.f31878a;
        String API_URL = AppConst.XiongMaoConfig.f28953b;
        Intrinsics.m3926b(API_URL, "API_URL");
        companion.m9979a(API_URL);
        return Unit.f40224a;
    }

    /* renamed from: a */
    public static final void m9767a(XiongMaoLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9777La();
    }

    /* renamed from: b */
    public static final void m9765b(XiongMaoLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9770Sa();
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
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.xiong_mao_launch);
        m9776Ma();
    }

    /* renamed from: La */
    public final void m9777La() {
        m9772Qa();
        m9774Oa();
    }

    /* renamed from: Ma */
    public final void m9776Ma() {
        this.f29027ca.mo5602b(Single.m5658b(CallableC1485b.f7501a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.N.c.a
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                XiongMaoLaunchFragment.m9767a(XiongMaoLaunchFragment.this, (Unit) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.N.c.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                XiongMaoLaunchFragment.m9768a(XiongMaoLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: Oa */
    public final void m9774Oa() {
        XiongMaoApi a = XiongMaoApi.f31878a.m9980a();
        if (a != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            String UNION_ID = AppConst.XiongMaoConfig.f28956e;
            Intrinsics.m3926b(UNION_ID, "UNION_ID");
            String UNION_ID_1 = AppConst.XiongMaoConfig.f28957f;
            Intrinsics.m3926b(UNION_ID_1, "UNION_ID_1");
            String DOWN_FROM = AppConst.XiongMaoConfig.f28961j;
            Intrinsics.m3926b(DOWN_FROM, "DOWN_FROM");
            String MODEL = Build.MODEL;
            Intrinsics.m3926b(MODEL, "MODEL");
            String DEVICE = Build.DEVICE;
            Intrinsics.m3926b(DEVICE, "DEVICE");
            int i = Build.VERSION.SDK_INT;
            String ANDROID_ID = AppConst.XiongMaoConfig.f28959h;
            Intrinsics.m3926b(ANDROID_ID, "ANDROID_ID");
            String UNIQUE_DEVICE_ID = AppConst.XiongMaoConfig.f28960i;
            Intrinsics.m3926b(UNIQUE_DEVICE_ID, "UNIQUE_DEVICE_ID");
            String PKG_NAME = AppConst.XiongMaoConfig.f28962k;
            Intrinsics.m3926b(PKG_NAME, "PKG_NAME");
            String APP_SIG = AppConst.XiongMaoConfig.f28963l;
            Intrinsics.m3926b(APP_SIG, "APP_SIG");
            String UUID = AppConst.XiongMaoConfig.f28958g;
            Intrinsics.m3926b(UUID, "UUID");
            String APP_NAME = AppConst.XiongMaoConfig.f28964m;
            Intrinsics.m3926b(APP_NAME, "APP_NAME");
            compositeDisposable.mo5602b(a.m9984a(UNION_ID, UNION_ID_1, DOWN_FROM, MODEL, DEVICE, true, 1, true, i, ANDROID_ID, UNIQUE_DEVICE_ID, PKG_NAME, APP_SIG, false, false, UUID, APP_NAME).m5665a(C1489f.f7505a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.N.c.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoLaunchFragment.m9765b(XiongMaoLaunchFragment.this, (Unit) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.N.c.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoLaunchFragment.m9766b(XiongMaoLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Pa */
    public final void m9773Pa() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Qa */
    public final void m9772Qa() {
        String unionId = SPRepo.m9034S().m9043M();
        Intrinsics.m3926b(unionId, "unionId");
        boolean z = true;
        if (unionId.length() == 0) {
            unionId = XiongMaoDeviceUtil.m9760c();
            SPRepo.m9034S().m9048J(unionId);
        }
        String unionId1 = SPRepo.m9034S().m9041N();
        Intrinsics.m3926b(unionId1, "unionId1");
        if (unionId1.length() == 0) {
            unionId1 = XiongMaoDeviceUtil.m9759d();
            SPRepo.m9034S().m9046K(unionId1);
        }
        String uuid = SPRepo.m9034S().m9045L();
        Intrinsics.m3926b(uuid, "uuid");
        if (uuid.length() == 0) {
            uuid = XiongMaoDeviceUtil.m9761b();
            SPRepo.m9034S().m9050I(uuid);
        }
        String androidID = SPRepo.m9034S().m9047K();
        Intrinsics.m3926b(androidID, "androidID");
        if (androidID.length() != 0) {
            z = false;
        }
        if (z) {
            androidID = XiongMaoDeviceUtil.m9763a();
            SPRepo.m9034S().m9052H(androidID);
        }
        AppConst.XiongMaoConfig.f28956e = unionId;
        AppConst.XiongMaoConfig.f28957f = unionId1;
        AppConst.XiongMaoConfig.f28958g = uuid;
        AppConst.XiongMaoConfig.f28959h = androidID;
        AppConst.XiongMaoConfig.f28960i = XiongMaoDeviceUtil.m9762a(AppConst.XiongMaoConfig.f28959h);
    }

    /* renamed from: Ra */
    public final void m9771Ra() {
        this.f31972ea = m38812Da().getInt("key_activity_param_1");
    }

    /* renamed from: Sa */
    public final void m9770Sa() {
        Intent intent;
        if (this.f31972ea == Platform.XiongMaoDSP.f31561ua) {
            XiongMaoDSPMainActivity.Companion companion = XiongMaoDSPMainActivity.Companion;
            FragmentActivity Ca = m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            intent = companion.m9880a(Ca, this.f31972ea);
        } else {
            XiongMaoMainTabActivity.Companion companion2 = XiongMaoMainTabActivity.Companion;
            FragmentActivity Ca2 = m38814Ca();
            Intrinsics.m3926b(Ca2, "requireActivity()");
            intent = companion2.m9970a(Ca2);
        }
        m38757b(intent);
        m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m9771Ra();
    }

    /* renamed from: a */
    public static final void m9768a(XiongMaoLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m9773Pa();
    }

    /* renamed from: b */
    public static final void m9766b(XiongMaoLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m9773Pa();
    }

    /* renamed from: a */
    public static final Unit m9769a(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        AppConst.XiongMaoConfig.f28965n = ((XiongMaoFetchTokenResponse) it.getData()).getToken();
        return Unit.f40224a;
    }
}
