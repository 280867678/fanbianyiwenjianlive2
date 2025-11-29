package com.google.android.exoplayer2.p180ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.support.p002v4.media.session.MediaSessionCompat;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.media.p054a.NotificationCompat;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.DefaultControlDispatcher;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.NotificationUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager */
/* loaded from: classes.dex */
public class PlayerNotificationManager {

    /* renamed from: a */
    public static final String f17831a = "com.google.android.exoplayer.play";

    /* renamed from: b */
    public static final String f17832b = "com.google.android.exoplayer.pause";

    /* renamed from: c */
    public static final String f17833c = "com.google.android.exoplayer.prev";

    /* renamed from: d */
    public static final String f17834d = "com.google.android.exoplayer.next";

    /* renamed from: e */
    public static final String f17835e = "com.google.android.exoplayer.ffwd";

    /* renamed from: f */
    public static final String f17836f = "com.google.android.exoplayer.rewind";

    /* renamed from: g */
    public static final String f17837g = "com.google.android.exoplayer.stop";

    /* renamed from: h */
    public static final int f17838h = 15000;

    /* renamed from: i */
    public static final int f17839i = 5000;

    /* renamed from: j */
    private static final long f17840j = 3000;
    @Nullable

    /* renamed from: A */
    private AbstractC2458e f17841A;
    @Nullable

    /* renamed from: B */
    private MediaSessionCompat.Token f17842B;

    /* renamed from: C */
    private boolean f17843C;

    /* renamed from: D */
    private boolean f17844D;
    @Nullable

    /* renamed from: E */
    private String f17845E;
    @Nullable

    /* renamed from: F */
    private PendingIntent f17846F;

    /* renamed from: G */
    private long f17847G;

    /* renamed from: H */
    private long f17848H;

    /* renamed from: I */
    private int f17849I;

    /* renamed from: J */
    private boolean f17850J;

    /* renamed from: K */
    private int f17851K;

    /* renamed from: L */
    private int f17852L;
    @DrawableRes

    /* renamed from: M */
    private int f17853M;

    /* renamed from: N */
    private int f17854N;

    /* renamed from: O */
    private int f17855O;

    /* renamed from: P */
    private boolean f17856P;

    /* renamed from: Q */
    private boolean f17857Q;

    /* renamed from: R */
    private boolean f17858R;

    /* renamed from: S */
    private int f17859S;

    /* renamed from: k */
    private final Context f17860k;

    /* renamed from: l */
    private final String f17861l;

    /* renamed from: m */
    private final int f17862m;

    /* renamed from: n */
    private final AbstractC2456c f17863n;
    @Nullable

    /* renamed from: o */
    private final AbstractC2455b f17864o;

    /* renamed from: p */
    private final Handler f17865p;

    /* renamed from: q */
    private final NotificationManagerCompat f17866q;

    /* renamed from: r */
    private final IntentFilter f17867r;

    /* renamed from: s */
    private final Player.AbstractC2064b f17868s;

    /* renamed from: t */
    private final C2457d f17869t;

    /* renamed from: u */
    private final Map<String, NotificationCompat.Action> f17870u;

    /* renamed from: v */
    private final Map<String, NotificationCompat.Action> f17871v;
    @Nullable

    /* renamed from: w */
    private Player f17872w;

    /* renamed from: x */
    private ControlDispatcher f17873x;

    /* renamed from: y */
    private boolean f17874y;

    /* renamed from: z */
    private int f17875z;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$Priority */
    /* loaded from: classes.dex */
    public @interface Priority {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$Visibility */
    /* loaded from: classes.dex */
    public @interface Visibility {
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$b */
    /* loaded from: classes.dex */
    public interface AbstractC2455b {
        /* renamed from: a */
        List<String> m20762a(Player player);

        /* renamed from: a */
        Map<String, NotificationCompat.Action> m20763a(Context context);

        /* renamed from: a */
        void m20761a(Player player, String str, Intent intent);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$c */
    /* loaded from: classes.dex */
    public interface AbstractC2456c {
        @Nullable
        /* renamed from: a */
        Bitmap m20759a(Player player, C2453a aVar);

        /* renamed from: a */
        String m20760a(Player player);

        @Nullable
        /* renamed from: b */
        PendingIntent m20758b(Player player);

        @Nullable
        /* renamed from: c */
        String m20757c(Player player);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$e */
    /* loaded from: classes.dex */
    public interface AbstractC2458e {
        /* renamed from: a */
        void m20756a(int i);

        /* renamed from: a */
        void m20755a(int i, Notification notification);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$a */
    /* loaded from: classes.dex */
    public final class C2453a {

        /* renamed from: b */
        private final int f17877b;

        private C2453a(int i) {
            this.f17877b = i;
        }

        /* renamed from: a */
        public void m20765a(final Bitmap bitmap) {
            if (bitmap != null) {
                PlayerNotificationManager.this.f17865p.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.PlayerNotificationManager.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PlayerNotificationManager.this.f17872w != null && C2453a.this.f17877b == PlayerNotificationManager.this.f17875z && PlayerNotificationManager.this.f17874y) {
                            PlayerNotificationManager.this.m20803a(bitmap);
                        }
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public static PlayerNotificationManager m20804a(Context context, String str, @StringRes int i, int i2, AbstractC2456c cVar) {
        NotificationUtil.m20416a(context, str, i, 2);
        return new PlayerNotificationManager(context, str, i2, cVar);
    }

    public PlayerNotificationManager(Context context, String str, int i, AbstractC2456c cVar) {
        this(context, str, i, cVar, null);
    }

    public PlayerNotificationManager(Context context, String str, int i, AbstractC2456c cVar, @Nullable AbstractC2455b bVar) {
        Map<String, NotificationCompat.Action> map;
        this.f17860k = context.getApplicationContext();
        this.f17861l = str;
        this.f17862m = i;
        this.f17863n = cVar;
        this.f17864o = bVar;
        this.f17873x = new DefaultControlDispatcher();
        this.f17865p = new Handler(Looper.getMainLooper());
        this.f17866q = NotificationManagerCompat.m36099a(context);
        this.f17868s = new C2459f();
        this.f17869t = new C2457d();
        this.f17867r = new IntentFilter();
        this.f17843C = true;
        this.f17844D = true;
        this.f17856P = true;
        this.f17850J = true;
        this.f17857Q = true;
        this.f17852L = 0;
        this.f17853M = C2462R.C2463drawable.exo_notification_small_icon;
        this.f17851K = 0;
        this.f17855O = -1;
        this.f17847G = 15000L;
        this.f17848H = DefaultRenderersFactory.f13167a;
        this.f17845E = f17837g;
        this.f17849I = 1;
        this.f17854N = 1;
        this.f17870u = m20805a(context);
        for (String str2 : this.f17870u.keySet()) {
            this.f17867r.addAction(str2);
        }
        if (bVar != null) {
            map = bVar.m20763a(context);
        } else {
            map = Collections.emptyMap();
        }
        this.f17871v = map;
        for (String str3 : this.f17871v.keySet()) {
            this.f17867r.addAction(str3);
        }
        this.f17846F = ((NotificationCompat.Action) Assertions.m20406a(this.f17870u.get(f17837g))).f2894r;
    }

    /* renamed from: a */
    public final void m20801a(@Nullable Player player) {
        Player player2 = this.f17872w;
        if (player2 != player) {
            if (player2 != null) {
                player2.mo22729b(this.f17868s);
                if (player == null) {
                    m20785c();
                }
            }
            this.f17872w = player;
            if (player != null) {
                this.f17858R = player.mo22721f();
                this.f17859S = player.mo22723d();
                player.mo22743a(this.f17868s);
                if (this.f17859S != 1) {
                    m20808a();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m20799a(ControlDispatcher dVar) {
        if (dVar == null) {
            dVar = new DefaultControlDispatcher();
        }
        this.f17873x = dVar;
    }

    /* renamed from: a */
    public final void m20798a(AbstractC2458e eVar) {
        this.f17841A = eVar;
    }

    /* renamed from: a */
    public final void m20806a(long j) {
        if (this.f17847G != j) {
            this.f17847G = j;
            m20791b();
        }
    }

    /* renamed from: b */
    public final void m20789b(long j) {
        if (this.f17848H != j) {
            this.f17848H = j;
            m20791b();
        }
    }

    /* renamed from: a */
    public final void m20792a(boolean z) {
        if (this.f17843C != z) {
            this.f17843C = z;
            m20791b();
        }
    }

    /* renamed from: b */
    public final void m20786b(boolean z) {
        if (this.f17844D != z) {
            this.f17844D = z;
            m20791b();
        }
    }

    /* renamed from: a */
    public final void m20793a(@Nullable String str) {
        if (!C2493ab.m20370a((Object) str, (Object) this.f17845E)) {
            this.f17845E = str;
            if (f17837g.equals(str)) {
                this.f17846F = ((NotificationCompat.Action) Assertions.m20406a(this.f17870u.get(f17837g))).f2894r;
            } else if (str != null) {
                this.f17846F = ((NotificationCompat.Action) Assertions.m20406a(this.f17871v.get(str))).f2894r;
            } else {
                this.f17846F = null;
            }
            m20791b();
        }
    }

    /* renamed from: a */
    public final void m20802a(MediaSessionCompat.Token token) {
        if (!C2493ab.m20370a(this.f17842B, token)) {
            this.f17842B = token;
            m20791b();
        }
    }

    /* renamed from: a */
    public final void m20807a(int i) {
        if (this.f17849I != i) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                    this.f17849I = i;
                    m20791b();
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }
    }

    /* renamed from: c */
    public final void m20781c(boolean z) {
        if (this.f17850J != z) {
            this.f17850J = z;
            m20791b();
        }
    }

    /* renamed from: b */
    public final void m20790b(int i) {
        if (this.f17851K != i) {
            this.f17851K = i;
            m20791b();
        }
    }

    /* renamed from: c */
    public final void m20784c(int i) {
        if (this.f17852L != i) {
            this.f17852L = i;
            m20791b();
        }
    }

    /* renamed from: d */
    public final void m20778d(boolean z) {
        if (this.f17856P != z) {
            this.f17856P = z;
            m20791b();
        }
    }

    /* renamed from: d */
    public final void m20780d(int i) {
        if (this.f17855O != i) {
            switch (i) {
                case -2:
                case -1:
                case 0:
                case 1:
                case 2:
                    this.f17855O = i;
                    m20791b();
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }
    }

    /* renamed from: e */
    public final void m20777e(@DrawableRes int i) {
        if (this.f17853M != i) {
            this.f17853M = i;
            m20791b();
        }
    }

    /* renamed from: e */
    public final void m20775e(boolean z) {
        if (this.f17857Q != z) {
            this.f17857Q = z;
            m20791b();
        }
    }

    /* renamed from: f */
    public final void m20774f(int i) {
        if (this.f17854N != i) {
            switch (i) {
                case -1:
                case 0:
                case 1:
                    this.f17854N = i;
                    m20791b();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresNonNull({"player"})
    /* renamed from: a */
    public Notification m20803a(@Nullable Bitmap bitmap) {
        Notification a = m20800a(this.f17872w, bitmap);
        this.f17866q.m36103a(this.f17862m, a);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m20808a() {
        if (this.f17872w != null) {
            Notification a = m20803a((Bitmap) null);
            if (!this.f17874y) {
                this.f17874y = true;
                this.f17860k.registerReceiver(this.f17869t, this.f17867r);
                AbstractC2458e eVar = this.f17841A;
                if (eVar != null) {
                    eVar.m20755a(this.f17862m, a);
                }
            }
        }
    }

    /* renamed from: b */
    private void m20791b() {
        if (this.f17874y && this.f17872w != null) {
            m20803a((Bitmap) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m20785c() {
        if (this.f17874y) {
            this.f17866q.m36104a(this.f17862m);
            this.f17874y = false;
            this.f17860k.unregisterReceiver(this.f17869t);
            AbstractC2458e eVar = this.f17841A;
            if (eVar != null) {
                eVar.m20756a(this.f17862m);
            }
        }
    }

    /* renamed from: a */
    protected Notification m20800a(Player player, @Nullable Bitmap bitmap) {
        PendingIntent pendingIntent;
        NotificationCompat.Action action;
        boolean y = player.mo22702y();
        NotificationCompat.C0350c cVar = new NotificationCompat.C0350c(this.f17860k, this.f17861l);
        List<String> b = m20788b(player);
        for (int i = 0; i < b.size(); i++) {
            String str = b.get(i);
            if (this.f17870u.containsKey(str)) {
                action = this.f17870u.get(str);
            } else {
                action = this.f17871v.get(str);
            }
            if (action != null) {
                cVar.m36397a(action);
            }
        }
        NotificationCompat.C0767b bVar = new NotificationCompat.C0767b();
        cVar.m36395a(bVar);
        MediaSessionCompat.Token token = this.f17842B;
        if (token != null) {
            bVar.m33186a(token);
        }
        bVar.m33182a(m20783c(player));
        boolean z = this.f17845E != null && !y;
        bVar.m33183a(z);
        if (z && (pendingIntent = this.f17846F) != null) {
            cVar.m36384b(pendingIntent);
            bVar.m33187a(this.f17846F);
        }
        cVar.m36353g(this.f17849I).m36371c(this.f17856P).m36363e(this.f17852L).m36365d(this.f17850J).m36412a(this.f17853M).m36358f(this.f17854N).m36369d(this.f17855O).m36375c(this.f17851K);
        if (!this.f17857Q || player.mo22704w() || !player.mo22721f() || player.mo22723d() != 3) {
            cVar.m36391a(false).m36377b(false);
        } else {
            cVar.m36406a(System.currentTimeMillis() - player.mo22755B()).m36391a(true).m36377b(true);
        }
        cVar.m36394a((CharSequence) this.f17863n.m20760a(player));
        cVar.m36379b((CharSequence) this.f17863n.m20757c(player));
        if (bitmap == null) {
            AbstractC2456c cVar2 = this.f17863n;
            int i2 = this.f17875z + 1;
            this.f17875z = i2;
            bitmap = cVar2.m20759a(player, new C2453a(i2));
        }
        if (bitmap != null) {
            cVar.m36402a(bitmap);
        }
        PendingIntent b2 = this.f17863n.m20758b(player);
        if (b2 != null) {
            cVar.m36404a(b2);
        }
        return cVar.m36376c();
    }

    /* renamed from: b */
    protected List<String> m20788b(Player player) {
        ArrayList arrayList = new ArrayList();
        if (!player.mo22702y()) {
            if (this.f17843C) {
                arrayList.add(f17833c);
            }
            if (this.f17848H > 0) {
                arrayList.add(f17836f);
            }
            if (this.f17844D) {
                if (player.mo22721f()) {
                    arrayList.add(f17832b);
                } else {
                    arrayList.add(f17831a);
                }
            }
            if (this.f17847G > 0) {
                arrayList.add(f17835e);
            }
            if (this.f17843C && player.mo22710q() != -1) {
                arrayList.add(f17834d);
            }
            AbstractC2455b bVar = this.f17864o;
            if (bVar != null) {
                arrayList.addAll(bVar.m20762a(player));
            }
            if (f17837g.equals(this.f17845E)) {
                arrayList.add(this.f17845E);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    protected int[] m20783c(Player player) {
        if (!this.f17844D) {
            return new int[0];
        }
        return new int[]{(this.f17843C ? 1 : 0) + (this.f17847G > 0 ? 1 : 0)};
    }

    /* renamed from: a */
    private static Map<String, NotificationCompat.Action> m20805a(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put(f17831a, new NotificationCompat.Action(C2462R.C2463drawable.exo_notification_play, context.getString(C2462R.string.exo_controls_play_description), PendingIntent.getBroadcast(context, 0, new Intent(f17831a).setPackage(context.getPackageName()), 268435456)));
        hashMap.put(f17832b, new NotificationCompat.Action(C2462R.C2463drawable.exo_notification_pause, context.getString(C2462R.string.exo_controls_pause_description), PendingIntent.getBroadcast(context, 0, new Intent(f17832b).setPackage(context.getPackageName()), 268435456)));
        hashMap.put(f17837g, new NotificationCompat.Action(C2462R.C2463drawable.exo_notification_stop, context.getString(C2462R.string.exo_controls_stop_description), PendingIntent.getBroadcast(context, 0, new Intent(f17837g).setPackage(context.getPackageName()), 268435456)));
        hashMap.put(f17836f, new NotificationCompat.Action(C2462R.C2463drawable.exo_notification_rewind, context.getString(C2462R.string.exo_controls_rewind_description), PendingIntent.getBroadcast(context, 0, new Intent(f17836f).setPackage(context.getPackageName()), 268435456)));
        hashMap.put(f17835e, new NotificationCompat.Action(C2462R.C2463drawable.exo_notification_fastforward, context.getString(C2462R.string.exo_controls_fastforward_description), PendingIntent.getBroadcast(context, 0, new Intent(f17835e).setPackage(context.getPackageName()), 268435456)));
        hashMap.put(f17833c, new NotificationCompat.Action(C2462R.C2463drawable.exo_notification_previous, context.getString(C2462R.string.exo_controls_previous_description), PendingIntent.getBroadcast(context, 0, new Intent(f17833c).setPackage(context.getPackageName()), 268435456)));
        hashMap.put(f17834d, new NotificationCompat.Action(C2462R.C2463drawable.exo_notification_next, context.getString(C2462R.string.exo_controls_next_description), PendingIntent.getBroadcast(context, 0, new Intent(f17834d).setPackage(context.getPackageName()), 268435456)));
        return hashMap;
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$f */
    /* loaded from: classes.dex */
    private class C2459f extends Player.AbstractC2063a {
        private C2459f() {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo324a(boolean z, int i) {
            if (!((PlayerNotificationManager.this.f17858R == z || i == 1) && PlayerNotificationManager.this.f17859S == i)) {
                PlayerNotificationManager.this.m20808a();
            }
            PlayerNotificationManager.this.f17858R = z;
            PlayerNotificationManager.this.f17859S = i;
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo330a(Timeline acVar, @Nullable Object obj, int i) {
            if (PlayerNotificationManager.this.f17872w != null && PlayerNotificationManager.this.f17872w.mo22723d() != 1) {
                PlayerNotificationManager.this.m20808a();
            }
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo327a(PlaybackParameters uVar) {
            if (PlayerNotificationManager.this.f17872w != null && PlayerNotificationManager.this.f17872w.mo22723d() != 1) {
                PlayerNotificationManager.this.m20808a();
            }
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: b */
        public void mo322b(int i) {
            PlayerNotificationManager.this.m20808a();
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a_ */
        public void mo323a_(int i) {
            if (PlayerNotificationManager.this.f17872w != null && PlayerNotificationManager.this.f17872w.mo22723d() != 1) {
                PlayerNotificationManager.this.m20808a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$d */
    /* loaded from: classes.dex */
    public class C2457d extends BroadcastReceiver {

        /* renamed from: b */
        private final Timeline.C2080b f17881b = new Timeline.C2080b();

        public C2457d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Player player = PlayerNotificationManager.this.f17872w;
            if (player != null && PlayerNotificationManager.this.f17874y) {
                String action = intent.getAction();
                if (PlayerNotificationManager.f17831a.equals(action) || PlayerNotificationManager.f17832b.equals(action)) {
                    PlayerNotificationManager.this.f17873x.mo23252a(player, PlayerNotificationManager.f17831a.equals(action));
                } else if (PlayerNotificationManager.f17835e.equals(action) || PlayerNotificationManager.f17836f.equals(action)) {
                    PlayerNotificationManager.this.f17873x.mo23253a(player, player.mo22711p(), player.mo22707t() + (PlayerNotificationManager.f17835e.equals(action) ? PlayerNotificationManager.this.f17847G : -PlayerNotificationManager.this.f17848H));
                } else if (PlayerNotificationManager.f17834d.equals(action)) {
                    int q = player.mo22710q();
                    if (q != -1) {
                        PlayerNotificationManager.this.f17873x.mo23253a(player, q, C2061C.f13111b);
                    }
                } else if (PlayerNotificationManager.f17833c.equals(action)) {
                    player.mo22751F().m23662a(player.mo22711p(), this.f17881b);
                    int r = player.mo22709r();
                    if (r == -1 || (player.mo22707t() > PlayerNotificationManager.f17840j && (!this.f17881b.f13297e || this.f17881b.f13296d))) {
                        PlayerNotificationManager.this.f17873x.mo23253a(player, player.mo22711p(), C2061C.f13111b);
                    } else {
                        PlayerNotificationManager.this.f17873x.mo23253a(player, r, C2061C.f13111b);
                    }
                } else if (PlayerNotificationManager.f17837g.equals(action)) {
                    PlayerNotificationManager.this.f17873x.mo23250c(player, true);
                    PlayerNotificationManager.this.m20785c();
                } else if (PlayerNotificationManager.this.f17864o != null && PlayerNotificationManager.this.f17871v.containsKey(action)) {
                    PlayerNotificationManager.this.f17864o.m20761a(player, action, intent);
                }
            }
        }
    }
}
