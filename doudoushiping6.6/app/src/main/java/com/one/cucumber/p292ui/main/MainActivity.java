package com.one.cucumber.p292ui.main;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.content.LocalBroadcastManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.blankj.utilcode.p116a.C3550e;
import com.blankj.utilcode.util.C3669c;
import com.blankj.utilcode.util.C3705v;
import com.blankj.utilcode.util.C3706w;
import com.google.gson.reflect.TypeToken;
import com.hanbing.wltc.han;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.TabFragmentAdapter;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.AppinfoBean;
import com.one.cucumber.entity.GameNoticeBean;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.entity.LabelSearchList;
import com.one.cucumber.entity.PushEntity;
import com.one.cucumber.entity.SysNoteBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.AttentionChangedEvent;
import com.one.cucumber.entity.event.AttentionEvent;
import com.one.cucumber.entity.event.ChangeShortVideoStateEvent;
import com.one.cucumber.entity.event.CloseSmallVideoPlayingEvent;
import com.one.cucumber.entity.event.IsAttentionPageEvent;
import com.one.cucumber.entity.event.JumpEvent;
import com.one.cucumber.entity.event.MainEvent;
import com.one.cucumber.entity.event.RefreshUploadVideoDataEvent;
import com.one.cucumber.entity.event.RefreshVideoList;
import com.one.cucumber.entity.event.RewardEvent;
import com.one.cucumber.game.p288ui.HomeTabGameFragment;
import com.one.cucumber.main.HomeFragment;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p278c.C8866a;
import com.one.cucumber.p281db.DataDB;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C8985a;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.classify.ClassifyActivity;
import com.one.cucumber.p292ui.main.MainActivity;
import com.one.cucumber.p292ui.main.tab.MineTabFragment;
import com.one.cucumber.p292ui.mine.C9989d;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.p292ui.square.tab.SquareTabFragment;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.AbstractC10557i;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10620ad;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10647ax;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10651az;
import com.one.cucumber.utils.C10670b;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10709n;
import com.one.cucumber.utils.C10721u;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.utils.ComponentCallbacks2C10644av;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.C11075n;
import com.one.cucumber.widget.C11125w;
import com.one.cucumber.widget.C11138z;
import com.one.cucumber.widget.NoScrollViewPager;
import com.one.cucumber.widget.main.NestRadioGroup;
import com.success.wtsecret.base.C11999d;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.p400ui.fragment.LiveHomeFragment;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.C16770w;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.xutils.common.Callback;

/* renamed from: com.one.cucumber.ui.main.MainActivity */
/* loaded from: classes3.dex */
public class MainActivity extends BaseActivity implements HomeTabGameFragment.AbstractC8983b {

    /* renamed from: H */
    private static final Long f32483H = 604800000L;

    /* renamed from: a */
    public static final int f32484a = 0;

    /* renamed from: b */
    public static final int f32485b = 1;

    /* renamed from: c */
    public static final int f32486c = 2;

    /* renamed from: d */
    public static final int f32487d = 3;

    /* renamed from: e */
    public static final int f32488e = 4;

    /* renamed from: f */
    public static final int f32489f = 5;

    /* renamed from: g */
    public static final int f32490g = 100;

    /* renamed from: p */
    private static final String f32491p = "tab_item";

    /* renamed from: q */
    private static final String f32492q = "action";

    /* renamed from: A */
    private ImageView f32493A;

    /* renamed from: B */
    private TabFragmentAdapter f32494B;

    /* renamed from: C */
    private HomeTabGameFragment f32495C;

    /* renamed from: E */
    private File f32497E;

    /* renamed from: F */
    private String f32498F;

    /* renamed from: G */
    private ImageView f32499G;

    /* renamed from: I */
    private ComponentCallbacks2C10644av f32500I;

    /* renamed from: L */
    private UserInfoBean f32503L;

    /* renamed from: M */
    private boolean f32504M;

    /* renamed from: N */
    private int f32505N;

    /* renamed from: O */
    private ArrayList<SysNoteBean> f32506O;

    /* renamed from: P */
    private boolean f32507P;

    /* renamed from: Q */
    private BroadcastReceiver f32508Q;

    /* renamed from: h */
    public NestRadioGroup f32510h;

    /* renamed from: j */
    public HomeFragment f32512j;

    /* renamed from: k */
    public ShortVideoHomeFragment f32513k;

    /* renamed from: l */
    public LiveHomeFragment f32514l;

    /* renamed from: m */
    public SquareTabFragment f32515m;

    /* renamed from: n */
    public MineTabFragment f32516n;

    /* renamed from: o */
    public int f32517o;

    /* renamed from: r */
    private NoScrollViewPager f32518r;

    /* renamed from: s */
    private View f32519s;

    /* renamed from: t */
    private RadioButton f32520t;

    /* renamed from: u */
    private RadioButton f32521u;

    /* renamed from: v */
    private RadioButton f32522v;

    /* renamed from: w */
    private RadioButton f32523w;

    /* renamed from: x */
    private RadioButton f32524x;

    /* renamed from: y */
    private RadioButton f32525y;

    /* renamed from: z */
    private TextView f32526z;

    /* renamed from: i */
    public List<Fragment> f32511i = new ArrayList();

    /* renamed from: D */
    private boolean f32496D = false;

    /* renamed from: J */
    private C17788a f32501J = new C17788a();

    /* renamed from: K */
    private int f32502K = C3550e.f10643c;

    /* renamed from: R */
    private boolean f32509R = false;

    /* renamed from: a */
    public static void m39427a(Context context) {
        context.startActivity(new Intent(context, MainActivity.class));
    }

    /* renamed from: a */
    public static void m39426a(Context context, int i) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.putExtra(f32491p, i);
        intent.setFlags(268468224);
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static void m39413b(Context context, int i) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.putExtra("action", i);
        intent.setFlags(C16398a.f51297ad);
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static void m39414b(Context context) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.putExtra("action", 3);
        intent.setFlags(C16398a.f51297ad);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        han.diaoyon(this);
        setTheme(C8607R.style.AppTheme);
        super.onCreate(bundle);
        this.f32503L = C10633an.m36595a().m36558l();
        C8985a.m41177c();
        C8985a.m41173d();
        C10651az.m36458a().m36456a(this.mContext, false, false, new AbstractC10557i() { // from class: com.one.cucumber.ui.main.MainActivity.1
            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35460a(Object obj) {
            }

            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35459a(Object obj, Object obj2) {
                if (obj != null && obj2 != null && ((Boolean) obj).booleanValue()) {
                    String b = C10633an.m36595a().m36575b(C8911g.f29047ah, "");
                    String b2 = C10633an.m36595a().m36575b(C8911g.f29048ai, "");
                    if (!"".equals(b) && !"".equals(b2) && C10680c.m36267s() >= Integer.parseInt(b2)) {
                        C11138z.m34546a(MainActivity.this, new AbstractC10556h() { // from class: com.one.cucumber.ui.main.MainActivity.1.1
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj3) {
                                MainActivity.this.m39392k();
                                C10633an.m36595a().m36582a(C8911g.f29047ah, "");
                                C10633an.m36595a().m36582a(C8911g.f29048ai, "");
                            }
                        }, (String) obj2);
                    }
                }
            }
        }, new C10651az.AbstractC10668a() { // from class: com.one.cucumber.ui.main.MainActivity.12
            @Override // com.one.cucumber.utils.C10651az.AbstractC10668a
            /* renamed from: a */
            public void mo36393a(int i) {
                MainActivity.this.f32505N = i;
                MainActivity.this.m39428a();
            }
        });
        m39393j();
        m39388o();
        C7741b.m43974d(this, (View) null);
        C7741b.m43971f(this);
        TomatoLiveSDK.getSingleton().initImmersionBar(this);
        Intent intent = getIntent();
        if (intent != null) {
            MiPushMessage miPushMessage = (MiPushMessage) intent.getSerializableExtra(C16770w.f52692j);
            if (miPushMessage != null) {
                m39420a(miPushMessage);
            }
        } else {
            this.f32517o = 0;
        }
        m39395h();
        this.f32510h.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$MainActivity$X2bemcACzdROsQvDikN_Zh5PjqM
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.this.m39385r();
            }
        }, 100L);
        this.f32508Q = new BroadcastReceiver() { // from class: com.one.cucumber.ui.main.MainActivity.16
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent2) {
                C11042g.m34869a();
            }
        };
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f32508Q, new IntentFilter(C10709n.f36364f));
        DataDB.m41330a().m41318c();
        TomatoLiveSDK.getSingleton().loadOperationActivityDialog(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public /* synthetic */ void m39385r() {
        new Thread(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$MainActivity$S9be3kKfeVMVkIdvghpu3CPxs0k
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.this.m39384s();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public /* synthetic */ void m39384s() {
        m39397g();
        C10680c.m36337a((Activity) this, true, (Callback.SampleCallback<String>) null);
        m39404d();
        C9989d.m38529a();
        C10633an.m36595a().m36580a(C8911g.f29016Z, false);
        this.f32500I = new ComponentCallbacks2C10644av(BaseApplication.application());
        m39391l();
        m39390m();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        ShortVideoHomeFragment shortVideoHomeFragment = this.f32513k;
        if (shortVideoHomeFragment != null && shortVideoHomeFragment.mo36858a()) {
            return;
        }
        if (this.f32496D) {
            C8932e.m41310b();
            C10537c.m36870a((ResponseObserver) this);
            C8932e.m41312a(C9025c.C9065e.f29916a, C9025c.C9065e.f29917b, C9025c.C9065e.f29918c);
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            C10680c.m36262v();
            return;
        }
        C10650ay.m36466a("再按一次退出程序", 0);
        this.f32496D = true;
        C10647ax.m36480a().m36479a(2, new C10647ax.AbstractC10649a() { // from class: com.one.cucumber.ui.main.MainActivity.17
            @Override // com.one.cucumber.utils.C10647ax.AbstractC10649a
            /* renamed from: a */
            public void mo36473a(int i) {
            }

            @Override // com.one.cucumber.utils.C10647ax.AbstractC10649a
            /* renamed from: a */
            public void mo36474a() {
                MainActivity.this.f32496D = false;
            }
        });
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32526z = (TextView) findViewById(C8607R.C8610id.tv_news);
        this.f32518r = (NoScrollViewPager) findViewById(C8607R.C8610id.viewPager);
        this.f32519s = findViewById(C8607R.C8610id.bottom_divider);
        this.f32510h = (NestRadioGroup) findViewById(C8607R.C8610id.rg_tab);
        this.f32520t = (RadioButton) findViewById(C8607R.C8610id.rb_home);
        this.f32520t.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.MainActivity.18
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MainActivity.this.f32520t != null && MainActivity.this.f32520t.isChecked()) {
                    if (MainActivity.this.f32512j != null && !MainActivity.this.f32509R) {
                        MainActivity.this.f32512j.mo37239a();
                    }
                    MainActivity.this.f32509R = false;
                }
            }
        });
        this.f32521u = (RadioButton) findViewById(C8607R.C8610id.rb_short_video);
        this.f32522v = (RadioButton) findViewById(C8607R.C8610id.rb_live);
        this.f32523w = (RadioButton) findViewById(C8607R.C8610id.rb_game);
        this.f32493A = (ImageView) findViewById(C8607R.C8610id.iv_game_tip);
        this.f32493A.setVisibility(8);
        this.f32524x = (RadioButton) findViewById(C8607R.C8610id.rb_square);
        this.f32525y = (RadioButton) findViewById(C8607R.C8610id.rb_mine);
        this.f32499G = (ImageView) findViewById(C8607R.C8610id.img_attention_news);
    }

    /* renamed from: c */
    private void m39405c(boolean z) {
        ImageView imageView = this.f32493A;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_main;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C10670b.m36391a().m36387b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            int intExtra = intent.getIntExtra("action", -1);
            if (intExtra == 0 || intExtra == 1 || intExtra == 2 || intExtra == 3 || intExtra == 4 || intExtra == 5) {
                this.f32517o = intExtra;
                this.f32518r.setCurrentItem(this.f32517o, false);
                m39394i();
                return;
            } else if (intExtra == 100) {
                this.f32517o = 0;
                this.f32518r.setCurrentItem(this.f32517o, false);
                ShortVideoHomeFragment shortVideoHomeFragment = this.f32513k;
                if (shortVideoHomeFragment != null) {
                    shortVideoHomeFragment.m39309a(true);
                } else {
                    ShortVideoHomeFragment.f32653a = true;
                }
                m39394i();
                return;
            }
        }
        if (intent != null && intent.getExtras() != null) {
            MiPushMessage miPushMessage = (MiPushMessage) intent.getSerializableExtra(C16770w.f52692j);
            if (miPushMessage != null) {
                m39420a(miPushMessage);
            }
        } else if (intent != null && intent.getData() != null) {
            Uri data = intent.getData();
            String query = data.getQuery();
            if (query.equals(C10680c.m36263u() + ",VipPage")) {
                VipRechargeActivity.m38389a(this.mContext);
            } else if (data.getQuery().equals(C10680c.m36263u())) {
                WalletActivity.m38330a(this.mContext);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C10606a.m36738a().m36712f();
        C10670b.m36391a().m36385c();
        if (!(this.f32500I == null || getApplication() == null)) {
            this.f32500I.m36486a(getApplication());
        }
        m39389n();
        C10721u.m36064c(this);
        TomatoLiveSDK.getSingleton().onDestroyImmersionBar(this);
        LocalBroadcastManager.getInstance(this).unregisterReceiver(this.f32508Q);
    }

    /* renamed from: a */
    private void m39420a(MiPushMessage miPushMessage) {
        PushEntity pushEntity = new PushEntity(miPushMessage);
        if (pushEntity.getHome() != null) {
            this.f32517o = 1;
            this.f32518r.setCurrentItem(this.f32517o, false);
        } else if (pushEntity.getClassify() != null) {
            GridItem gridItem = new GridItem();
            gridItem.setClassId(Integer.parseInt(pushEntity.getClassify()));
            gridItem.setFilter(0);
            ClassifyActivity.m40173a(this.mContext, gridItem);
        } else if (pushEntity.getMovie() != null) {
            try {
                VideoPlayActivity.m37182a(this.mContext, Integer.parseInt(pushEntity.getMovie()));
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        } else if (!TextUtils.isEmpty(pushEntity.getNavigation()) && !TextUtils.isEmpty(pushEntity.getCls())) {
            NavActivity.m40359a(this.mContext, Integer.parseInt(pushEntity.getNavigation()), Integer.parseInt(pushEntity.getCls()), pushEntity.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m39399f() {
        ADBean a = C10606a.m36737a(11);
        if (a != null) {
            C11075n.m34787a().m34786a(this, a, new C11075n.AbstractC11079a() { // from class: com.one.cucumber.ui.main.MainActivity.19
                @Override // com.one.cucumber.widget.C11075n.AbstractC11079a
                /* renamed from: a */
                public void mo34782a() {
                }

                @Override // com.one.cucumber.widget.C11075n.AbstractC11079a
                /* renamed from: a */
                public void mo34781a(ADBean aDBean) {
                    if (!MainActivity.this.isFinishing()) {
                        C10606a.m36735a(MainActivity.this, aDBean);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m39428a() {
        if (this.f32505N == 1 && this.f32507P) {
            C11125w.m34562a(this, null, this.f32506O, getResources().getString(C8607R.string.sure), new DialogInterface.OnDismissListener() { // from class: com.one.cucumber.ui.main.MainActivity.20
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    MainActivity.this.m39415b();
                }
            }, new C11125w.AbstractC11131a() { // from class: com.one.cucumber.ui.main.MainActivity.21
                @Override // com.one.cucumber.widget.C11125w.AbstractC11131a
                /* renamed from: a */
                public void mo34555a(ADBean aDBean) {
                    if (aDBean != null && MainActivity.this.f32512j != null && MainActivity.this.f32512j.m41009d() != null) {
                        MainActivity.this.f32512j.m41009d().touchAd(aDBean);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.one.cucumber.ui.main.MainActivity$3] */
    /* renamed from: b */
    public void m39415b() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null || !C11999d.m31839a(l.getPhone())) {
            m39399f();
            new Thread() { // from class: com.one.cucumber.ui.main.MainActivity.3
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    MainActivity.this.m39408c();
                }
            }.start();
            return;
        }
        C11042g.m34865a(this, Boolean.valueOf(C10633an.m36595a().m36558l().getUserCls() == 2), new View.OnClickListener() { // from class: com.one.cucumber.ui.main.MainActivity.22
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, new DialogInterface.OnDismissListener() { // from class: com.one.cucumber.ui.main.MainActivity.2
            /* JADX WARN: Type inference failed for: r1v2, types: [com.one.cucumber.ui.main.MainActivity$2$1] */
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                MainActivity.this.m39399f();
                new Thread() { // from class: com.one.cucumber.ui.main.MainActivity.2.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        MainActivity.this.m39408c();
                    }
                }.start();
            }
        });
    }

    /* renamed from: c */
    public void m39408c() {
        int b = C10633an.m36595a().m36577b("checkOldVersion");
        List<C3669c.C3670a> t = C3669c.m58731t();
        final ArrayList arrayList = new ArrayList();
        final int s = C10680c.m36267s();
        if (b != s) {
            String u = C10680c.m36263u();
            final String b2 = C10680c.m36314b(this);
            for (int i = 0; i < t.size(); i++) {
                if (!t.get(i).m58718b()) {
                    for (String str : C10680c.f36273a) {
                        if (str.equals(t.get(i).m58716c()) && !str.equals(u)) {
                            AppinfoBean appinfoBean = new AppinfoBean();
                            appinfoBean.setAppName(t.get(i).m58714d());
                            appinfoBean.setAppPackageName(t.get(i).m58716c());
                            appinfoBean.setType(1);
                            if (s > t.get(i).m58711f()) {
                                arrayList.add(appinfoBean);
                            }
                        }
                    }
                }
            }
            if (arrayList.size() != 0) {
                runOnUiThread(new Runnable() { // from class: com.one.cucumber.ui.main.MainActivity.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C10633an.m36595a().m36584a("checkOldVersion", s);
                        C11042g.m34867a(MainActivity.this, new AbstractC10556h() { // from class: com.one.cucumber.ui.main.MainActivity.4.1
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                                MainActivity.this.m39417a(arrayList);
                            }
                        }, new AbstractC10556h() { // from class: com.one.cucumber.ui.main.MainActivity.4.2
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                            }
                        }, null, MainActivity.this.getString(C8607R.string.check_old_package_title), String.format(MainActivity.this.getString(C8607R.string.check_old_package_content), b2), MainActivity.this.getString(C8607R.string.txt_uninstall), MainActivity.this.getString(C8607R.string.cancel), false);
                    }
                });
            }
        }
    }

    /* renamed from: d */
    private void m39402d(boolean z) {
        if (z) {
            this.f32510h.setBackgroundResource(C8607R.color.dd_page_bg);
        } else {
            this.f32510h.setBackgroundResource(C8607R.color.dd_short_video_bg);
        }
    }

    /* renamed from: d */
    public void m39404d() {
        if (this.f32512j == null) {
            this.f32512j = new HomeFragment();
        }
        if (this.f32513k == null) {
            this.f32513k = new ShortVideoHomeFragment();
        }
        if (this.f32514l == null) {
            this.f32514l = new LiveHomeFragment();
        }
        if (this.f32495C == null) {
            this.f32495C = HomeTabGameFragment.m41216a();
            this.f32495C.setOnGameStateListener(this);
        }
        if (this.f32515m == null) {
            this.f32515m = new SquareTabFragment();
        }
        if (this.f32516n == null) {
            this.f32516n = new MineTabFragment();
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$MainActivity$7VARmUSyzKqIkKW1UgNjdJD2u38
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.this.m39386q();
            }
        });
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$MainActivity$uzHQka582a-Z1BXIyIDRipgWIls
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.this.m39387p();
            }
        }, 10000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public /* synthetic */ void m39386q() {
        this.f32511i.add(this.f32513k);
        this.f32511i.add(this.f32512j);
        this.f32511i.add(this.f32514l);
        this.f32511i.add(this.f32495C);
        this.f32511i.add(this.f32515m);
        this.f32511i.add(this.f32516n);
        this.f32494B.notifyDataSetChanged();
        this.f32518r.setOffscreenPageLimit(this.f32511i.size());
        this.f32510h.setOnCheckedChangeListener(new NestRadioGroup.AbstractC11073b() { // from class: com.one.cucumber.ui.main.-$$Lambda$MainActivity$VnE2tqKAtNf5HxHqb4aXdnDXg1k
            @Override // com.one.cucumber.widget.main.NestRadioGroup.AbstractC11073b
            public final void onCheckedChanged(NestRadioGroup nestRadioGroup, int i) {
                MainActivity.this.m39421a(nestRadioGroup, i);
            }
        });
        C10633an.m36595a().m36584a(C8911g.f29020aC, -1);
        if (C10633an.m36595a().m36577b(C8911g.f29029aL) == 1) {
            this.f32499G.setVisibility(0);
        }
        TomatoLiveSDK.getSingleton().initAnim();
        C7741b.m43971f(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39421a(NestRadioGroup nestRadioGroup, int i) {
        this.f32519s.setVisibility(0);
        C7741b.m43971f(this);
        this.f32509R = i == C8607R.C8610id.rb_home;
        if (i == C8607R.C8610id.rb_home) {
            if (this.f32504M) {
                C10624ag.m36660a("TCTT", "在一级页面是否触发刷新关注页面");
                C10721u.m36063d(new RefreshUploadVideoDataEvent(2));
            }
            m39402d(true);
            this.f32517o = 1;
            C8932e.m41311a("首页", C9025c.C9089w.C9093d.f30006a, "首页");
        } else if (i == C8607R.C8610id.rb_short_video) {
            this.f32519s.setVisibility(8);
            m39402d(false);
            this.f32517o = 0;
            C10633an.m36595a().m36584a(C8911g.f29029aL, 0);
            this.f32499G.setVisibility(8);
            C8932e.m41311a("首页", C9025c.C9089w.C9093d.f30006a, "短视频");
        } else if (i == C8607R.C8610id.rb_live) {
            m39402d(true);
            C7741b.m43973e(this);
            this.f32517o = 2;
            C8932e.m41311a("首页", C9025c.C9089w.C9093d.f30006a, C9025c.C9089w.C9093d.f30012g);
        } else if (i == C8607R.C8610id.rb_game) {
            m39402d(true);
            C10721u.m36063d(new CloseSmallVideoPlayingEvent(true));
            this.f32517o = 3;
            C8932e.m41311a("首页", C9025c.C9089w.C9093d.f30006a, C9025c.C9089w.C9093d.f30009d);
        } else if (i == C8607R.C8610id.rb_square) {
            m39402d(true);
            C10721u.m36063d(new CloseSmallVideoPlayingEvent(true));
            this.f32517o = 4;
            C8932e.m41311a("首页", C9025c.C9089w.C9093d.f30006a, "发现");
        } else if (i == C8607R.C8610id.rb_mine) {
            this.f32526z.setVisibility(4);
            m39402d(true);
            C10721u.m36063d(new CloseSmallVideoPlayingEvent(true));
            this.f32517o = 5;
            C8932e.m41311a("首页", C9025c.C9089w.C9093d.f30006a, "我的");
        }
        this.f32518r.setCurrentItem(this.f32517o, false);
        if (this.f32517o != 0) {
            C10721u.m36063d(new ChangeShortVideoStateEvent(2));
        } else {
            C10721u.m36063d(new ChangeShortVideoStateEvent(1));
        }
        if (this.f32517o != 1) {
            C10721u.m36063d(new RefreshVideoList(true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public /* synthetic */ void m39387p() {
        C8866a.m41471a().execute(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$fPgrby0CRdd0-lv6p0PqA0kj7X8
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.this.m39401e();
            }
        });
        long c = C10633an.m36595a().m36572c(C8911g.f29040aa);
        if (c <= 0) {
            C10633an.m36595a().m36583a(C8911g.f29040aa, System.currentTimeMillis());
        } else if (System.currentTimeMillis() - c > f32483H.longValue()) {
            C10723w.m36039a(C10723w.m36018f().getPath(), true);
            C10633an.m36595a().m36583a(C8911g.f29040aa, System.currentTimeMillis());
        }
    }

    /* renamed from: g */
    private void m39397g() {
        getSharedPreferences("Launcher", 0).edit().putBoolean("Launcher", false).apply();
    }

    /* renamed from: h */
    private void m39395h() {
        this.f32518r.setCanScroll(false);
        this.f32511i.clear();
        if (this.f32494B == null) {
            this.f32494B = new TabFragmentAdapter(getSupportFragmentManager(), this.f32511i, null);
            this.f32518r.setAdapter(this.f32494B);
        }
        this.f32518r.setCurrentItem(this.f32517o, false);
        m39394i();
        C7741b.m43971f(this);
    }

    /* renamed from: i */
    private void m39394i() {
        int i = this.f32517o;
        if (i == 0) {
            this.f32521u.setChecked(true);
        } else if (i == 1) {
            this.f32520t.setChecked(true);
        } else if (i == 2) {
            this.f32522v.setChecked(true);
        } else if (i == 3) {
            this.f32523w.setChecked(true);
        } else if (i == 4) {
            this.f32524x.setChecked(true);
        } else if (i == 5) {
            this.f32525y.setChecked(true);
        }
    }

    public void onEventMainThread(JumpEvent jumpEvent) {
        this.f32517o = 4;
        m39394i();
    }

    public void onEventMainThread(MainEvent mainEvent) {
        if (mainEvent.what == 1001) {
            this.f32517o = 1;
            m39394i();
        } else if (mainEvent.what == 1002) {
            this.f32517o = 2;
            m39394i();
        } else if (mainEvent.what == 1003) {
            this.f32517o = 5;
            m39394i();
        }
    }

    /* renamed from: j */
    private void m39393j() {
        C8940b.m41304b(C8915i.f29180aw, SysNoteBean.class).m41253a(new RequestCallback<SysNoteBean>() { // from class: com.one.cucumber.ui.main.MainActivity.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<SysNoteBean> baseModel2, boolean z) {
                MainActivity.this.f32506O = baseModel2.dataList;
                if (MainActivity.this.f32506O != null && MainActivity.this.f32506O.size() > 0) {
                    MainActivity.this.f32507P = true;
                    MainActivity.this.m39428a();
                }
            }
        });
    }

    /* renamed from: a */
    private void m39419a(String str) {
        C8940b.m41302c(C8915i.f29373s, LabelSearchList.class).m41250a("equiId", C10620ad.m36684a()).m41250a("apps", str).m41253a(new C97446());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.main.MainActivity$6 */
    /* loaded from: classes4.dex */
    public class C97446 extends RequestCallback<LabelSearchList> {
        C97446() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m39383a() {
            C3705v.m58132a(MainActivity.this.f32497E, MainActivity.this.f32498F);
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onSuccess(BaseModel2<LabelSearchList> baseModel2, boolean z) {
            C8866a.m41471a().execute(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$MainActivity$6$qVX_gEC_f7RdS71-himUUjazHHM
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.C97446.this.m39383a();
                }
            });
        }
    }

    /* renamed from: e */
    public void m39401e() {
        List<C3669c.C3670a> t = C3669c.m58731t();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < t.size(); i++) {
            if (!t.get(i).m58718b()) {
                AppinfoBean appinfoBean = new AppinfoBean();
                appinfoBean.setAppName(t.get(i).m58714d());
                appinfoBean.setAppPackageName(t.get(i).m58716c());
                appinfoBean.setType(1);
                arrayList.add(appinfoBean);
            }
        }
        this.f32497E = new File(getFilesDir() + "/cucumber.txt");
        if (C3706w.m58090a(this.f32497E)) {
            String b = C3705v.m58116b(this.f32497E);
            ArrayList arrayList2 = new ArrayList();
            HashMap<String, AppinfoBean> b2 = m39410b(arrayList);
            HashMap<String, AppinfoBean> b3 = m39410b((List) BaseApplication.getGson().fromJson(b, new TypeToken<List<AppinfoBean>>() { // from class: com.one.cucumber.ui.main.MainActivity.7
            }.getType()));
            for (Map.Entry<String, AppinfoBean> entry : b2.entrySet()) {
                String key = entry.getKey();
                if (!b3.containsKey(key)) {
                    AppinfoBean appinfoBean2 = b2.get(key);
                    appinfoBean2.setType(1);
                    arrayList2.add(appinfoBean2);
                }
            }
            for (Map.Entry<String, AppinfoBean> entry2 : b3.entrySet()) {
                String key2 = entry2.getKey();
                if (!b2.containsKey(key2)) {
                    AppinfoBean appinfoBean3 = b3.get(key2);
                    appinfoBean3.setType(-1);
                    arrayList2.add(appinfoBean3);
                }
            }
            if (arrayList2.size() != 0) {
                String json = BaseApplication.getGson().toJson(arrayList2, new TypeToken<List<AppinfoBean>>() { // from class: com.one.cucumber.ui.main.MainActivity.8
                }.getType());
                this.f32498F = BaseApplication.getGson().toJson(arrayList, new TypeToken<List<AppinfoBean>>() { // from class: com.one.cucumber.ui.main.MainActivity.9
                }.getType());
                m39419a(json);
                return;
            }
            return;
        }
        this.f32498F = BaseApplication.getGson().toJson(arrayList, new TypeToken<List<AppinfoBean>>() { // from class: com.one.cucumber.ui.main.MainActivity.10
        }.getType());
        m39419a(this.f32498F);
    }

    /* renamed from: a */
    public void m39417a(List<AppinfoBean> list) {
        Iterator<AppinfoBean> it2 = list.iterator();
        while (it2.hasNext()) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.DELETE");
            intent.setData(Uri.parse("package:" + it2.next().getAppPackageName()));
            startActivity(intent);
        }
    }

    /* renamed from: b */
    public HashMap<String, AppinfoBean> m39410b(List<AppinfoBean> list) {
        HashMap<String, AppinfoBean> hashMap = new HashMap<>();
        for (int i = 0; i < list.size(); i++) {
            AppinfoBean appinfoBean = list.get(i);
            hashMap.put(appinfoBean.getAppPackageName(), appinfoBean);
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m39392k() {
        C8940b.m41305b(C8915i.f29235by).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.main.MainActivity.11
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                C10650ay.m36464b(baseModel2.msg, 1);
            }
        });
    }

    /* renamed from: l */
    private void m39391l() {
        C10633an.m36595a().m36582a(C8911g.f29059at, "");
        C10633an.m36595a().m36584a(C8911g.f29060au, -99);
    }

    /* renamed from: m */
    private void m39390m() {
        this.f32501J.m17132a();
        this.f32501J.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, this.f32502K, TimeUnit.MILLISECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.ui.main.MainActivity.13
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                C8932e.m41310b();
            }
        }));
    }

    /* renamed from: n */
    private void m39389n() {
        C17788a aVar = this.f32501J;
        if (aVar != null) {
            aVar.m17132a();
        }
    }

    public void onEventMainThread(RewardEvent rewardEvent) {
        this.f32503L = C10633an.m36595a().m36558l();
    }

    public void onEventMainThread(IsAttentionPageEvent isAttentionPageEvent) {
        if (isAttentionPageEvent != null) {
            this.f32504M = isAttentionPageEvent.isAttentionPage;
        }
    }

    /* renamed from: b */
    public void m39409b(boolean z) {
        if (this.f32526z.isEnabled()) {
            int i = 0;
            this.f32526z.setEnabled(false);
            TextView textView = this.f32526z;
            if (!z) {
                i = 4;
            }
            textView.setVisibility(i);
        }
    }

    public void onEventMainThread(Message message) {
        if (message.what == 1001 && !C10633an.m36595a().m36574b(C8911g.f29043ad, true)) {
            this.f32526z.setVisibility(message.arg1 == 0 ? 4 : 0);
        }
    }

    public void onEventMainThread(AttentionEvent attentionEvent) {
        if (C10537c.m36867b(this)) {
            m39418a(attentionEvent.getInviteCode(), attentionEvent.attention());
        }
    }

    /* renamed from: a */
    private void m39418a(final String str, final boolean z) {
        C10721u.m36063d(new AttentionChangedEvent(str, z));
        C8940b.m41302c(C8915i.f29206bV, String.class).m41250a("attentionInviteCode", str).m41250a("type", Integer.valueOf(z ? 1 : 0)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.main.MainActivity.14
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z2) {
                C10721u.m36062e(new AttentionChangedEvent(str, z));
                if (z) {
                    C10650ay.m36465b(C8607R.string.attention_success, 1);
                } else {
                    C10650ay.m36465b(C8607R.string.cancel_attention_success, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                C10721u.m36062e(new AttentionChangedEvent(str, !z));
                if (z) {
                    C10650ay.m36465b(C8607R.string.cancel_attention_failed, 1);
                } else {
                    C10650ay.m36465b(C8607R.string.attention_failed, 1);
                }
            }
        });
    }

    @Override // com.one.cucumber.game.p288ui.HomeTabGameFragment.AbstractC8983b
    /* renamed from: a */
    public void mo39416a(boolean z) {
        m39405c(z);
    }

    /* renamed from: o */
    private void m39388o() {
        C8940b.m41304b(C8915i.f29358eo, GameNoticeBean.class).m41253a(new RequestCallback<GameNoticeBean>() { // from class: com.one.cucumber.ui.main.MainActivity.15
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameNoticeBean> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    boolean z2 = false;
                    GameNoticeBean gameNoticeBean = baseModel2.dataList.get(0);
                    if (gameNoticeBean != null) {
                        MainActivity mainActivity = MainActivity.this;
                        if (gameNoticeBean.getActivitySwitch() == 1) {
                            z2 = true;
                        }
                        mainActivity.mo39416a(z2);
                        return;
                    }
                    MainActivity.this.mo39416a(false);
                }
            }
        });
    }
}
