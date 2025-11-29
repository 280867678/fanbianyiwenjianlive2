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
import androidx.core.app.C0438g;
import com.arialyy.aria.core.loader.IRecordHandler;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Locale;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.download.library.h */
/* loaded from: classes.dex */
public class C3989h {

    /* renamed from: a */
    private static final String f14993a = "Download-" + C3989h.class.getSimpleName();

    /* renamed from: b */
    private static long f14994b = SystemClock.elapsedRealtime();

    /* renamed from: c */
    private static final Handler f14995c = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    private int f14997e;

    /* renamed from: f */
    private NotificationManager f14998f;

    /* renamed from: g */
    private Notification f14999g;

    /* renamed from: h */
    private C0438g.C0441c f15000h;

    /* renamed from: i */
    private Context f15001i;

    /* renamed from: j */
    private String f15002j;

    /* renamed from: l */
    private C0438g.C0439a f15004l;

    /* renamed from: m */
    private C4002k f15005m;

    /* renamed from: d */
    int f14996d = (int) SystemClock.uptimeMillis();

    /* renamed from: k */
    private volatile boolean f15003k = false;

    /* renamed from: n */
    private String f15006n = "";

    /* renamed from: com.download.library.h$a */
    /* loaded from: classes.dex */
    class RunnableC3990a implements Runnable {
        RunnableC3990a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3989h.this.m17529p();
        }
    }

    /* renamed from: com.download.library.h$b */
    /* loaded from: classes.dex */
    class RunnableC3991b implements Runnable {
        RunnableC3991b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3989h.this.m17529p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3989h(Context context, int i) {
        this.f15002j = "";
        this.f14997e = i;
        C4022u m17689r = C4022u.m17689r();
        String str = f14993a;
        m17689r.mo14375y(str, " DownloadNotifier:" + this.f14997e);
        this.f15001i = context;
        this.f14998f = (NotificationManager) context.getSystemService("notification");
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                Context context2 = this.f15001i;
                String concat = context2.getPackageName().concat(C4022u.m17689r().mo14373w());
                this.f15002j = concat;
                this.f15000h = new C0438g.C0441c(context2, concat);
                NotificationChannel notificationChannel = new NotificationChannel(this.f15002j, C4022u.m17689r().mo14361i(context), 2);
                ((NotificationManager) this.f15001i.getSystemService("notification")).createNotificationChannel(notificationChannel);
                notificationChannel.enableLights(false);
                notificationChannel.enableVibration(false);
                notificationChannel.setSound(null, null);
            } else {
                this.f15000h = new C0438g.C0441c(this.f15001i);
            }
        } catch (Throwable th) {
            if (!C4022u.m17689r().mo14374x()) {
                return;
            }
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    private PendingIntent m17522b(Context context, int i, String str) {
        Intent intent = new Intent(context, NotificationCancelReceiver.class);
        intent.setAction("com.download.cancelled");
        intent.putExtra("TAG", str);
        int i2 = i * IjkMediaCodecInfo.RANK_MAX;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i2, intent, 134217728);
        C4022u m17689r = C4022u.m17689r();
        String str2 = f14993a;
        m17689r.mo14375y(str2, "buildCancelContent id:" + i2);
        return broadcast;
    }

    /* renamed from: c */
    private static String m17523c(long j) {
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
    public static void m17524e(C4002k c4002k) {
        ((NotificationManager) c4002k.mo14252D().getSystemService("notification")).cancel(c4002k.f15052v);
        if (c4002k.mo14253E() != null) {
            c4002k.mo14253E().onResult(new C3985d(1030, C4004l.f15062c.get(1030)), c4002k.mo14256H(), c4002k.mo14331m(), c4002k);
        }
    }

    /* renamed from: f */
    private long m17525f() {
        synchronized (C3989h.class) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = f14994b;
            if (elapsedRealtime >= j + 500) {
                f14994b = elapsedRealtime;
                return 0L;
            }
            long j2 = 500 - (elapsedRealtime - j);
            f14994b = j + j2;
            return j2;
        }
    }

    /* renamed from: g */
    private String m17526g(C4002k c4002k) {
        return (c4002k.mo14255G() == null || TextUtils.isEmpty(c4002k.mo14255G().getName())) ? this.f15001i.getString(C4020s.f15112e) : c4002k.mo14255G().getName();
    }

    /* renamed from: h */
    private boolean m17527h() {
        return this.f15000h.mo2646d().deleteIntent != null;
    }

    /* renamed from: o */
    private void m17528o() {
        int indexOf;
        try {
            Field declaredField = this.f15000h.getClass().getDeclaredField("mActions");
            ArrayList arrayList = null;
            if (declaredField != null) {
                arrayList = (ArrayList) declaredField.get(this.f15000h);
            }
            if (arrayList == null || (indexOf = arrayList.indexOf(this.f15004l)) == -1) {
                return;
            }
            arrayList.remove(indexOf);
        } catch (Throwable th) {
            if (!C4022u.m17689r().mo14374x()) {
                return;
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m17529p() {
        Notification mo2644b = this.f15000h.mo2644b();
        this.f14999g = mo2644b;
        this.f14998f.notify(this.f14997e, mo2644b);
    }

    /* renamed from: q */
    private void m17530q(PendingIntent pendingIntent) {
        this.f15000h.mo2646d().deleteIntent = pendingIntent;
    }

    /* renamed from: r */
    private void m17531r(int i, int i2, boolean z) {
        this.f15000h.mo2655o(i, i2, z);
        m17529p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo14223d() {
        this.f14998f.cancel(this.f14997e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void mo14224i(C4002k c4002k) {
        String m17526g = m17526g(c4002k);
        this.f15005m = c4002k;
        this.f15000h.mo2649h(PendingIntent.getActivity(this.f15001i, 200, new Intent(), 134217728));
        this.f15000h.mo2656p(this.f15005m.mo14326f());
        this.f15000h.mo2657q(this.f15001i.getString(C4020s.f15114g));
        this.f15000h.mo2651j(m17526g);
        this.f15000h.mo2650i(this.f15001i.getString(C4020s.f15109b));
        this.f15000h.mo2658r(System.currentTimeMillis());
        this.f15000h.mo2647f(true);
        this.f15000h.mo2654n(-1);
        this.f15000h.mo2653l(m17522b(this.f15001i, c4002k.mo14257I(), c4002k.mo14331m()));
        this.f15000h.mo2652k(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void mo14225j() {
        m17528o();
        Intent mo14362k = C4022u.m17689r().mo14362k(this.f15001i, this.f15005m);
        m17530q(null);
        if (mo14362k != null) {
            if (!(this.f15001i instanceof Activity)) {
                mo14362k.addFlags(268435456);
            }
            PendingIntent activity = PendingIntent.getActivity(this.f15001i, this.f14997e * 10000, mo14362k, 134217728);
            this.f15000h.mo2656p(this.f15005m.mo14325e());
            this.f15000h.mo2650i(this.f15001i.getString(C4020s.f15108a));
            this.f15000h.mo2655o(100, 100, false);
            this.f15000h.mo2649h(activity);
            f14995c.postDelayed(new RunnableC3991b(), m17525f());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void mo14226k() {
        C4022u m17689r = C4022u.m17689r();
        String str = f14993a;
        m17689r.mo14375y(str, " onDownloadPaused:" + this.f15005m.mo14331m());
        if (!m17527h()) {
            m17530q(m17522b(this.f15001i, this.f14997e, this.f15005m.f15094g));
        }
        if (TextUtils.isEmpty(this.f15006n)) {
            this.f15006n = "";
        }
        this.f15000h.mo2650i(this.f15006n.concat("(").concat(this.f15001i.getString(C4020s.f15113f)).concat(")"));
        this.f15000h.mo2656p(this.f15005m.mo14325e());
        m17528o();
        this.f15003k = false;
        f14995c.postDelayed(new RunnableC3990a(), m17525f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void mo14227l(long j) {
        if (!m17527h()) {
            m17530q(m17522b(this.f15001i, this.f14997e, this.f15005m.f15094g));
        }
        if (!this.f15003k) {
            this.f15003k = true;
            C0438g.C0439a c0439a = new C0438g.C0439a(this.f15005m.mo14326f(), this.f15001i.getString(17039360), m17522b(this.f15001i, this.f14997e, this.f15005m.f15094g));
            this.f15004l = c0439a;
            this.f15000h.mo2643a(c0439a);
        }
        C0438g.C0441c c0441c = this.f15000h;
        String string = this.f15001i.getString(C4020s.f15110c, m17523c(j));
        this.f15006n = string;
        c0441c.mo2650i(string);
        m17531r(100, 20, true);
        m17529p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void mo14228m(int i) {
        if (!m17527h()) {
            m17530q(m17522b(this.f15001i, this.f14997e, this.f15005m.f15094g));
        }
        if (!this.f15003k) {
            this.f15003k = true;
            C0438g.C0439a c0439a = new C0438g.C0439a(17170445, this.f15001i.getString(17039360), m17522b(this.f15001i, this.f14997e, this.f15005m.f15094g));
            this.f15004l = c0439a;
            this.f15000h.mo2643a(c0439a);
        }
        C0438g.C0441c c0441c = this.f15000h;
        Context context = this.f15001i;
        int i2 = C4020s.f15111d;
        String string = context.getString(i2, i + "%");
        this.f15006n = string;
        c0441c.mo2650i(string);
        m17531r(100, i, false);
        m17529p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void mo14229n() {
        m17529p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void mo14230s(C4002k c4002k) {
        this.f15000h.mo2651j(m17526g(c4002k));
    }
}
