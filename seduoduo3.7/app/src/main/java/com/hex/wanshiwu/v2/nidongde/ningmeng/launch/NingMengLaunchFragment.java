package com.hex.wanshiwu.v2.nidongde.ningmeng.launch;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengApi;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMAutoRegisterModel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NMAutoRegisterResponse;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.hex.wanshiwu.v2.nidongde.ningmeng.main.NingMengMainActivity;
import com.hex.wanshiwu.v2.nidongde.ningmeng.util.NMPhoneSigin;
import com.hex.wanshiwu.v2.nidongde.ningmeng.util.NMUtil;
import com.hex.wanshiwu.v2.nidongde.ningmeng.util.NingMengEncryptUtil;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsJVM;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: NingMengLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.launch.NingMengLaunchFragment */
/* loaded from: classes2.dex */
public final class NingMengLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f31066da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f31067ea;

    /* compiled from: NingMengLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.launch.NingMengLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final NingMengLaunchFragment m11780a() {
            return new NingMengLaunchFragment();
        }
    }

    public NingMengLaunchFragment() {
        String simpleName = NingMengLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "NingMengLaunchFragment::class.java.simpleName");
        this.f31067ea = simpleName;
    }

    /* renamed from: a */
    public static final void m11783a(NingMengLaunchFragment this$0, NMResponse nMResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        if (((NMAutoRegisterResponse) nMResponse.getData()).getToken().length() > 0) {
            this$0.m11781c(((NMAutoRegisterResponse) nMResponse.getData()).getToken());
        } else {
            this$0.m11785La();
        }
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
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.nm_launch);
        if (NingMengApi.f31044a.m11818a() == null) {
            m11785La();
            return;
        }
        String a = StringsJVM.m3707a(m11784Ma(), ":", "-", false, 4, (Object) null);
        AppConst.NingMengConfig.f28882e = a;
        String mac = NMUtil.m11717a(NingMengEncryptUtil.m11713a(Intrinsics.m3930a("#android-", (Object) a)));
        CompositeDisposable compositeDisposable = this.f29027ca;
        NingMengApi a2 = NingMengApi.f31044a.m11818a();
        Intrinsics.m3934a(a2);
        Intrinsics.m3926b(mac, "mac");
        compositeDisposable.mo5602b(a2.m11825a(new NMAutoRegisterModel(0, mac, 1, null)).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.v.b.b
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                NingMengLaunchFragment.m11783a(NingMengLaunchFragment.this, (NMResponse) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.v.b.a
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                NingMengLaunchFragment.m11782a(NingMengLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: La */
    public final void m11785La() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Ma */
    public final String m11784Ma() {
        String DEVICE_ID = AppConst.NingMengConfig.f28882e;
        Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
        boolean z = true;
        if (DEVICE_ID.length() == 0) {
            SPRepo.m9034S().m9065B();
            if ("".length() <= 0) {
                z = false;
            }
            if (z) {
                return "";
            }
        }
        String a = NMPhoneSigin.m11721a();
        Intrinsics.m3926b(a, "getUniqueIdentifierNumber()");
        SPRepo.m9034S().m8970z(a);
        return a;
    }

    /* renamed from: c */
    public final void m11781c(String str) {
        AppConst.NingMengConfig.f28879b = str;
        NingMengMainActivity.Companion companion = NingMengMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m11778a(Ca));
        m38814Ca().finish();
    }

    /* renamed from: a */
    public static final void m11782a(NingMengLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11785La();
    }
}
