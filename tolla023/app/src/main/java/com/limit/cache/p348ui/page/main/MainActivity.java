package com.limit.cache.p348ui.page.main;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.C0464b;
import androidx.fragment.app.AbstractC0579r;
import androidx.fragment.app.Fragment;
import com.arialyy.aria.core.Aria;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.widget.DrawableRadioButton;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.MineNoticeMsgUnReadNumberEvent;
import com.limit.cache.bean.ObGameToken;
import com.limit.cache.bean.SubmitUserTimeEvent;
import com.limit.cache.bean.SystemPlacard;
import com.limit.cache.dialog.DialogC5549g0;
import com.limit.cache.dialog.UpdateDialog;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.p344j.C5603h;
import com.limit.cache.p345g.C5619h;
import com.limit.cache.p346h.C5648a0;
import com.limit.cache.p346h.C5679r;
import com.limit.cache.p347i.AbstractC5694d;
import com.limit.cache.p348ui.fragment.HomeFragment;
import com.limit.cache.p348ui.fragment.MineFragment;
import com.limit.cache.p348ui.fragment.found.FoundFragment;
import com.limit.cache.p348ui.fragment.web.AppWebFragment;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.C6565c;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.C7487r;
import p426f.p429c0.C7464p;
import p426f.p440x.p441b.AbstractC7582p;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.MainActivity */
/* loaded from: classes.dex */
public final class MainActivity extends BaseActivity implements AbstractC5694d, View.OnClickListener {

    /* renamed from: u */
    public static final C6065a f24415u = new C6065a(null);

    /* renamed from: A */
    private UpdateDialog f24416A;

    /* renamed from: B */
    private AppWebFragment f24417B;

    /* renamed from: C */
    private MineFragment f24418C;

    /* renamed from: D */
    private int f24419D;

    /* renamed from: G */
    private long f24420G;

    /* renamed from: H */
    private BroadcastReceiver f24421H;

    /* renamed from: v */
    private DialogC5549g0 f24422v;

    /* renamed from: w */
    private C5619h f24423w;

    /* renamed from: x */
    private Fragment f24424x;

    /* renamed from: y */
    private HomeFragment f24425y;

    /* renamed from: z */
    private FoundFragment f24426z;

    /* renamed from: com.limit.cache.ui.page.main.MainActivity$a */
    /* loaded from: classes.dex */
    public static final class C6065a {
        private C6065a() {
        }

        public /* synthetic */ C6065a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MainActivity$b */
    /* loaded from: classes.dex */
    static final class C6066b extends AbstractC7605m implements AbstractC7582p<ObGameToken, Integer, C7487r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6066b() {
            super(2);
            MainActivity.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7582p
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C7487r mo1999c(ObGameToken obGameToken, Integer num) {
            m6547d(obGameToken, num.intValue());
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6547d(ObGameToken obGameToken, int i) {
            MainActivity.this.m6557W0(obGameToken, i);
        }
    }

    /* renamed from: R0 */
    private final void m6562R0(int i) {
        C5160h m9343Q;
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.llMain);
        if (i != 1) {
            linearLayout.setBackgroundColor(C0464b.m25682b(this, R.color.white));
            FrameLayout frameLayout = (FrameLayout) findViewById(R$id.fl_content);
            C7603l.m1982c(frameLayout);
            frameLayout.setBackgroundColor(C0464b.m25682b(this, R.color.white));
            View findViewById = findViewById(R$id.main_divider);
            C7603l.m1982c(findViewById);
            findViewById.setVisibility(0);
            m9343Q = C5160h.m9301q0(this).m9315j0(true).m9356D(EnumC5152b.FLAG_SHOW_BAR).m9345O(R.color.white).m9343Q(true);
        } else {
            linearLayout.setBackgroundColor(C0464b.m25682b(this, R.color.black));
            FrameLayout frameLayout2 = (FrameLayout) findViewById(R$id.fl_content);
            C7603l.m1982c(frameLayout2);
            frameLayout2.setBackgroundColor(C0464b.m25682b(this, R.color.black));
            View findViewById2 = findViewById(R$id.main_divider);
            C7603l.m1982c(findViewById2);
            findViewById2.setVisibility(8);
            m9343Q = C5160h.m9301q0(this).m9315j0(true).m9345O(R.color.black).m9343Q(false);
        }
        m9343Q.m9355E();
        if (i == 0 || !C6565c.m5147r().isPlaying()) {
            return;
        }
        C6565c.m5145t();
    }

    /* renamed from: S0 */
    private final void m6561S0() {
        ((DrawableRadioButton) findViewById(R$id.rbHome)).setChecked(false);
        ((DrawableRadioButton) findViewById(R$id.rbGame)).setChecked(false);
        ((DrawableRadioButton) findViewById(R$id.rbFound)).setChecked(false);
        ((DrawableRadioButton) findViewById(R$id.rbMine)).setChecked(false);
    }

    /* renamed from: T0 */
    private final Fragment m6560T0() {
        int i = this.f24419D;
        if (i != 0) {
            if (i == 1) {
                return this.f24417B;
            }
            if (i == 2) {
                return this.f24426z;
            }
            if (i == 3) {
                return this.f24418C;
            }
        }
        return this.f24425y;
    }

    /* renamed from: U0 */
    private final DrawableRadioButton m6559U0(int i) {
        DrawableRadioButton drawableRadioButton;
        String str = "rbHome";
        if (i != 0) {
            if (i == 1) {
                drawableRadioButton = (DrawableRadioButton) findViewById(R$id.rbGame);
                str = "rbGame";
            } else if (i == 2) {
                drawableRadioButton = (DrawableRadioButton) findViewById(R$id.rbFound);
                str = "rbFound";
            } else if (i == 3) {
                drawableRadioButton = (DrawableRadioButton) findViewById(R$id.rbMine);
                str = "rbMine";
            }
            C7603l.m1981d(drawableRadioButton, str);
            return drawableRadioButton;
        }
        drawableRadioButton = (DrawableRadioButton) findViewById(R$id.rbHome);
        C7603l.m1981d(drawableRadioButton, str);
        return drawableRadioButton;
    }

    /* renamed from: W0 */
    public final void m6557W0(ObGameToken obGameToken, int i) {
        boolean m2271m;
        if (i != 0) {
            m6559U0(this.f24419D).setChecked(true);
            return;
        }
        String str = null;
        m2271m = C7464p.m2271m(SdkVersion.MINI_VERSION, obGameToken == null ? null : obGameToken.getLink_type(), true);
        if (m2271m) {
            C5477j.m8294s(this, obGameToken == null ? null : obGameToken.getUrl());
            m6559U0(this.f24419D).setChecked(true);
        } else {
            AppWebFragment appWebFragment = new AppWebFragment(obGameToken == null ? null : obGameToken.getUrl(), true, true);
            this.f24417B = appWebFragment;
            m6551c1(appWebFragment);
            m6556X0(true);
        }
        C1498z c1498z = C1498z.f6887a;
        if (obGameToken != null) {
            str = obGameToken.getUrl();
        }
        c1498z.m21613h("home_ob", str);
    }

    /* renamed from: a1 */
    private final void m6553a1() {
        this.f24421H = new C5648a0();
        registerReceiver(this.f24421H, new IntentFilter(C5648a0.f23493a.m7695a()));
    }

    /* renamed from: c1 */
    private final void m6551c1(Fragment fragment) {
        if (fragment == null || this.f24424x == fragment) {
            return;
        }
        AbstractC0579r m25198i = m25370m0().m25198i();
        C7603l.m1981d(m25198i, "supportFragmentManager.beginTransaction()");
        Fragment fragment2 = this.f24424x;
        if (fragment2 != null) {
            C7603l.m1982c(fragment2);
            m25198i.mo25086o(fragment2);
        }
        if (fragment.isAdded()) {
            m25198i.mo25080u(fragment);
        } else {
            m25198i.m25098c(R.id.fl_content, fragment, fragment.getClass().getSimpleName());
        }
        m25198i.mo25093h();
        this.f24424x = fragment;
    }

    /* renamed from: V0 */
    public final void m6558V0() {
        m6551c1(m6560T0());
        boolean z = true;
        m6559U0(this.f24419D).setChecked(true);
        m6562R0(this.f24419D);
        if (this.f24419D != 2) {
            z = false;
        }
        m6556X0(z);
    }

    /* renamed from: X0 */
    public final void m6556X0(boolean z) {
        findViewById(R.id.ll).setVisibility(z ? 8 : 0);
    }

    /* renamed from: Y0 */
    public void m6555Y0() {
        HomeFragment homeFragment = new HomeFragment();
        this.f24425y = homeFragment;
        m6551c1(homeFragment);
        m6553a1();
        C5679r.f23545a.m7628a(this);
    }

    /* renamed from: Z0 */
    public void m6554Z0() {
        ((DrawableRadioButton) findViewById(R$id.rbHome)).setOnClickListener(this);
        ((DrawableRadioButton) findViewById(R$id.rbGame)).setOnClickListener(this);
        ((DrawableRadioButton) findViewById(R$id.rbFound)).setOnClickListener(this);
        ((DrawableRadioButton) findViewById(R$id.rbMine)).setOnClickListener(this);
    }

    /* renamed from: b1 */
    public void m6552b1(C5619h c5619h) {
        C7603l.m1980e(c5619h, "presenter");
        this.f24423w = c5619h;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 10) {
            m6561S0();
            m6559U0(this.f24419D).setChecked(true);
            m6562R0(this.f24419D);
            m6556X0(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C1498z c1498z;
        String str;
        C5619h c5619h = this.f24423w;
        if (c5619h != null) {
            c5619h.m7770e();
        }
        m6561S0();
        Integer valueOf = view == null ? null : Integer.valueOf(view.getId());
        if (valueOf != null && valueOf.intValue() == R.id.rbHome) {
            this.f24419D = 0;
            m6551c1(this.f24425y);
            m6562R0(this.f24419D);
            m6556X0(false);
            ((DrawableRadioButton) findViewById(R$id.rbHome)).setChecked(true);
            c1498z = C1498z.f6887a;
            str = "首页";
        } else if (valueOf != null && valueOf.intValue() == R.id.rbGame) {
            if (!ApplicationC5437b.f23061h.m15534l()) {
                C5619h c5619h2 = this.f24423w;
                if (c5619h2 != null) {
                    c5619h2.m7768g(new C6066b());
                }
            } else {
                C5477j.m8341B(this);
            }
            m6559U0(this.f24419D).setChecked(true);
            c1498z = C1498z.f6887a;
            str = "游戏";
        } else if (valueOf != null && valueOf.intValue() == R.id.rbFound) {
            this.f24419D = 3;
            if (this.f24426z == null) {
                this.f24426z = new FoundFragment();
            }
            m6551c1(this.f24426z);
            m6562R0(3);
            ((DrawableRadioButton) findViewById(R$id.rbFound)).setChecked(true);
            c1498z = C1498z.f6887a;
            str = "发现";
        } else if (valueOf == null || valueOf.intValue() != R.id.rbMine) {
            return;
        } else {
            this.f24419D = 4;
            if (this.f24418C == null) {
                this.f24418C = new MineFragment();
            }
            m6551c1(this.f24418C);
            m6562R0(this.f24419D);
            m6556X0(false);
            ((DrawableRadioButton) findViewById(R$id.rbMine)).setChecked(true);
            c1498z = C1498z.f6887a;
            str = "我的";
        }
        c1498z.m21610k("activity_main", str);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        getWindow().addFlags(128);
        m6555Y0();
        m6554Z0();
        m6552b1(new C5619h(this));
        C5619h c5619h = this.f24423w;
        if (c5619h != null) {
            c5619h.m7769f();
        }
        if (!C8162c.m177c().m170j(this)) {
            C8162c.m177c().m164p(this);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        DialogC5549g0 dialogC5549g0;
        BroadcastReceiver broadcastReceiver = this.f24421H;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
        C8162c.m177c().m162r(this);
        Aria.download(this).stopAllTask();
        C5603h.f23433a.m7811c();
        super.onDestroy();
        DialogC5549g0 dialogC5549g02 = this.f24422v;
        if (dialogC5549g02 != null) {
            C7603l.m1982c(dialogC5549g02);
            if (!dialogC5549g02.isShowing() || (dialogC5549g0 = this.f24422v) == null) {
                return;
            }
            dialogC5549g0.cancel();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        C7603l.m1980e(keyEvent, "event");
        if (i == 4 && keyEvent.getAction() == 0) {
            if (C6565c.m5149p(this)) {
                return true;
            }
            if (this.f24424x instanceof AppWebFragment) {
                AppWebFragment appWebFragment = this.f24417B;
                C7603l.m1982c(appWebFragment);
                if (!appWebFragment.m6839V()) {
                    m6558V0();
                }
                return true;
            }
            if (System.currentTimeMillis() - this.f24420G > 2000) {
                C1467b0.m21713e(getApplicationContext(), "再按一次退出程序");
                this.f24420G = System.currentTimeMillis();
            } else {
                finish();
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @AbstractC8178m
    /* renamed from: onMineNoticeMsgUnReadNumberEvent */
    public final void m6550x727f376b(MineNoticeMsgUnReadNumberEvent mineNoticeMsgUnReadNumberEvent) {
        C7603l.m1980e(mineNoticeMsgUnReadNumberEvent, "event");
        C1474g.C1475a c1475a = C1474g.f6864a;
        c1475a.m21703b("test--MainActivity", mineNoticeMsgUnReadNumberEvent.getNumber() + "");
        findViewById(R$id.tvMineRed).setVisibility(mineNoticeMsgUnReadNumberEvent.getNumber() > 0 ? 0 : 4);
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ComponentCallbacks2C3509c.m15081w(this).m14916A();
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (ComponentCallbacks2C3509c.m15081w(this).m14907s()) {
            ComponentCallbacks2C3509c.m15081w(this).m14915B();
        }
        C5619h c5619h = this.f24423w;
        C7603l.m1982c(c5619h);
        c5619h.m7770e();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onSaveInstanceState(Bundle bundle) {
        C7603l.m1980e(bundle, "outState");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ComponentCallbacks2C3509c.m15081w(this).mo13953a();
    }

    @AbstractC8178m
    public final void onSubmitUserTimeEvent(SubmitUserTimeEvent submitUserTimeEvent) {
        C7603l.m1980e(submitUserTimeEvent, "event");
        C1474g.C1475a c1475a = C1474g.f6864a;
        StringBuilder sb = new StringBuilder();
        sb.append(submitUserTimeEvent.getStartTime());
        sb.append('\n');
        sb.append(submitUserTimeEvent.getEndTime());
        c1475a.m21703b("onSubmitUserTimeEvent=", sb.toString());
        C5619h c5619h = this.f24423w;
        if (c5619h == null) {
            return;
        }
        c5619h.m7766i(submitUserTimeEvent.getStartTime(), submitUserTimeEvent.getEndTime());
    }

    @Override // com.limit.cache.p347i.AbstractC5694d
    /* renamed from: w */
    public void mo6549w(List<? extends SystemPlacard> list) {
        C7603l.m1980e(list, "placardList");
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (!TextUtils.isEmpty(list.get(size).getContent())) {
                    DialogC5549g0 dialogC5549g0 = new DialogC5549g0(this, list.get(size));
                    this.f24422v = dialogC5549g0;
                    if (dialogC5549g0 != null) {
                        dialogC5549g0.m8006h();
                    }
                }
                if (i < 0) {
                    return;
                }
                size = i;
            }
        }
    }

    @Override // com.limit.cache.p347i.AbstractC5694d
    /* renamed from: z */
    public void mo6548z(AppVersion appVersion) {
        C7603l.m1980e(appVersion, "appVersion");
        UpdateDialog updateDialog = new UpdateDialog(this, appVersion);
        this.f24416A = updateDialog;
        if (updateDialog == null) {
            return;
        }
        updateDialog.show(m25370m0(), "updateDialog");
    }
}
