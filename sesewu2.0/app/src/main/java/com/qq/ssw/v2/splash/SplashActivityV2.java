package com.qq.ssw.v2.splash;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import com.qq.ssw.v2.main.MainActivityV2;
import com.qq.ssw.v2.widget.TimerCountdownView;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p048as.CompletableFromRunnable;
import tencent.p077bq.CommonUtils;
import tencent.p302j.ActivityC2501f;
import tencent.p332jt.C2793i0;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p362ks.Schedulers;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p614t1.AwesomeOneBtnDialog;
import tencent.p614t1.View$OnClickListenerC5388c;
import tencent.p624tb.RetrofitClient;
import tencent.p669up.C5648b;
import tencent.p669up.PermissionManager;
import tencent.p676v1.C5708a;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p824zp.C7286c;
import tencent.p824zp.C7290g;
import tencent.p824zp.RunnableC7287d;
import tencent.p824zp.View$OnClickListenerC7285b;
import tencent.p824zp.View$OnClickListenerC7288e;
import tencent.p824zp.View$OnClickListenerC7289f;

/* renamed from: com.qq.ssw.v2.splash.SplashActivityV2 */
/* loaded from: classes.dex */
public class SplashActivityV2 extends ActivityC2501f {

    /* renamed from: w */
    public static final String f3119w = SplashActivityV2.class.getSimpleName();

    /* renamed from: n */
    public TimerCountdownView f3120n;

    /* renamed from: o */
    public ImageView f3121o;

    /* renamed from: p */
    public View f3122p;

    /* renamed from: s */
    public String f3125s;

    /* renamed from: t */
    public String f3126t;

    /* renamed from: v */
    public C5648b f3128v;

    /* renamed from: q */
    public SPRepo f3123q = SPRepo.m1193e();

    /* renamed from: r */
    public HandlerC0538b f3124r = new HandlerC0538b(this);

    /* renamed from: u */
    public final C5648b.AbstractC5649a f3127u = new C0537a();

    /* renamed from: com.qq.ssw.v2.splash.SplashActivityV2$a */
    /* loaded from: classes.dex */
    public class C0537a implements C5648b.AbstractC5649a {
        public C0537a() {
        }

        /* renamed from: a */
        public void m11358a() {
            SplashActivityV2 splashActivityV2 = SplashActivityV2.this;
            String str = SplashActivityV2.f3119w;
            Objects.requireNonNull(splashActivityV2);
            ArrayList arrayList = (ArrayList) XJUtil.m3461q();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Log.d(SplashActivityV2.f3119w, "install pkg name " + ((String) it.next()));
            }
            boolean z = true;
            String str2 = (String) arrayList.get(arrayList.size() - 1);
            if (!"com.qq.ssw6".equals(str2) && CommonUtils.m9645a(str2)) {
                Toast.makeText(splashActivityV2, "启动新平台", 0).show();
            } else {
                z = false;
            }
            if (z) {
                splashActivityV2.finish();
                return;
            }
            splashActivityV2.findViewById(R.id.host_checking_ui).setOnClickListener(new View$OnClickListenerC7285b(splashActivityV2));
            Objects.requireNonNull(splashActivityV2.f3123q);
            if (SPRepo.f25592c.m9644a("sp_key_is_show_splash_ad", Boolean.TRUE).booleanValue()) {
                Objects.requireNonNull(splashActivityV2.f3123q);
                splashActivityV2.f3125s = XJUtil.m3476b(SPRepo.f25592c.f6189a.getString("sp_key_splash_img", ""));
                Objects.requireNonNull(splashActivityV2.f3123q);
                splashActivityV2.f3126t = SPRepo.f25592c.f6189a.getString("sp_key_splash_href", "");
                GlideUtil.m2233b(splashActivityV2, splashActivityV2.f3121o, splashActivityV2.f3125s);
                if (!TextUtils.isEmpty(splashActivityV2.f3126t)) {
                    splashActivityV2.f3121o.setOnClickListener(new View$OnClickListenerC7288e(splashActivityV2));
                }
            }
            splashActivityV2.f3122p.setVisibility(0);
            new CompletableFromRunnable(new RunnableC7287d(splashActivityV2)).m3729d(Schedulers.f12965b).m3732a(AndroidSchedulers.m3436a()).m3731b(new C7286c(splashActivityV2));
        }
    }

    /* renamed from: com.qq.ssw.v2.splash.SplashActivityV2$b */
    /* loaded from: classes.dex */
    public static class HandlerC0538b extends Handler {

        /* renamed from: a */
        public WeakReference<SplashActivityV2> f3129a;

        public HandlerC0538b(SplashActivityV2 splashActivityV2) {
            this.f3129a = new WeakReference<>(splashActivityV2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            SplashActivityV2 splashActivityV2 = this.f3129a.get();
            if (splashActivityV2 != null) {
                int i = message.what;
                if (i == 1000) {
                    String str = SplashActivityV2.f3119w;
                    C5964j.m2153e(splashActivityV2, UContent.f3484Q);
                    splashActivityV2.startActivity(new Intent(splashActivityV2, MainActivityV2.class));
                    splashActivityV2.finish();
                } else if (i == 1001) {
                    C5708a.m2935B0(splashActivityV2, (String) message.obj);
                }
            }
        }
    }

    /* renamed from: A */
    public static boolean m11360A(SplashActivityV2 splashActivityV2, String str) {
        Objects.requireNonNull(splashActivityV2);
        try {
            Request.C2780a aVar = new Request.C2780a();
            aVar.m7657f(str + "/cli/sys/check");
            aVar.f12106c.m7598a("User-Agent", "Iphone15-ssw-510");
            C2793i0 b = ((RealCall) OkHttpUtils.m3801A().mo7644a(aVar.m7662a())).m7667b();
            String W = b.f12177g.m7634W();
            b.close();
            return new JSONObject(W).getInt("code") == 200;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: z */
    public static void m11359z(SplashActivityV2 splashActivityV2) {
        splashActivityV2.f3120n.setVisibility(0);
        splashActivityV2.f3120n.setOnClickListener(new View$OnClickListenerC7289f(splashActivityV2));
        TimerCountdownView timerCountdownView = splashActivityV2.f3120n;
        Objects.requireNonNull(splashActivityV2.f3123q);
        timerCountdownView.setMaxTime(Math.max(SPRepo.f25592c.f6189a.getInt("sp_key_count_down_time", 3), 3));
        TimerCountdownView timerCountdownView2 = splashActivityV2.f3120n;
        timerCountdownView2.invalidate();
        timerCountdownView2.f3151q.sendEmptyMessageDelayed(1, timerCountdownView2.f3142h);
        splashActivityV2.f3120n.f3143i = new C7290g(splashActivityV2);
    }

    @Override // tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_splash_v2);
        Request.C2780a aVar = new Request.C2780a();
        aVar.m7657f(SPRepo.m1193e().m1197a() + "/client/sys/adshow");
        ((RealCall) RetrofitClient.f20599b.mo7644a(aVar.m7662a())).m7668a(new tencent.p824zp.SplashActivityV2(this));
        this.f3120n = (TimerCountdownView) findViewById(R.id.timer_count_down);
        this.f3121o = (ImageView) findViewById(R.id.splash_ad_view);
        this.f3122p = findViewById(R.id.host_checking_ui);
        StringBuilder T = outline.m3646T("uploading data: com.qq.ssw6:");
        T.append(XJUtil.m3485A(this));
        Log.d("FA", T.toString());
        C5648b bVar = new C5648b(this, this.f3127u);
        this.f3128v = bVar;
        String[] a = bVar.m3008a();
        if (a == null || a.length == 0) {
            ((C0537a) bVar.f21547b).m11358a();
            return;
        }
        AwesomeOneBtnDialog hVar = new AwesomeOneBtnDialog(bVar.f21546a.get());
        hVar.m3420f("欢迎使用涩涩屋");
        hVar.m3421e("我们需要您赋予以下权限，以保障您的使用体验\n 访问存储权限： 视频及图片需要保存到手机中");
        hVar.m3418h("我知道了");
        hVar.f20447f.setOnClickListener(new View$OnClickListenerC5388c(new PermissionManager(bVar), hVar));
        hVar.m3422d(false);
        hVar.m3419g();
    }

    @Override // tencent.p302j.ActivityC2501f, tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onDestroy() {
        TimerCountdownView timerCountdownView = this.f3120n;
        if (timerCountdownView != null) {
            timerCountdownView.m11357a();
        }
        HandlerC0538b bVar = this.f3124r;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages(null);
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.qq.ssw.v2.splash.SplashActivityV2$a] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.qq.ssw.v2.splash.SplashActivityV2, android.app.Activity] */
    @Override // tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        C5648b bVar = this.f3128v;
        Objects.requireNonNull(bVar);
        if (i == 1024) {
            if (!(iArr == null || iArr.length == 0)) {
                for (int i2 : iArr) {
                    if (i2 == -1) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (z) {
                ((C0537a) bVar.f21547b).m11358a();
                return;
            }
        }
        C0537a aVar = (C0537a) bVar.f21547b;
        Toast.makeText(SplashActivityV2.this, "应用缺少必要的权限！请点击\"权限\"，打开所需要的所有权限。", 0).show();
        try {
            try {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.parse("package:" + SplashActivityV2.this.getPackageName()));
                SplashActivityV2.this.startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            SplashActivityV2.this.finish();
        }
    }
}
