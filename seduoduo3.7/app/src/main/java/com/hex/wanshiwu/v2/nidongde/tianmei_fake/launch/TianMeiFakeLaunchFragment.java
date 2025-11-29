package com.hex.wanshiwu.v2.nidongde.tianmei_fake.launch;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.download.version_update.request.OkHttpUtils;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeApi;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiLoginResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.dsp.TianMeiFakeDSPActivity;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.main.TianMeiFakeMainActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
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
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p013c.p059c.p060a.p072g.p077c.p089C.p091b.C1155b;
import p013c.p059c.p060a.p072g.p077c.p089C.p091b.C1159f;
import p013c.p059c.p060a.p072g.p077c.p089C.p091b.C1162i;
import us.ljj.vip01.C5413R;

/* compiled from: TianMeiFakeLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.launch.TianMeiFakeLaunchFragment */
/* loaded from: classes2.dex */
public final class TianMeiFakeLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f31404da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f31405ea;

    /* renamed from: fa */
    public int f31406fa = Platform.TianMeiFakeShortVideo.f31561ua;

    /* compiled from: TianMeiFakeLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.launch.TianMeiFakeLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TianMeiFakeLaunchFragment m10972a(int i) {
            TianMeiFakeLaunchFragment tianMeiFakeLaunchFragment = new TianMeiFakeLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            tianMeiFakeLaunchFragment.m38703m(bundle);
            return tianMeiFakeLaunchFragment;
        }
    }

    public TianMeiFakeLaunchFragment() {
        String simpleName = TianMeiFakeLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "TianMeiFakeLaunchFragment::class.java.simpleName");
        this.f31405ea = simpleName;
    }

    /* renamed from: b */
    public static final void m10975b(TianMeiFakeLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10987Na();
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
        m10986Oa();
    }

    /* renamed from: La */
    public final void m10989La() {
        if (TianMeiFakeApi.f31363a.m11035a() == null) {
            m10987Na();
        } else {
            m10984Qa();
        }
    }

    /* renamed from: Ma */
    public final void m10988Ma() {
        Intent intent;
        if (this.f31406fa == Platform.TianMeiFakeShortVideo.f31561ua) {
            TianMeiFakeDSPActivity.Companion companion = TianMeiFakeDSPActivity.Companion;
            FragmentActivity Ca = m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            intent = companion.m11023a(Ca, this.f31406fa, (r16 & 4) != 0 ? -1 : 0, (r16 & 8) != 0 ? "" : null, (r16 & 16) != 0 ? -1 : 0, (r16 & 32) != 0 ? -1 : 0);
        } else {
            TianMeiFakeMainActivity.Companion companion2 = TianMeiFakeMainActivity.Companion;
            FragmentActivity Ca2 = m38814Ca();
            Intrinsics.m3926b(Ca2, "requireActivity()");
            intent = companion2.m10963a(Ca2);
        }
        m38757b(intent);
        m38814Ca().finish();
    }

    /* renamed from: Na */
    public final void m10987Na() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Oa */
    public final void m10986Oa() {
        this.f29027ca.mo5602b(Single.m5658b(new Callable() { // from class: c.c.a.g.c.C.b.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return TianMeiFakeLaunchFragment.m10982a(TianMeiFakeLaunchFragment.this);
            }
        }).m5665a(C1155b.f7135a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.C.b.h
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                TianMeiFakeLaunchFragment.m10978a(TianMeiFakeLaunchFragment.this, (Unit) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.C.b.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                TianMeiFakeLaunchFragment.m10979a(TianMeiFakeLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: Pa */
    public final void m10985Pa() {
        this.f31406fa = m38812Da().getInt("key_activity_param_platform");
    }

    /* renamed from: Qa */
    public final void m10984Qa() {
        TianMeiFakeApi a = TianMeiFakeApi.f31363a.m11035a();
        if (a != null) {
            this.f29027ca.mo5602b(TianMeiFakeApi.DefaultImpls.m11028a(a, (String) null, (String) null, (String) null, 7, (Object) null).m5665a(C1159f.f7139a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.C.b.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TianMeiFakeLaunchFragment.m10981a(TianMeiFakeLaunchFragment.this, (String) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.C.b.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TianMeiFakeLaunchFragment.m10975b(TianMeiFakeLaunchFragment.this, (Throwable) obj);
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
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(this.f31406fa == Platform.TianMeiFakeShortVideo.f31561ua ? R.drawable.bixin_launch : R.drawable.tian_mei_fake_launch);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m10985Pa();
    }

    /* renamed from: d */
    public final Tuples<String, Boolean> m10973d(String str, String str2) {
        ResponseBody a;
        String h;
        Request.Builder b = new Request.Builder().m3147b(Intrinsics.m3930a(str2, (Object) "/index/Index/checkApi"));
        Log.d(this.f31405ea, Intrinsics.m3930a("host ", m38692u()));
        b.m3152a("User-Agent", AppConst.TianMeiFakeConfig.f28923b);
        b.m3152a("referer", AppConst.TianMeiFakeConfig.f28924c);
        boolean z = false;
        b.m3151a("POST", RequestBody.m3142a(MediaType.m3229b("application/x-www-form-urlencoded; charset=utf-8"), new byte[0]));
        try {
            Response execute = OkHttpUtils.m14906a().mo3211a(b.m3155a()).execute();
            if (!(execute.m3130c() != 200 || (a = execute.m3134a()) == null || (h = a.m3096h()) == null)) {
                z = Intrinsics.m3933a((Object) new JSONObject(h).getString("data"), (Object) "ok");
            }
            execute.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Tuples<>(str2, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static final String m10982a(TianMeiFakeLaunchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        List<String> hostContent = AppConst.TianMeiFakeConfig.f28927f;
        Intrinsics.m3926b(hostContent, "hostContent");
        return this$0.m10977a("api", hostContent).m4420d();
    }

    /* renamed from: c */
    public static final Unit m10974c(String it) {
        Intrinsics.m3923c(it, "it");
        AppConst.TianMeiFakeConfig.m14660a(it);
        TianMeiFakeApi.Companion companion = TianMeiFakeApi.f31363a;
        String a = AppConst.TianMeiFakeConfig.m14661a();
        Intrinsics.m3926b(a, "fetchAvailableAPI()");
        companion.m11034a(a);
        return Unit.f40224a;
    }

    /* renamed from: a */
    public static final void m10978a(TianMeiFakeLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10989La();
    }

    /* renamed from: a */
    public static final void m10979a(TianMeiFakeLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m10987Na();
    }

    /* renamed from: a */
    public static final Tuples m10980a(TianMeiFakeLaunchFragment this$0, String jobName, String it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(jobName, "$jobName");
        Intrinsics.m3923c(it, "$it");
        return this$0.m10973d(jobName, it);
    }

    /* renamed from: a */
    public static final boolean m10976a(Tuples it) {
        Intrinsics.m3923c(it, "it");
        return ((Boolean) it.m4419e()).booleanValue();
    }

    /* renamed from: a */
    public static final String m10983a(TianMeiFakeResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((TianMeiLoginResponse) it.getData()).getToken();
    }

    /* renamed from: a */
    public static final void m10981a(TianMeiFakeLaunchFragment this$0, String str) {
        Intrinsics.m3923c(this$0, "this$0");
        AppConst.TianMeiFakeConfig.f28922a = str;
        this$0.m10988Ma();
    }

    /* renamed from: a */
    public final Tuples<String, Boolean> m10977a(final String str, List<String> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(list, 10));
        for (final String str2 : list) {
            arrayList.add(Single.m5658b(new Callable() { // from class: c.c.a.g.c.C.b.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return TianMeiFakeLaunchFragment.m10980a(TianMeiFakeLaunchFragment.this, str, str2);
                }
            }).m5660b(Schedulers.m4529b()));
        }
        Object b = Single.m5663a(arrayList).m5741a(C1162i.f7144a).m5737b();
        Intrinsics.m3926b(b, "mergeDelayError(\n            testSource\n        ).filter {\n            it.second\n        }.blockingFirst()");
        return (Tuples) b;
    }
}
