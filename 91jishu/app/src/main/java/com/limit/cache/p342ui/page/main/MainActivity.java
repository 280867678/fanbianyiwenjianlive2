package com.limit.cache.p342ui.page.main;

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
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.gyf.immersionbar.C5087h;
import com.gyf.immersionbar.EnumC5079b;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.MineNoticeMsgUnReadNumberEvent;
import com.limit.cache.bean.ObGameToken;
import com.limit.cache.bean.SubmitUserTimeEvent;
import com.limit.cache.bean.SystemPlacard;
import com.limit.cache.dialog.DialogC5432a0;
import com.limit.cache.dialog.UpdateDialog;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p339g.C5492f;
import com.limit.cache.p340h.C5536m;
import com.limit.cache.p340h.C5548v;
import com.limit.cache.p341i.AbstractC5556b;
import com.limit.cache.p342ui.fragment.HomeFragment;
import com.limit.cache.p342ui.fragment.MineFragment;
import com.limit.cache.p342ui.fragment.found.FoundFragment;
import com.limit.cache.p342ui.fragment.web.AppWebFragment;
import com.limit.cache.p342ui.page.shortVideo.ShortVideoFragment;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.C6223c;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1481x;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p424c0.C7122p;
import p421f.p435x.p436b.AbstractC7240p;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.main.MainActivity */
/* loaded from: classes.dex */
public final class MainActivity extends BaseActivity implements AbstractC5556b, View.OnClickListener {

    /* renamed from: u */
    public static final C5787a f23797u = new C5787a(null);

    /* renamed from: A */
    private FoundFragment f23798A;

    /* renamed from: B */
    private UpdateDialog f23799B;

    /* renamed from: C */
    private AppWebFragment f23800C;

    /* renamed from: D */
    private MineFragment f23801D;

    /* renamed from: G */
    private int f23802G;

    /* renamed from: H */
    private long f23803H;

    /* renamed from: I */
    private BroadcastReceiver f23804I;

    /* renamed from: v */
    private DialogC5432a0 f23805v;

    /* renamed from: w */
    private C5492f f23806w;

    /* renamed from: x */
    private Fragment f23807x;

    /* renamed from: y */
    private HomeFragment f23808y;

    /* renamed from: z */
    private ShortVideoFragment f23809z;

    /* renamed from: com.limit.cache.ui.page.main.MainActivity$a */
    /* loaded from: classes.dex */
    public static final class C5787a {
        private C5787a() {
        }

        public /* synthetic */ C5787a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.MainActivity$b */
    /* loaded from: classes.dex */
    static final class C5788b extends AbstractC7263m implements AbstractC7240p<ObGameToken, Integer, C7145r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5788b() {
            super(2);
            MainActivity.this = r1;
        }

        @Override // p421f.p435x.p436b.AbstractC7240p
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C7145r mo1882c(ObGameToken obGameToken, Integer num) {
            m6240d(obGameToken, num.intValue());
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m6240d(ObGameToken obGameToken, int i) {
            MainActivity.this.m6250M0(obGameToken, i);
        }
    }

    /* renamed from: H0 */
    private final void m6255H0(int i) {
        C5087h m8433Q;
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.llMain);
        if (i != 1) {
            linearLayout.setBackgroundColor(C0464b.m24647b(this, R.color.white));
            FrameLayout frameLayout = (FrameLayout) findViewById(R$id.fl_content);
            C7261l.m1865c(frameLayout);
            frameLayout.setBackgroundColor(C0464b.m24647b(this, R.color.white));
            View findViewById = findViewById(R$id.main_divider);
            C7261l.m1865c(findViewById);
            findViewById.setVisibility(0);
            m8433Q = C5087h.m8391q0(this).m8405j0(true).m8446D(EnumC5079b.FLAG_SHOW_BAR).m8435O(R.color.white).m8433Q(true);
        } else {
            linearLayout.setBackgroundColor(C0464b.m24647b(this, R.color.black));
            FrameLayout frameLayout2 = (FrameLayout) findViewById(R$id.fl_content);
            C7261l.m1865c(frameLayout2);
            frameLayout2.setBackgroundColor(C0464b.m24647b(this, R.color.black));
            View findViewById2 = findViewById(R$id.main_divider);
            C7261l.m1865c(findViewById2);
            findViewById2.setVisibility(8);
            m8433Q = C5087h.m8391q0(this).m8405j0(true).m8435O(R.color.black).m8433Q(false);
        }
        m8433Q.m8445E();
        if (i == 0 || !C6223c.m5020r().isPlaying()) {
            return;
        }
        C6223c.m5018t();
    }

    /* renamed from: I0 */
    private final void m6254I0() {
        ((DrawableRadioButton) findViewById(R$id.rbHome)).setChecked(false);
        ((DrawableRadioButton) findViewById(R$id.rbVideo)).setChecked(false);
        ((DrawableRadioButton) findViewById(R$id.rbGame)).setChecked(false);
        ((DrawableRadioButton) findViewById(R$id.rbFound)).setChecked(false);
        ((DrawableRadioButton) findViewById(R$id.rbMine)).setChecked(false);
    }

    /* renamed from: J0 */
    private final Fragment m6253J0() {
        int i = this.f23802G;
        if (i != 0) {
            if (i == 1) {
                return this.f23809z;
            }
            if (i == 2) {
                return this.f23800C;
            }
            if (i == 3) {
                return this.f23798A;
            }
            if (i == 4) {
                return this.f23801D;
            }
        }
        return this.f23808y;
    }

    /* renamed from: K0 */
    private final DrawableRadioButton m6252K0(int i) {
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
            C7261l.m1864d(drawableRadioButton, str);
            return drawableRadioButton;
        }
        drawableRadioButton = (DrawableRadioButton) findViewById(R$id.rbHome);
        C7261l.m1864d(drawableRadioButton, str);
        return drawableRadioButton;
    }

    /* renamed from: M0 */
    public final void m6250M0(ObGameToken obGameToken, int i) {
        boolean m2145m;
        if (i != 0) {
            m6252K0(this.f23802G).setChecked(true);
            return;
        }
        String str = null;
        m2145m = C7122p.m2145m(SdkVersion.MINI_VERSION, obGameToken == null ? null : obGameToken.getLink_type(), true);
        if (m2145m) {
            C5377i.m7499o(this, obGameToken == null ? null : obGameToken.getUrl());
            m6252K0(this.f23802G).setChecked(true);
        } else {
            AppWebFragment appWebFragment = new AppWebFragment(obGameToken == null ? null : obGameToken.getUrl(), true, true);
            this.f23800C = appWebFragment;
            m6244S0(appWebFragment);
            m6249N0(true);
        }
        C1481x c1481x = C1481x.f6880a;
        if (obGameToken != null) {
            str = obGameToken.getUrl();
        }
        c1481x.m20601h("home_ob", str);
    }

    /* renamed from: Q0 */
    private final void m6246Q0() {
        this.f23804I = new C5548v();
        registerReceiver(this.f23804I, new IntentFilter(C5548v.f23215a.m6940a()));
    }

    /* renamed from: S0 */
    private final void m6244S0(Fragment fragment) {
        if (this.f23807x == fragment) {
            return;
        }
        AbstractC0579r m24163i = m24335c0().m24163i();
        C7261l.m1864d(m24163i, "supportFragmentManager.beginTransaction()");
        Fragment fragment2 = this.f23807x;
        if (fragment2 != null) {
            C7261l.m1865c(fragment2);
            m24163i.mo24051o(fragment2);
        }
        C7261l.m1865c(fragment);
        if (fragment.isAdded()) {
            m24163i.mo24045u(fragment);
        } else {
            m24163i.m24063c(R.id.fl_content, fragment, fragment.getClass().getSimpleName());
        }
        m24163i.mo24058h();
        this.f23807x = fragment;
    }

    /* renamed from: L0 */
    public final void m6251L0() {
        m6244S0(m6253J0());
        boolean z = true;
        m6252K0(this.f23802G).setChecked(true);
        m6255H0(this.f23802G);
        if (this.f23802G != 2) {
            z = false;
        }
        m6249N0(z);
    }

    /* renamed from: N0 */
    public final void m6249N0(boolean z) {
        findViewById(R.id.ll).setVisibility(z ? 8 : 0);
    }

    /* renamed from: O0 */
    public void m6248O0() {
        HomeFragment homeFragment = new HomeFragment();
        this.f23808y = homeFragment;
        m6244S0(homeFragment);
        m6246Q0();
        C5536m.f23200a.m6973a(this);
    }

    /* renamed from: P0 */
    public void m6247P0() {
        ((DrawableRadioButton) findViewById(R$id.rbHome)).setOnClickListener(this);
        ((DrawableRadioButton) findViewById(R$id.rbVideo)).setOnClickListener(this);
        ((DrawableRadioButton) findViewById(R$id.rbGame)).setOnClickListener(this);
        ((DrawableRadioButton) findViewById(R$id.rbFound)).setOnClickListener(this);
        ((DrawableRadioButton) findViewById(R$id.rbMine)).setOnClickListener(this);
    }

    /* renamed from: R0 */
    public void m6245R0(C5492f c5492f) {
        C7261l.m1863e(c5492f, "presenter");
        this.f23806w = c5492f;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 10 && i2 == -1) {
            m6254I0();
            this.f23802G = 1;
            m6252K0(1).setChecked(true);
            if (this.f23809z == null) {
                this.f23809z = new ShortVideoFragment();
            }
            m6244S0(this.f23809z);
        } else if (i != 10) {
            return;
        } else {
            m6254I0();
            m6252K0(this.f23802G).setChecked(true);
        }
        m6255H0(this.f23802G);
        m6249N0(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C1481x c1481x;
        String str;
        C5492f c5492f = this.f23806w;
        if (c5492f != null) {
            c5492f.m7077e();
        }
        m6254I0();
        Integer valueOf = view == null ? null : Integer.valueOf(view.getId());
        if (valueOf != null && valueOf.intValue() == R.id.rbHome) {
            this.f23802G = 0;
            m6244S0(this.f23808y);
            m6255H0(this.f23802G);
            m6249N0(false);
            ((DrawableRadioButton) findViewById(R$id.rbHome)).setChecked(true);
            c1481x = C1481x.f6880a;
            str = "首页";
        } else if (valueOf != null && valueOf.intValue() == R.id.rbVideo) {
            C1481x.f6880a.m20598k("activity_main", "短视频");
            this.f23802G = 1;
            ((DrawableRadioButton) findViewById(R$id.rbVideo)).setChecked(true);
            if (this.f23809z == null) {
                this.f23809z = new ShortVideoFragment();
            }
            m6244S0(this.f23809z);
            m6255H0(this.f23802G);
            m6249N0(false);
            return;
        } else if (valueOf != null && valueOf.intValue() == R.id.rbGame) {
            if (!ApplicationC5344b.f22811h.m14597l()) {
                C5492f c5492f2 = this.f23806w;
                if (c5492f2 != null) {
                    c5492f2.m7075g(new C5788b());
                }
            } else {
                C5377i.m7491w(this);
            }
            m6252K0(this.f23802G).setChecked(true);
            c1481x = C1481x.f6880a;
            str = "游戏";
        } else if (valueOf != null && valueOf.intValue() == R.id.rbFound) {
            this.f23802G = 3;
            if (this.f23798A == null) {
                this.f23798A = new FoundFragment();
            }
            m6244S0(this.f23798A);
            m6255H0(3);
            ((DrawableRadioButton) findViewById(R$id.rbFound)).setChecked(true);
            c1481x = C1481x.f6880a;
            str = "发现";
        } else if (valueOf == null || valueOf.intValue() != R.id.rbMine) {
            return;
        } else {
            this.f23802G = 4;
            if (this.f23801D == null) {
                this.f23801D = new MineFragment();
            }
            m6244S0(this.f23801D);
            m6255H0(this.f23802G);
            m6249N0(false);
            ((DrawableRadioButton) findViewById(R$id.rbMine)).setChecked(true);
            c1481x = C1481x.f6880a;
            str = "我的";
        }
        c1481x.m20598k("activity_main", str);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        getWindow().addFlags(128);
        m6248O0();
        m6247P0();
        m6245R0(new C5492f(this));
        C5492f c5492f = this.f23806w;
        if (c5492f != null) {
            c5492f.m7076f();
        }
        if (!C7786c.m177c().m170j(this)) {
            C7786c.m177c().m164p(this);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        DialogC5432a0 dialogC5432a0;
        BroadcastReceiver broadcastReceiver = this.f23804I;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
        C7786c.m177c().m162r(this);
        Aria.download(this).stopAllTask();
        super.onDestroy();
        DialogC5432a0 dialogC5432a02 = this.f23805v;
        if (dialogC5432a02 != null) {
            C7261l.m1865c(dialogC5432a02);
            if (!dialogC5432a02.isShowing() || (dialogC5432a0 = this.f23805v) == null) {
                return;
            }
            dialogC5432a0.cancel();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        C7261l.m1863e(keyEvent, "event");
        if (i == 4 && keyEvent.getAction() == 0) {
            if (C6223c.m5022p(this)) {
                return true;
            }
            if (this.f23807x instanceof AppWebFragment) {
                AppWebFragment appWebFragment = this.f23800C;
                C7261l.m1865c(appWebFragment);
                if (!appWebFragment.m6400Q()) {
                    m6251L0();
                }
                return true;
            }
            if (System.currentTimeMillis() - this.f23803H > 2000) {
                C1483z.m20581e(getApplicationContext(), "再按一次退出程序");
                this.f23803H = System.currentTimeMillis();
            } else {
                finish();
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @AbstractC7802m
    /* renamed from: onMineNoticeMsgUnReadNumberEvent */
    public final void m6243x727f376b(MineNoticeMsgUnReadNumberEvent mineNoticeMsgUnReadNumberEvent) {
        C7261l.m1863e(mineNoticeMsgUnReadNumberEvent, "event");
        C1459g.C1460a c1460a = C1459g.f6860a;
        c1460a.m20682b("test--MainActivity", mineNoticeMsgUnReadNumberEvent.getNumber() + "");
        findViewById(R$id.tvMineRed).setVisibility(mineNoticeMsgUnReadNumberEvent.getNumber() > 0 ? 0 : 4);
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ComponentCallbacks2C3436c.m14170w(this).m14005A();
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (ComponentCallbacks2C3436c.m14170w(this).m13996s()) {
            ComponentCallbacks2C3436c.m14170w(this).m14004B();
        }
        C5492f c5492f = this.f23806w;
        C7261l.m1865c(c5492f);
        c5492f.m7077e();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onSaveInstanceState(Bundle bundle) {
        C7261l.m1863e(bundle, "outState");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ComponentCallbacks2C3436c.m14170w(this).mo13041b();
    }

    @AbstractC7802m
    public final void onSubmitUserTimeEvent(SubmitUserTimeEvent submitUserTimeEvent) {
        C7261l.m1863e(submitUserTimeEvent, "event");
        C1459g.C1460a c1460a = C1459g.f6860a;
        StringBuilder sb = new StringBuilder();
        sb.append(submitUserTimeEvent.getStartTime());
        sb.append('\n');
        sb.append(submitUserTimeEvent.getEndTime());
        c1460a.m20682b("onSubmitUserTimeEvent=", sb.toString());
        C5492f c5492f = this.f23806w;
        if (c5492f == null) {
            return;
        }
        c5492f.m7073i(submitUserTimeEvent.getStartTime(), submitUserTimeEvent.getEndTime());
    }

    @Override // com.limit.cache.p341i.AbstractC5556b
    /* renamed from: s */
    public void mo6242s(List<? extends SystemPlacard> list) {
        C7261l.m1863e(list, "placardList");
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (!TextUtils.isEmpty(list.get(size).getContent())) {
                    DialogC5432a0 dialogC5432a0 = new DialogC5432a0(this, list.get(size));
                    this.f23805v = dialogC5432a0;
                    if (dialogC5432a0 != null) {
                        dialogC5432a0.m7248h();
                    }
                }
                if (i < 0) {
                    return;
                }
                size = i;
            }
        }
    }

    @Override // com.limit.cache.p341i.AbstractC5556b
    /* renamed from: v */
    public void mo6241v(AppVersion appVersion) {
        C7261l.m1863e(appVersion, "appVersion");
        UpdateDialog updateDialog = new UpdateDialog(this, appVersion);
        this.f23799B = updateDialog;
        if (updateDialog == null) {
            return;
        }
        updateDialog.show(m24335c0(), "updateDialog");
    }
}
