package com.hex.wanshiwu.v2.nidongde.zyd.launch;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDApi;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDLoginRequest;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDIP;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDLoginResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.main.ZYDMainActivity;
import com.hex.wanshiwu.v2.nidongde.zyd.util.ZYDDeviceIDUtil;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p176U.p179c.C1628c;
import p013c.p059c.p060a.p072g.p077c.p176U.p179c.C1629d;
import us.ljj.vip01.C5413R;

/* compiled from: ZYDLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.launch.ZYDLaunchFragment */
/* loaded from: classes2.dex */
public final class ZYDLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f32196da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f32197ea;

    /* renamed from: fa */
    public int f32198fa = Platform.ZYD.f31561ua;

    /* compiled from: ZYDLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.launch.ZYDLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ZYDLaunchFragment m9226a(int i) {
            ZYDLaunchFragment zYDLaunchFragment = new ZYDLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            zYDLaunchFragment.m38703m(bundle);
            return zYDLaunchFragment;
        }
    }

    public ZYDLaunchFragment() {
        String simpleName = ZYDLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "ZYDLaunchFragment::class.java.simpleName");
        this.f32197ea = simpleName;
    }

    /* renamed from: b */
    public static final String m9231b(ZYDResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((ZYDLoginResponse) it.getData()).getToken();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_launch;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        if (ZYDApi.f32171a.m9268a() == null) {
            m9239Ma();
        } else {
            m9240La();
        }
    }

    /* renamed from: La */
    public final void m9240La() {
        if (ZYDApi.f32171a.m9268a() == null) {
            m9239Ma();
            return;
        }
        CompositeDisposable compositeDisposable = this.f29027ca;
        ZYDApi a = ZYDApi.f32171a.m9268a();
        Intrinsics.m3934a(a);
        String FETCH_IP_URL = AppConst.ZYDConfig.f28999a;
        Intrinsics.m3926b(FETCH_IP_URL, "FETCH_IP_URL");
        compositeDisposable.mo5602b(a.m9271a(FETCH_IP_URL).m5665a(C1629d.f7660a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.U.c.e
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ZYDLaunchFragment.m9233a(ZYDLaunchFragment.this, (String) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.U.c.f
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ZYDLaunchFragment.m9232a(ZYDLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: Ma */
    public final void m9239Ma() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Na */
    public final void m9238Na() {
        this.f32198fa = m38812Da().getInt("key_activity_param_platform");
    }

    /* renamed from: Oa */
    public final void m9237Oa() {
        m9227d(m9236Pa());
    }

    /* renamed from: Pa */
    public final String m9236Pa() {
        String deviceId = SPRepo.m9034S().m9035R();
        Intrinsics.m3926b(deviceId, "deviceId");
        if (deviceId.length() == 0) {
            deviceId = ZYDDeviceIDUtil.m9180b(m38810Ea());
            SPRepo.m9034S().m9038O(deviceId);
        }
        Intrinsics.m3926b(deviceId, "deviceId");
        return deviceId;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.m3923c(view, "view");
        super.mo9235a(view, bundle);
        View R = m38794R();
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.zyd_luanch);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m9238Na();
    }

    /* renamed from: d */
    public final void m9227d(String str) {
        if (ZYDApi.f32171a.m9268a() == null) {
            m9239Ma();
            return;
        }
        String IP = AppConst.ZYDConfig.f29000b;
        Intrinsics.m3926b(IP, "IP");
        ZYDLoginRequest zYDLoginRequest = new ZYDLoginRequest(str, IP, null, null, 12, null);
        CompositeDisposable compositeDisposable = this.f29027ca;
        ZYDApi a = ZYDApi.f32171a.m9268a();
        Intrinsics.m3934a(a);
        compositeDisposable.mo5602b(a.m9274a(zYDLoginRequest).m5665a(C1628c.f7659a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.U.c.b
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ZYDLaunchFragment.m9230b(ZYDLaunchFragment.this, (String) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.U.c.a
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ZYDLaunchFragment.m9229b(ZYDLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: b */
    public static final void m9230b(ZYDLaunchFragment this$0, String it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m9228c(it);
    }

    /* renamed from: a */
    public static final String m9234a(ZYDResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((ZYDIP) it.getData()).getIp();
    }

    /* renamed from: b */
    public static final void m9229b(ZYDLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9239Ma();
    }

    /* renamed from: c */
    public final void m9228c(String str) {
        AppConst.ZYDConfig.f29002d = str;
        ZYDMainActivity.Companion companion = ZYDMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m9225a(Ca));
        m38814Ca().finish();
    }

    /* renamed from: a */
    public static final void m9233a(ZYDLaunchFragment this$0, String str) {
        Intrinsics.m3923c(this$0, "this$0");
        AppConst.ZYDConfig.f29000b = str;
        this$0.m9237Oa();
    }

    /* renamed from: a */
    public static final void m9232a(ZYDLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9239Ma();
    }
}
