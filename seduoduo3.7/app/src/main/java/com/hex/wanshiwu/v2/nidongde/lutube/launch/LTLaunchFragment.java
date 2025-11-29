package com.hex.wanshiwu.v2.nidongde.lutube.launch;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.lutube.LTMainActivity;
import com.hex.wanshiwu.v2.nidongde.lutube.api.LTApi;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTDomain;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTHostsResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTTokenModel;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTHostDecode;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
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
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Triple;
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
import p013c.p059c.p060a.p072g.p077c.p260q.p263c.C2161a;
import p013c.p059c.p060a.p072g.p077c.p260q.p263c.C2171k;
import us.ljj.vip01.C5413R;

/* compiled from: LTLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.launch.LTLaunchFragment */
/* loaded from: classes2.dex */
public final class LTLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f30670da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f30671ea;

    /* renamed from: fa */
    public int f30672fa;

    /* renamed from: ga */
    public final OkHttpClient f30673ga = new OkHttpClient.Builder().m3182b(5, TimeUnit.SECONDS).m3181c(5, TimeUnit.SECONDS).m3180d(5, TimeUnit.SECONDS).m3183a(true).m3185a((Cache) null).m3188a();

    /* compiled from: LTLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.launch.LTLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LTLaunchFragment m12315a(int i) {
            LTLaunchFragment lTLaunchFragment = new LTLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            lTLaunchFragment.m38703m(bundle);
            return lTLaunchFragment;
        }
    }

    public LTLaunchFragment() {
        String simpleName = LTLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "LTLaunchFragment::class.java.simpleName");
        this.f30671ea = simpleName;
    }

    /* renamed from: b */
    public static final void m12321b(LTLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12341Ma();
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
        m12340Na();
    }

    /* renamed from: La */
    public final String m12342La() {
        Response execute = this.f30673ga.mo3211a(new Request.Builder().m3147b(LutubeHandler.f29618a.m13770g()).m3155a()).execute();
        ResponseBody a = execute.m3134a();
        Intrinsics.m3934a(a);
        String decryptContent = LTHostDecode.m12246b(a.m3096h());
        execute.close();
        Intrinsics.m3926b(decryptContent, "decryptContent");
        return decryptContent;
    }

    /* renamed from: Ma */
    public final void m12341Ma() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Na */
    public final void m12340Na() {
        this.f29027ca.mo5602b(Single.m5658b(new Callable() { // from class: c.c.a.g.c.q.c.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LTLaunchFragment.m12331a(LTLaunchFragment.this);
            }
        }).m5665a(new Function() { // from class: c.c.a.g.c.q.c.e
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LTLaunchFragment.m12330a(LTLaunchFragment.this, (LTHostsResponse) obj);
            }
        }).m5665a(new Function() { // from class: c.c.a.g.c.q.c.l
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LTLaunchFragment.m12326a(LTLaunchFragment.this, (Triple) obj);
            }
        }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.q.c.i
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                LTLaunchFragment.m12325a(LTLaunchFragment.this, (Unit) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.q.c.h
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                LTLaunchFragment.m12327a(LTLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: Oa */
    public final void m12339Oa() {
        if (LTApi.f30612a.m12406a() == null) {
            m12341Ma();
        } else if (LTPlatformUtil.m12243a(this.f30672fa)) {
            String b = LutubeHandler.f29618a.m13780b();
            CompositeDisposable compositeDisposable = this.f29027ca;
            LTApi a = LTApi.f30612a.m12406a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m12417a(b).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.q.c.m
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LTLaunchFragment.m12324a(LTLaunchFragment.this, (ResponseBody) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.q.c.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LTLaunchFragment.m12321b(LTLaunchFragment.this, (Throwable) obj);
                }
            }));
        } else {
            m12337Qa();
        }
    }

    /* renamed from: Pa */
    public final void m12338Pa() {
        this.f30672fa = m38812Da().getInt("key_activity_param_platform");
    }

    /* renamed from: Qa */
    public final void m12337Qa() {
        String Sa = m12335Sa();
        if (Sa.length() == 0) {
            m12333Ua();
            return;
        }
        m12317c(Sa);
        m12334Ta();
    }

    /* renamed from: Ra */
    public final void m12336Ra() {
        String e = LutubeHandler.f29618a.m13772e();
        LTApi a = LTApi.f30612a.m12406a();
        Intrinsics.m3934a(a);
        a.m12412e(LutubeHandler.f29618a.m13767j(), e).m5714a();
        String d = LutubeHandler.f29618a.m13774d();
        LTApi a2 = LTApi.f30612a.m12406a();
        Intrinsics.m3934a(a2);
        a2.m12410g(LutubeHandler.f29618a.m13767j(), d).m5714a();
    }

    /* renamed from: Sa */
    public final String m12335Sa() {
        if (LTPlatformUtil.m12243a(this.f30672fa)) {
            String s = SPRepo.m9034S().m8985s();
            Intrinsics.m3926b(s, "{\n            SPRepo.getInstance().fetchLTToken()\n        }");
            return s;
        }
        String y = SPRepo.m9034S().m8973y();
        Intrinsics.m3926b(y, "{\n            SPRepo.getInstance().fetchNaNaToken()\n        }");
        return y;
    }

    /* renamed from: Ta */
    public final void m12334Ta() {
        LTMainActivity.Companion companion = LTMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m12418a(Ca, this.f30672fa));
        m38814Ca().finish();
    }

    /* renamed from: Ua */
    public final void m12333Ua() {
        if (LTApi.f30612a.m12406a() == null) {
            m12341Ma();
            return;
        }
        String c = LutubeHandler.f29618a.m13777c();
        CompositeDisposable compositeDisposable = this.f29027ca;
        LTApi a = LTApi.f30612a.m12406a();
        Intrinsics.m3934a(a);
        compositeDisposable.mo5602b(a.m12411f(LutubeHandler.f29618a.m13767j(), c).m5687b(C2171k.f8262a).m5687b(new Function() { // from class: c.c.a.g.c.q.c.n
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LTLaunchFragment.m12329a(LTLaunchFragment.this, (String) obj);
            }
        }).m5687b(new Function() { // from class: c.c.a.g.c.q.c.c
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LTLaunchFragment.m12320b(LTLaunchFragment.this, (Unit) obj);
            }
        }).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.q.c.b
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                LTLaunchFragment.m12318c(LTLaunchFragment.this, (Unit) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.q.c.j
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                LTLaunchFragment.m12319c(LTLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.m3923c(view, "view");
        super.mo9235a(view, bundle);
        if (!LTPlatformUtil.m12243a(this.f30672fa)) {
            View R = m38794R();
            ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.nana_launch);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m12338Pa();
    }

    /* renamed from: d */
    public final Tuples<String, Boolean> m12316d(String str, String str2) {
        String str3 = this.f30671ea;
        Log.d(str3, str + ' ' + str2 + " start test");
        boolean z = false;
        try {
            Response execute = this.f30673ga.mo3211a(new Request.Builder().m3147b(Intrinsics.m3930a(str2, (Object) "/speed.html")).m3155a()).execute();
            String str4 = this.f30671ea;
            Log.d(str4, str + ' ' + str2 + " code " + execute.m3130c());
            if (execute.m3130c() == 200) {
                z = true;
            }
            execute.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        String str5 = this.f30671ea;
        Log.d(str5, str + ' ' + str2 + " end test");
        return new Tuples<>(str2, Boolean.valueOf(z));
    }

    /* renamed from: b */
    public static final Unit m12320b(LTLaunchFragment this$0, Unit it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        if (!LTPlatformUtil.m12243a(this$0.f30672fa)) {
            this$0.m12336Ra();
        }
        return Unit.f40224a;
    }

    /* renamed from: c */
    public final void m12317c(String str) {
        if (LTPlatformUtil.m12243a(this.f30672fa)) {
            AppConst.LutubeConfig.f28837f = str;
        } else {
            AppConst.NaNaConfig.f28874e = str;
        }
    }

    /* renamed from: a */
    public static final LTHostsResponse m12331a(LTLaunchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        return (LTHostsResponse) GsonUtil.m14695a(this$0.m12342La(), LTHostsResponse.class);
    }

    /* renamed from: a */
    public static final Triple m12330a(LTLaunchFragment this$0, LTHostsResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        Log.d(this$0.f30671ea, Intrinsics.m3930a("start test api, api size ", (Object) Integer.valueOf(it.getApi().size())));
        String d = this$0.m12323a("api", it.getApi()).m4420d();
        Log.d(this$0.f30671ea, Intrinsics.m3930a("api ", (Object) d));
        Log.d(this$0.f30671ea, Intrinsics.m3930a("start test img,img size ", (Object) Integer.valueOf(it.getImg().size())));
        String d2 = this$0.m12323a("img", it.getImg()).m4420d();
        Log.d(this$0.f30671ea, Intrinsics.m3930a("img ", (Object) d2));
        Log.d(this$0.f30671ea, "start test stream");
        String d3 = this$0.m12323a("img", it.getStream()).m4420d();
        Log.d(this$0.f30671ea, Intrinsics.m3930a("stream ", (Object) d3));
        return new Triple(d, d2, d3);
    }

    /* renamed from: c */
    public static final void m12318c(LTLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12334Ta();
    }

    /* renamed from: c */
    public static final void m12319c(LTLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m12341Ma();
    }

    /* renamed from: a */
    public static final Unit m12326a(LTLaunchFragment this$0, Triple it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        Log.d(this$0.f30671ea, Intrinsics.m3930a("final-> ", (Object) it));
        if (LTPlatformUtil.m12242a(LutubeHandler.f29618a.m13764m())) {
            AppConst.LutubeConfig.f28833b = (String) it.m4408b();
            AppConst.LutubeConfig.f28834c = (String) it.m4407c();
            AppConst.LutubeConfig.f28835d = (String) it.m4406d();
        } else {
            AppConst.NaNaConfig.f28871b = (String) it.m4408b();
            AppConst.NaNaConfig.f28872c = (String) it.m4407c();
            AppConst.NaNaConfig.f28873d = (String) it.m4406d();
        }
        LutubeHandler.f29618a.m13773d((String) it.m4408b());
        LTApi.f30612a.m12405a((String) it.m4408b());
        return Unit.f40224a;
    }

    /* renamed from: a */
    public static final void m12325a(LTLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12339Oa();
    }

    /* renamed from: a */
    public static final void m12327a(LTLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m12341Ma();
    }

    /* renamed from: a */
    public static final Tuples m12328a(LTLaunchFragment this$0, String jobName, LTDomain it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(jobName, "$jobName");
        Intrinsics.m3923c(it, "$it");
        return this$0.m12316d(jobName, it.getUrl());
    }

    /* renamed from: a */
    public static final boolean m12322a(Tuples it) {
        Intrinsics.m3923c(it, "it");
        return ((Boolean) it.m4419e()).booleanValue();
    }

    /* renamed from: a */
    public static final void m12324a(LTLaunchFragment this$0, ResponseBody responseBody) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12337Qa();
    }

    /* renamed from: a */
    public static final String m12332a(LTResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LTTokenModel) it.getResponse()).getToken();
    }

    /* renamed from: a */
    public static final Unit m12329a(LTLaunchFragment this$0, String it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m12317c(it);
        if (LTPlatformUtil.m12243a(this$0.f30672fa)) {
            SPRepo.m9034S().m8990p(it);
        } else {
            SPRepo.m9034S().m8978v(it);
        }
        return Unit.f40224a;
    }

    /* renamed from: a */
    public final Tuples<String, Boolean> m12323a(final String str, List<LTDomain> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(list, 10));
        for (final LTDomain lTDomain : list) {
            arrayList.add(Single.m5658b(new Callable() { // from class: c.c.a.g.c.q.c.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LTLaunchFragment.m12328a(LTLaunchFragment.this, str, lTDomain);
                }
            }).m5660b(Schedulers.m4529b()));
        }
        Object b = Single.m5663a(arrayList).m5741a(C2161a.f8250a).m5737b();
        Intrinsics.m3926b(b, "mergeDelayError(\n            testSource\n        ).filter {\n            it.second\n        }.blockingFirst()");
        return (Tuples) b;
    }
}
