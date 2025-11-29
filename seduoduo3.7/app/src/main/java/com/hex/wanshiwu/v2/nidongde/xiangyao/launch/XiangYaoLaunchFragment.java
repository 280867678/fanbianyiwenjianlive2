package com.hex.wanshiwu.v2.nidongde.xiangyao.launch;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.download.version_update.request.OkHttpUtils;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.XiangYaoApi;
import com.hex.wanshiwu.v2.nidongde.xiangyao.main.XiangYaoDSPMainActivity;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Tuples;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p132L.p133a.C1347c;
import p013c.p059c.p060a.p072g.p077c.p132L.p133a.C1350f;
import us.ljj.vip01.C5413R;

/* compiled from: XiangYaoLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.launch.XiangYaoLaunchFragment */
/* loaded from: classes2.dex */
public final class XiangYaoLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f31784da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f31785ea;

    /* renamed from: fa */
    public int f31786fa = Platform.XiangYao.f31561ua;

    /* compiled from: XiangYaoLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.launch.XiangYaoLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiangYaoLaunchFragment m10190a(int i) {
            XiangYaoLaunchFragment xiangYaoLaunchFragment = new XiangYaoLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            xiangYaoLaunchFragment.m38703m(bundle);
            return xiangYaoLaunchFragment;
        }
    }

    public XiangYaoLaunchFragment() {
        String simpleName = XiangYaoLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "XiangYaoLaunchFragment::class.java.simpleName");
        this.f31785ea = simpleName;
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
        m10201Oa();
    }

    /* renamed from: La */
    public final void m10204La() {
        if (XiangYaoApi.f31775a.m10213a() == null) {
            m10202Na();
            return;
        }
        m10200Pa();
        m10203Ma();
    }

    /* renamed from: Ma */
    public final void m10203Ma() {
        XiangYaoDSPMainActivity.Companion companion = XiangYaoDSPMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m10188a(Ca, Platform.XiangYao.f31561ua));
        m38814Ca().finish();
    }

    /* renamed from: Na */
    public final void m10202Na() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Oa */
    public final void m10201Oa() {
        this.f29027ca.mo5602b(Single.m5658b(new Callable() { // from class: c.c.a.g.c.L.a.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return XiangYaoLaunchFragment.m10198a(XiangYaoLaunchFragment.this);
            }
        }).m5665a(C1350f.f7354a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.L.a.d
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                XiangYaoLaunchFragment.m10195a(XiangYaoLaunchFragment.this, (Unit) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.L.a.b
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                XiangYaoLaunchFragment.m10196a(XiangYaoLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: Pa */
    public final void m10200Pa() {
        String deviceID = SPRepo.m9034S().m9049J();
        Intrinsics.m3926b(deviceID, "deviceID");
        if (deviceID.length() == 0) {
            deviceID = UUID.randomUUID().toString();
            SPRepo.m9034S().m9054G(deviceID);
        }
        AppConst.XiangYaoConfig.f28942a = deviceID;
    }

    /* renamed from: Qa */
    public final void m10199Qa() {
        this.f31786fa = m38812Da().getInt("key_activity_param_platform");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.m3923c(view, "view");
        super.mo9235a(view, bundle);
        View R = m38794R();
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.xiang_yao_launch);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m10199Qa();
    }

    /* renamed from: d */
    public final Tuples<String, Boolean> m10191d(String str, String str2) {
        boolean z;
        Exception e;
        Request.Builder b = new Request.Builder().m3147b(Intrinsics.m3930a(str2, (Object) "/api"));
        b.m3152a("User-Agent", AppConst.XiangYaoConfig.f28944c);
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
    public static final String m10198a(XiangYaoLaunchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        List<String> hostContent = AppConst.XiangYaoConfig.f28946e;
        Intrinsics.m3926b(hostContent, "hostContent");
        return this$0.m10194a("api", hostContent).m4420d();
    }

    /* renamed from: c */
    public static final Unit m10192c(String it) {
        Intrinsics.m3923c(it, "it");
        AppConst.XiangYaoConfig.m14658a(it);
        XiangYaoApi.Companion companion = XiangYaoApi.f31775a;
        String a = AppConst.XiangYaoConfig.m14659a();
        Intrinsics.m3926b(a, "fetchAvailableAPI()");
        companion.m10212a(a);
        return Unit.f40224a;
    }

    /* renamed from: a */
    public static final void m10195a(XiangYaoLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10204La();
    }

    /* renamed from: a */
    public static final void m10196a(XiangYaoLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m10202Na();
    }

    /* renamed from: a */
    public static final Tuples m10197a(XiangYaoLaunchFragment this$0, String jobName, String it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(jobName, "$jobName");
        Intrinsics.m3923c(it, "$it");
        return this$0.m10191d(jobName, it);
    }

    /* renamed from: a */
    public static final boolean m10193a(Tuples it) {
        Intrinsics.m3923c(it, "it");
        return ((Boolean) it.m4419e()).booleanValue();
    }

    /* renamed from: a */
    public final Tuples<String, Boolean> m10194a(final String str, List<String> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(list, 10));
        for (final String str2 : list) {
            arrayList.add(Single.m5658b(new Callable() { // from class: c.c.a.g.c.L.a.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return XiangYaoLaunchFragment.m10197a(XiangYaoLaunchFragment.this, str, str2);
                }
            }).m5660b(Schedulers.m4529b()));
        }
        Object b = Single.m5663a(arrayList).m5741a(C1347c.f7351a).m5737b();
        Intrinsics.m3926b(b, "mergeDelayError(\n            testSource\n        ).filter {\n            it.second\n        }.blockingFirst()");
        return (Tuples) b;
    }
}
