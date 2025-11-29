package com.hex.wanshiwu.v2.nidongde.avfan.launch;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.avfan.api.AVFApi;
import com.hex.wanshiwu.v2.nidongde.avfan.main.AVFMainActivity;
import com.hex.wanshiwu.v2.nidongde.avfan.util.AVFKeyUtil;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJTravelerResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.util.LSJUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.RandomStringGenerator;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Tuples;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p189b.p191b.C1704b;
import p013c.p059c.p060a.p072g.p077c.p189b.p191b.CallableC1707e;
import us.ljj.vip01.C5413R;

/* compiled from: AVFLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.launch.AVFLaunchFragment */
/* loaded from: classes2.dex */
public final class AVFLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f29335da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f29336ea;

    /* renamed from: fa */
    public int f29337fa = Platform.AVF.f31561ua;

    /* compiled from: AVFLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.launch.AVFLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AVFLaunchFragment m14183a(int i) {
            AVFLaunchFragment aVFLaunchFragment = new AVFLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            aVFLaunchFragment.m38703m(bundle);
            return aVFLaunchFragment;
        }
    }

    public AVFLaunchFragment() {
        String simpleName = f29335da.getClass().getSimpleName();
        Intrinsics.m3926b(simpleName, "AVFLaunchFragment.javaClass.simpleName");
        this.f29336ea = simpleName;
    }

    /* renamed from: Oa */
    public static final Boolean m14195Oa() {
        return Boolean.valueOf(AVFKeyUtil.f29456a.m14098d());
    }

    /* renamed from: a */
    public static final void m14191a(AVFLaunchFragment this$0, Boolean initKeySuccess) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(initKeySuccess, "initKeySuccess");
        if (initKeySuccess.booleanValue()) {
            this$0.m14196Na();
        } else {
            this$0.m14198La();
        }
    }

    /* renamed from: b */
    public static final void m14186b(AVFLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14198La();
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
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(this.f29337fa == Platform.AVF.f31561ua ? R.drawable.avf_splash : R.drawable.tjj_splash);
        if (AVFApi.f29312a.m14248a() == null) {
            m14198La();
        } else {
            this.f29027ca.mo5602b(Single.m5658b(CallableC1707e.f7745a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.b.b.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFLaunchFragment.m14191a(AVFLaunchFragment.this, (Boolean) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.b.b.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFLaunchFragment.m14190a(AVFLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: La */
    public final void m14198La() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Ma */
    public final void m14197Ma() {
        this.f29337fa = m38812Da().getInt("key_activity_param_platform");
    }

    /* renamed from: Na */
    public final void m14196Na() {
        String deviceID = SPRepo.m9034S().m9017c();
        String token = SPRepo.m9034S().m9015d();
        Intrinsics.m3926b(deviceID, "deviceID");
        boolean z = true;
        if (!(deviceID.length() == 0)) {
            Intrinsics.m3926b(token, "token");
            if (token.length() != 0) {
                z = false;
            }
            if (!z) {
                m14184e(deviceID, token);
                return;
            }
        }
        m14193Qa();
    }

    /* renamed from: Pa */
    public final void m14194Pa() {
        AVFMainActivity.Companion companion = AVFMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m14181a(Ca, this.f29337fa == Platform.AVF.f31561ua ? "AV范 " : "淘鸡鸡", this.f29337fa));
        m38814Ca().finish();
    }

    /* renamed from: Qa */
    public final void m14193Qa() {
        if (AVFApi.f29312a.m14248a() == null) {
            m14198La();
        } else {
            this.f29027ca.mo5602b(Single.m5658b(new Callable() { // from class: c.c.a.g.c.b.b.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return AVFLaunchFragment.m14192a(AVFLaunchFragment.this);
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.b.b.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFLaunchFragment.m14189a(AVFLaunchFragment.this, (Tuples) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.b.b.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFLaunchFragment.m14186b(AVFLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m14197Ma();
    }

    /* renamed from: d */
    public final void m14185d(String str, String str2) {
        SPRepo.m9034S().m9023a(str);
        SPRepo.m9034S().m9018b(str2);
    }

    /* renamed from: e */
    public final void m14184e(String str, String str2) {
        AppConst.AVFConfig.f28754b = str;
        AppConst.AVFConfig.f28756d = str2;
        m14194Pa();
    }

    /* renamed from: a */
    public static final void m14190a(AVFLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14198La();
    }

    /* renamed from: a */
    public static final Tuples m14192a(AVFLaunchFragment this$0) {
        boolean z;
        Intrinsics.m3923c(this$0, "this$0");
        Tuples<String, String> pair = new Tuples<>("", "");
        loop0: for (String key : AppConst.AVFConfig.f28760h) {
            for (Integer i : AppConst.AVFConfig.f28759g) {
                Intrinsics.m3926b(key, "key");
                Intrinsics.m3926b(i, "i");
                pair = this$0.m14187a(key, i.intValue());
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

    /* renamed from: a */
    public static final void m14189a(AVFLaunchFragment this$0, Tuples pair) {
        Intrinsics.m3923c(this$0, "this$0");
        if (((CharSequence) pair.m4420d()).length() > 0) {
            this$0.m14185d((String) pair.m4419e(), (String) pair.m4420d());
            this$0.m14184e((String) pair.m4419e(), (String) pair.m4420d());
            return;
        }
        this$0.m14198La();
    }

    /* renamed from: a */
    public final Tuples<String, String> m14187a(String str, int i) {
        String str2;
        String deviceID = LSJUtil.m12451a();
        AppConst.AVFConfig.f28754b = deviceID;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.m3926b(deviceID, "deviceID");
        linkedHashMap.put("deviceId", deviceID);
        String a = RandomStringGenerator.m8916a(i);
        Intrinsics.m3926b(a, "get(randomNumSize)");
        linkedHashMap.put(str, a);
        try {
            AVFApi a2 = AVFApi.f29312a.m14248a();
            Intrinsics.m3934a(a2);
            Object a3 = a2.m14254a(linkedHashMap).m5665a(C1704b.f7742a).m5671a();
            Intrinsics.m3926b(a3, "AVFApi.api!!\n                .login(params)\n                .map {\n                    if (it.data.token == null) {\n                        return@map \"\"\n                    }\n                    it.data.token\n                }.blockingGet()");
            str2 = (String) a3;
        } catch (Exception unused) {
            str2 = "";
        }
        return new Tuples<>(str2, deviceID);
    }

    /* renamed from: a */
    public static final String m14188a(LSJTravelerResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getData().getToken() == null ? "" : it.getData().getToken();
    }
}
