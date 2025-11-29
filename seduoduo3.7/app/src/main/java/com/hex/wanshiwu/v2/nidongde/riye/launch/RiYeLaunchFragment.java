package com.hex.wanshiwu.v2.nidongde.riye.launch;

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
import com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeResponse;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeUserInfo;
import com.hex.wanshiwu.v2.nidongde.riye.main.RiYeMainActivity;
import com.hex.wanshiwu.v2.nidongde.riye.util.RiYeDeviceUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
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
import p013c.p059c.p060a.p072g.p077c.p300y.p302b.C2412a;
import p013c.p059c.p060a.p072g.p077c.p300y.p302b.C2413b;
import p013c.p059c.p060a.p072g.p077c.p300y.p302b.C2416e;
import us.ljj.vip01.C5413R;

/* compiled from: RiYeLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.launch.RiYeLaunchFragment */
/* loaded from: classes2.dex */
public final class RiYeLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f31188da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f31189ea;

    /* renamed from: fa */
    public int f31190fa = Platform.YouShou.f31561ua;

    /* compiled from: RiYeLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.riye.launch.RiYeLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final RiYeLaunchFragment m11460a(int i) {
            RiYeLaunchFragment riYeLaunchFragment = new RiYeLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            riYeLaunchFragment.m38703m(bundle);
            return riYeLaunchFragment;
        }
    }

    public RiYeLaunchFragment() {
        String simpleName = RiYeLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "RiYeLaunchFragment::class.java.simpleName");
        this.f31189ea = simpleName;
    }

    /* renamed from: b */
    public static final void m11462b(RiYeLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11475Na();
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
        m11474Oa();
    }

    /* renamed from: La */
    public final void m11477La() {
        if (RiYeApi.f31168a.m11492a() == null) {
            m11475Na();
        } else {
            m11472Qa();
        }
    }

    /* renamed from: Ma */
    public final void m11476Ma() {
        RiYeMainActivity.Companion companion = RiYeMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m11456a(Ca));
        m38814Ca().finish();
    }

    /* renamed from: Na */
    public final void m11475Na() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Oa */
    public final void m11474Oa() {
        this.f29027ca.mo5602b(Single.m5658b(new Callable() { // from class: c.c.a.g.c.y.b.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return RiYeLaunchFragment.m11469a(RiYeLaunchFragment.this);
            }
        }).m5665a(C2413b.f8528a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.y.b.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                RiYeLaunchFragment.m11466a(RiYeLaunchFragment.this, (Unit) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.y.b.g
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                RiYeLaunchFragment.m11467a(RiYeLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: Pa */
    public final void m11473Pa() {
        this.f31190fa = m38812Da().getInt("key_activity_param_platform");
    }

    /* renamed from: Qa */
    public final void m11472Qa() {
        final String deviceId = RiYeDeviceUtil.m11404a();
        AppConst.RiYeConfig.f28901c = deviceId;
        RiYeApi a = RiYeApi.f31168a.m11492a();
        if (a != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            Intrinsics.m3926b(deviceId, "deviceId");
            compositeDisposable.mo5602b(a.m11496a(deviceId).m5665a(C2412a.f8527a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.y.b.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    RiYeLaunchFragment.m11465a(deviceId, this, (RiYeUserInfo) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.y.b.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    RiYeLaunchFragment.m11462b(RiYeLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.m3923c(view, "view");
        super.mo9235a(view, bundle);
        View R = m38794R();
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.ri_ye_launch);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m11473Pa();
    }

    /* renamed from: d */
    public final Tuples<String, Boolean> m11461d(String str, String str2) {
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
    public static final Uri m11469a(RiYeLaunchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        List<String> hostContent = AppConst.RiYeConfig.f28906h;
        Intrinsics.m3926b(hostContent, "hostContent");
        return Uri.parse(this$0.m11464a("api", hostContent).m4420d());
    }

    /* renamed from: a */
    public static final Unit m11471a(Uri it) {
        Intrinsics.m3923c(it, "it");
        String a = it.getPort() >= 80 ? Intrinsics.m3930a(":", (Object) Integer.valueOf(it.getPort())) : "";
        AppConst.RiYeConfig.m14662a(((Object) it.getScheme()) + "://" + ((Object) it.getHost()) + a);
        RiYeApi.Companion companion = RiYeApi.f31168a;
        String a2 = AppConst.RiYeConfig.m14663a();
        Intrinsics.m3926b(a2, "fetchAvailableAPI()");
        companion.m11491a(a2);
        return Unit.f40224a;
    }

    /* renamed from: a */
    public static final void m11466a(RiYeLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11477La();
    }

    /* renamed from: a */
    public static final void m11467a(RiYeLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m11475Na();
    }

    /* renamed from: a */
    public static final Tuples m11468a(RiYeLaunchFragment this$0, String jobName, String it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(jobName, "$jobName");
        Intrinsics.m3923c(it, "$it");
        return this$0.m11461d(jobName, it);
    }

    /* renamed from: a */
    public static final boolean m11463a(Tuples it) {
        Intrinsics.m3923c(it, "it");
        return ((Boolean) it.m4419e()).booleanValue();
    }

    /* renamed from: a */
    public static final RiYeUserInfo m11470a(RiYeResponse it) {
        Intrinsics.m3923c(it, "it");
        return (RiYeUserInfo) it.getData();
    }

    /* renamed from: a */
    public static final void m11465a(String str, RiYeLaunchFragment this$0, RiYeUserInfo riYeUserInfo) {
        Intrinsics.m3923c(this$0, "this$0");
        if (riYeUserInfo.getUser_id() == null || riYeUserInfo.getToken() == null) {
            this$0.m11475Na();
            return;
        }
        AppConst.RiYeConfig.f28901c = str;
        AppConst.RiYeConfig.f28902d = riYeUserInfo.getUser_id();
        AppConst.RiYeConfig.f28903e = riYeUserInfo.getToken();
        this$0.m11476Ma();
    }

    /* renamed from: a */
    public final Tuples<String, Boolean> m11464a(final String str, List<String> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(list, 10));
        for (final String str2 : list) {
            arrayList.add(Single.m5658b(new Callable() { // from class: c.c.a.g.c.y.b.i
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return RiYeLaunchFragment.m11468a(RiYeLaunchFragment.this, str, str2);
                }
            }).m5660b(Schedulers.m4529b()));
        }
        Object b = Single.m5663a(arrayList).m5741a(C2416e.f8532a).m5737b();
        Intrinsics.m3926b(b, "mergeDelayError(\n            testSource\n        ).filter {\n            it.second\n        }.blockingFirst()");
        return (Tuples) b;
    }
}
