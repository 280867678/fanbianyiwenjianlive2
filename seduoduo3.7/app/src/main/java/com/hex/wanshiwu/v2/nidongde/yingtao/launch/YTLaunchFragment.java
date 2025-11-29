package com.hex.wanshiwu.v2.nidongde.yingtao.launch;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.YTApi;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTCategory;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTLoginResponse;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTResponse;
import com.hex.wanshiwu.v2.nidongde.yingtao.main.YTMainActivity;
import com.hex.wanshiwu.v2.nidongde.yingtao.util.YTHandler;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Tuples;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p159Q.p160a.C1523a;
import us.ljj.vip01.C5413R;

/* compiled from: YTLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.launch.YTLaunchFragment */
/* loaded from: classes2.dex */
public final class YTLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f32053da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f32054ea;

    /* renamed from: fa */
    public int f32055fa = Platform.YT.f31561ua;

    /* compiled from: YTLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.launch.YTLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YTLaunchFragment m9603a(int i) {
            YTLaunchFragment yTLaunchFragment = new YTLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            yTLaunchFragment.m38703m(bundle);
            return yTLaunchFragment;
        }
    }

    public YTLaunchFragment() {
        String simpleName = YTLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "YTLaunchFragment::class.java.simpleName");
        this.f32054ea = simpleName;
    }

    /* renamed from: b */
    public static final void m9606b(YTLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9615Na();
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
        if (YTApi.f32039a.m9624a() == null) {
            m9615Na();
        } else {
            m9613Pa();
        }
    }

    /* renamed from: La */
    public final void m9617La() {
        if (YTApi.f32039a.m9624a() == null) {
            m9615Na();
            return;
        }
        CompositeDisposable compositeDisposable = this.f29027ca;
        YTApi a = YTApi.f32039a.m9624a();
        Intrinsics.m3934a(a);
        compositeDisposable.mo5602b(a.m9625c().m5665a(C1523a.f7543a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.Q.a.f
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                YTLaunchFragment.m9610a(YTLaunchFragment.this, (List) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.Q.a.e
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                YTLaunchFragment.m9611a(YTLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: Ma */
    public final Tuples<String, String> m9616Ma() {
        return new Tuples<>(SPRepo.m9034S().m9039O(), SPRepo.m9034S().m9037P());
    }

    /* renamed from: Na */
    public final void m9615Na() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Oa */
    public final void m9614Oa() {
        this.f32055fa = m38812Da().getInt("key_activity_param_platform");
    }

    /* renamed from: Pa */
    public final void m9613Pa() {
        Tuples<String, String> Ma = m9616Ma();
        String b = Ma.m4422b();
        String c = Ma.m4421c();
        boolean z = true;
        if (!(b.length() == 0)) {
            if (c.length() != 0) {
                z = false;
            }
            if (!z) {
                m9604d(b, c);
                m9617La();
                return;
            }
        }
        String b2 = YTHandler.m9549b();
        Intrinsics.m3926b(b2, "generateDeviceId()");
        m9605c(b2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.m3923c(view, "view");
        super.mo9235a(view, bundle);
        View R = m38794R();
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.yt_launch);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m9614Oa();
    }

    /* renamed from: d */
    public final void m9604d(String str, String str2) {
        AppConst.YTConfig.f28979h = str;
        if (str2 != null) {
            AppConst.YTConfig.f28980i = str2;
        }
    }

    /* renamed from: a */
    public static final List m9612a(YTResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: c */
    public final void m9605c(final String str) {
        if (YTApi.f32039a.m9624a() == null) {
            m9615Na();
            return;
        }
        CompositeDisposable compositeDisposable = this.f29027ca;
        YTApi a = YTApi.f32039a.m9624a();
        Intrinsics.m3934a(a);
        compositeDisposable.mo5602b(YTApi.DefaultImpls.m9621a(a, str, null, 2, null).m5665a(new Function() { // from class: c.c.a.g.c.Q.a.b
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return YTLaunchFragment.m9608a(str, this, (YTResponse) obj);
            }
        }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.Q.a.d
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                YTLaunchFragment.m9609a(YTLaunchFragment.this, (Unit) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.Q.a.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                YTLaunchFragment.m9606b(YTLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: a */
    public static final void m9610a(YTLaunchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        if (it.isEmpty()) {
            this$0.m9615Na();
            return;
        }
        Intrinsics.m3926b(it, "it");
        this$0.m9607a(it);
    }

    /* renamed from: a */
    public static final void m9611a(YTLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9615Na();
    }

    /* renamed from: a */
    public final void m9607a(List<YTCategory> list) {
        YTMainActivity.Companion companion = YTMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m9602a(Ca, list));
        m38814Ca().finish();
    }

    /* renamed from: a */
    public static final Unit m9608a(String deviceId, YTLaunchFragment this$0, YTResponse it) {
        Intrinsics.m3923c(deviceId, "$deviceId");
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        SPRepo.m9034S().m9044L(deviceId);
        SPRepo.m9034S().m9042M(((YTLoginResponse) it.getData()).getToken());
        this$0.m9604d(deviceId, ((YTLoginResponse) it.getData()).getToken());
        return Unit.f40224a;
    }

    /* renamed from: a */
    public static final void m9609a(YTLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9617La();
    }
}
