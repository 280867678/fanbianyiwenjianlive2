package com.limit.cache.p343ui.page.main;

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
import androidx.core.content.C0453b;
import androidx.fragment.app.AbstractC0568r;
import androidx.fragment.app.Fragment;
import com.arialyy.aria.core.Aria;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.widget.DrawableRadioButton;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.gyf.immersionbar.C5062h;
import com.gyf.immersionbar.EnumC5054b;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.MineNoticeMsgUnReadNumberEvent;
import com.limit.cache.bean.ObGameToken;
import com.limit.cache.bean.SubmitUserTimeEvent;
import com.limit.cache.bean.SystemPlacard;
import com.limit.cache.dialog.DialogC5407b0;
import com.limit.cache.dialog.UpdateDialog;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p340g.C5466f;
import com.limit.cache.p341h.C5510m;
import com.limit.cache.p341h.C5522v;
import com.limit.cache.p342i.AbstractC5530b;
import com.limit.cache.p343ui.fragment.HomeFragment;
import com.limit.cache.p343ui.fragment.MineFragment;
import com.limit.cache.p343ui.fragment.found.FoundFragment;
import com.limit.cache.p343ui.fragment.web.AppWebFragment;
import com.limit.cache.p343ui.page.shortVideo.ShortVideoFragment;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.C6196c;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1463x;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p426c0.C7095p;
import p423f.p437x.p438b.AbstractC7213p;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.main.MainActivity */
/* loaded from: classes.dex */
public final class MainActivity extends BaseActivity implements AbstractC5530b, View.OnClickListener {

    /* renamed from: u */
    public static final C5761a f21645u = new C5761a(null);

    /* renamed from: A */
    private FoundFragment f21646A;

    /* renamed from: B */
    private UpdateDialog f21647B;

    /* renamed from: C */
    private AppWebFragment f21648C;

    /* renamed from: D */
    private MineFragment f21649D;

    /* renamed from: G */
    private int f21650G;

    /* renamed from: H */
    private long f21651H;

    /* renamed from: I */
    private BroadcastReceiver f21652I;

    /* renamed from: v */
    private DialogC5407b0 f21653v;

    /* renamed from: w */
    private C5466f f21654w;

    /* renamed from: x */
    private Fragment f21655x;

    /* renamed from: y */
    private HomeFragment f21656y;

    /* renamed from: z */
    private ShortVideoFragment f21657z;

    /* renamed from: com.limit.cache.ui.page.main.MainActivity$a */
    /* loaded from: classes.dex */
    public static final class C5761a {
        private C5761a() {
        }

        public /* synthetic */ C5761a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MainActivity$b */
    /* loaded from: classes.dex */
    static final class C5762b extends AbstractC7236m implements AbstractC7213p<ObGameToken, Integer, C7118r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5762b() {
            super(2);
            MainActivity.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7213p
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C7118r mo6776c(ObGameToken obGameToken, Integer num) {
            mo21463d(obGameToken, num.intValue());
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21463d(ObGameToken obGameToken, int i) {
            MainActivity.this.m25451M0(obGameToken, i);
        }
    }

    /* renamed from: H0 */
    private final void m25447H0(int i) {
        C5062h mo18439Q;
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.llMain);
        if (i != 1) {
            linearLayout.setBackgroundColor(C0453b.m2466b(this, R.color.white));
            FrameLayout frameLayout = (FrameLayout) findViewById(R$id.fl_content);
            C7234l.m30615c(frameLayout);
            frameLayout.setBackgroundColor(C0453b.m2466b(this, R.color.white));
            View findViewById = findViewById(R$id.main_divider);
            C7234l.m30615c(findViewById);
            findViewById.setVisibility(0);
            mo18439Q = C5062h.m22686q0(this).mo18449j0(true).mo18431D(EnumC5054b.FLAG_SHOW_BAR).mo18437O(R.color.white).mo18439Q(true);
        } else {
            linearLayout.setBackgroundColor(C0453b.m2466b(this, R.color.black));
            FrameLayout frameLayout2 = (FrameLayout) findViewById(R$id.fl_content);
            C7234l.m30615c(frameLayout2);
            frameLayout2.setBackgroundColor(C0453b.m2466b(this, R.color.black));
            View findViewById2 = findViewById(R$id.main_divider);
            C7234l.m30615c(findViewById2);
            findViewById2.setVisibility(8);
            mo18439Q = C5062h.m22686q0(this).mo18449j0(true).mo18437O(R.color.black).mo18439Q(false);
        }
        mo18439Q.mo18432E();
        if (i == 0 || !C6196c.m26995r().isPlaying()) {
            return;
        }
        C6196c.m26997t();
    }

    /* renamed from: I0 */
    private final void m25448I0() {
        ((DrawableRadioButton) findViewById(R$id.rbHome)).setChecked(false);
        ((DrawableRadioButton) findViewById(R$id.rbVideo)).setChecked(false);
        ((DrawableRadioButton) findViewById(R$id.rbGame)).setChecked(false);
        ((DrawableRadioButton) findViewById(R$id.rbFound)).setChecked(false);
        ((DrawableRadioButton) findViewById(R$id.rbMine)).setChecked(false);
    }

    /* renamed from: J0 */
    private final Fragment m25449J0() {
        int i = this.f21650G;
        if (i != 0) {
            if (i == 1) {
                return this.f21657z;
            }
            if (i == 2) {
                return this.f21648C;
            }
            if (i == 3) {
                return this.f21646A;
            }
            if (i == 4) {
                return this.f21649D;
            }
        }
        return this.f21656y;
    }

    /* renamed from: K0 */
    private final DrawableRadioButton m25450K0(int i) {
        DrawableRadioButton drawableRadioButton;
        String str = "rbHome";
        if (i != 0) {
            if (i == 1) {
                drawableRadioButton = (DrawableRadioButton) findViewById(R$id.rbVideo);
                str = "rbVideo";
            } else if (i == 2) {
                drawableRadioButton = (DrawableRadioButton) findViewById(R$id.rbGame);
                str = "rbGame";
            } else if (i == 3) {
                drawableRadioButton = (DrawableRadioButton) findViewById(R$id.rbFound);
                str = "rbFound";
            } else if (i == 4) {
                drawableRadioButton = (DrawableRadioButton) findViewById(R$id.rbMine);
                str = "rbMine";
            }
            C7234l.m30616d(drawableRadioButton, str);
            return drawableRadioButton;
        }
        drawableRadioButton = (DrawableRadioButton) findViewById(R$id.rbHome);
        C7234l.m30616d(drawableRadioButton, str);
        return drawableRadioButton;
    }

    /* renamed from: M0 */
    public final void m25451M0(ObGameToken obGameToken, int i) {
        boolean m30315m;
        if (i != 0) {
            m25450K0(this.f21650G).setChecked(true);
            return;
        }
        String str = null;
        m30315m = C7095p.m30315m(SdkVersion.MINI_VERSION, obGameToken == null ? null : obGameToken.getLink_type(), true);
        if (m30315m) {
            C5352i.m23837o(this, obGameToken == null ? null : obGameToken.getUrl());
            m25450K0(this.f21650G).setChecked(true);
        } else {
            AppWebFragment appWebFragment = new AppWebFragment(obGameToken == null ? null : obGameToken.getUrl(), true, true);
            this.f21648C = appWebFragment;
            m25453S0(appWebFragment);
            mo21456N0(true);
        }
        C1463x c1463x = C1463x.f6874a;
        if (obGameToken != null) {
            str = obGameToken.getUrl();
        }
        c1463x.mo6791h("home_ob", str);
    }

    /* renamed from: Q0 */
    private final void m25452Q0() {
        this.f21652I = new C5522v();
        registerReceiver(this.f21652I, new IntentFilter(C5522v.f21063a.mo21171a()));
    }

    /* renamed from: S0 */
    private final void m25453S0(Fragment fragment) {
        if (this.f21655x == fragment) {
            return;
        }
        AbstractC0568r mo3359i = mo3155c0().mo3359i();
        C7234l.m30616d(mo3359i, "supportFragmentManager.beginTransaction()");
        Fragment fragment2 = this.f21655x;
        if (fragment2 != null) {
            C7234l.m30615c(fragment2);
            mo3359i.mo3239o(fragment2);
        }
        C7234l.m30615c(fragment);
        if (fragment.isAdded()) {
            mo3359i.mo3243u(fragment);
        } else {
            mo3359i.mo3470c(R.id.fl_content, fragment, fragment.getClass().getSimpleName());
        }
        mo3359i.mo3233h();
        this.f21655x = fragment;
    }

    /* renamed from: L0 */
    public final void mo21455L0() {
        m25453S0(m25449J0());
        boolean z = true;
        m25450K0(this.f21650G).setChecked(true);
        m25447H0(this.f21650G);
        if (this.f21650G != 2) {
            z = false;
        }
        mo21456N0(z);
    }

    /* renamed from: N0 */
    public final void mo21456N0(boolean z) {
        findViewById(R.id.ll).setVisibility(z ? 8 : 0);
    }

    /* renamed from: O0 */
    public void mo21457O0() {
        HomeFragment homeFragment = new HomeFragment();
        this.f21656y = homeFragment;
        m25453S0(homeFragment);
        m25452Q0();
        C5510m.f21048a.mo21156a(this);
    }

    /* renamed from: P0 */
    public void mo21458P0() {
        ((DrawableRadioButton) findViewById(R$id.rbHome)).setOnClickListener(this);
        ((DrawableRadioButton) findViewById(R$id.rbVideo)).setOnClickListener(this);
        ((DrawableRadioButton) findViewById(R$id.rbGame)).setOnClickListener(this);
        ((DrawableRadioButton) findViewById(R$id.rbFound)).setOnClickListener(this);
        ((DrawableRadioButton) findViewById(R$id.rbMine)).setOnClickListener(this);
    }

    /* renamed from: R0 */
    public void mo21459R0(C5466f c5466f) {
        C7234l.m30617e(c5466f, "presenter");
        this.f21654w = c5466f;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 10 && i2 == -1) {
            m25448I0();
            this.f21650G = 1;
            m25450K0(1).setChecked(true);
            if (this.f21657z == null) {
                this.f21657z = new ShortVideoFragment();
            }
            m25453S0(this.f21657z);
        } else if (i != 10) {
            return;
        } else {
            m25448I0();
            m25450K0(this.f21650G).setChecked(true);
        }
        m25447H0(this.f21650G);
        mo21456N0(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C1463x c1463x;
        String str;
        C5466f c5466f = this.f21654w;
        if (c5466f != null) {
            c5466f.mo21103e();
        }
        m25448I0();
        Integer valueOf = view == null ? null : Integer.valueOf(view.getId());
        if (valueOf != null && valueOf.intValue() == R.id.rbHome) {
            this.f21650G = 0;
            m25453S0(this.f21656y);
            m25447H0(this.f21650G);
            mo21456N0(false);
            ((DrawableRadioButton) findViewById(R$id.rbHome)).setChecked(true);
            c1463x = C1463x.f6874a;
            str = "首页";
        } else if (valueOf != null && valueOf.intValue() == R.id.rbVideo) {
            C1463x.f6874a.mo6793k("activity_main", "短视频");
            this.f21650G = 1;
            ((DrawableRadioButton) findViewById(R$id.rbVideo)).setChecked(true);
            if (this.f21657z == null) {
                this.f21657z = new ShortVideoFragment();
            }
            m25453S0(this.f21657z);
            m25447H0(this.f21650G);
            mo21456N0(false);
            return;
        } else if (valueOf != null && valueOf.intValue() == R.id.rbGame) {
            if (!ApplicationC5319b.f20658h.mo12209l()) {
                C5466f c5466f2 = this.f21654w;
                if (c5466f2 != null) {
                    c5466f2.mo21105g(new C5762b());
                }
            } else {
                C5352i.m23845w(this);
            }
            m25450K0(this.f21650G).setChecked(true);
            c1463x = C1463x.f6874a;
            str = "游戏";
        } else if (valueOf != null && valueOf.intValue() == R.id.rbFound) {
            this.f21650G = 3;
            if (this.f21646A == null) {
                this.f21646A = new FoundFragment();
            }
            m25453S0(this.f21646A);
            m25447H0(3);
            ((DrawableRadioButton) findViewById(R$id.rbFound)).setChecked(true);
            c1463x = C1463x.f6874a;
            str = "发现";
        } else if (valueOf == null || valueOf.intValue() != R.id.rbMine) {
            return;
        } else {
            this.f21650G = 4;
            if (this.f21649D == null) {
                this.f21649D = new MineFragment();
            }
            m25453S0(this.f21649D);
            m25447H0(this.f21650G);
            mo21456N0(false);
            ((DrawableRadioButton) findViewById(R$id.rbMine)).setChecked(true);
            c1463x = C1463x.f6874a;
            str = "我的";
        }
        c1463x.mo6793k("activity_main", str);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        getWindow().addFlags(128);
        mo21457O0();
        mo21458P0();
        mo21459R0(new C5466f(this));
        C5466f c5466f = this.f21654w;
        if (c5466f != null) {
            c5466f.mo21104f();
        }
        if (!C7759c.m32683c().mo26424j(this)) {
            C7759c.m32683c().mo26426p(this);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        DialogC5407b0 dialogC5407b0;
        BroadcastReceiver broadcastReceiver = this.f21652I;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
        C7759c.m32683c().mo26427r(this);
        Aria.download(this).stopAllTask();
        super.onDestroy();
        DialogC5407b0 dialogC5407b02 = this.f21653v;
        if (dialogC5407b02 != null) {
            C7234l.m30615c(dialogC5407b02);
            if (!dialogC5407b02.isShowing() || (dialogC5407b0 = this.f21653v) == null) {
                return;
            }
            dialogC5407b0.cancel();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        C7234l.m30617e(keyEvent, "event");
        if (i == 4 && keyEvent.getAction() == 0) {
            if (C6196c.m26993p(this)) {
                return true;
            }
            if (this.f21655x instanceof AppWebFragment) {
                AppWebFragment appWebFragment = this.f21648C;
                C7234l.m30615c(appWebFragment);
                if (!appWebFragment.mo21393Q()) {
                    mo21455L0();
                }
                return true;
            }
            if (System.currentTimeMillis() - this.f21651H > 2000) {
                C1465z.m7463e(getApplicationContext(), "再按一次退出程序");
                this.f21651H = System.currentTimeMillis();
            } else {
                finish();
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @AbstractC7775m
    /* renamed from: onMineNoticeMsgUnReadNumberEvent */
    public final void m32923x727f376b(MineNoticeMsgUnReadNumberEvent mineNoticeMsgUnReadNumberEvent) {
        C7234l.m30617e(mineNoticeMsgUnReadNumberEvent, "event");
        C1441g.C1442a c1442a = C1441g.f6854a;
        c1442a.mo6766b("test--MainActivity", mineNoticeMsgUnReadNumberEvent.getNumber() + "");
        findViewById(R$id.tvMineRed).setVisibility(mineNoticeMsgUnReadNumberEvent.getNumber() > 0 ? 0 : 4);
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ComponentCallbacks2C3418c.m15649w(this).mo12908A();
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (ComponentCallbacks2C3418c.m15649w(this).mo12927s()) {
            ComponentCallbacks2C3418c.m15649w(this).mo12909B();
        }
        C5466f c5466f = this.f21654w;
        C7234l.m30615c(c5466f);
        c5466f.mo21103e();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onSaveInstanceState(Bundle bundle) {
        C7234l.m30617e(bundle, "outState");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ComponentCallbacks2C3418c.m15649w(this).mo12914b();
    }

    @AbstractC7775m
    public final void onSubmitUserTimeEvent(SubmitUserTimeEvent submitUserTimeEvent) {
        C7234l.m30617e(submitUserTimeEvent, "event");
        C1441g.C1442a c1442a = C1441g.f6854a;
        StringBuilder sb = new StringBuilder();
        sb.append(submitUserTimeEvent.getStartTime());
        sb.append('\n');
        sb.append(submitUserTimeEvent.getEndTime());
        c1442a.mo6766b("onSubmitUserTimeEvent=", sb.toString());
        C5466f c5466f = this.f21654w;
        if (c5466f == null) {
            return;
        }
        c5466f.mo21106i(submitUserTimeEvent.getStartTime(), submitUserTimeEvent.getEndTime());
    }

    @Override // com.limit.cache.p342i.AbstractC5530b
    /* renamed from: s */
    public void mo21186s(List<? extends SystemPlacard> list) {
        C7234l.m30617e(list, "placardList");
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (!TextUtils.isEmpty(list.get(size).getContent())) {
                    DialogC5407b0 dialogC5407b0 = new DialogC5407b0(this, list.get(size));
                    this.f21653v = dialogC5407b0;
                    if (dialogC5407b0 != null) {
                        dialogC5407b0.mo20935h();
                    }
                }
                if (i < 0) {
                    return;
                }
                size = i;
            }
        }
    }

    @Override // com.limit.cache.p342i.AbstractC5530b
    /* renamed from: v */
    public void mo21187v(AppVersion appVersion) {
        C7234l.m30617e(appVersion, "appVersion");
        UpdateDialog updateDialog = new UpdateDialog(this, appVersion);
        this.f21647B = updateDialog;
        if (updateDialog == null) {
            return;
        }
        updateDialog.show(mo3155c0(), "updateDialog");
    }
}
