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
public class C4010h {

    /* renamed from: a */
    private static final String f15004a = "Download-" + C4010h.class.getSimpleName();

    /* renamed from: b */
    private static long f15005b = SystemClock.elapsedRealtime();

    /* renamed from: c */
    private static final Handler f15006c = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    private int f15008e;

    /* renamed from: f */
    private NotificationManager f15009f;

    /* renamed from: g */
    private Notification f15010g;

    /* renamed from: h */
    private C0449g.C0452c f15011h;

    /* renamed from: i */
    private Context f15012i;

    /* renamed from: j */
    private String f15013j;

    /* renamed from: l */
    private C0449g.C0450a f15015l;

    /* renamed from: m */
    private C4023k f15016m;

    /* renamed from: d */
    int f15007d = (int) SystemClock.uptimeMillis();

    /* renamed from: k */
    private volatile boolean f15014k = false;

    /* renamed from: n */
    private String f15017n = "";

    /* renamed from: com.download.library.h$a */
    /* loaded from: classes.dex */
    class RunnableC4011a implements Runnable {
        RunnableC4011a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4010h.this.m12877p();
        }
    }

    /* renamed from: com.download.library.h$b */
    /* loaded from: classes.dex */
    class RunnableC4012b implements Runnable {
        RunnableC4012b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4010h.this.m12877p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4010h(Context context, int i) {
        this.f15013j = "";
        this.f15008e = i;
        C4043u m12707r = C4043u.m12707r();
        String str = f15004a;
        m12707r.m12700y(str, " DownloadNotifier:" + this.f15008e);
        this.f15012i = context;
        this.f15009f = (NotificationManager) context.getSystemService("notification");
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                Context context2 = this.f15012i;
                String concat = context2.getPackageName().concat(C4043u.m12707r().m12702w());
                this.f15013j = concat;
                this.f15011h = new C0449g.C0452c(context2, concat);
                NotificationChannel notificationChannel = new NotificationChannel(this.f15013j, C4043u.m12707r().m12716i(context), 2);
                ((NotificationManager) this.f15012i.getSystemService("notification")).createNotificationChannel(notificationChannel);
                notificationChannel.enableLights(false);
                notificationChannel.enableVibration(false);
                notificationChannel.setSound(null, null);
            } else {
                this.f15011h = new C0449g.C0452c(this.f15012i);
            }
        } catch (Throwable th) {
            if (!C4043u.m12707r().m12701x()) {
                return;
            }
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    private PendingIntent m12891b(Context context, int i, String str) {
        Intent intent = new Intent(context, NotificationCancelReceiver.class);
        intent.setAction("com.download.cancelled");
        intent.putExtra("TAG", str);
        int i2 = i * IjkMediaCodecInfo.RANK_MAX;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i2, intent, 134217728);
        C4043u m12707r = C4043u.m12707r();
        String str2 = f15004a;
        m12707r.m12700y(str2, "buildCancelContent id:" + i2);
        return broadcast;
    }

    /* renamed from: c */
    private static String m12890c(long j) {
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
    public static void m12888e(C4023k c4023k) {
        ((NotificationManager) c4023k.m12850D().getSystemService("notification")).cancel(c4023k.f15063v);
        if (c4023k.m12849E() != null) {
            c4023k.m12849E().onResult(new C4006d(1030, C4025l.f15073c.get(1030)), c4023k.m12846H(), c4023k.m12750m(), c4023k);
        }
    }

    /* renamed from: f */
    private long m12887f() {
        synchronized (C4010h.class) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = f15005b;
            if (elapsedRealtime >= j + 500) {
                f15005b = elapsedRealtime;
                return 0L;
            }
            long j2 = 500 - (elapsedRealtime - j);
            f15005b = j + j2;
            return j2;
        }
    }

    /* renamed from: g */
    private String m12886g(C4023k c4023k) {
        return (c4023k.m12847G() == null || TextUtils.isEmpty(c4023k.m12847G().getName())) ? this.f15012i.getString(C4041s.f15123e) : c4023k.m12847G().getName();
    }

    /* renamed from: h */
    private boolean m12885h() {
        return this.f15011h.m24688d().deleteIntent != null;
    }

    /* renamed from: o */
    private void m12878o() {
        int indexOf;
        try {
            Field declaredField = this.f15011h.getClass().getDeclaredField("mActions");
            ArrayList arrayList = null;
            if (declaredField != null) {
                arrayList = (ArrayList) declaredField.get(this.f15011h);
            }
            if (arrayList == null || (indexOf = arrayList.indexOf(this.f15015l)) == -1) {
                return;
            }
            arrayList.remove(indexOf);
        } catch (Throwable th) {
            if (!C4043u.m12707r().m12701x()) {
                return;
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m12877p() {
        Notification m24690b = this.f15011h.m24690b();
        this.f15010g = m24690b;
        this.f15009f.notify(this.f15008e, m24690b);
    }

    /* renamed from: q */
    private void m12876q(PendingIntent pendingIntent) {
        this.f15011h.m24688d().deleteIntent = pendingIntent;
    }

    /* renamed from: r */
    private void m12875r(int i, int i2, boolean z) {
        this.f15011h.m24677o(i, i2, z);
        m12877p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m12889d() {
        this.f15009f.cancel(this.f15008e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m12884i(C4023k c4023k) {
        String m12886g = m12886g(c4023k);
        this.f15016m = c4023k;
        this.f15011h.m24684h(PendingIntent.getActivity(this.f15012i, 200, new Intent(), 134217728));
        this.f15011h.m24676p(this.f15016m.m12756f());
        this.f15011h.m24675q(this.f15012i.getString(C4041s.f15125g));
        this.f15011h.m24682j(m12886g);
        this.f15011h.m24683i(this.f15012i.getString(C4041s.f15120b));
        this.f15011h.m24674r(System.currentTimeMillis());
        this.f15011h.m24686f(true);
        this.f15011h.m24678n(-1);
        this.f15011h.m24680l(m12891b(this.f15012i, c4023k.m12845I(), c4023k.m12750m()));
        this.f15011h.m24681k(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m12883j() {
        m12878o();
        Intent m12714k = C4043u.m12707r().m12714k(this.f15012i, this.f15016m);
        m12876q(null);
        if (m12714k != null) {
            if (!(this.f15012i instanceof Activity)) {
                m12714k.addFlags(268435456);
            }
            PendingIntent activity = PendingIntent.getActivity(this.f15012i, this.f15008e * 10000, m12714k, 134217728);
            this.f15011h.m24676p(this.f15016m.m12757e());
            this.f15011h.m24683i(this.f15012i.getString(C4041s.f15119a));
            this.f15011h.m24677o(100, 100, false);
            this.f15011h.m24684h(activity);
            f15006c.postDelayed(new RunnableC4012b(), m12887f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m12882k() {
        C4043u m12707r = C4043u.m12707r();
        String str = f15004a;
        m12707r.m12700y(str, " onDownloadPaused:" + this.f15016m.m12750m());
        if (!m12885h()) {
            m12876q(m12891b(this.f15012i, this.f15008e, this.f15016m.f15105g));
        }
        if (TextUtils.isEmpty(this.f15017n)) {
            this.f15017n = "";
        }
        this.f15011h.m24683i(this.f15017n.concat("(").concat(this.f15012i.getString(C4041s.f15124f)).concat(")"));
        this.f15011h.m24676p(this.f15016m.m12757e());
        m12878o();
        this.f15014k = false;
        f15006c.postDelayed(new RunnableC4011a(), m12887f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m12881l(long j) {
        if (!m12885h()) {
            m12876q(m12891b(this.f15012i, this.f15008e, this.f15016m.f15105g));
        }
        if (!this.f15014k) {
            this.f15014k = true;
            C0449g.C0450a c0450a = new C0449g.C0450a(this.f15016m.m12756f(), this.f15012i.getString(17039360), m12891b(this.f15012i, this.f15008e, this.f15016m.f15105g));
            this.f15015l = c0450a;
            this.f15011h.m24691a(c0450a);
        }
        C0449g.C0452c c0452c = this.f15011h;
        String string = this.f15012i.getString(C4041s.f15121c, m12890c(j));
        this.f15017n = string;
        c0452c.m24683i(string);
        m12875r(100, 20, true);
        m12877p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void m12880m(int i) {
        if (!m12885h()) {
            m12876q(m12891b(this.f15012i, this.f15008e, this.f15016m.f15105g));
        }
        if (!this.f15014k) {
            this.f15014k = true;
            C0449g.C0450a c0450a = new C0449g.C0450a(17170445, this.f15012i.getString(17039360), m12891b(this.f15012i, this.f15008e, this.f15016m.f15105g));
            this.f15015l = c0450a;
            this.f15011h.m24691a(c0450a);
        }
        C0449g.C0452c c0452c = this.f15011h;
        Context context = this.f15012i;
        int i2 = C4041s.f15122d;
        String string = context.getString(i2, i + "%");
        this.f15017n = string;
        c0452c.m24683i(string);
        m12875r(100, i, false);
        m12877p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void m12879n() {
        m12877p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m12874s(C4023k c4023k) {
        this.f15011h.m24682j(m12886g(c4023k));
    }
}
