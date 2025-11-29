package com.hex.wanshiwu.v2.nidongde.riye.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeResponse;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeUserInfo;
import com.hex.wanshiwu.v2.nidongde.riye.event.RiYeUserExpiredEvent;
import com.hex.wanshiwu.v2.nidongde.riye.util.RiYeDeviceUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p300y.p303c.C2423c;
import p013c.p059c.p060a.p072g.p077c.p300y.p303c.C2424d;

/* compiled from: RiYeMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.main.RiYeMainActivity */
/* loaded from: classes2.dex */
public final class RiYeMainActivity extends SingleFragmentActivity<RiYeMainFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public CompositeDisposable f31191t = new CompositeDisposable();

    /* compiled from: RiYeMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.riye.main.RiYeMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11456a(@NotNull Activity activity) {
            Intrinsics.m3923c(activity, "activity");
            return new Intent(activity, RiYeMainActivity.class);
        }
    }

    /* renamed from: a */
    public static final RiYeUserInfo m11459a(RiYeResponse it) {
        Intrinsics.m3923c(it, "it");
        return (RiYeUserInfo) it.getData();
    }

    /* renamed from: a */
    public static final void m11457a(Throwable th) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.you_shou_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        EventBus.m420a().m407b(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.m420a().m404c(this);
        this.f31191t.mo124a();
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRiYeUserExpireEvent(@NotNull RiYeUserExpiredEvent event) {
        Intrinsics.m3923c(event, "event");
        final String deviceId = RiYeDeviceUtil.m11404a();
        AppConst.RiYeConfig.f28901c = deviceId;
        RiYeApi a = RiYeApi.f31168a.m11492a();
        if (a != null) {
            CompositeDisposable compositeDisposable = this.f31191t;
            Intrinsics.m3926b(deviceId, "deviceId");
            compositeDisposable.mo5602b(a.m11496a(deviceId).m5665a(C2423c.f8541a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.y.c.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    RiYeMainActivity.m11458a(deviceId, (RiYeUserInfo) obj);
                }
            }, C2424d.f8542a));
        }
    }

    /* renamed from: a */
    public static final void m11458a(String str, RiYeUserInfo riYeUserInfo) {
        if (riYeUserInfo.getUser_id() != null && riYeUserInfo.getToken() != null) {
            AppConst.RiYeConfig.f28901c = str;
            AppConst.RiYeConfig.f28902d = riYeUserInfo.getUser_id();
            AppConst.RiYeConfig.f28903e = riYeUserInfo.getToken();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public RiYeMainFragment createFragment() {
        return RiYeMainFragment.f31192ea.m11446a();
    }
}
