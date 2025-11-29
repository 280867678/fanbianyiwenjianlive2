package com.hex.wanshiwu.v2.nidongde.p361ks.launch;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.download.version_update.request.OkHttpUtils;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.cache.InMemoryRepo;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.KSApi;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTabResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.dsp.dsp_main.KSDSPMainActivity;
import com.hex.wanshiwu.v2.nidongde.p361ks.main.KSMainActivity;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSDeviceUtil;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Tuples;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p237m.p242b.C2022a;
import p013c.p059c.p060a.p072g.p077c.p237m.p242b.C2026e;
import p013c.p059c.p060a.p072g.p077c.p237m.p242b.C2027f;
import us.ljj.vip01.C5413R;

/* compiled from: KSLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.launch.KSLaunchFragment */
/* loaded from: classes2.dex */
public final class KSLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f30223da = new Companion(null);

    /* renamed from: ea */
    public int f30224ea = Platform.KS.f31561ua;

    /* compiled from: KSLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.launch.KSLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KSLaunchFragment m12917a(int i) {
            KSLaunchFragment kSLaunchFragment = new KSLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            kSLaunchFragment.m38703m(bundle);
            return kSLaunchFragment;
        }
    }

    /* renamed from: a */
    public static final Uri m12927a(KSLaunchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        List<String> APIs = AppConst.KSConfig.f28814f;
        Intrinsics.m3926b(APIs, "APIs");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(APIs, 10));
        for (String str : APIs) {
            arrayList.add(Intrinsics.m3930a(str, (Object) "/api.php/api"));
        }
        return Uri.parse(this$0.m12922a("api", arrayList).m4420d());
    }

    /* renamed from: b */
    public static final void m12919b(KSLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m12933Na();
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
        ConstraintLayout constraintLayout = (ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root));
        int i = this.f30224ea;
        constraintLayout.setBackgroundResource((i == Platform.KS.f31561ua || i == Platform.KS_DSP.f31561ua) ? R.drawable.ks_launch : R.drawable.htt_launch);
        m12932Oa();
    }

    /* renamed from: La */
    public final void m12935La() {
        if (KSApi.f30158a.m13039a() == null) {
            m12933Na();
        } else {
            m12934Ma();
        }
    }

    /* renamed from: Ma */
    public final void m12934Ma() {
        m12931Pa();
        KSApi a = KSApi.f30158a.m13039a();
        if (a != null) {
            KSRequest a2 = KSHandler.f30347a.m12824a();
            this.f29027ca.mo5602b(a.m13046a(this.f30224ea == Platform.KS.f31561ua ? KSHandler.f30347a.m12813d() : KSHandler.f30347a.m12812e(), a2.getTimestamp(), a2.getData(), a2.getSign()).m5665a(C2026e.f8098a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.m.b.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KSLaunchFragment.m12924a(KSLaunchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.m.b.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KSLaunchFragment.m12925a(KSLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Na */
    public final void m12933Na() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Oa */
    public final void m12932Oa() {
        this.f29027ca.mo5602b(Single.m5658b(new Callable() { // from class: c.c.a.g.c.m.b.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return KSLaunchFragment.m12927a(KSLaunchFragment.this);
            }
        }).m5665a(C2022a.f8094a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.m.b.b
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                KSLaunchFragment.m12923a(KSLaunchFragment.this, (Unit) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.m.b.g
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                KSLaunchFragment.m12919b(KSLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: Pa */
    public final void m12931Pa() {
        String deviceID = SPRepo.m9034S().m8991p();
        Intrinsics.m3926b(deviceID, "deviceID");
        if (deviceID.length() == 0) {
            deviceID = KSDeviceUtil.m12829a();
        }
        AppConst.KSConfig.f28810b = deviceID;
    }

    /* renamed from: Qa */
    public final void m12930Qa() {
        this.f30224ea = m38812Da().getInt("key_activity_param_1");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m12930Qa();
    }

    /* renamed from: d */
    public final Tuples<String, Boolean> m12918d(String str, String str2) {
        boolean z;
        Exception e;
        Request.Builder b = new Request.Builder().m3147b(str2);
        b.m3152a("User-Agent", InMemoryRepo.m14647c().f29017g);
        try {
            z = true;
        } catch (Exception e2) {
            e = e2;
            z = false;
        }
        try {
            OkHttpUtils.m14906a().mo3211a(b.m3155a()).execute().close();
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            return new Tuples<>(str2, Boolean.valueOf(z));
        }
        return new Tuples<>(str2, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static final Unit m12929a(Uri it) {
        Intrinsics.m3923c(it, "it");
        String a = it.getPort() >= 80 ? Intrinsics.m3930a(":", (Object) Integer.valueOf(it.getPort())) : "";
        AppConst.KSConfig.m14671a(((Object) it.getScheme()) + "://" + ((Object) it.getHost()) + a);
        KSApi.Companion companion = KSApi.f30158a;
        String a2 = AppConst.KSConfig.m14672a();
        Intrinsics.m3926b(a2, "fetchAvailableAPI()");
        companion.m13038a(a2);
        return Unit.f40224a;
    }

    /* renamed from: a */
    public static final void m12923a(KSLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12935La();
    }

    /* renamed from: a */
    public static final Tuples m12926a(KSLaunchFragment this$0, String jobName, String it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(jobName, "$jobName");
        Intrinsics.m3923c(it, "$it");
        return this$0.m12918d(jobName, it);
    }

    /* renamed from: a */
    public static final boolean m12920a(Tuples it) {
        Intrinsics.m3923c(it, "it");
        return ((Boolean) it.m4419e()).booleanValue();
    }

    /* renamed from: a */
    public static final List m12928a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        SPRepo.m9034S().m8996m(AppConst.KSConfig.f28810b);
        return ((KSTabResponse) it.getData()).getTab();
    }

    /* renamed from: a */
    public static final void m12924a(KSLaunchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m12921a(it);
    }

    /* renamed from: a */
    public static final void m12925a(KSLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m12933Na();
    }

    /* renamed from: a */
    public final void m12921a(List<KSTab> list) {
        Intent intent;
        if (this.f30224ea == Platform.KS_DSP.f31561ua) {
            KSDSPMainActivity.Companion companion = KSDSPMainActivity.Companion;
            FragmentActivity Ca = m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            intent = companion.m13035a(Ca, this.f30224ea);
        } else {
            KSMainActivity.Companion companion2 = KSMainActivity.Companion;
            FragmentActivity Ca2 = m38814Ca();
            Intrinsics.m3926b(Ca2, "requireActivity()");
            intent = companion2.m12916a(Ca2, list, this.f30224ea);
        }
        m38757b(intent);
        m38814Ca().finish();
    }

    /* renamed from: a */
    public final Tuples<String, Boolean> m12922a(final String str, List<String> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(list, 10));
        for (final String str2 : list) {
            arrayList.add(Single.m5658b(new Callable() { // from class: c.c.a.g.c.m.b.i
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return KSLaunchFragment.m12926a(KSLaunchFragment.this, str, str2);
                }
            }).m5660b(Schedulers.m4529b()));
        }
        Object b = Single.m5663a(arrayList).m5741a(C2027f.f8099a).m5737b();
        Intrinsics.m3926b(b, "mergeDelayError(\n            testSource\n        ).filter {\n            it.second\n        }.blockingFirst()");
        return (Tuples) b;
    }
}
