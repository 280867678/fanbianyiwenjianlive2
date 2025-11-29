package com.hex.wanshiwu.v2.nidongde.p357hg.launch;

import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.HGApi;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGResponse;
import com.hex.wanshiwu.v2.nidongde.p357hg.main.HGMainActivity;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGRequestType;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGUtil;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HGLaunchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.launch.HGLaunchFragment */
/* loaded from: classes2.dex */
public final class HGLaunchFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f29876da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f29877ea;

    /* compiled from: HGLaunchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hg.launch.HGLaunchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HGLaunchFragment m13523a() {
            return new HGLaunchFragment();
        }
    }

    public HGLaunchFragment() {
        String simpleName = HGLaunchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "HGLaunchFragment::class.java.simpleName");
        this.f29877ea = simpleName;
    }

    /* renamed from: a */
    public static final void m13525a(HGLaunchFragment this$0, HGResponse hGResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        if (!((Collection) hGResponse.getData()).isEmpty()) {
            HGMainActivity.Companion companion = HGMainActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m13522a(Ca, new ArrayList<>((Collection) hGResponse.getData())));
            this$0.m38814Ca().finish();
            return;
        }
        this$0.m13526La();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_hg_launch;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        HGApi a = HGApi.f29856a.m13543a();
        if (a != null) {
            HGRequestType hGRequestType = HGRequestType.HG_GET;
            TreeMap params = new TreeMap();
            HGUtil.m13463a(hGRequestType, "/home/defaultchannels", params);
            CompositeDisposable compositeDisposable = this.f29027ca;
            Intrinsics.m3926b(params, "params");
            compositeDisposable.mo5602b(a.m13544a(params).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.i.b.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HGLaunchFragment.m13525a(HGLaunchFragment.this, (HGResponse) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.i.b.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HGLaunchFragment.m13524a(HGLaunchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: La */
    public final void m13526La() {
        ToastUtil.m8893a("获取配置失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: a */
    public static final void m13524a(HGLaunchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13526La();
    }
}
