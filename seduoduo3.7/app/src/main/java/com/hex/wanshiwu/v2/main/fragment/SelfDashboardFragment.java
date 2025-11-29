package com.hex.wanshiwu.v2.main.fragment;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.activity.AboutActivity;
import com.fanchen.imovie.util.SystemUtil;
import com.google.gson.JsonObject;
import com.hex.entity.Banner;
import com.hex.wanshiwu.base.BaseViewPagerAdapter;
import com.hex.wanshiwu.base.ContainerActivityWithNavbar;
import com.hex.wanshiwu.http.Result;
import com.hex.wanshiwu.http.RetrofitResultObserver;
import com.hex.wanshiwu.http.api.AppApi;
import com.hex.wanshiwu.http.api.BDHttpApi;
import com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.event.LoginSuccessEvent;
import com.hex.wanshiwu.v2.main.view.Menu;
import com.hex.wanshiwu.v2.main.view.VipStatusView;
import com.hex.wanshiwu.v2.recharge.RechargeActivity;
import com.hex.wanshiwu.v2.repository.AccountRepo;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.share.ShareActivity;
import com.hex.wanshiwu.v2.util.AccountUtil;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.util.GlideUtil;
import com.hex.wanshiwu.util.RouterUtil;
import com.jude.rollviewpager.RollPagerView;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: SelfDashboardFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.main.fragment.SelfDashboardFragment */
/* loaded from: classes2.dex */
public final class SelfDashboardFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f29255da = new Companion(null);

    /* renamed from: ea */
    public BaseViewPagerAdapter<Banner> f29256ea;
    @NotNull

    /* renamed from: fa */
    public final String f29257fa;
    @NotNull

    /* renamed from: ga */
    public final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> f29258ga = new BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object>() { // from class: com.hex.wanshiwu.v2.main.fragment.SelfDashboardFragment$listener$1
        @Override // com.jude.rollviewpager.OnItemClickListener
        /* renamed from: a */
        public void mo8697a(int i) {
        }

        @Override // com.hex.wanshiwu.base.BaseViewPagerAdapter.OnAutoViewPagerItemClickListener
        /* renamed from: a */
        public void mo9086a(int i, @NotNull Object o) {
            Intrinsics.m3923c(o, "o");
            Banner banner = (Banner) o;
            String url = banner.href;
            Intrinsics.m3926b(url, "url");
            int length = url.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = Intrinsics.m3936a(url.charAt(!z ? i2 : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i2++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            if (!Intrinsics.m3933a((Object) url.subSequence(i2, length + 1).toString(), (Object) "")) {
                if (banner.linktype == 2) {
                    SystemUtil.m31506a(SelfDashboardFragment.this.m38733e(), banner.href);
                } else {
                    RouterUtil.m14687a(SelfDashboardFragment.this.m38733e(), banner.href);
                }
            }
        }
    };

    /* compiled from: SelfDashboardFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.main.fragment.SelfDashboardFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final Fragment m14389a() {
            return new SelfDashboardFragment();
        }
    }

    public SelfDashboardFragment() {
        String simpleName = f29255da.getClass().getSimpleName();
        Intrinsics.m3926b(simpleName, "SelfDashboardFragment.javaClass.simpleName");
        this.f29257fa = simpleName;
    }

    @JvmStatic
    @NotNull
    /* renamed from: Na */
    public static final Fragment m14407Na() {
        return f29255da.m14389a();
    }

    /* renamed from: c */
    public static final void m14395c(final SelfDashboardFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        if (RouterUtil.f28741e != null) {
            FragmentActivity e = this$0.m38733e();
            RouterUtil.m14689a(e, Uri.parse(AppApi.f28663b + "/advert/msg?uid=" + RouterUtil.f28741e.userid));
            return;
        }
        new AlertDialog.Builder(this$0.m38733e(), R.style.AlertDialogCustom).setTitle("授权提醒").setMessage("请登录后留言！ ").setNegativeButton(17039379, new DialogInterface.OnClickListener() { // from class: c.c.a.g.b.a.r
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SelfDashboardFragment.m14400a(SelfDashboardFragment.this, dialogInterface, i);
            }
        }).show();
    }

    /* renamed from: d */
    public static final void m14394d(SelfDashboardFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().startActivity(new Intent(this$0.m38814Ca(), AboutActivity.class));
    }

    /* renamed from: e */
    public static final void m14393e(SelfDashboardFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        if (!AccountUtil.m8929a()) {
            ContainerActivityWithNavbar.startLoginFragment(this$0.m38810Ea());
        }
    }

    /* renamed from: f */
    public static final void m14392f(SelfDashboardFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        RechargeActivity.Companion companion = RechargeActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m9119a(Ca));
    }

    /* renamed from: g */
    public static final void m14391g(SelfDashboardFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        ContainerActivityWithNavbar.startLoginFragment(this$0.m38810Ea());
    }

    /* renamed from: h */
    public static final void m14390h(SelfDashboardFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        ContainerActivityWithNavbar.showTempAccountFragment(this$0.m38810Ea());
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_self_dashboard;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        View R = m38794R();
        View view = null;
        ((Menu) (R == null ? null : R.findViewById(C5413R.C5417id.selfChangePassword))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.b.a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SelfDashboardFragment.m14399a(SelfDashboardFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((Menu) (R2 == null ? null : R2.findViewById(C5413R.C5417id.selfMenuShare))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.b.a.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SelfDashboardFragment.m14396b(SelfDashboardFragment.this, view2);
            }
        });
        View R3 = m38794R();
        ((Menu) (R3 == null ? null : R3.findViewById(C5413R.C5417id.selfContactKeFu))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.b.a.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SelfDashboardFragment.m14395c(SelfDashboardFragment.this, view2);
            }
        });
        View R4 = m38794R();
        ((Menu) (R4 == null ? null : R4.findViewById(C5413R.C5417id.selfAbout))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.b.a.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SelfDashboardFragment.m14394d(SelfDashboardFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((TextView) (R5 == null ? null : R5.findViewById(C5413R.C5417id.uiSelfDashboardLoginState))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.b.a.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SelfDashboardFragment.m14393e(SelfDashboardFragment.this, view2);
            }
        });
        View R6 = m38794R();
        ((VipStatusView) (R6 == null ? null : R6.findViewById(C5413R.C5417id.vipStatusView))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.b.a.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SelfDashboardFragment.m14392f(SelfDashboardFragment.this, view2);
            }
        });
        View R7 = m38794R();
        ((TextView) (R7 == null ? null : R7.findViewById(C5413R.C5417id.change_login_account))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.b.a.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SelfDashboardFragment.m14391g(SelfDashboardFragment.this, view2);
            }
        });
        View R8 = m38794R();
        ((Menu) (R8 == null ? null : R8.findViewById(C5413R.C5417id.showTempAccount))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.b.a.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SelfDashboardFragment.m14390h(SelfDashboardFragment.this, view2);
            }
        });
        View R9 = m38794R();
        if (R9 != null) {
            view = R9.findViewById(C5413R.C5417id.change_login_account);
        }
        ((TextView) view).setVisibility(8);
        m14408Ma();
    }

    /* renamed from: La */
    public final void m14409La() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15405a("index", (Number) 1);
        BDHttpApi.m14813b(new RetrofitResultObserver<List<? extends Banner>>() { // from class: com.hex.wanshiwu.v2.main.fragment.SelfDashboardFragment$fetchBannerData$1
            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9090a(int i, @NotNull Result<List<? extends Banner>> result) {
                final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener onAutoViewPagerItemClickListener;
                BaseViewPagerAdapter baseViewPagerAdapter;
                Intrinsics.m3923c(result, "result");
                super.mo9090a(i, result);
                if (i == 200) {
                    final List<? extends Banner> list = result.f28655c;
                    SelfDashboardFragment selfDashboardFragment = SelfDashboardFragment.this;
                    final FragmentActivity e = selfDashboardFragment.m38733e();
                    onAutoViewPagerItemClickListener = SelfDashboardFragment.this.f29258ga;
                    final SelfDashboardFragment selfDashboardFragment2 = SelfDashboardFragment.this;
                    selfDashboardFragment.f29256ea = new ImageLoopViewPagerAdapter(list, e, onAutoViewPagerItemClickListener) { // from class: com.hex.wanshiwu.v2.main.fragment.SelfDashboardFragment$fetchBannerData$1$onResultCode$1

                        /* renamed from: g */
                        public final /* synthetic */ List<Banner> f29259g;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(e, list, onAutoViewPagerItemClickListener);
                            this.f29259g = list;
                        }

                        @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
                        /* renamed from: a */
                        public void mo9085a(@NotNull ImageView view, int i2, @NotNull Banner o) {
                            Intrinsics.m3923c(view, "view");
                            Intrinsics.m3923c(o, "o");
                            String str = o.icon;
                            Intrinsics.m3926b(str, "o as Banner).icon");
                            if (StringsKt__StringsKt.m3696a((CharSequence) str, (CharSequence) "http", false, 2, (Object) null)) {
                                FragmentActivity e2 = SelfDashboardFragment.this.m38733e();
                                Intrinsics.m3934a(e2);
                                GlideUtil.m14703a(e2, view, o.icon);
                                return;
                            }
                            FragmentActivity e3 = SelfDashboardFragment.this.m38733e();
                            Intrinsics.m3934a(e3);
                            GlideUtil.m14703a(e3, view, Intrinsics.m3930a(AppApi.f28663b, (Object) o.icon));
                        }
                    };
                    baseViewPagerAdapter = SelfDashboardFragment.this.f29256ea;
                    View view = null;
                    if (baseViewPagerAdapter != null) {
                        View R = SelfDashboardFragment.this.m38794R();
                        if (R != null) {
                            view = R.findViewById(C5413R.C5417id.adContainer);
                        }
                        baseViewPagerAdapter.m14968a((RollPagerView) view);
                        return;
                    }
                    Intrinsics.m3918f("adAdapter");
                    throw null;
                }
            }
        }, jsonObject);
    }

    /* renamed from: Ma */
    public final void m14408Ma() {
        m14409La();
    }

    /* renamed from: Oa */
    public final void m14406Oa() {
        String str;
        if (AccountUtil.m8929a()) {
            str = AccountRepo.m9074b().m9072c().accountName;
            Intrinsics.m3926b(str, "getInstance().readAccount().accountName");
        } else {
            str = "登录";
        }
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.uiSelfDashboardLoginState))).setText(str);
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.change_login_account);
        }
        ((TextView) view).setVisibility(AccountUtil.m8929a() ? 0 : 8);
    }

    /* renamed from: Pa */
    public final void m14405Pa() {
        String str;
        boolean z;
        Pair<Boolean, String> a = AccountRepo.m9074b().m9078a();
        if (a == null) {
            z = false;
            str = "查询失败,请检查网络";
        } else {
            Object first = a.first;
            Intrinsics.m3926b(first, "first");
            z = ((Boolean) first).booleanValue();
            str = Intrinsics.m3930a(ResUtil.m8908c(R.string.expired_time_prefix), a.second);
        }
        View R = m38794R();
        ((VipStatusView) (R == null ? null : R.findViewById(C5413R.C5417id.vipStatusView))).m14380a(z, str);
    }

    /* renamed from: Qa */
    public final void m14404Qa() {
        if (RouterUtil.f28739c != null) {
            View R = m38794R();
            ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.contactInfo))).setText(RouterUtil.f28739c.AgentContact);
        }
    }

    /* renamed from: Ra */
    public final void m14403Ra() {
        View view = null;
        if (AccountUtil.m8929a()) {
            View R = m38794R();
            ((Menu) (R == null ? null : R.findViewById(C5413R.C5417id.selfChangePassword))).setVisibility(0);
            View R2 = m38794R();
            ((Menu) (R2 == null ? null : R2.findViewById(C5413R.C5417id.selfChangePassword))).setTitle("修改密码");
            Log.d(this.f29257fa, SPRepo.m9034S().m9055G());
            String G = SPRepo.m9034S().m9055G();
            Intrinsics.m3926b(G, "getInstance().fetchTempPW()");
            if (G.length() > 0) {
                View R3 = m38794R();
                if (R3 != null) {
                    view = R3.findViewById(C5413R.C5417id.showTempAccount);
                }
                ((Menu) view).setVisibility(0);
                return;
            }
            View R4 = m38794R();
            if (R4 != null) {
                view = R4.findViewById(C5413R.C5417id.showTempAccount);
            }
            ((Menu) view).setVisibility(8);
            return;
        }
        View R5 = m38794R();
        ((Menu) (R5 == null ? null : R5.findViewById(C5413R.C5417id.selfChangePassword))).setVisibility(8);
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.showTempAccount);
        }
        ((Menu) view).setVisibility(8);
    }

    /* renamed from: Sa */
    public final void m14402Sa() {
        m14406Oa();
        m14405Pa();
        m14403Ra();
        m14404Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: la */
    public void mo9833la() {
        EventBus.m420a().m404c(this);
        super.mo9833la();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        super.mo360oa();
        m14402Sa();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRefreshSelfInfoEvent(@NotNull LoginSuccessEvent event) {
        Intrinsics.m3923c(event, "event");
        m14402Sa();
    }

    /* renamed from: b */
    public static final void m14396b(SelfDashboardFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        ShareActivity.Companion companion = ShareActivity.Companion;
        Context Ea = this$0.m38810Ea();
        Intrinsics.m3926b(Ea, "requireContext()");
        this$0.m38757b(companion.m8969a(Ea));
    }

    /* renamed from: a */
    public static final void m14399a(SelfDashboardFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        if (AccountUtil.m8929a()) {
            ContainerActivityWithNavbar.startSetPwdFragment(this$0.m38810Ea());
        }
    }

    /* renamed from: a */
    public static final void m14400a(SelfDashboardFragment this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        ContainerActivityWithNavbar.startLoginFragment(this$0.m38733e());
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        EventBus.m420a().m407b(this);
    }
}
