package com.google.android.exoplayer2.p200ui;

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
import androidx.media.p056a.NotificationCompat;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.DefaultControlDispatcher;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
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
    public static final String f19857a = "com.google.android.exoplayer.play";

    /* renamed from: b */
    public static final String f19858b = "com.google.android.exoplayer.pause";

    /* renamed from: c */
    public static final String f19859c = "com.google.android.exoplayer.prev";

    /* renamed from: d */
    public static final String f19860d = "com.google.android.exoplayer.next";

    /* renamed from: e */
    public static final String f19861e = "com.google.android.exoplayer.ffwd";

    /* renamed from: f */
    public static final String f19862f = "com.google.android.exoplayer.rewind";

    /* renamed from: g */
    public static final String f19863g = "com.google.android.exoplayer.stop";

    /* renamed from: h */
    public static final int f19864h = 15000;

    /* renamed from: i */
    public static final int f19865i = 5000;

    /* renamed from: j */
    private static final long f19866j = 3000;
    @Nullable

    /* renamed from: A */
    private AbstractC2820e f19867A;
    @Nullable

    /* renamed from: B */
    private MediaSessionCompat.Token f19868B;

    /* renamed from: C */
    private boolean f19869C;

    /* renamed from: D */
    private boolean f19870D;
    @Nullable

    /* renamed from: E */
    private String f19871E;
    @Nullable

    /* renamed from: F */
    private PendingIntent f19872F;

    /* renamed from: G */
    private long f19873G;

    /* renamed from: H */
    private long f19874H;

    /* renamed from: I */
    private int f19875I;

    /* renamed from: J */
    private boolean f19876J;

    /* renamed from: K */
    private int f19877K;

    /* renamed from: L */
    private int f19878L;
    @DrawableRes

    /* renamed from: M */
    private int f19879M;

    /* renamed from: N */
    private int f19880N;

    /* renamed from: O */
    private int f19881O;

    /* renamed from: P */
    private boolean f19882P;

    /* renamed from: Q */
    private boolean f19883Q;

    /* renamed from: R */
    private boolean f19884R;

    /* renamed from: S */
    private int f19885S;

    /* renamed from: k */
    private final Context f19886k;

    /* renamed from: l */
    private final String f19887l;

    /* renamed from: m */
    private final int f19888m;

    /* renamed from: n */
    private final AbstractC2818c f19889n;
    @Nullable

    /* renamed from: o */
    private final AbstractC2817b f19890o;

    /* renamed from: p */
    private final Handler f19891p;

    /* renamed from: q */
    private final NotificationManagerCompat f19892q;

    /* renamed from: r */
    private final IntentFilter f19893r;

    /* renamed from: s */
    private final Player.AbstractC2426b f19894s;

    /* renamed from: t */
    private final C2819d f19895t;

    /* renamed from: u */
    private final Map<String, NotificationCompat.Action> f19896u;

    /* renamed from: v */
    private final Map<String, NotificationCompat.Action> f19897v;
    @Nullable

    /* renamed from: w */
    private Player f19898w;

    /* renamed from: x */
    private ControlDispatcher f19899x;

    /* renamed from: y */
    private boolean f19900y;

    /* renamed from: z */
    private int f19901z;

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
    public interface AbstractC2817b {
        /* renamed from: a */
        List<String> m23347a(Player player);

        /* renamed from: a */
        Map<String, NotificationCompat.Action> m23348a(Context context);

        /* renamed from: a */
        void m23346a(Player player, String str, Intent intent);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$c */
    /* loaded from: classes.dex */
    public interface AbstractC2818c {
        @Nullable
        /* renamed from: a */
        Bitmap m23344a(Player player, C2815a aVar);

        /* renamed from: a */
        String m23345a(Player player);

        @Nullable
        /* renamed from: b */
        PendingIntent m23343b(Player player);

        @Nullable
        /* renamed from: c */
        String m23342c(Player player);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$e */
    /* loaded from: classes.dex */
    public interface AbstractC2820e {
        /* renamed from: a */
        void m23341a(int i);

        /* renamed from: a */
        void m23340a(int i, Notification notification);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$a */
    /* loaded from: classes.dex */
    public final class C2815a {

        /* renamed from: b */
        private final int f19903b;

        private C2815a(int i) {
            this.f19903b = i;
        }

        /* renamed from: a */
        public void m23350a(final Bitmap bitmap) {
            if (bitmap != null) {
                PlayerNotificationManager.this.f19891p.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.PlayerNotificationManager.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PlayerNotificationManager.this.f19898w != null && C2815a.this.f19903b == PlayerNotificationManager.this.f19901z && PlayerNotificationManager.this.f19900y) {
                            PlayerNotificationManager.this.m23388a(bitmap);
                        }
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public static PlayerNotificationManager m23389a(Context context, String str, @StringRes int i, int i2, AbstractC2818c cVar) {
        NotificationUtil.m23001a(context, str, i, 2);
        return new PlayerNotificationManager(context, str, i2, cVar);
    }

    public PlayerNotificationManager(Context context, String str, int i, AbstractC2818c cVar) {
        this(context, str, i, cVar, null);
    }

    public PlayerNotificationManager(Context context, String str, int i, AbstractC2818c cVar, @Nullable AbstractC2817b bVar) {
        Map<String, NotificationCompat.Action> map;
        this.f19886k = context.getApplicationContext();
        this.f19887l = str;
        this.f19888m = i;
        this.f19889n = cVar;
        this.f19890o = bVar;
        this.f19899x = new DefaultControlDispatcher();
        this.f19891p = new Handler(Looper.getMainLooper());
        this.f19892q = NotificationManagerCompat.m39900a(context);
        this.f19894s = new C2821f();
        this.f19895t = new C2819d();
        this.f19893r = new IntentFilter();
        this.f19869C = true;
        this.f19870D = true;
        this.f19882P = true;
        this.f19876J = true;
        this.f19883Q = true;
        this.f19878L = 0;
        this.f19879M = C2824R.C2825drawable.exo_notification_small_icon;
        this.f19877K = 0;
        this.f19881O = -1;
        this.f19873G = 15000L;
        this.f19874H = DefaultRenderersFactory.f15193a;
        this.f19871E = f19863g;
        this.f19875I = 1;
        this.f19880N = 1;
        this.f19896u = m23390a(context);
        for (String str2 : this.f19896u.keySet()) {
            this.f19893r.addAction(str2);
        }
        if (bVar != null) {
            map = bVar.m23348a(context);
        } else {
            map = Collections.emptyMap();
        }
        this.f19897v = map;
        for (String str3 : this.f19897v.keySet()) {
            this.f19893r.addAction(str3);
        }
        this.f19872F = ((NotificationCompat.Action) Assertions.m22991a(this.f19896u.get(f19863g))).f4225r;
    }

    /* renamed from: a */
    public final void m23386a(@Nullable Player player) {
        Player player2 = this.f19898w;
        if (player2 != player) {
            if (player2 != null) {
                player2.mo25314b(this.f19894s);
                if (player == null) {
                    m23370c();
                }
            }
            this.f19898w = player;
            if (player != null) {
                this.f19884R = player.mo25306f();
                this.f19885S = player.mo25308d();
                player.mo25328a(this.f19894s);
                if (this.f19885S != 1) {
                    m23393a();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m23384a(ControlDispatcher dVar) {
        if (dVar == null) {
            dVar = new DefaultControlDispatcher();
        }
        this.f19899x = dVar;
    }

    /* renamed from: a */
    public final void m23383a(AbstractC2820e eVar) {
        this.f19867A = eVar;
    }

    /* renamed from: a */
    public final void m23391a(long j) {
        if (this.f19873G != j) {
            this.f19873G = j;
            m23376b();
        }
    }

    /* renamed from: b */
    public final void m23374b(long j) {
        if (this.f19874H != j) {
            this.f19874H = j;
            m23376b();
        }
    }

    /* renamed from: a */
    public final void m23377a(boolean z) {
        if (this.f19869C != z) {
            this.f19869C = z;
            m23376b();
        }
    }

    /* renamed from: b */
    public final void m23371b(boolean z) {
        if (this.f19870D != z) {
            this.f19870D = z;
            m23376b();
        }
    }

    /* renamed from: a */
    public final void m23378a(@Nullable String str) {
        if (!C2855ab.m22955a((Object) str, (Object) this.f19871E)) {
            this.f19871E = str;
            if (f19863g.equals(str)) {
                this.f19872F = ((NotificationCompat.Action) Assertions.m22991a(this.f19896u.get(f19863g))).f4225r;
            } else if (str != null) {
                this.f19872F = ((NotificationCompat.Action) Assertions.m22991a(this.f19897v.get(str))).f4225r;
            } else {
                this.f19872F = null;
            }
            m23376b();
        }
    }

    /* renamed from: a */
    public final void m23387a(MediaSessionCompat.Token token) {
        if (!C2855ab.m22955a(this.f19868B, token)) {
            this.f19868B = token;
            m23376b();
        }
    }

    /* renamed from: a */
    public final void m23392a(int i) {
        if (this.f19875I != i) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                    this.f19875I = i;
                    m23376b();
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }
    }

    /* renamed from: c */
    public final void m23366c(boolean z) {
        if (this.f19876J != z) {
            this.f19876J = z;
            m23376b();
        }
    }

    /* renamed from: b */
    public final void m23375b(int i) {
        if (this.f19877K != i) {
            this.f19877K = i;
            m23376b();
        }
    }

    /* renamed from: c */
    public final void m23369c(int i) {
        if (this.f19878L != i) {
            this.f19878L = i;
            m23376b();
        }
    }

    /* renamed from: d */
    public final void m23363d(boolean z) {
        if (this.f19882P != z) {
            this.f19882P = z;
            m23376b();
        }
    }

    /* renamed from: d */
    public final void m23365d(int i) {
        if (this.f19881O != i) {
            switch (i) {
                case -2:
                case -1:
                case 0:
                case 1:
                case 2:
                    this.f19881O = i;
                    m23376b();
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }
    }

    /* renamed from: e */
    public final void m23362e(@DrawableRes int i) {
        if (this.f19879M != i) {
            this.f19879M = i;
            m23376b();
        }
    }

    /* renamed from: e */
    public final void m23360e(boolean z) {
        if (this.f19883Q != z) {
            this.f19883Q = z;
            m23376b();
        }
    }

    /* renamed from: f */
    public final void m23359f(int i) {
        if (this.f19880N != i) {
            switch (i) {
                case -1:
                case 0:
                case 1:
                    this.f19880N = i;
                    m23376b();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresNonNull({"player"})
    /* renamed from: a */
    public Notification m23388a(@Nullable Bitmap bitmap) {
        Notification a = m23385a(this.f19898w, bitmap);
        this.f19892q.m39904a(this.f19888m, a);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m23393a() {
        if (this.f19898w != null) {
            Notification a = m23388a((Bitmap) null);
            if (!this.f19900y) {
                this.f19900y = true;
                this.f19886k.registerReceiver(this.f19895t, this.f19893r);
                AbstractC2820e eVar = this.f19867A;
                if (eVar != null) {
                    eVar.m23340a(this.f19888m, a);
                }
            }
        }
    }

    /* renamed from: b */
    private void m23376b() {
        if (this.f19900y && this.f19898w != null) {
            m23388a((Bitmap) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m23370c() {
        if (this.f19900y) {
            this.f19892q.m39905a(this.f19888m);
            this.f19900y = false;
            this.f19886k.unregisterReceiver(this.f19895t);
            AbstractC2820e eVar = this.f19867A;
            if (eVar != null) {
                eVar.m23341a(this.f19888m);
            }
        }
    }

    /* renamed from: a */
    protected Notification m23385a(Player player, @Nullable Bitmap bitmap) {
        PendingIntent pendingIntent;
        NotificationCompat.Action action;
        boolean y = player.mo25287y();
        NotificationCompat.C0466d dVar = new NotificationCompat.C0466d(this.f19886k, this.f19887l);
        List<String> b = m23373b(player);
        for (int i = 0; i < b.size(); i++) {
            String str = b.get(i);
            if (this.f19896u.containsKey(str)) {
                action = this.f19896u.get(str);
            } else {
                action = this.f19897v.get(str);
            }
            if (action != null) {
                dVar.m40208a(action);
            }
        }
        NotificationCompat.C0893b bVar = new NotificationCompat.C0893b();
        dVar.m40205a(bVar);
        MediaSessionCompat.Token token = this.f19868B;
        if (token != null) {
            bVar.m36884a(token);
        }
        bVar.m36880a(m23368c(player));
        boolean z = this.f19871E != null && !y;
        bVar.m36881a(z);
        if (z && (pendingIntent = this.f19872F) != null) {
            dVar.m40194b(pendingIntent);
            bVar.m36885a(this.f19872F);
        }
        dVar.m40163g(this.f19875I).m40175d(this.f19882P).m40173e(this.f19878L).m40170e(this.f19876J).m40223a(this.f19879M).m40168f(this.f19880N).m40179d(this.f19881O).m40185c(this.f19877K);
        if (!this.f19883Q || player.mo25289w() || !player.mo25306f() || player.mo25308d() != 3) {
            dVar.m40201a(false).m40187b(false);
        } else {
            dVar.m40217a(System.currentTimeMillis() - player.mo25340B()).m40201a(true).m40187b(true);
        }
        dVar.m40204a((CharSequence) this.f19889n.m23345a(player));
        dVar.m40189b((CharSequence) this.f19889n.m23342c(player));
        if (bitmap == null) {
            AbstractC2818c cVar = this.f19889n;
            int i2 = this.f19901z + 1;
            this.f19901z = i2;
            bitmap = cVar.m23344a(player, new C2815a(i2));
        }
        if (bitmap != null) {
            dVar.m40213a(bitmap);
        }
        PendingIntent b2 = this.f19889n.m23343b(player);
        if (b2 != null) {
            dVar.m40215a(b2);
        }
        return dVar.m40180d();
    }

    /* renamed from: b */
    protected List<String> m23373b(Player player) {
        ArrayList arrayList = new ArrayList();
        if (!player.mo25287y()) {
            if (this.f19869C) {
                arrayList.add(f19859c);
            }
            if (this.f19874H > 0) {
                arrayList.add(f19862f);
            }
            if (this.f19870D) {
                if (player.mo25306f()) {
                    arrayList.add(f19858b);
                } else {
                    arrayList.add(f19857a);
                }
            }
            if (this.f19873G > 0) {
                arrayList.add(f19861e);
            }
            if (this.f19869C && player.mo25295q() != -1) {
                arrayList.add(f19860d);
            }
            AbstractC2817b bVar = this.f19890o;
            if (bVar != null) {
                arrayList.addAll(bVar.m23347a(player));
            }
            if (f19863g.equals(this.f19871E)) {
                arrayList.add(this.f19871E);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    protected int[] m23368c(Player player) {
        if (!this.f19870D) {
            return new int[0];
        }
        return new int[]{(this.f19869C ? 1 : 0) + (this.f19873G > 0 ? 1 : 0)};
    }

    /* renamed from: a */
    private static Map<String, NotificationCompat.Action> m23390a(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put(f19857a, new NotificationCompat.Action(C2824R.C2825drawable.exo_notification_play, context.getString(C2824R.string.exo_controls_play_description), PendingIntent.getBroadcast(context, 0, new Intent(f19857a).setPackage(context.getPackageName()), 268435456)));
        hashMap.put(f19858b, new NotificationCompat.Action(C2824R.C2825drawable.exo_notification_pause, context.getString(C2824R.string.exo_controls_pause_description), PendingIntent.getBroadcast(context, 0, new Intent(f19858b).setPackage(context.getPackageName()), 268435456)));
        hashMap.put(f19863g, new NotificationCompat.Action(C2824R.C2825drawable.exo_notification_stop, context.getString(C2824R.string.exo_controls_stop_description), PendingIntent.getBroadcast(context, 0, new Intent(f19863g).setPackage(context.getPackageName()), 268435456)));
        hashMap.put(f19862f, new NotificationCompat.Action(C2824R.C2825drawable.exo_notification_rewind, context.getString(C2824R.string.exo_controls_rewind_description), PendingIntent.getBroadcast(context, 0, new Intent(f19862f).setPackage(context.getPackageName()), 268435456)));
        hashMap.put(f19861e, new NotificationCompat.Action(C2824R.C2825drawable.exo_notification_fastforward, context.getString(C2824R.string.exo_controls_fastforward_description), PendingIntent.getBroadcast(context, 0, new Intent(f19861e).setPackage(context.getPackageName()), 268435456)));
        hashMap.put(f19859c, new NotificationCompat.Action(C2824R.C2825drawable.exo_notification_previous, context.getString(C2824R.string.exo_controls_previous_description), PendingIntent.getBroadcast(context, 0, new Intent(f19859c).setPackage(context.getPackageName()), 268435456)));
        hashMap.put(f19860d, new NotificationCompat.Action(C2824R.C2825drawable.exo_notification_next, context.getString(C2824R.string.exo_controls_next_description), PendingIntent.getBroadcast(context, 0, new Intent(f19860d).setPackage(context.getPackageName()), 268435456)));
        return hashMap;
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$f */
    /* loaded from: classes.dex */
    private class C2821f extends Player.AbstractC2425a {
        private C2821f() {
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo324a(boolean z, int i) {
            if (!((PlayerNotificationManager.this.f19884R == z || i == 1) && PlayerNotificationManager.this.f19885S == i)) {
                PlayerNotificationManager.this.m23393a();
            }
            PlayerNotificationManager.this.f19884R = z;
            PlayerNotificationManager.this.f19885S = i;
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo330a(Timeline acVar, @Nullable Object obj, int i) {
            if (PlayerNotificationManager.this.f19898w != null && PlayerNotificationManager.this.f19898w.mo25308d() != 1) {
                PlayerNotificationManager.this.m23393a();
            }
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo327a(PlaybackParameters uVar) {
            if (PlayerNotificationManager.this.f19898w != null && PlayerNotificationManager.this.f19898w.mo25308d() != 1) {
                PlayerNotificationManager.this.m23393a();
            }
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: b */
        public void mo323b(int i) {
            PlayerNotificationManager.this.m23393a();
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: c_ */
        public void mo311c_(int i) {
            if (PlayerNotificationManager.this.f19898w != null && PlayerNotificationManager.this.f19898w.mo25308d() != 1) {
                PlayerNotificationManager.this.m23393a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$d */
    /* loaded from: classes.dex */
    public class C2819d extends BroadcastReceiver {

        /* renamed from: b */
        private final Timeline.C2442b f19907b = new Timeline.C2442b();

        public C2819d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Player player = PlayerNotificationManager.this.f19898w;
            if (player != null && PlayerNotificationManager.this.f19900y) {
                String action = intent.getAction();
                if (PlayerNotificationManager.f19857a.equals(action) || PlayerNotificationManager.f19858b.equals(action)) {
                    PlayerNotificationManager.this.f19899x.mo25837a(player, PlayerNotificationManager.f19857a.equals(action));
                } else if (PlayerNotificationManager.f19861e.equals(action) || PlayerNotificationManager.f19862f.equals(action)) {
                    PlayerNotificationManager.this.f19899x.mo25838a(player, player.mo25296p(), player.mo25292t() + (PlayerNotificationManager.f19861e.equals(action) ? PlayerNotificationManager.this.f19873G : -PlayerNotificationManager.this.f19874H));
                } else if (PlayerNotificationManager.f19860d.equals(action)) {
                    int q = player.mo25295q();
                    if (q != -1) {
                        PlayerNotificationManager.this.f19899x.mo25838a(player, q, C2423C.f15137b);
                    }
                } else if (PlayerNotificationManager.f19859c.equals(action)) {
                    player.mo25336F().m26247a(player.mo25296p(), this.f19907b);
                    int r = player.mo25294r();
                    if (r == -1 || (player.mo25292t() > PlayerNotificationManager.f19866j && (!this.f19907b.f15323e || this.f19907b.f15322d))) {
                        PlayerNotificationManager.this.f19899x.mo25838a(player, player.mo25296p(), C2423C.f15137b);
                    } else {
                        PlayerNotificationManager.this.f19899x.mo25838a(player, r, C2423C.f15137b);
                    }
                } else if (PlayerNotificationManager.f19863g.equals(action)) {
                    PlayerNotificationManager.this.f19899x.mo25835c(player, true);
                    PlayerNotificationManager.this.m23370c();
                } else if (PlayerNotificationManager.this.f19890o != null && PlayerNotificationManager.this.f19897v.containsKey(action)) {
                    PlayerNotificationManager.this.f19890o.m23346a(player, action, intent);
                }
            }
        }
    }
}
