package tencent.p593sb;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.qq.ssw6.R;
import java.io.File;
import tencent.p048as.CompletableFromRunnable;
import tencent.p109cq.VAppData;
import tencent.p147e0.C1684g;
import tencent.p147e0.NotificationManagerCompat;
import tencent.p362ks.Schedulers;
import tencent.p438nb.DownInfo;
import tencent.p438nb.DownState;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p531qb.DownData;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;

/* compiled from: NotificationHelper.java */
/* renamed from: tencent.sb.d */
/* loaded from: classes.dex */
public class C5270d {

    /* renamed from: h */
    public static C5270d f20203h = new C5270d(AbstractApplicationC3661k.f15444c);

    /* renamed from: c */
    public NotificationManager f20206c;

    /* renamed from: d */
    public Context f20207d;

    /* renamed from: e */
    public C1684g f20208e;

    /* renamed from: f */
    public AbstractC5271a f20209f;

    /* renamed from: a */
    public boolean f20204a = false;

    /* renamed from: b */
    public int f20205b = 0;

    /* renamed from: g */
    public String f20210g = C5270d.class.getSimpleName();

    /* compiled from: NotificationHelper.java */
    /* renamed from: tencent.sb.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC5271a {
        /* renamed from: i */
        void mo3524i(DownInfo aVar);

        /* renamed from: n */
        void mo3523n(DownInfo aVar, Boolean bool);

        /* renamed from: u */
        void mo3522u(int i, DownInfo aVar);
    }

    public C5270d(Context context) {
        this.f20207d = context;
        m3526c().createNotificationChannel(new NotificationChannel("wanshiwu_app", XJUtil.m3484B(R.string.app_name) + "应用下载", 3));
    }

    /* renamed from: a */
    public void m3528a() {
        m3526c().cancel(0);
        this.f20204a = false;
        this.f20205b = 0;
    }

    /* renamed from: b */
    public final C1684g m3527b(String str, String str2, boolean z) {
        if (this.f20208e == null || z) {
            this.f20208e = new C1684g(this.f20207d.getApplicationContext(), "wanshiwu_app");
        }
        C1684g gVar = this.f20208e;
        gVar.f8146p.tickerText = C1684g.m8980b("下载通知");
        gVar.f8135e = C1684g.m8980b(str2);
        gVar.f8136f = C1684g.m8980b(str);
        gVar.f8146p.icon = R.drawable.ic_launcher;
        gVar.m8979c(16, true);
        gVar.m8979c(8, true);
        gVar.f8146p.when = System.currentTimeMillis();
        gVar.f8138h = 1;
        return this.f20208e;
    }

    /* renamed from: c */
    public final NotificationManager m3526c() {
        if (this.f20206c == null) {
            this.f20206c = (NotificationManager) this.f20207d.getSystemService("notification");
        }
        return this.f20206c;
    }

    /* renamed from: d */
    public void m3525d(VAppData dVar) {
        if (!new NotificationManagerCompat(this.f20207d).f8150b.areNotificationsEnabled()) {
            Context context = this.f20207d;
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            intent.setFlags(268435456);
            context.startActivity(intent);
        }
        DownData aVar = dVar.apkDownloadInfo;
        this.f20204a = true;
        Intent intent2 = new Intent();
        intent2.setFlags(268435456);
        intent2.putExtra("name", aVar.f18103d);
        intent2.putExtra("downloadpakg", aVar.f18102c);
        PendingIntent service = PendingIntent.getService(this.f20207d, 0, intent2, 134217728);
        C1684g b = m3527b(XJUtil.m3484B(R.string.app_name) + "应用下载", aVar.f18103d, true);
        b.f8137g = service;
        m3526c().notify(0, b.m8981a());
        DownInfo aVar2 = new DownInfo(aVar.f18100a);
        String trim = new File(AbstractApplicationC3661k.f15444c.getExternalCacheDir(), aVar.f18101b).getAbsolutePath().trim();
        aVar.f18104e = trim;
        aVar2.f14755b = trim;
        aVar2.f14761h = aVar.f18103d;
        aVar2.f14763j = aVar.f18102c;
        aVar2.f14762i = DownState.START;
        aVar2.f14754a = aVar.f18101b;
        new CompletableFromRunnable(new RunnableC5268b(this, aVar2)).m3729d(Schedulers.f12965b).m3732a(AndroidSchedulers.m3436a()).m3731b(new NotificationHelper(this, aVar2));
    }
}
