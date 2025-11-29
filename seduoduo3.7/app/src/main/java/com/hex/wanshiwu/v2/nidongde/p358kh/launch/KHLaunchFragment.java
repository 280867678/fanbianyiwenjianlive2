package com.hex.wanshiwu.v2.nidongde.p358kh.launch;

import android.util.Log;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationWithToolBarActivity;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHApi;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCommonRequest;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHToken;
import com.hex.wanshiwu.v2.nidongde.p358kh.main.KHMainActivity;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHKeyUtil;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Tuples;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p227l.p232e.CallableC1959d;

/* compiled from: KHLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.launch.KHLaunchFragment */
/* loaded from: classes2.dex */
public final class KHLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f30042da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f30043ea;

    /* compiled from: KHLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.launch.KHLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KHLaunchFragment m13176a() {
            return new KHLaunchFragment();
        }
    }

    public KHLaunchFragment() {
        String simpleName = KHLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "KHLaunchFragment::class.java.simpleName");
        this.f30043ea = simpleName;
    }

    /* renamed from: Oa */
    public static final Boolean m13184Oa() {
        return Boolean.valueOf(KHKeyUtil.f30147a.m13077d());
    }

    /* renamed from: a */
    public static final void m13182a(KHLaunchFragment this$0, Boolean initKeySuccess) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(initKeySuccess, "initKeySuccess");
        if (initKeySuccess.booleanValue()) {
            this$0.m13185Na();
        } else {
            this$0.m13186Ma();
        }
    }

    /* renamed from: b */
    public static final void m13179b(KHLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13186Ma();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_kh_launch;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        this.f29027ca.mo5602b(Single.m5658b(CallableC1959d.f8025a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.l.e.b
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                KHLaunchFragment.m13182a(KHLaunchFragment.this, (Boolean) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.l.e.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                KHLaunchFragment.m13180a(KHLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: La */
    public final Tuples<String, String> m13187La() {
        return new Tuples<>(SPRepo.m9034S().m8995n(), SPRepo.m9034S().m8993o());
    }

    /* renamed from: Ma */
    public final void m13186Ma() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Na */
    public final void m13185Na() {
        Tuples<String, String> La = m13187La();
        String b = La.m4422b();
        String c = La.m4421c();
        boolean z = true;
        if (!(b.length() == 0)) {
            if (c.length() != 0) {
                z = false;
            }
            if (!z) {
                Log.d(this.f30043ea, "fetch token from local cache");
                m13178d(b, c);
                return;
            }
        }
        m13183Pa();
    }

    /* renamed from: Pa */
    public final void m13183Pa() {
        Log.d(this.f30043ea, "fetch token from server");
        final String b = KHUtil.m13049b();
        AppConst.KHConfig.f28805g = b;
        Map<String, String> headers = KHUtil.m13052a();
        KHCommonRequest a = KHUtil.m13050a((Map<String, Object>) null);
        if (KHApi.f29992a.m13265a() != null && a != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            KHApi a2 = KHApi.f29992a.m13265a();
            Intrinsics.m3934a(a2);
            Intrinsics.m3926b(headers, "headers");
            compositeDisposable.mo5602b(a2.m13275c(headers, a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.l.e.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHLaunchFragment.m13181a(KHLaunchFragment.this, b, (KHResponse) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.l.e.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHLaunchFragment.m13179b(KHLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: d */
    public final void m13178d(String str, String str2) {
        AppConst.KHConfig.f28805g = str;
        AppConst.KHConfig.f28806h = str2;
        m38757b(AbsBottomNavigationWithToolBarActivity.newIntent(m38814Ca(), "快活视频", KHMainActivity.class));
        m38814Ca().finish();
    }

    /* renamed from: e */
    public final void m13177e(String str, String str2) {
        SPRepo.m9034S().m9000k(str);
        SPRepo.m9034S().m8998l(str2);
        m13178d(str, str2);
    }

    /* renamed from: a */
    public static final void m13180a(KHLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13186Ma();
    }

    /* renamed from: a */
    public static final void m13181a(KHLaunchFragment this$0, String deviceId, KHResponse kHResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        if (((KHToken) kHResponse.getData()).getToken().length() > 0) {
            Intrinsics.m3926b(deviceId, "deviceId");
            this$0.m13177e(deviceId, ((KHToken) kHResponse.getData()).getToken());
            return;
        }
        this$0.m13186Ma();
    }
}
