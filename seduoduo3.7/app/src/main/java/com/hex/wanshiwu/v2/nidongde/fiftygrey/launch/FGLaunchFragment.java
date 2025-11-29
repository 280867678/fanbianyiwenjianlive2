package com.hex.wanshiwu.v2.nidongde.fiftygrey.launch;

import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.AbstractMovieApplication;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.FGMainActivity;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGApi;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGDecryptResponse;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGToken;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGTokenType;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.request.FGRequest;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGRequestBuilder;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGUUID;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p209h.p211b.C1827c;

/* compiled from: FGLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.launch.FGLaunchFragment */
/* loaded from: classes2.dex */
public final class FGLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f29726da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f29727ea;

    /* compiled from: FGLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.launch.FGLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FGLaunchFragment m13696a() {
            return new FGLaunchFragment();
        }
    }

    public FGLaunchFragment() {
        String simpleName = FGLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "FGLaunchFragment::class.java.simpleName");
        this.f29727ea = simpleName;
    }

    /* renamed from: a */
    public static final String m13701a(FGLaunchFragment this$0) {
        boolean z;
        Intrinsics.m3923c(this$0, "this$0");
        for (String url : AppConst.FGConfig.f28784k) {
            Intrinsics.m3926b(url, "url");
            String d = this$0.m13697d(url);
            if (d.length() > 0) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                return d;
            }
        }
        return "";
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_fg_launch;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        if (FGApi.f29707a.m13733a() == null) {
            m13704La();
            return;
        }
        AppConst.FGConfig.f28775b = m13703Ma();
        this.f29027ca.mo5602b(Single.m5658b(new Callable() { // from class: c.c.a.g.c.h.b.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return FGLaunchFragment.m13701a(FGLaunchFragment.this);
            }
        }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.h.b.d
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FGLaunchFragment.m13700a(FGLaunchFragment.this, (String) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.h.b.a
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FGLaunchFragment.m13699a(FGLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: La */
    public final void m13704La() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Ma */
    public final String m13703Ma() {
        String DEVICE_ID = AppConst.FGConfig.f28775b;
        Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
        boolean z = true;
        if (DEVICE_ID.length() == 0) {
            SPRepo.m9034S().m9003j();
            if ("".length() <= 0) {
                z = false;
            }
            if (z) {
                return "";
            }
        }
        String a = FGUUID.m13557a(AbstractMovieApplication.getContext());
        Intrinsics.m3926b(a, "fetchUUID(IMovieAppliction.getContext())");
        SPRepo.m9034S().m9010f(a);
        return a;
    }

    /* renamed from: c */
    public final void m13698c(String str) {
        AppConst.FGConfig.f28774a = str;
        String str2 = this.f29727ea;
        Log.d(str2, "fg id " + ((Object) AppConst.FGConfig.f28775b) + " token " + ((Object) AppConst.FGConfig.f28774a));
        FGMainActivity.Companion companion = FGMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m13736a(Ca));
        m38814Ca().finish();
    }

    /* renamed from: d */
    public final String m13697d(String str) {
        FGToken fGToken;
        FGRequest a = FGRequestBuilder.f29854a.m13577a();
        String a2 = Intrinsics.m3930a(str, (Object) "/api.php/api/home/getOpenAdsAndVersion");
        try {
            FGApi a3 = FGApi.f29707a.m13733a();
            Intrinsics.m3934a(a3);
            fGToken = (FGToken) a3.m13735a(a2, a).m5665a(C1827c.f7881a).m5671a();
        } catch (Exception unused) {
            fGToken = null;
        }
        if (fGToken == null) {
            return "";
        }
        AppConst.FGConfig.f28780g = fGToken.getPlayer_cfg().getX_auth();
        AppConst.FGConfig.f28781h = fGToken.getPlayer_cfg().getRefer();
        AppConst.FGConfig.m14673a(str);
        return fGToken.getToken();
    }

    /* renamed from: a */
    public static final void m13700a(FGLaunchFragment this$0, String token) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(token, "token");
        if (token.length() > 0) {
            this$0.m13698c(token);
        } else {
            this$0.m13704La();
        }
    }

    /* renamed from: a */
    public static final void m13699a(FGLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13704La();
    }

    /* renamed from: a */
    public static final FGToken m13702a(FGEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return (FGToken) ((FGDecryptResponse) it.deserialization(new FGTokenType())).getData();
    }
}
