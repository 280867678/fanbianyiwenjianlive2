package com.hex.wanshiwu.v2.nidongde.wqsq.launch;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQApi;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import com.hex.wanshiwu.v2.nidongde.wqsq.main.WQSQMainActivity;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p114I.p116b.C1260c;
import us.ljj.vip01.C5413R;

/* compiled from: WQSQLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.launch.WQSQLaunchFragment */
/* loaded from: classes2.dex */
public final class WQSQLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f31661da = new Companion(null);

    /* renamed from: ea */
    public int f31662ea = Platform.WQSQ.f31561ua;

    /* compiled from: WQSQLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.launch.WQSQLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final WQSQLaunchFragment m10523a(int i) {
            WQSQLaunchFragment wQSQLaunchFragment = new WQSQLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            wQSQLaunchFragment.m38703m(bundle);
            return wQSQLaunchFragment;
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
        if (WQSQApi.f31645a.m10544a() == null) {
            m10529Ma();
        } else {
            m10530La();
        }
    }

    /* renamed from: La */
    public final void m10530La() {
        if (WQSQApi.f31645a.m10544a() == null) {
            m10529Ma();
            return;
        }
        CompositeDisposable compositeDisposable = this.f29027ca;
        WQSQApi a = WQSQApi.f31645a.m10544a();
        Intrinsics.m3934a(a);
        compositeDisposable.mo5602b(a.m10546c().m5665a(C1260c.f7252a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.I.b.a
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                WQSQLaunchFragment.m10525a(WQSQLaunchFragment.this, (List) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.I.b.b
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                WQSQLaunchFragment.m10526a(WQSQLaunchFragment.this, (Throwable) obj);
            }
        }));
    }

    /* renamed from: Ma */
    public final void m10529Ma() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Na */
    public final void m10528Na() {
        this.f31662ea = m38812Da().getInt("key_activity_param_platform");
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
        m10528Na();
    }

    /* renamed from: a */
    public static final List m10527a(WQSQResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m10525a(WQSQLaunchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m10524a(it);
    }

    /* renamed from: a */
    public static final void m10526a(WQSQLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10529Ma();
    }

    /* renamed from: a */
    public final void m10524a(List<WQSQNavInfo> list) {
        WQSQMainActivity.Companion companion = WQSQMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m10522a(Ca, list));
        m38814Ca().finish();
    }
}
