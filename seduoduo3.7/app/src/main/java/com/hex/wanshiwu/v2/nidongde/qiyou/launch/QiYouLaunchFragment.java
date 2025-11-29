package com.hex.wanshiwu.v2.nidongde.qiyou.launch;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouApi;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouNavInfo;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouSystemConfig;
import com.hex.wanshiwu.v2.nidongde.qiyou.main.QiYouMainActivity;
import com.hex.wanshiwu.v2.nidongde.qiyou.util.QiYouHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p295x.p296a.C2371c;
import us.ljj.vip01.C5413R;

/* compiled from: QiYouLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.launch.QiYouLaunchFragment */
/* loaded from: classes2.dex */
public final class QiYouLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f31140da = new Companion(null);

    /* renamed from: ea */
    public int f31141ea = Platform.QiYou.f31561ua;

    /* compiled from: QiYouLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.launch.QiYouLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final QiYouLaunchFragment m11591a(int i) {
            QiYouLaunchFragment qiYouLaunchFragment = new QiYouLaunchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            qiYouLaunchFragment.m38703m(bundle);
            return qiYouLaunchFragment;
        }
    }

    /* renamed from: a */
    public static final List m11595a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((QiYouSystemConfig) it.getData()).getNav_list();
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
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root))).setBackgroundResource(R.drawable.qi_you_lunch);
        m11597Na();
        m11599La();
    }

    /* renamed from: La */
    public final void m11599La() {
        QiYouApi a = QiYouApi.f31126a.m11604a();
        if (a != null) {
            QiYouRequest a2 = QiYouHandler.f31159a.m11522a();
            this.f29027ca.mo5602b(a.m11605c(a2.getTimestamp(), a2.getData(), a2.getSign()).m5665a(C2371c.f8482a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.x.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiYouLaunchFragment.m11593a(QiYouLaunchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.x.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiYouLaunchFragment.m11594a(QiYouLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Ma */
    public final void m11598Ma() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Na */
    public final void m11597Na() {
        AppConst.QiYouConfig.f28889c = "924b2c7d229ca0cbfd34ecf7b8a2ff5b";
    }

    /* renamed from: Oa */
    public final void m11596Oa() {
        this.f31141ea = m38812Da().getInt("key_activity_param_1");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m11596Oa();
    }

    /* renamed from: a */
    public static final void m11593a(QiYouLaunchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m11592a(it);
    }

    /* renamed from: a */
    public static final void m11594a(QiYouLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        th.printStackTrace();
        this$0.m11598Ma();
    }

    /* renamed from: a */
    public final void m11592a(List<QiYouNavInfo> list) {
        QiYouMainActivity.Companion companion = QiYouMainActivity.Companion;
        FragmentActivity Ca = m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        m38757b(companion.m11590a(Ca, list));
        m38814Ca().finish();
    }
}
