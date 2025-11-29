package com.junge.algorithmAide.Activity;

import a.b.c.i;
import a.b.c.j;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import b.c.a.a.y;
import com.junge.algorithmAide.MyApplication;
import com.junge.algorithmAide.R;
import com.junge.algorithmAide.bean.AppData;
import com.junge.algorithmAide.hook.Tools;

/* loaded from: classes.dex */
public class SplashActivity extends j {
    public boolean p = false;
    public Handler q = new b();

    /* loaded from: classes.dex */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            SplashActivity.this.finish();
        }
    }

    /* loaded from: classes.dex */
    public class b extends Handler {

        /* loaded from: classes.dex */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ AppData f2870b;

            public a(AppData appData) {
                this.f2870b = appData;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Uri parse = Uri.parse(this.f2870b.getDownloadUrl());
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(parse);
                SplashActivity.this.startActivity(intent);
                SplashActivity.this.finish();
            }
        }

        /* renamed from: com.junge.algorithmAide.Activity.SplashActivity$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0060b implements Runnable {
            public RunnableC0060b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Class<?> cls;
                SplashActivity splashActivity;
                boolean z = SplashActivity.this.getSharedPreferences("config", 0).getBoolean("accept", false);
                Intent intent = new Intent();
                if (z) {
                    splashActivity = SplashActivity.this;
                    cls = MainActivity.class;
                } else {
                    splashActivity = SplashActivity.this;
                    cls = UserAgreement.class;
                }
                intent.setClass(splashActivity, cls);
                SplashActivity.this.startActivity(intent);
                SplashActivity.this.finish();
            }
        }

        public b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            MyApplication.f2876c.getClass();
            AppData appData = MyApplication.f2877d;
            if (appData == null) {
                Toast.makeText(SplashActivity.this, "连接服务器失败，请重试", 1).show();
            } else if (appData.getVersion() > Tools.h(SplashActivity.this)) {
                i.a aVar = new i.a(SplashActivity.this);
                aVar.f40a.f1574d = "发现新版本";
                String updateMsg = appData.getUpdateMsg();
                AlertController.b bVar = aVar.f40a;
                bVar.f1576f = updateMsg;
                a aVar2 = new a(appData);
                bVar.f1577g = "下载";
                bVar.h = aVar2;
                bVar.k = false;
                aVar.a().show();
            } else {
                new Handler().postDelayed(new RunnableC0060b(), 500L);
            }
        }
    }

    @Override // a.b.c.j, a.l.a.e, androidx.activity.ComponentActivity, a.h.b.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_splash);
        if (Build.VERSION.SDK_INT >= 23) {
            Object obj = a.h.c.a.f770a;
            if (checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) != 0) {
                i.a aVar = new i.a(this);
                AlertController.b bVar = aVar.f40a;
                bVar.f1574d = "权限申请";
                bVar.f1576f = "为了保证app能够正常运行，请提供以下权限";
                bVar.k = false;
                y yVar = new y(this);
                bVar.f1577g = "确定";
                bVar.h = yVar;
                aVar.a().show();
                return;
            }
        }
        new b.c.a.f.a(this.q).start();
    }

    @Override // a.l.a.e, android.app.Activity, a.h.b.b.a
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            if (iArr[0] == 0) {
                this.p = true;
            } else {
                this.p = false;
            }
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (!this.p) {
            i.a aVar = new i.a(this);
            AlertController.b bVar = aVar.f40a;
            bVar.f1574d = "权限申请";
            bVar.f1576f = "权限申请被拒绝，程序无法正常使用，即将关闭";
            a aVar2 = new a();
            bVar.f1577g = "确定";
            bVar.h = aVar2;
            bVar.k = false;
            aVar.a().show();
            return;
        }
        new b.c.a.f.a(this.q).start();
    }

    @Override // a.l.a.e, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
