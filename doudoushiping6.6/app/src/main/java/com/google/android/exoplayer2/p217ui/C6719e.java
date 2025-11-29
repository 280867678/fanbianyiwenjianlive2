package com.google.android.exoplayer2.p217ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.app.NotificationCompat;
import android.support.p019v4.app.NotificationManagerCompat;
import android.support.p019v4.media.app.NotificationCompat;
import android.support.p019v4.media.session.MediaSessionCompat;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6039d;
import com.google.android.exoplayer2.AbstractC6873x;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6087e;
import com.google.android.exoplayer2.C6240h;
import com.google.android.exoplayer2.C6849v;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6833p;
import com.umeng.socialize.net.dplus.C16398a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* renamed from: com.google.android.exoplayer2.ui.e */
/* loaded from: classes3.dex */
public class C6719e {

    /* renamed from: a */
    public static final String f22044a = "com.google.android.exoplayer.play";

    /* renamed from: b */
    public static final String f22045b = "com.google.android.exoplayer.pause";

    /* renamed from: c */
    public static final String f22046c = "com.google.android.exoplayer.prev";

    /* renamed from: d */
    public static final String f22047d = "com.google.android.exoplayer.next";

    /* renamed from: e */
    public static final String f22048e = "com.google.android.exoplayer.ffwd";

    /* renamed from: f */
    public static final String f22049f = "com.google.android.exoplayer.rewind";

    /* renamed from: g */
    public static final String f22050g = "com.google.android.exoplayer.stop";

    /* renamed from: h */
    public static final int f22051h = 15000;

    /* renamed from: i */
    public static final int f22052i = 5000;

    /* renamed from: j */
    private static final long f22053j = 3000;
    @AbstractC0209ag

    /* renamed from: A */
    private AbstractC6726e f22054A;
    @AbstractC0209ag

    /* renamed from: B */
    private MediaSessionCompat.Token f22055B;

    /* renamed from: C */
    private boolean f22056C;

    /* renamed from: D */
    private boolean f22057D;
    @AbstractC0209ag

    /* renamed from: E */
    private String f22058E;
    @AbstractC0209ag

    /* renamed from: F */
    private PendingIntent f22059F;

    /* renamed from: G */
    private long f22060G;

    /* renamed from: H */
    private long f22061H;

    /* renamed from: I */
    private int f22062I;

    /* renamed from: J */
    private boolean f22063J;

    /* renamed from: K */
    private int f22064K;

    /* renamed from: L */
    private int f22065L;
    @AbstractC0242p

    /* renamed from: M */
    private int f22066M;

    /* renamed from: N */
    private int f22067N;

    /* renamed from: O */
    private int f22068O;

    /* renamed from: P */
    private boolean f22069P;

    /* renamed from: Q */
    private boolean f22070Q;

    /* renamed from: R */
    private boolean f22071R;

    /* renamed from: S */
    private int f22072S;

    /* renamed from: k */
    private final Context f22073k;

    /* renamed from: l */
    private final String f22074l;

    /* renamed from: m */
    private final int f22075m;

    /* renamed from: n */
    private final AbstractC6724c f22076n;
    @AbstractC0209ag

    /* renamed from: o */
    private final AbstractC6723b f22077o;

    /* renamed from: p */
    private final Handler f22078p;

    /* renamed from: q */
    private final NotificationManagerCompat f22079q;

    /* renamed from: r */
    private final IntentFilter f22080r;

    /* renamed from: s */
    private final AbstractC6873x.AbstractC6876c f22081s;

    /* renamed from: t */
    private final C6725d f22082t;

    /* renamed from: u */
    private final Map<String, NotificationCompat.Action> f22083u;

    /* renamed from: v */
    private final Map<String, NotificationCompat.Action> f22084v;
    @AbstractC0209ag

    /* renamed from: w */
    private AbstractC6873x f22085w;

    /* renamed from: x */
    private AbstractC6039d f22086x;

    /* renamed from: y */
    private boolean f22087y;

    /* renamed from: z */
    private int f22088z;

    /* renamed from: com.google.android.exoplayer2.ui.e$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6723b {
        /* renamed from: a */
        List<String> m48109a(AbstractC6873x xVar);

        /* renamed from: a */
        Map<String, NotificationCompat.Action> m48110a(Context context);

        /* renamed from: a */
        void m48108a(AbstractC6873x xVar, String str, Intent intent);
    }

    /* renamed from: com.google.android.exoplayer2.ui.e$c */
    /* loaded from: classes4.dex */
    public interface AbstractC6724c {
        @AbstractC0209ag
        /* renamed from: a */
        Bitmap m48106a(AbstractC6873x xVar, C6721a aVar);

        /* renamed from: a */
        String m48107a(AbstractC6873x xVar);

        @AbstractC0209ag
        /* renamed from: b */
        PendingIntent m48105b(AbstractC6873x xVar);

        @AbstractC0209ag
        /* renamed from: c */
        String m48104c(AbstractC6873x xVar);
    }

    /* renamed from: com.google.android.exoplayer2.ui.e$e */
    /* loaded from: classes4.dex */
    public interface AbstractC6726e {
        /* renamed from: a */
        void m48103a(int i);

        /* renamed from: a */
        void m48102a(int i, Notification notification);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.e$g */
    /* loaded from: classes3.dex */
    public @interface AbstractC6728g {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.e$h */
    /* loaded from: classes3.dex */
    public @interface AbstractC6729h {
    }

    /* renamed from: com.google.android.exoplayer2.ui.e$a */
    /* loaded from: classes4.dex */
    public final class C6721a {

        /* renamed from: b */
        private final int f22090b;

        private C6721a(int i) {
            this.f22090b = i;
        }

        /* renamed from: a */
        public void m48112a(final Bitmap bitmap) {
            if (bitmap != null) {
                C6719e.this.f22078p.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.e.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C6719e.this.f22085w != null && C6721a.this.f22090b == C6719e.this.f22088z && C6719e.this.f22087y) {
                            C6719e.this.m48150a(bitmap);
                        }
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public static C6719e m48151a(Context context, String str, @AbstractC0220ap int i, int i2, AbstractC6724c cVar) {
        C6833p.m47630a(context, str, i, 2);
        return new C6719e(context, str, i2, cVar);
    }

    public C6719e(Context context, String str, int i, AbstractC6724c cVar) {
        this(context, str, i, cVar, null);
    }

    public C6719e(Context context, String str, int i, AbstractC6724c cVar, @AbstractC0209ag AbstractC6723b bVar) {
        Map<String, NotificationCompat.Action> map;
        this.f22073k = context.getApplicationContext();
        this.f22074l = str;
        this.f22075m = i;
        this.f22076n = cVar;
        this.f22077o = bVar;
        this.f22086x = new C6087e();
        this.f22078p = new Handler(Looper.getMainLooper());
        this.f22079q = NotificationManagerCompat.from(context);
        this.f22081s = new C6727f();
        this.f22082t = new C6725d();
        this.f22080r = new IntentFilter();
        this.f22056C = true;
        this.f22057D = true;
        this.f22069P = true;
        this.f22063J = true;
        this.f22070Q = true;
        this.f22065L = 0;
        this.f22066M = C6709R.C6710drawable.exo_notification_small_icon;
        this.f22064K = 0;
        this.f22068O = -1;
        this.f22060G = 15000L;
        this.f22061H = C6240h.f19327a;
        this.f22058E = f22050g;
        this.f22062I = 1;
        this.f22067N = 1;
        this.f22083u = m48152a(context);
        for (String str2 : this.f22083u.keySet()) {
            this.f22080r.addAction(str2);
        }
        if (bVar != null) {
            map = bVar.m48110a(context);
        } else {
            map = Collections.emptyMap();
        }
        this.f22084v = map;
        for (String str3 : this.f22084v.keySet()) {
            this.f22080r.addAction(str3);
        }
        this.f22059F = ((NotificationCompat.Action) C6808a.m47828a(this.f22083u.get(f22050g))).actionIntent;
    }

    /* renamed from: a */
    public final void m48142a(@AbstractC0209ag AbstractC6873x xVar) {
        AbstractC6873x xVar2 = this.f22085w;
        if (xVar2 != xVar) {
            if (xVar2 != null) {
                xVar2.mo47423b(this.f22081s);
                if (xVar == null) {
                    m48132c();
                }
            }
            this.f22085w = xVar;
            if (xVar != null) {
                this.f22071R = xVar.mo47416f();
                this.f22072S = xVar.mo47418d();
                xVar.mo47427a(this.f22081s);
                if (this.f22072S != 1) {
                    m48155a();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m48148a(AbstractC6039d dVar) {
        if (dVar == null) {
            dVar = new C6087e();
        }
        this.f22086x = dVar;
    }

    /* renamed from: a */
    public final void m48147a(AbstractC6726e eVar) {
        this.f22054A = eVar;
    }

    /* renamed from: a */
    public final void m48153a(long j) {
        if (this.f22060G != j) {
            this.f22060G = j;
            m48138b();
        }
    }

    /* renamed from: b */
    public final void m48136b(long j) {
        if (this.f22061H != j) {
            this.f22061H = j;
            m48138b();
        }
    }

    /* renamed from: a */
    public final void m48139a(boolean z) {
        if (this.f22056C != z) {
            this.f22056C = z;
            m48138b();
        }
    }

    /* renamed from: b */
    public final void m48133b(boolean z) {
        if (this.f22057D != z) {
            this.f22057D = z;
            m48138b();
        }
    }

    /* renamed from: a */
    public final void m48140a(@AbstractC0209ag String str) {
        if (!C6812ad.m47778a((Object) str, (Object) this.f22058E)) {
            this.f22058E = str;
            if (f22050g.equals(str)) {
                this.f22059F = ((NotificationCompat.Action) C6808a.m47828a(this.f22083u.get(f22050g))).actionIntent;
            } else if (str != null) {
                this.f22059F = ((NotificationCompat.Action) C6808a.m47828a(this.f22084v.get(str))).actionIntent;
            } else {
                this.f22059F = null;
            }
            m48138b();
        }
    }

    /* renamed from: a */
    public final void m48149a(MediaSessionCompat.Token token) {
        if (!C6812ad.m47778a(this.f22055B, token)) {
            this.f22055B = token;
            m48138b();
        }
    }

    /* renamed from: a */
    public final void m48154a(int i) {
        if (this.f22062I != i) {
            if (i == 0 || i == 1 || i == 2) {
                this.f22062I = i;
                m48138b();
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: c */
    public final void m48128c(boolean z) {
        if (this.f22063J != z) {
            this.f22063J = z;
            m48138b();
        }
    }

    /* renamed from: b */
    public final void m48137b(int i) {
        if (this.f22064K != i) {
            this.f22064K = i;
            m48138b();
        }
    }

    /* renamed from: c */
    public final void m48131c(int i) {
        if (this.f22065L != i) {
            this.f22065L = i;
            m48138b();
        }
    }

    /* renamed from: d */
    public final void m48125d(boolean z) {
        if (this.f22069P != z) {
            this.f22069P = z;
            m48138b();
        }
    }

    /* renamed from: d */
    public final void m48127d(int i) {
        if (this.f22068O != i) {
            if (i == -2 || i == -1 || i == 0 || i == 1 || i == 2) {
                this.f22068O = i;
                m48138b();
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: e */
    public final void m48124e(@AbstractC0242p int i) {
        if (this.f22066M != i) {
            this.f22066M = i;
            m48138b();
        }
    }

    /* renamed from: e */
    public final void m48122e(boolean z) {
        if (this.f22070Q != z) {
            this.f22070Q = z;
            m48138b();
        }
    }

    /* renamed from: f */
    public final void m48121f(int i) {
        if (this.f22067N != i) {
            if (i == -1 || i == 0 || i == 1) {
                this.f22067N = i;
                m48138b();
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresNonNull({"player"})
    /* renamed from: a */
    public Notification m48150a(@AbstractC0209ag Bitmap bitmap) {
        Notification a = m48141a(this.f22085w, bitmap);
        this.f22079q.notify(this.f22075m, a);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m48155a() {
        if (this.f22085w != null) {
            Notification a = m48150a((Bitmap) null);
            if (!this.f22087y) {
                this.f22087y = true;
                this.f22073k.registerReceiver(this.f22082t, this.f22080r);
                AbstractC6726e eVar = this.f22054A;
                if (eVar != null) {
                    eVar.m48102a(this.f22075m, a);
                }
            }
        }
    }

    /* renamed from: b */
    private void m48138b() {
        if (this.f22087y && this.f22085w != null) {
            m48150a((Bitmap) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m48132c() {
        if (this.f22087y) {
            this.f22079q.cancel(this.f22075m);
            this.f22087y = false;
            this.f22073k.unregisterReceiver(this.f22082t);
            AbstractC6726e eVar = this.f22054A;
            if (eVar != null) {
                eVar.m48103a(this.f22075m);
            }
        }
    }

    /* renamed from: a */
    protected Notification m48141a(AbstractC6873x xVar, @AbstractC0209ag Bitmap bitmap) {
        PendingIntent pendingIntent;
        NotificationCompat.Action action;
        boolean y = xVar.mo47397y();
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this.f22073k, this.f22074l);
        List<String> b = m48134b(xVar);
        for (int i = 0; i < b.size(); i++) {
            String str = b.get(i);
            if (this.f22083u.containsKey(str)) {
                action = this.f22083u.get(str);
            } else {
                action = this.f22084v.get(str);
            }
            if (action != null) {
                builder.addAction(action);
            }
        }
        NotificationCompat.MediaStyle mediaStyle = new NotificationCompat.MediaStyle();
        builder.setStyle(mediaStyle);
        MediaSessionCompat.Token token = this.f22055B;
        if (token != null) {
            mediaStyle.setMediaSession(token);
        }
        mediaStyle.setShowActionsInCompactView(m48129c(xVar));
        boolean z = this.f22058E != null && !y;
        mediaStyle.setShowCancelButton(z);
        if (z && (pendingIntent = this.f22059F) != null) {
            builder.setDeleteIntent(pendingIntent);
            mediaStyle.setCancelButtonIntent(this.f22059F);
        }
        builder.setBadgeIconType(this.f22062I).setOngoing(this.f22069P).setColor(this.f22065L).setColorized(this.f22063J).setSmallIcon(this.f22066M).setVisibility(this.f22067N).setPriority(this.f22068O).setDefaults(this.f22064K);
        if (!this.f22070Q || xVar.mo47399w() || !xVar.mo47416f() || xVar.mo47418d() != 3) {
            builder.setShowWhen(false).setUsesChronometer(false);
        } else {
            builder.setWhen(System.currentTimeMillis() - xVar.mo47437B()).setShowWhen(true).setUsesChronometer(true);
        }
        builder.setContentTitle(this.f22076n.m48107a(xVar));
        builder.setContentText(this.f22076n.m48104c(xVar));
        if (bitmap == null) {
            AbstractC6724c cVar = this.f22076n;
            int i2 = this.f22088z + 1;
            this.f22088z = i2;
            bitmap = cVar.m48106a(xVar, new C6721a(i2));
        }
        if (bitmap != null) {
            builder.setLargeIcon(bitmap);
        }
        PendingIntent b2 = this.f22076n.m48105b(xVar);
        if (b2 != null) {
            builder.setContentIntent(b2);
        }
        return builder.build();
    }

    /* renamed from: b */
    protected List<String> m48134b(AbstractC6873x xVar) {
        ArrayList arrayList = new ArrayList();
        if (!xVar.mo47397y()) {
            if (this.f22056C) {
                arrayList.add(f22046c);
            }
            if (this.f22061H > 0) {
                arrayList.add(f22049f);
            }
            if (this.f22057D) {
                if (xVar.mo47416f()) {
                    arrayList.add(f22045b);
                } else {
                    arrayList.add(f22044a);
                }
            }
            if (this.f22060G > 0) {
                arrayList.add(f22048e);
            }
            if (this.f22056C && xVar.mo47405q() != -1) {
                arrayList.add(f22047d);
            }
            AbstractC6723b bVar = this.f22077o;
            if (bVar != null) {
                arrayList.addAll(bVar.m48109a(xVar));
            }
            if (f22050g.equals(this.f22058E)) {
                arrayList.add(this.f22058E);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    protected int[] m48129c(AbstractC6873x xVar) {
        if (!this.f22057D) {
            return new int[0];
        }
        return new int[]{(this.f22056C ? 1 : 0) + (this.f22060G > 0 ? 1 : 0)};
    }

    /* renamed from: a */
    private static Map<String, NotificationCompat.Action> m48152a(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put(f22044a, new NotificationCompat.Action(C6709R.C6710drawable.exo_notification_play, context.getString(C6709R.string.exo_controls_play_description), PendingIntent.getBroadcast(context, 0, new Intent(f22044a).setPackage(context.getPackageName()), C16398a.f51297ad)));
        hashMap.put(f22045b, new NotificationCompat.Action(C6709R.C6710drawable.exo_notification_pause, context.getString(C6709R.string.exo_controls_pause_description), PendingIntent.getBroadcast(context, 0, new Intent(f22045b).setPackage(context.getPackageName()), C16398a.f51297ad)));
        hashMap.put(f22050g, new NotificationCompat.Action(C6709R.C6710drawable.exo_notification_stop, context.getString(C6709R.string.exo_controls_stop_description), PendingIntent.getBroadcast(context, 0, new Intent(f22050g).setPackage(context.getPackageName()), C16398a.f51297ad)));
        hashMap.put(f22049f, new NotificationCompat.Action(C6709R.C6710drawable.exo_notification_rewind, context.getString(C6709R.string.exo_controls_rewind_description), PendingIntent.getBroadcast(context, 0, new Intent(f22049f).setPackage(context.getPackageName()), C16398a.f51297ad)));
        hashMap.put(f22048e, new NotificationCompat.Action(C6709R.C6710drawable.exo_notification_fastforward, context.getString(C6709R.string.exo_controls_fastforward_description), PendingIntent.getBroadcast(context, 0, new Intent(f22048e).setPackage(context.getPackageName()), C16398a.f51297ad)));
        hashMap.put(f22046c, new NotificationCompat.Action(C6709R.C6710drawable.exo_notification_previous, context.getString(C6709R.string.exo_controls_previous_description), PendingIntent.getBroadcast(context, 0, new Intent(f22046c).setPackage(context.getPackageName()), C16398a.f51297ad)));
        hashMap.put(f22047d, new NotificationCompat.Action(C6709R.C6710drawable.exo_notification_next, context.getString(C6709R.string.exo_controls_next_description), PendingIntent.getBroadcast(context, 0, new Intent(f22047d).setPackage(context.getPackageName()), C16398a.f51297ad)));
        return hashMap;
    }

    /* renamed from: com.google.android.exoplayer2.ui.e$f */
    /* loaded from: classes4.dex */
    private class C6727f extends AbstractC6873x.AbstractC6874a {
        private C6727f() {
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onPlayerStateChanged(boolean z, int i) {
            if (!((C6719e.this.f22071R == z || i == 1) && C6719e.this.f22072S == i)) {
                C6719e.this.m48155a();
            }
            C6719e.this.f22071R = z;
            C6719e.this.f22072S = i;
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onTimelineChanged(AbstractC5959af afVar, @AbstractC0209ag Object obj, int i) {
            if (C6719e.this.f22085w != null && C6719e.this.f22085w.mo47418d() != 1) {
                C6719e.this.m48155a();
            }
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onPlaybackParametersChanged(C6849v vVar) {
            if (C6719e.this.f22085w != null && C6719e.this.f22085w.mo47418d() != 1) {
                C6719e.this.m48155a();
            }
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onPositionDiscontinuity(int i) {
            C6719e.this.m48155a();
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onRepeatModeChanged(int i) {
            if (C6719e.this.f22085w != null && C6719e.this.f22085w.mo47418d() != 1) {
                C6719e.this.m48155a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.e$d */
    /* loaded from: classes4.dex */
    public class C6725d extends BroadcastReceiver {

        /* renamed from: b */
        private final AbstractC5959af.C5962b f22094b = new AbstractC5959af.C5962b();

        public C6725d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AbstractC6873x xVar = C6719e.this.f22085w;
            if (xVar != null && C6719e.this.f22087y) {
                String action = intent.getAction();
                if (C6719e.f22044a.equals(action) || C6719e.f22045b.equals(action)) {
                    C6719e.this.f22086x.mo50617a(xVar, C6719e.f22044a.equals(action));
                } else if (C6719e.f22048e.equals(action) || C6719e.f22049f.equals(action)) {
                    C6719e.this.f22086x.mo50618a(xVar, xVar.mo47406p(), xVar.mo47402t() + (C6719e.f22048e.equals(action) ? C6719e.this.f22060G : -C6719e.this.f22061H));
                } else if (C6719e.f22047d.equals(action)) {
                    int q = xVar.mo47405q();
                    if (q != -1) {
                        C6719e.this.f22086x.mo50618a(xVar, q, C6011c.f17743b);
                    }
                } else if (C6719e.f22046c.equals(action)) {
                    xVar.mo47433F().m51028a(xVar.mo47406p(), this.f22094b);
                    int r = xVar.mo47404r();
                    if (r == -1 || (xVar.mo47402t() > C6719e.f22053j && (!this.f22094b.f17306e || this.f22094b.f17305d))) {
                        C6719e.this.f22086x.mo50618a(xVar, xVar.mo47406p(), C6011c.f17743b);
                    } else {
                        C6719e.this.f22086x.mo50618a(xVar, r, C6011c.f17743b);
                    }
                } else if (C6719e.f22050g.equals(action)) {
                    C6719e.this.f22086x.mo50615c(xVar, true);
                    C6719e.this.m48132c();
                } else if (C6719e.this.f22077o != null && C6719e.this.f22084v.containsKey(action)) {
                    C6719e.this.f22077o.m48108a(xVar, action, intent);
                }
            }
        }
    }
}
