package com.hex.wanshiwu.v2.nidongde.lailiao.launch;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.LaiLiaoApi;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoLoginResponse;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoResponse;
import com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPActivity;
import com.hex.wanshiwu.v2.nidongde.lailiao.util.LaiLiaoHeaderEncryptUtil;
import com.hex.wanshiwu.v2.nidongde.lailiao.util.LaiLiaoLoginKeyEncryptUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.RandomStringGenerator;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p246n.p247a.C2049b;
import us.ljj.vip01.C5413R;

/* compiled from: LaiLiaoLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.launch.LaiLiaoLaunchFragment */
/* loaded from: classes2.dex */
public final class LaiLiaoLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f30365da = new Companion(null);

    /* renamed from: ea */
    public int f30366ea = Platform.LAI_LIAO.f31561ua;

    /* compiled from: LaiLiaoLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.launch.LaiLiaoLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LaiLiaoLaunchFragment m12752a(int i) {
            LaiLiaoLaunchFragment laiLiaoLaunchFragment = new LaiLiaoLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            laiLiaoLaunchFragment.m38703m(bundle);
            return laiLiaoLaunchFragment;
        }
    }

    /* renamed from: a */
    public static final Unit m12755a(LaiLiaoResponse it) {
        Intrinsics.m3923c(it, "it");
        AppConst.LaiLiaoConfig.f28828d = ((LaiLiaoLoginResponse) it.getData().getInfo().get(0)).getToken();
        AppConst.LaiLiaoConfig.f28827c = ((LaiLiaoLoginResponse) it.getData().getInfo().get(0)).getId();
        return Unit.f40224a;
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
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.lai_liao_launch);
        m12761La();
    }

    /* renamed from: La */
    public final void m12761La() {
        m12758Oa();
        m12760Ma();
    }

    /* renamed from: Ma */
    public final void m12760Ma() {
        LaiLiaoApi a = LaiLiaoApi.f30356a.m12770a();
        if (a != null) {
            String key = LaiLiaoLoginKeyEncryptUtil.m12670a(AppConst.LaiLiaoConfig.f28826b);
            AppConst.LaiLiaoConfig.f28830f = LaiLiaoHeaderEncryptUtil.m12673a();
            CompositeDisposable compositeDisposable = this.f29027ca;
            String DEVICE_ID = AppConst.LaiLiaoConfig.f28826b;
            Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
            Intrinsics.m3926b(key, "key");
            compositeDisposable.mo5602b(LaiLiaoApi.DefaultImpls.m12764a(a, (String) null, (String) null, DEVICE_ID, (String) null, key, 11, (Object) null).m5665a(C2049b.f8125a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.n.a.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LaiLiaoLaunchFragment.m12753a(LaiLiaoLaunchFragment.this, (Unit) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.n.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LaiLiaoLaunchFragment.m12754a(LaiLiaoLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Na */
    public final void m12759Na() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Oa */
    public final void m12758Oa() {
        String deviceID = SPRepo.m9034S().m8983t();
        Intrinsics.m3926b(deviceID, "deviceID");
        if (deviceID.length() == 0) {
            deviceID = RandomStringGenerator.m8916a(16);
            SPRepo.m9034S().m8988q(deviceID);
        }
        AppConst.LaiLiaoConfig.f28826b = deviceID;
    }

    /* renamed from: Pa */
    public final void m12757Pa() {
        this.f30366ea = m38812Da().getInt("key_activity_param_1");
    }

    /* renamed from: Qa */
    public final void m12756Qa() {
        Intent a;
        LaiLiaoDSPActivity.Companion companion = LaiLiaoDSPActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        a = companion.m12750a(Ca, this.f30366ea, (r16 & 4) != 0 ? -1 : 0, (r16 & 8) != 0 ? "" : null, (r16 & 16) != 0 ? "" : null, (r16 & 32) != 0 ? -1 : 0);
        m38757b(a);
        m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m12757Pa();
    }

    /* renamed from: a */
    public static final void m12753a(LaiLiaoLaunchFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12756Qa();
    }

    /* renamed from: a */
    public static final void m12754a(LaiLiaoLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m12759Na();
    }
}
