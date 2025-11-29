package com.hex.wanshiwu.v2.nidongde.youshou.launch;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi;
import com.hex.wanshiwu.v2.nidongde.youshou.main.YouShouMainActivity;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouDeviceIDUtil;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.RandomStringGenerator;
import com.hex.wanshiwu.v2.util.ToastUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: YouShouLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.launch.YouShouLaunchFragment */
/* loaded from: classes2.dex */
public final class YouShouLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f32090da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f32091ea;

    /* renamed from: fa */
    public int f32092fa = Platform.YouShou.f31561ua;

    /* compiled from: YouShouLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.launch.YouShouLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YouShouLaunchFragment m9505a(int i) {
            YouShouLaunchFragment youShouLaunchFragment = new YouShouLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            youShouLaunchFragment.m38703m(bundle);
            return youShouLaunchFragment;
        }
    }

    public YouShouLaunchFragment() {
        String simpleName = YouShouLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "YouShouLaunchFragment::class.java.simpleName");
        this.f32091ea = simpleName;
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
        if (YouShouApi.f32072a.m9531a() == null) {
            m9509La();
        } else {
            m9507Na();
        }
    }

    /* renamed from: La */
    public final void m9509La() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Ma */
    public final void m9508Ma() {
        this.f32092fa = m38812Da().getInt("key_activity_param_platform");
    }

    /* renamed from: Na */
    public final void m9507Na() {
        String Oa = m9506Oa();
        AppConst.YouShouConfig.f28995f = RandomStringGenerator.m8916a(16);
        AppConst.YouShouConfig.f28992c = Oa;
        YouShouMainActivity.Companion companion = YouShouMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m9504a(Ca));
        m38814Ca().finish();
    }

    /* renamed from: Oa */
    public final String m9506Oa() {
        String deviceId = SPRepo.m9034S().m9036Q();
        Intrinsics.m3926b(deviceId, "deviceId");
        if (deviceId.length() == 0) {
            deviceId = YouShouDeviceIDUtil.m9450b(m38810Ea());
            SPRepo.m9034S().m9040N(deviceId);
        }
        Intrinsics.m3926b(deviceId, "deviceId");
        return deviceId;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.m3923c(view, "view");
        super.mo9235a(view, bundle);
        View R = m38794R();
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.wqsq_launch);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m9508Ma();
    }
}
