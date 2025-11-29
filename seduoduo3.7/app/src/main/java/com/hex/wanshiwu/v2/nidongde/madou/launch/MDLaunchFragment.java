package com.hex.wanshiwu.v2.nidongde.madou.launch;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.madou.api.MDApi;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.request.MDCommonRequest;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.request.MDLoginRequest;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDConfig;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDConfigType;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDLoginResponse;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDNavInfo;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDNavInfoResponse;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDResponse;
import com.hex.wanshiwu.v2.nidongde.madou.main.MDMainActivity;
import com.hex.wanshiwu.v2.nidongde.madou.util.MDDeviceUtil;
import com.hex.wanshiwu.v2.nidongde.madou.util.MDHandler;
import com.hex.wanshiwu.v2.nidongde.madou.util.MaDouUtil;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.util.ExtentionFunc;
import com.hex.wanshiwu.util.GsonUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p266r.p268b.C2200b;
import p013c.p059c.p060a.p072g.p077c.p266r.p268b.C2202d;
import us.ljj.vip01.C5413R;

/* compiled from: MDLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.launch.MDLaunchFragment */
/* loaded from: classes2.dex */
public final class MDLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f30802da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final List<MDNavInfo> f30803ea = new ArrayList();

    /* renamed from: fa */
    public final OkHttpClient f30804fa = new OkHttpClient.Builder().m3182b(5, TimeUnit.SECONDS).m3181c(5, TimeUnit.SECONDS).m3180d(5, TimeUnit.SECONDS).m3183a(true).m3188a();

    /* compiled from: MDLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.madou.launch.MDLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MDLaunchFragment m12180a() {
            return new MDLaunchFragment();
        }
    }

    /* renamed from: a */
    public static final Unit m12188a(MDLaunchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        MDConfig Ra = this$0.m12190Ra();
        AppConst.MDConfig.f28842c = Ra.getApi();
        AppConst.MDConfig.f28843d = Ra.getImage();
        AppConst.MDConfig.f28841b = Ra.getKey();
        AppConst.MDConfig.f28849j = Ra.getVideo();
        MDApi.Companion companion = MDApi.f30786a;
        String API_URL = AppConst.MDConfig.f28842c;
        Intrinsics.m3926b(API_URL, "API_URL");
        companion.m12211a(API_URL);
        return Unit.f40224a;
    }

    /* renamed from: b */
    public static final void m12182b(MDLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12194Na();
    }

    /* renamed from: c */
    public static final void m12181c(MDLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m12193Oa();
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
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.md_launch);
        m12195Ma();
    }

    /* renamed from: La */
    public final void m12196La() {
        String Pa = m12192Pa();
        MDApi a = MDApi.f30786a.m12212a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m12217a(MDHandler.f30900a.m12090b(), ExtentionFunc.m14710a(new MDLoginRequest(null, Pa, 1, null))).m5665a(C2202d.f8296a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.r.b.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MDLaunchFragment.m12185a(MDLaunchFragment.this, (Unit) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.r.b.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MDLaunchFragment.m12187a(MDLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Ma */
    public final void m12195Ma() {
        this.f29027ca.mo5602b(Single.m5658b(new Callable() { // from class: c.c.a.g.c.r.b.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return MDLaunchFragment.m12188a(MDLaunchFragment.this);
            }
        }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.r.b.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                MDLaunchFragment.m12182b(MDLaunchFragment.this, (Unit) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.r.b.e
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                MDLaunchFragment.m12183b(MDLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: Na */
    public final void m12194Na() {
        MDApi a = MDApi.f30786a.m12212a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m12214d(MDHandler.f30900a.m12089c(), ExtentionFunc.m14710a(new MDCommonRequest(null, null, null, null, 15, null))).m5665a(C2200b.f8294a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.r.b.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MDLaunchFragment.m12186a(MDLaunchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.r.b.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MDLaunchFragment.m12181c(MDLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m12193Oa() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Pa */
    public final String m12192Pa() {
        String deviceID = SPRepo.m9034S().m8981u();
        Intrinsics.m3926b(deviceID, "deviceID");
        if (deviceID.length() == 0) {
            deviceID = MDDeviceUtil.m12094a();
        }
        Intrinsics.m3926b(deviceID, "deviceID");
        return deviceID;
    }

    /* renamed from: Qa */
    public final void m12191Qa() {
        MDMainActivity.Companion companion = MDMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m12179a(Ca, this.f30803ea));
        m38814Ca().finish();
    }

    /* renamed from: Ra */
    public final MDConfig m12190Ra() {
        Response execute = this.f30804fa.mo3211a(new Request.Builder().m3147b(AppConst.MDConfig.f28840a).m3155a()).execute();
        ResponseBody a = execute.m3134a();
        Intrinsics.m3934a(a);
        String a2 = MaDouUtil.m12086a(a.m3096h());
        execute.close();
        return (MDConfig) ((MDResponse) GsonUtil.m14694a(a2, new MDConfigType().getType())).getData();
    }

    /* renamed from: b */
    public static final void m12183b(MDLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m12193Oa();
    }

    /* renamed from: b */
    public static final List m12184b(MDResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((MDNavInfoResponse) it.getData()).getNav();
    }

    /* renamed from: a */
    public static final void m12186a(MDLaunchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.f30803ea.clear();
        List<MDNavInfo> list = this$0.f30803ea;
        Intrinsics.m3926b(it, "it");
        list.addAll(it);
        this$0.m12196La();
    }

    /* renamed from: a */
    public static final Unit m12189a(MDResponse it) {
        Intrinsics.m3923c(it, "it");
        SPRepo.m9034S().m8986r(((MDLoginResponse) it.getData()).getDeviceid());
        AppConst.MDConfig.f28847h = Integer.valueOf(((MDLoginResponse) it.getData()).getUser_id());
        AppConst.MDConfig.f28844e = Integer.valueOf(((MDLoginResponse) it.getData()).getUser_id());
        AppConst.MDConfig.f28848i = ((MDLoginResponse) it.getData()).getDeviceid();
        AppConst.MDConfig.f28846g = Integer.valueOf(((MDLoginResponse) it.getData()).getToken());
        return Unit.f40224a;
    }

    /* renamed from: a */
    public static final void m12185a(MDLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12191Qa();
    }

    /* renamed from: a */
    public static final void m12187a(MDLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m12193Oa();
    }
}
