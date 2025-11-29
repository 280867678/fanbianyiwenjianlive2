package com.hex.wanshiwu.v2.nidongde.lsj.launch;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.download.version_update.request.OkHttpUtils;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.lsj.api.LSJApi;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJTravelerResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.main.LSJMainActivity;
import com.hex.wanshiwu.v2.nidongde.lsj.util.LSJUtil;
import com.hex.wanshiwu.v2.nidongde.p354cl.main.CLMainActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.RandomStringGenerator;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Tuples;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p253p.p256c.C2103b;
import p013c.p059c.p060a.p072g.p077c.p253p.p256c.C2108g;
import p013c.p059c.p060a.p072g.p077c.p253p.p256c.C2111j;
import us.ljj.vip01.C5413R;

/* compiled from: LSJLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.launch.LSJLaunchFragment */
/* loaded from: classes2.dex */
public final class LSJLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f30458da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f30459ea;

    /* renamed from: fa */
    public int f30460fa = Platform.LSJ.f31561ua;

    /* compiled from: LSJLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.launch.LSJLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LSJLaunchFragment m12551a(int i) {
            LSJLaunchFragment lSJLaunchFragment = new LSJLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            lSJLaunchFragment.m38703m(bundle);
            return lSJLaunchFragment;
        }
    }

    public LSJLaunchFragment() {
        String simpleName = f30458da.getClass().getSimpleName();
        Intrinsics.m3926b(simpleName, "LSJLaunchFragment.javaClass.simpleName");
        this.f30459ea = simpleName;
    }

    /* renamed from: a */
    public static final Uri m12564a(LSJLaunchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        List<String> APIs = AppConst.LSJConfig.f28822g;
        Intrinsics.m3926b(APIs, "APIs");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(APIs, 10));
        for (String str : APIs) {
            arrayList.add(Intrinsics.m3930a(str, (Object) "/api/sys/live"));
        }
        return Uri.parse(this$0.m12558a("api", arrayList).m4420d());
    }

    /* renamed from: b */
    public static final Tuples m12556b(LSJLaunchFragment this$0) {
        boolean z;
        Intrinsics.m3923c(this$0, "this$0");
        Tuples<String, String> pair = new Tuples<>("", "");
        loop0: for (String key : AppConst.LSJConfig.f28821f) {
            for (Integer i : AppConst.LSJConfig.f28819d) {
                Intrinsics.m3926b(key, "key");
                Intrinsics.m3926b(i, "i");
                pair = this$0.m12559a(key, i.intValue());
                if (pair.m4420d().length() > 0) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break loop0;
                }
            }
        }
        return pair;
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
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(this.f30460fa == Platform.LSJ.f31561ua ? R.drawable.lsj_luanch : R.drawable.cl_launch);
        m12571Na();
    }

    /* renamed from: La */
    public final void m12573La() {
        if (LSJApi.f30444a.m12592a() == null) {
            m12572Ma();
        } else {
            m12569Pa();
        }
    }

    /* renamed from: Ma */
    public final void m12572Ma() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Na */
    public final void m12571Na() {
        this.f29027ca.mo5602b(Single.m5658b(new Callable() { // from class: c.c.a.g.c.p.c.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LSJLaunchFragment.m12564a(LSJLaunchFragment.this);
            }
        }).m5665a(C2108g.f8188a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.p.c.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                LSJLaunchFragment.m12560a(LSJLaunchFragment.this, (Unit) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.p.c.h
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                LSJLaunchFragment.m12562a(LSJLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: Oa */
    public final void m12570Oa() {
        this.f30460fa = m38812Da().getInt("key_activity_param_platform");
    }

    /* renamed from: Pa */
    public final void m12569Pa() {
        String deviceID = SPRepo.m9034S().m8989q();
        String token = SPRepo.m9034S().m8987r();
        Intrinsics.m3926b(deviceID, "deviceID");
        boolean z = true;
        if (!(deviceID.length() == 0)) {
            Intrinsics.m3926b(token, "token");
            if (token.length() != 0) {
                z = false;
            }
            if (!z) {
                m12552f(deviceID, token);
                return;
            }
        }
        m12567Ra();
    }

    /* renamed from: Qa */
    public final void m12568Qa() {
        Intent intent;
        if (this.f30460fa == Platform.LSJ.f31561ua) {
            LSJMainActivity.Companion companion = LSJMainActivity.Companion;
            FragmentActivity Ca = m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            intent = companion.m12549a(Ca, "佬司机");
        } else {
            CLMainActivity.Companion companion2 = CLMainActivity.Companion;
            FragmentActivity Ca2 = m38814Ca();
            Intrinsics.m3926b(Ca2, "requireActivity()");
            intent = companion2.m13951a(Ca2);
        }
        m38757b(intent);
        m38814Ca().finish();
    }

    /* renamed from: Ra */
    public final void m12567Ra() {
        this.f29027ca.mo5602b(Single.m5658b(new Callable() { // from class: c.c.a.g.c.p.c.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LSJLaunchFragment.m12556b(LSJLaunchFragment.this);
            }
        }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.p.c.e
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                LSJLaunchFragment.m12561a(LSJLaunchFragment.this, (Tuples) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.p.c.d
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                LSJLaunchFragment.m12555b(LSJLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m12570Oa();
    }

    /* renamed from: d */
    public final Tuples<String, Boolean> m12554d(String str, String str2) {
        String str3 = this.f30459ea;
        Log.d(str3, str + ' ' + str2 + " start test");
        Request.Builder b = new Request.Builder().m3147b(str2);
        b.m3152a("User-Agent", AppConst.LSJConfig.m14668b());
        boolean z = false;
        try {
            Response execute = OkHttpUtils.m14906a().mo3211a(b.m3155a()).execute();
            String str4 = this.f30459ea;
            Log.d(str4, str + ' ' + str2 + " code " + execute.m3130c());
            if (execute.m3130c() == 200) {
                z = true;
            }
            execute.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        String str5 = this.f30459ea;
        Log.d(str5, str + ' ' + str2 + " end test");
        return new Tuples<>(str2, Boolean.valueOf(z));
    }

    /* renamed from: e */
    public final void m12553e(String str, String str2) {
        SPRepo.m9034S().m8994n(str);
        SPRepo.m9034S().m8992o(str2);
    }

    /* renamed from: f */
    public final void m12552f(String str, String str2) {
        AppConst.LSJConfig.f28816a = str;
        AppConst.LSJConfig.f28817b = str2;
        m12568Qa();
    }

    /* renamed from: b */
    public static final void m12555b(LSJLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12572Ma();
    }

    /* renamed from: a */
    public static final Unit m12566a(Uri it) {
        Intrinsics.m3923c(it, "it");
        AppConst.LSJConfig.m14669a(((Object) it.getScheme()) + "://" + ((Object) it.getHost()));
        LSJApi.Companion companion = LSJApi.f30444a;
        String a = AppConst.LSJConfig.m14670a();
        Intrinsics.m3926b(a, "fetchAvailableAPI()");
        companion.m12591a(a);
        return Unit.f40224a;
    }

    /* renamed from: a */
    public static final void m12560a(LSJLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12573La();
    }

    /* renamed from: a */
    public static final void m12562a(LSJLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m12572Ma();
    }

    /* renamed from: a */
    public static final Tuples m12563a(LSJLaunchFragment this$0, String jobName, String it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(jobName, "$jobName");
        Intrinsics.m3923c(it, "$it");
        return this$0.m12554d(jobName, it);
    }

    /* renamed from: a */
    public static final boolean m12557a(Tuples it) {
        Intrinsics.m3923c(it, "it");
        return ((Boolean) it.m4419e()).booleanValue();
    }

    /* renamed from: a */
    public static final void m12561a(LSJLaunchFragment this$0, Tuples pair) {
        Intrinsics.m3923c(this$0, "this$0");
        if (((CharSequence) pair.m4420d()).length() > 0) {
            this$0.m12553e((String) pair.m4419e(), (String) pair.m4420d());
            this$0.m12552f((String) pair.m4419e(), (String) pair.m4420d());
            return;
        }
        this$0.m12572Ma();
    }

    /* renamed from: a */
    public final Tuples<String, String> m12559a(String str, int i) {
        String str2;
        String deviceID = LSJUtil.m12451a();
        AppConst.LSJConfig.f28816a = deviceID;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.m3926b(deviceID, "deviceID");
        linkedHashMap.put("deviceId", deviceID);
        String a = RandomStringGenerator.m8916a(i);
        Intrinsics.m3926b(a, "get(randomNumSize)");
        linkedHashMap.put(str, a);
        try {
            LSJApi a2 = LSJApi.f30444a.m12592a();
            Intrinsics.m3934a(a2);
            Object a3 = a2.m12598a(linkedHashMap).m5665a(C2111j.f8193a).m5671a();
            Intrinsics.m3926b(a3, "LSJApi.api!!\n                .login(params)\n                .map {\n                    if (it.data.token == null) {\n                        return@map \"\"\n                    }\n                    it.data.token\n                }.blockingGet()");
            str2 = (String) a3;
        } catch (Exception unused) {
            str2 = "";
        }
        return new Tuples<>(str2, deviceID);
    }

    /* renamed from: a */
    public static final String m12565a(LSJTravelerResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getData().getToken() == null ? "" : it.getData().getToken();
    }

    /* renamed from: a */
    public final Tuples<String, Boolean> m12558a(final String str, List<String> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(list, 10));
        for (final String str2 : list) {
            arrayList.add(Single.m5658b(new Callable() { // from class: c.c.a.g.c.p.c.i
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LSJLaunchFragment.m12563a(LSJLaunchFragment.this, str, str2);
                }
            }).m5660b(Schedulers.m4529b()));
        }
        Object b = Single.m5663a(arrayList).m5741a(C2103b.f8183a).m5737b();
        Intrinsics.m3926b(b, "mergeDelayError(\n            testSource\n        ).filter {\n            it.second\n        }.blockingFirst()");
        return (Tuples) b;
    }
}
