package com.download.library;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.C0449g;
import com.arialyy.aria.core.loader.IRecordHandler;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Locale;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.download.library.h */
/* loaded from: classes.dex */
public class C4083h {

    /* renamed from: a */
    private static final String f15177a = "Download-" + C4083h.class.getSimpleName();

    /* renamed from: b */
    private static long f15178b = SystemClock.elapsedRealtime();

    /* renamed from: c */
    private static final Handler f15179c = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    private int f15181e;

    /* renamed from: f */
    private NotificationManager f15182f;

    /* renamed from: g */
    private Notification f15183g;

    /* renamed from: h */
    private C0449g.C0452c f15184h;

    /* renamed from: i */
    private Context f15185i;

    /* renamed from: j */
    private String f15186j;

    /* renamed from: l */
    private C0449g.C0450a f15188l;

    /* renamed from: m */
    private C4096k f15189m;

    /* renamed from: d */
    int f15180d = (int) SystemClock.uptimeMillis();

    /* renamed from: k */
    private volatile boolean f15187k = false;

    /* renamed from: n */
    private String f15190n = "";

    /* renamed from: com.download.library.h$a */
    /* loaded from: classes.dex */
    class RunnableC4084a implements Runnable {
        RunnableC4084a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4083h.this.m13788p();
        }
    }

    /* renamed from: com.download.library.h$b */
    /* loaded from: classes.dex */
    class RunnableC4085b implements Runnable {
        RunnableC4085b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4083h.this.m13788p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4083h(Context context, int i) {
        this.f15186j = "";
        this.f15181e = i;
        C4116u m13618r = C4116u.m13618r();
        String str = f15177a;
        m13618r.m13611y(str, " DownloadNotifier:" + this.f15181e);
        this.f15185i = context;
        this.f15182f = (NotificationManager) context.getSystemService("notification");
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                Context context2 = this.f15185i;
                String concat = context2.getPackageName().concat(C4116u.m13618r().m13613w());
                this.f15186j = concat;
                this.f15184h = new C0449g.C0452c(context2, concat);
                NotificationChannel notificationChannel = new NotificationChannel(this.f15186j, C4116u.m13618r().m13627i(context), 2);
                ((NotificationManager) this.f15185i.getSystemService("notification")).createNotificationChannel(notificationChannel);
                notificationChannel.enableLights(false);
                notificationChannel.enableVibration(false);
                notificationChannel.setSound(null, null);
            } else {
                this.f15184h = new C0449g.C0452c(this.f15185i);
            }
        } catch (Throwable th) {
            if (!C4116u.m13618r().m13612x()) {
                return;
            }
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    private PendingIntent m13802b(Context context, int i, String str) {
        Intent intent = new Intent(context, NotificationCancelReceiver.class);
        intent.setAction("com.download.cancelled");
        intent.putExtra("TAG", str);
        int i2 = i * IjkMediaCodecInfo.RANK_MAX;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i2, intent, 134217728);
        C4116u m13618r = C4116u.m13618r();
        String str2 = f15177a;
        m13618r.m13611y(str2, "buildCancelContent id:" + i2);
        return broadcast;
    }

    /* renamed from: c */
    private static String m13801c(long j) {
        if (j < 0) {
            return "shouldn't be less than zero!";
        }
        if (j < IjkMediaMeta.AV_CH_SIDE_RIGHT) {
            return String.format(Locale.getDefault(), "%.1fB", Double.valueOf(j));
        }
        if (j < IRecordHandler.SUB_LEN) {
            return String.format(Locale.getDefault(), "%.1fKB", Double.valueOf(j / 1024.0d));
        }
        int i = (j > IjkMediaMeta.AV_CH_STEREO_RIGHT ? 1 : (j == IjkMediaMeta.AV_CH_STEREO_RIGHT ? 0 : -1));
        Locale locale = Locale.getDefault();
        Object[] objArr = new Object[1];
        double d = j;
        if (i < 0) {
            objArr[0] = Double.valueOf(d / 1048576.0d);
            return String.format(locale, "%.1fMB", objArr);
        }
        objArr[0] = Double.valueOf(d / 1.073741824E9d);
        return String.format(locale, "%.1fGB", objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static void m13799e(C4096k c4096k) {
        ((NotificationManager) c4096k.m13761D().getSystemService("notification")).cancel(c4096k.f15236v);
        if (c4096k.m13760E() != null) {
            c4096k.m13760E().onResult(new C4079d(1030, C4098l.f15246c.get(1030)), c4096k.m13757H(), c4096k.m13661l(), c4096k);
        }
    }

    /* renamed from: f */
    private long m13798f() {
        synchronized (C4083h.class) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = f15178b;
            if (elapsedRealtime >= j + 500) {
                f15178b = elapsedRealtime;
                return 0L;
            }
            long j2 = 500 - (elapsedRealtime - j);
            f15178b = j + j2;
            return j2;
        }
    }

    /* renamed from: g */
    private String m13797g(C4096k c4096k) {
        return (c4096k.m13758G() == null || TextUtils.isEmpty(c4096k.m13758G().getName())) ? this.f15185i.getString(C4114s.f15296e) : c4096k.m13758G().getName();
    }

    /* renamed from: h */
    private boolean m13796h() {
        return this.f15184h.m25723d().deleteIntent != null;
    }

    /* renamed from: o */
    private void m13789o() {
        int indexOf;
        try {
            Field declaredField = this.f15184h.getClass().getDeclaredField("mActions");
            ArrayList arrayList = null;
            if (declaredField != null) {
                arrayList = (ArrayList) declaredField.get(this.f15184h);
            }
            if (arrayList == null || (indexOf = arrayList.indexOf(this.f15188l)) == -1) {
                return;
            }
            arrayList.remove(indexOf);
        } catch (Throwable th) {
            if (!C4116u.m13618r().m13612x()) {
                return;
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m13788p() {
        Notification m25725b = this.f15184h.m25725b();
        this.f15183g = m25725b;
        this.f15182f.notify(this.f15181e, m25725b);
    }

    /* renamed from: q */
    private void m13787q(PendingIntent pendingIntent) {
        this.f15184h.m25723d().deleteIntent = pendingIntent;
    }

    /* renamed from: r */
    private void m13786r(int i, int i2, boolean z) {
        this.f15184h.m25712o(i, i2, z);
        m13788p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m13800d() {
        this.f15182f.cancel(this.f15181e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m13795i(C4096k c4096k) {
        String m13797g = m13797g(c4096k);
        this.f15189m = c4096k;
        this.f15184h.m25719h(PendingIntent.getActivity(this.f15185i, 200, new Intent(), 134217728));
        this.f15184h.m25711p(this.f15189m.m13667f());
        this.f15184h.m25710q(this.f15185i.getString(C4114s.f15298g));
        this.f15184h.m25717j(m13797g);
        this.f15184h.m25718i(this.f15185i.getString(C4114s.f15293b));
        this.f15184h.m25709r(System.currentTimeMillis());
        this.f15184h.m25721f(true);
        this.f15184h.m25713n(-1);
        this.f15184h.m25715l(m13802b(this.f15185i, c4096k.m13756I(), c4096k.m13661l()));
        this.f15184h.m25716k(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m13794j() {
        m13789o();
        Intent m13625k = C4116u.m13618r().m13625k(this.f15185i, this.f15189m);
        m13787q(null);
        if (m13625k != null) {
            if (!(this.f15185i instanceof Activity)) {
                m13625k.addFlags(268435456);
            }
            PendingIntent activity = PendingIntent.getActivity(this.f15185i, this.f15181e * 10000, m13625k, 134217728);
            this.f15184h.m25711p(this.f15189m.m13668e());
            this.f15184h.m25718i(this.f15185i.getString(C4114s.f15292a));
            this.f15184h.m25712o(100, 100, false);
            this.f15184h.m25719h(activity);
            f15179c.postDelayed(new RunnableC4085b(), m13798f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m13793k() {
        C4116u m13618r = C4116u.m13618r();
        String str = f15177a;
        m13618r.m13611y(str, " onDownloadPaused:" + this.f15189m.m13661l());
        if (!m13796h()) {
            m13787q(m13802b(this.f15185i, this.f15181e, this.f15189m.f15278g));
        }
        if (TextUtils.isEmpty(this.f15190n)) {
            this.f15190n = "";
        }
        this.f15184h.m25718i(this.f15190n.concat("(").concat(this.f15185i.getString(C4114s.f15297f)).concat(")"));
        this.f15184h.m25711p(this.f15189m.m13668e());
        m13789o();
        this.f15187k = false;
        f15179c.postDelayed(new RunnableC4084a(), m13798f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m13792l(long j) {
        if (!m13796h()) {
            m13787q(m13802b(this.f15185i, this.f15181e, this.f15189m.f15278g));
        }
        if (!this.f15187k) {
            this.f15187k = true;
            C0449g.C0450a c0450a = new C0449g.C0450a(this.f15189m.m13667f(), this.f15185i.getString(17039360), m13802b(this.f15185i, this.f15181e, this.f15189m.f15278g));
            this.f15188l = c0450a;
            this.f15184h.m25726a(c0450a);
        }
        C0449g.C0452c c0452c = this.f15184h;
        String string = this.f15185i.getString(C4114s.f15294c, m13801c(j));
        this.f15190n = string;
        c0452c.m25718i(string);
        m13786r(100, 20, true);
        m13788p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void m13791m(int i) {
        if (!m13796h()) {
            m13787q(m13802b(this.f15185i, this.f15181e, this.f15189m.f15278g));
        }
        if (!this.f15187k) {
            this.f15187k = true;
            C0449g.C0450a c0450a = new C0449g.C0450a(17170445, this.f15185i.getString(17039360), m13802b(this.f15185i, this.f15181e, this.f15189m.f15278g));
            this.f15188l = c0450a;
            this.f15184h.m25726a(c0450a);
        }
        C0449g.C0452c c0452c = this.f15184h;
        Context context = this.f15185i;
        int i2 = C4114s.f15295d;
        String string = context.getString(i2, i + "%");
        this.f15190n = string;
        c0452c.m25718i(string);
        m13786r(100, i, false);
        m13788p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void m13790n() {
        m13788p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m13785s(C4096k c4096k) {
        this.f15184h.m25717j(m13797g(c4096k));
    }
}
