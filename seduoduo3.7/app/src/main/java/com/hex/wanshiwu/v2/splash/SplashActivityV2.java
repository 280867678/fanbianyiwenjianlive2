package com.hex.wanshiwu.v2.splash;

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
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.util.SystemUtil;
import com.hex.wanshiwu.abs.ui.VUiKit;
import com.hex.wanshiwu.v2.main.MainActivityV2;
import com.hex.wanshiwu.v2.permission.PermissionManager;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.CommonUtils;
import com.hex.wanshiwu.v2.util.ImgPathUtils;
import com.hex.wanshiwu.v2.util.PMUtil;
import com.hex.wanshiwu.v2.util.Sig;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.v2.widget.TimerCountdownView;
import com.hex.wanshiwu.util.GlideUtil;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import org.jdeferred.DoneCallback;
import p013c.p059c.p060a.p072g.p313f.RunnableC2473a;

/* renamed from: com.hex.wanshiwu.v2.splash.SplashActivityV2 */
/* loaded from: classes2.dex */
public class SplashActivityV2 extends AppCompatActivity {

    /* renamed from: s */
    public static final String f32277s = "SplashActivityV2";
    public ImageView splashImgView;
    public TimerCountdownView timerCountdownView;

    /* renamed from: u */
    public Unbinder f32280u;

    /* renamed from: w */
    public String f32282w;

    /* renamed from: x */
    public String f32283x;

    /* renamed from: z */
    public PermissionManager f32285z;

    /* renamed from: t */
    public SPRepo f32279t = SPRepo.m9034S();

    /* renamed from: v */
    public MsgHandler f32281v = new MsgHandler(this);

    /* renamed from: y */
    public boolean f32284y = false;

    /* renamed from: A */
    public PermissionManager.CheckListener f32278A = new PermissionManager.CheckListener() { // from class: com.hex.wanshiwu.v2.splash.SplashActivityV2.1
        @Override // com.hex.wanshiwu.p345v2.permission.PermissionManager.CheckListener
        /* renamed from: a */
        public void mo8937a() {
            ToastUtil.m8894a(SplashActivityV2.this, "应用缺少必要的权限！请点击\"权限\"，打开所需要的所有权限。");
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

        @Override // com.hex.wanshiwu.p345v2.permission.PermissionManager.CheckListener
        /* renamed from: b */
        public void mo8936b() {
            SplashActivityV2.this.m8946c();
        }
    };

    /* renamed from: com.hex.wanshiwu.v2.splash.SplashActivityV2$MsgHandler */
    /* loaded from: classes2.dex */
    static class MsgHandler extends Handler {

        /* renamed from: a */
        public WeakReference<SplashActivityV2> f32286a;

        public MsgHandler(SplashActivityV2 splashActivityV2) {
            this.f32286a = new WeakReference<>(splashActivityV2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            SplashActivityV2 splashActivityV2 = this.f32286a.get();
            if (splashActivityV2 != null) {
                int i = message.what;
                if (i == 1000) {
                    splashActivityV2.m8942h();
                } else if (i == 1001) {
                    SystemUtil.m31506a(splashActivityV2, (String) message.obj);
                }
            }
        }
    }

    /* renamed from: g */
    public final boolean m8943g() {
        List<String> a = PMUtil.m8923a();
        Iterator<String> it = a.iterator();
        while (it.hasNext()) {
            String str = f32277s;
            Log.d(str, "install pkg name " + it.next());
        }
        String str2 = a.get(a.size() - 1);
        if ("com.aiyouni.sdd67".equals(str2) || !CommonUtils.m8927a(str2)) {
            return false;
        }
        Toast.makeText(this, "启动新平台", 0).show();
        return true;
    }

    /* renamed from: h */
    public final void m8942h() {
        startActivity(MainActivityV2.Companion.m14482a(this));
        finish();
    }

    /* renamed from: i */
    public final void m8941i() {
        this.timerCountdownView.setVisibility(0);
        this.timerCountdownView.setOnClickListener(new View.OnClickListener() { // from class: com.hex.wanshiwu.v2.splash.SplashActivityV2.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SplashActivityV2.this.timerCountdownView.m8819a();
                SplashActivityV2.this.f32281v.sendEmptyMessage(1000);
                SplashActivityV2.this.timerCountdownView.setClickable(false);
            }
        });
        this.timerCountdownView.setMaxTime(this.f32279t.m9009g());
        this.timerCountdownView.m8813b();
        this.timerCountdownView.m8817a(new TimerCountdownView.CountdownTimerListener() { // from class: com.hex.wanshiwu.v2.splash.SplashActivityV2.5
            @Override // com.hex.wanshiwu.p345v2.widget.TimerCountdownView.CountdownTimerListener
            /* renamed from: a */
            public void mo8805a(int i) {
            }

            @Override // com.hex.wanshiwu.p345v2.widget.TimerCountdownView.CountdownTimerListener
            /* renamed from: a */
            public void mo8804a(boolean z) {
                if (z) {
                    SplashActivityV2.this.f32284y = true;
                    TimerCountdownView timerCountdownView = SplashActivityV2.this.timerCountdownView;
                    if (timerCountdownView != null) {
                        timerCountdownView.m8819a();
                    }
                    if (TextUtils.isEmpty(SplashActivityV2.this.f32283x)) {
                        SplashActivityV2.this.m8942h();
                    }
                }
            }
        });
    }

    /* renamed from: j */
    public final void m8940j() {
        VUiKit.m14977a().m347b(RunnableC2473a.f8603a).mo326b(new DoneCallback<Void>() { // from class: com.hex.wanshiwu.v2.splash.SplashActivityV2.2
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo314a(Void r1) {
            }
        });
    }

    /* renamed from: l */
    public final void m8938l() {
        if (this.f32279t.m9029X()) {
            this.f32282w = ImgPathUtils.m8924a(this.f32279t.m9057F());
            this.f32283x = this.f32279t.m9059E();
            GlideUtil.m14700b(this, this.splashImgView, this.f32282w);
            if (!TextUtils.isEmpty(this.f32283x)) {
                this.splashImgView.setOnClickListener(new View.OnClickListener() { // from class: com.hex.wanshiwu.v2.splash.SplashActivityV2.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        SplashActivityV2.this.timerCountdownView.m8819a();
                        SplashActivityV2.this.f32281v.sendEmptyMessageDelayed(1000, 100L);
                        Message obtain = Message.obtain();
                        obtain.what = 1001;
                        obtain.obj = SplashActivityV2.this.f32283x;
                        SplashActivityV2.this.f32281v.sendMessageDelayed(obtain, 500L);
                    }
                });
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_splash_v2);
        Log.d("FA", "uploading data: com.aiyouni.sdd67:" + Sig.m8896a(this));
        this.f32280u = ButterKnife.m36115a(this);
        this.f32285z = new PermissionManager(this, this.f32278A);
        this.f32285z.m9153b();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        TimerCountdownView timerCountdownView = this.timerCountdownView;
        if (timerCountdownView != null) {
            timerCountdownView.m8819a();
        }
        MsgHandler msgHandler = this.f32281v;
        if (msgHandler != null) {
            msgHandler.removeCallbacksAndMessages(null);
        }
        this.f32280u.mo8934a();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        this.f32285z.m9156a(i, strArr, iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m8946c() {
        if (m8943g()) {
            finish();
            return;
        }
        m8940j();
        m8938l();
        m8941i();
    }
}
