package com.hex.wanshiwu.v2.nidongde.manmanlu.launch;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.ManManLuApi;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.request.ManManLuRegisterRequest;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuDomain;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuHostsResponse;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuTokenResponse;
import com.hex.wanshiwu.v2.nidongde.manmanlu.main.ManManLuMainActivity;
import com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuDecryptUtil;
import com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuHandler;
import com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuPlatformUtil;
import com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuRegisterUtil;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.util.GsonUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Tuples;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p272s.p274b.C2241a;
import p013c.p059c.p060a.p072g.p077c.p272s.p274b.C2242b;
import p013c.p059c.p060a.p072g.p077c.p272s.p274b.C2246f;
import us.ljj.vip01.C5413R;

/* compiled from: ManManLuLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.launch.ManManLuLaunchFragment */
/* loaded from: classes2.dex */
public final class ManManLuLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f30958da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f30959ea;

    /* renamed from: fa */
    public int f30960fa;

    /* renamed from: ga */
    public final OkHttpClient f30961ga = new OkHttpClient.Builder().m3182b(5, TimeUnit.SECONDS).m3181c(5, TimeUnit.SECONDS).m3180d(5, TimeUnit.SECONDS).m3183a(true).m3185a((Cache) null).m3188a();

    /* compiled from: ManManLuLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.launch.ManManLuLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ManManLuLaunchFragment m11990a(int i) {
            ManManLuLaunchFragment manManLuLaunchFragment = new ManManLuLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            manManLuLaunchFragment.m38703m(bundle);
            return manManLuLaunchFragment;
        }
    }

    public ManManLuLaunchFragment() {
        String simpleName = ManManLuLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "ManManLuLaunchFragment::class.java.simpleName");
        this.f30959ea = simpleName;
    }

    /* renamed from: b */
    public static final void m11995b(ManManLuLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12008Qa();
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
        m12011Na();
    }

    /* renamed from: La */
    public final String m12013La() {
        Request.Builder b = new Request.Builder().m3147b(ManManLuHandler.f30967a.m11974a());
        for (Map.Entry<String, String> entry : ManManLuHandler.f30967a.m11972a("host.txt").entrySet()) {
            b.m3152a(entry.getKey(), entry.getValue());
        }
        Response execute = this.f30961ga.mo3211a(b.m3155a()).execute();
        ResponseBody a = execute.m3134a();
        Intrinsics.m3934a(a);
        String decryptContent = ManManLuDecryptUtil.m11977a(a.m3096h());
        execute.close();
        Intrinsics.m3926b(decryptContent, "decryptContent");
        return decryptContent;
    }

    /* renamed from: Ma */
    public final void m12012Ma() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Na */
    public final void m12011Na() {
        this.f29027ca.mo5602b(Single.m5658b(new Callable() { // from class: c.c.a.g.c.s.b.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ManManLuLaunchFragment.m12005a(ManManLuLaunchFragment.this);
            }
        }).m5665a(new Function() { // from class: c.c.a.g.c.s.b.g
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return ManManLuLaunchFragment.m12004a(ManManLuLaunchFragment.this, (ManManLuHostsResponse) obj);
            }
        }).m5665a(new Function() { // from class: c.c.a.g.c.s.b.j
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return ManManLuLaunchFragment.m11999a(ManManLuLaunchFragment.this, (String[]) obj);
            }
        }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.s.b.l
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ManManLuLaunchFragment.m12000a(ManManLuLaunchFragment.this, (Unit) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.s.b.d
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ManManLuLaunchFragment.m12001a(ManManLuLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: Oa */
    public final String m12010Oa() {
        boolean z = true;
        if (ManManLuPlatformUtil.m11968a(this.f30960fa)) {
            String v = SPRepo.m9034S().m8979v();
            Intrinsics.m3926b(v, "getInstance().fetchManManLuDeviceId()");
            if (v.length() != 0) {
                z = false;
            }
            if (z) {
                SPRepo.m9034S().m8984s(UUID.randomUUID().toString());
            }
            AppConst.ManManLuConfig.f28859i = SPRepo.m9034S().m8979v();
            String str = AppConst.ManManLuConfig.f28859i;
            Intrinsics.m3926b(str, "{\n            if (SPRepo.getInstance().fetchManManLuDeviceId().isEmpty()) {\n                SPRepo.getInstance().saveManManLuDeviceId(UUID.randomUUID().toString())\n            }\n            com.hex.wanshiwu.v2.config.AppConst.ManManLuConfig.DEVICE_ID =\n                SPRepo.getInstance().fetchManManLuDeviceId()\n            com.hex.wanshiwu.v2.config.AppConst.ManManLuConfig.DEVICE_ID\n        }");
            return str;
        }
        String x = SPRepo.m9034S().m8975x();
        Intrinsics.m3926b(x, "getInstance().fetchMiMeiDeviceId()");
        if (x.length() != 0) {
            z = false;
        }
        if (z) {
            SPRepo.m9034S().m8980u(UUID.randomUUID().toString());
        }
        String x2 = SPRepo.m9034S().m8975x();
        Intrinsics.m3926b(x2, "{\n            if (SPRepo.getInstance().fetchMiMeiDeviceId().isEmpty()) {\n                SPRepo.getInstance().saveMiMeiDeviceId(UUID.randomUUID().toString())\n            }\n            SPRepo.getInstance().fetchMiMeiDeviceId()\n        }");
        return x2;
    }

    /* renamed from: Pa */
    public final void m12009Pa() {
        this.f30960fa = m38812Da().getInt("key_activity_param_platform");
    }

    /* renamed from: Qa */
    public final void m12008Qa() {
        ManManLuMainActivity.Companion companion = ManManLuMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m11989a(Ca, this.f30960fa));
        m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.m3923c(view, "view");
        super.mo9235a(view, bundle);
        if (!ManManLuPlatformUtil.m11968a(this.f30960fa)) {
            View R = m38794R();
            ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.nana_launch);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m12009Pa();
    }

    /* renamed from: d */
    public final Tuples<String, Boolean> m11992d(String str, String str2) {
        String str3 = this.f30959ea;
        Log.d(str3, str + ' ' + str2 + " start test");
        Request.Builder b = new Request.Builder().m3147b(Intrinsics.m3930a(str2, (Object) "/speed.html"));
        b.m3152a("x-method", str);
        for (Map.Entry<String, String> entry : ManManLuHandler.f30967a.m11972a("speed.html").entrySet()) {
            b.m3152a(entry.getKey(), entry.getValue());
        }
        boolean z = false;
        try {
            Response execute = this.f30961ga.mo3211a(b.m3155a()).execute();
            String str4 = this.f30959ea;
            Log.d(str4, str + ' ' + str2 + " code " + execute.m3130c());
            if (execute.m3130c() == 200) {
                z = true;
            }
            execute.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        String str5 = this.f30959ea;
        Log.d(str5, str + ' ' + str2 + " end test");
        return new Tuples<>(str2, Boolean.valueOf(z));
    }

    /* renamed from: e */
    public final void m11991e(String str) {
        if (ManManLuPlatformUtil.m11968a(this.f30960fa)) {
            SPRepo.m9034S().m8982t(str);
            AppConst.ManManLuConfig.f28857g = str;
        }
    }

    /* renamed from: b */
    public static final void m11996b(ManManLuLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m12012Ma();
    }

    /* renamed from: c */
    public final void m11994c(String str) {
        String token;
        if (ManManLuPlatformUtil.m11968a(this.f30960fa)) {
            AppConst.ManManLuConfig.f28857g = SPRepo.m9034S().m8977w();
            token = AppConst.ManManLuConfig.f28857g;
        } else {
            AppConst.ManManLuConfig.f28857g = SPRepo.m9034S().m8977w();
            token = AppConst.ManManLuConfig.f28857g;
        }
        Intrinsics.m3926b(token, "token");
        if (token.length() == 0) {
            m11993d(str);
        } else {
            m12008Qa();
        }
    }

    /* renamed from: a */
    public static final ManManLuHostsResponse m12005a(ManManLuLaunchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        return (ManManLuHostsResponse) GsonUtil.m14695a(this$0.m12013La(), ManManLuHostsResponse.class);
    }

    /* renamed from: a */
    public static final String[] m12004a(ManManLuLaunchFragment this$0, ManManLuHostsResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        return new String[]{this$0.m11998a("api", it.m12040a()).m4420d(), this$0.m11998a("comic", it.m12039b()).m4420d(), this$0.m11998a("fiction", it.m12038c()).m4420d(), this$0.m11998a("stream", it.m12037d()).m4420d()};
    }

    /* renamed from: a */
    public static final Unit m11999a(ManManLuLaunchFragment this$0, String[] it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        if (ManManLuPlatformUtil.m11968a(this$0.f30960fa)) {
            AppConst.ManManLuConfig.f28852b = it[0];
            AppConst.ManManLuConfig.f28853c = it[1];
            AppConst.ManManLuConfig.f28854d = it[2];
            AppConst.ManManLuConfig.f28855e = it[3];
        }
        ManManLuApi.f30912a.m12053a(it[0]);
        return Unit.f40224a;
    }

    /* renamed from: d */
    public final void m11993d(String str) {
        if (ManManLuApi.f30912a.m12054a() == null) {
            m12012Ma();
            return;
        }
        String a = ManManLuRegisterUtil.m11967a(str);
        Intrinsics.m3926b(a, "generateRegisterKey(deviceId)");
        ManManLuRegisterRequest manManLuRegisterRequest = new ManManLuRegisterRequest(null, a, Build.BRAND + '_' + ((Object) Build.MODEL), 0, str, 9, null);
        CompositeDisposable compositeDisposable = this.f29027ca;
        ManManLuApi a2 = ManManLuApi.f30912a.m12054a();
        Intrinsics.m3934a(a2);
        compositeDisposable.mo5602b(a2.m12055a(manManLuRegisterRequest).m5665a(C2246f.f8345a).m5665a(C2241a.f8338a).m5665a(new Function() { // from class: c.c.a.g.c.s.b.k
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return ManManLuLaunchFragment.m12003a(ManManLuLaunchFragment.this, (String) obj);
            }
        }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.s.b.h
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ManManLuLaunchFragment.m11995b(ManManLuLaunchFragment.this, (Unit) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.s.b.e
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ManManLuLaunchFragment.m11996b(ManManLuLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: a */
    public static final void m12000a(ManManLuLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11994c(this$0.m12010Oa());
    }

    /* renamed from: a */
    public static final void m12001a(ManManLuLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m12012Ma();
    }

    /* renamed from: a */
    public static final Tuples m12002a(ManManLuLaunchFragment this$0, String jobName, ManManLuDomain it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(jobName, "$jobName");
        Intrinsics.m3923c(it, "$it");
        return this$0.m11992d(jobName, it.m12046a());
    }

    /* renamed from: a */
    public static final boolean m11997a(Tuples it) {
        Intrinsics.m3923c(it, "it");
        return ((Boolean) it.m4419e()).booleanValue();
    }

    /* renamed from: a */
    public static final ManManLuTokenResponse m12007a(ManManLuResponse it) {
        Intrinsics.m3923c(it, "it");
        return (ManManLuTokenResponse) it.m12036a();
    }

    /* renamed from: a */
    public static final String m12006a(ManManLuTokenResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.m12031a();
    }

    /* renamed from: a */
    public static final Unit m12003a(ManManLuLaunchFragment this$0, String it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m11991e(it);
        return Unit.f40224a;
    }

    /* renamed from: a */
    public final Tuples<String, Boolean> m11998a(final String str, List<ManManLuDomain> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(list, 10));
        for (final ManManLuDomain manManLuDomain : list) {
            arrayList.add(Single.m5658b(new Callable() { // from class: c.c.a.g.c.s.b.c
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ManManLuLaunchFragment.m12002a(ManManLuLaunchFragment.this, str, manManLuDomain);
                }
            }).m5660b(Schedulers.m4529b()));
        }
        Object b = Single.m5663a(arrayList).m5741a(C2242b.f8339a).m5737b();
        Intrinsics.m3926b(b, "mergeDelayError(\n            testSource\n        ).filter {\n            it.second\n        }.blockingFirst()");
        return (Tuples) b;
    }
}
