package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.app.C0449g;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.core.app.h */
/* loaded from: classes.dex */
public class C0454h {

    /* renamed from: a */
    private final Notification.Builder f2765a;

    /* renamed from: b */
    private final C0449g.C0452c f2766b;

    /* renamed from: c */
    private RemoteViews f2767c;

    /* renamed from: d */
    private RemoteViews f2768d;

    /* renamed from: e */
    private final List<Bundle> f2769e = new ArrayList();

    /* renamed from: f */
    private final Bundle f2770f = new Bundle();

    /* renamed from: g */
    private int f2771g;

    /* renamed from: h */
    private RemoteViews f2772h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0454h(C0449g.C0452c c0452c) {
        ArrayList<String> arrayList;
        Bundle bundle;
        String str;
        this.f2766b = c0452c;
        int i = Build.VERSION.SDK_INT;
        Context context = c0452c.f2739a;
        this.f2765a = i >= 26 ? new Notification.Builder(context, c0452c.f2729I) : new Notification.Builder(context);
        Notification notification = c0452c.f2736P;
        this.f2765a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, c0452c.f2746h).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(c0452c.f2742d).setContentText(c0452c.f2743e).setContentInfo(c0452c.f2748j).setContentIntent(c0452c.f2744f).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(c0452c.f2745g, (notification.flags & 128) != 0).setLargeIcon(c0452c.f2747i).setNumber(c0452c.f2749k).setProgress(c0452c.f2756r, c0452c.f2757s, c0452c.f2758t);
        if (i < 21) {
            this.f2765a.setSound(notification.sound, notification.audioStreamType);
        }
        if (i >= 16) {
            this.f2765a.setSubText(c0452c.f2754p).setUsesChronometer(c0452c.f2752n).setPriority(c0452c.f2750l);
            Iterator<C0449g.C0450a> it = c0452c.f2740b.iterator();
            while (it.hasNext()) {
                m24673a(it.next());
            }
            Bundle bundle2 = c0452c.f2722B;
            if (bundle2 != null) {
                this.f2770f.putAll(bundle2);
            }
            if (Build.VERSION.SDK_INT < 20) {
                if (c0452c.f2762x) {
                    this.f2770f.putBoolean("android.support.localOnly", true);
                }
                String str2 = c0452c.f2759u;
                if (str2 != null) {
                    this.f2770f.putString("android.support.groupKey", str2);
                    if (c0452c.f2760v) {
                        bundle = this.f2770f;
                        str = "android.support.isGroupSummary";
                    } else {
                        bundle = this.f2770f;
                        str = "android.support.useSideChannel";
                    }
                    bundle.putBoolean(str, true);
                }
                String str3 = c0452c.f2761w;
                if (str3 != null) {
                    this.f2770f.putString("android.support.sortKey", str3);
                }
            }
            this.f2767c = c0452c.f2726F;
            this.f2768d = c0452c.f2727G;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19) {
            this.f2765a.setShowWhen(c0452c.f2751m);
            if (i2 < 21 && (arrayList = c0452c.f2738R) != null && !arrayList.isEmpty()) {
                Bundle bundle3 = this.f2770f;
                ArrayList<String> arrayList2 = c0452c.f2738R;
                bundle3.putStringArray("android.people", (String[]) arrayList2.toArray(new String[arrayList2.size()]));
            }
        }
        if (i2 >= 20) {
            this.f2765a.setLocalOnly(c0452c.f2762x).setGroup(c0452c.f2759u).setGroupSummary(c0452c.f2760v).setSortKey(c0452c.f2761w);
            this.f2771g = c0452c.f2733M;
        }
        if (i2 >= 21) {
            this.f2765a.setCategory(c0452c.f2721A).setColor(c0452c.f2723C).setVisibility(c0452c.f2724D).setPublicVersion(c0452c.f2725E).setSound(notification.sound, notification.audioAttributes);
            Iterator<String> it2 = c0452c.f2738R.iterator();
            while (it2.hasNext()) {
                this.f2765a.addPerson(it2.next());
            }
            this.f2772h = c0452c.f2728H;
            if (c0452c.f2741c.size() > 0) {
                Bundle bundle4 = c0452c.m24689c().getBundle("android.car.EXTENSIONS");
                bundle4 = bundle4 == null ? new Bundle() : bundle4;
                Bundle bundle5 = new Bundle();
                for (int i3 = 0; i3 < c0452c.f2741c.size(); i3++) {
                    bundle5.putBundle(Integer.toString(i3), C0455i.m24668b(c0452c.f2741c.get(i3)));
                }
                bundle4.putBundle("invisible_actions", bundle5);
                c0452c.m24689c().putBundle("android.car.EXTENSIONS", bundle4);
                this.f2770f.putBundle("android.car.EXTENSIONS", bundle4);
            }
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 24) {
            this.f2765a.setExtras(c0452c.f2722B).setRemoteInputHistory(c0452c.f2755q);
            RemoteViews remoteViews = c0452c.f2726F;
            if (remoteViews != null) {
                this.f2765a.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = c0452c.f2727G;
            if (remoteViews2 != null) {
                this.f2765a.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = c0452c.f2728H;
            if (remoteViews3 != null) {
                this.f2765a.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i4 >= 26) {
            this.f2765a.setBadgeIconType(c0452c.f2730J).setShortcutId(c0452c.f2731K).setTimeoutAfter(c0452c.f2732L).setGroupAlertBehavior(c0452c.f2733M);
            if (c0452c.f2764z) {
                this.f2765a.setColorized(c0452c.f2763y);
            }
            if (!TextUtils.isEmpty(c0452c.f2729I)) {
                this.f2765a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i4 >= 29) {
            this.f2765a.setAllowSystemGeneratedContextualActions(c0452c.f2734N);
            this.f2765a.setBubbleMetadata(C0449g.C0451b.m24692a(c0452c.f2735O));
        }
        if (c0452c.f2737Q) {
            if (this.f2766b.f2760v) {
                this.f2771g = 2;
            } else {
                this.f2771g = 1;
            }
            this.f2765a.setVibrate(null);
            this.f2765a.setSound(null);
            int i5 = notification.defaults & (-2);
            notification.defaults = i5;
            int i6 = i5 & (-3);
            notification.defaults = i6;
            this.f2765a.setDefaults(i6);
            if (i4 < 26) {
                return;
            }
            if (TextUtils.isEmpty(this.f2766b.f2759u)) {
                this.f2765a.setGroup("silent");
            }
            this.f2765a.setGroupAlertBehavior(this.f2771g);
        }
    }

    /* renamed from: a */
    private void m24673a(C0449g.C0450a c0450a) {
        int i = Build.VERSION.SDK_INT;
        if (i < 20) {
            if (i < 16) {
                return;
            }
            this.f2769e.add(C0455i.m24664f(this.f2765a, c0450a));
            return;
        }
        IconCompat m24698e = c0450a.m24698e();
        Notification.Action.Builder builder = i >= 23 ? new Notification.Action.Builder(m24698e != null ? m24698e.m24557n() : null, c0450a.m24694i(), c0450a.m24702a()) : new Notification.Action.Builder(m24698e != null ? m24698e.m24568c() : 0, c0450a.m24694i(), c0450a.m24702a());
        if (c0450a.m24697f() != null) {
            for (RemoteInput remoteInput : C0457k.m24660b(c0450a.m24697f())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = c0450a.m24699d() != null ? new Bundle(c0450a.m24699d()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", c0450a.m24701b());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            builder.setAllowGeneratedReplies(c0450a.m24701b());
        }
        bundle.putInt("android.support.action.semanticAction", c0450a.m24696g());
        if (i2 >= 28) {
            builder.setSemanticAction(c0450a.m24696g());
        }
        if (i2 >= 29) {
            builder.setContextual(c0450a.m24693j());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", c0450a.m24695h());
        builder.addExtras(bundle);
        this.f2765a.addAction(builder.build());
    }

    /* renamed from: d */
    private void m24670d(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        int i = notification.defaults & (-2);
        notification.defaults = i;
        notification.defaults = i & (-3);
    }

    /* renamed from: b */
    public Notification m24672b() {
        C0449g.AbstractC0453d abstractC0453d = this.f2766b.f2753o;
        if (abstractC0453d == null) {
            if (abstractC0453d != null) {
                throw null;
            }
            Notification m24671c = m24671c();
            C0449g.C0452c c0452c = this.f2766b;
            RemoteViews remoteViews = c0452c.f2726F;
            if (remoteViews != null) {
                m24671c.contentView = remoteViews;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 16 && abstractC0453d != null) {
                throw null;
            }
            if (i >= 21 && abstractC0453d != null) {
                C0449g.AbstractC0453d abstractC0453d2 = c0452c.f2753o;
                throw null;
            } else if (i >= 16 && abstractC0453d != null && C0449g.m24703a(m24671c) != null) {
                throw null;
            } else {
                return m24671c;
            }
        }
        throw null;
    }

    /* renamed from: c */
    protected Notification m24671c() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            return this.f2765a.build();
        }
        if (i >= 24) {
            Notification build = this.f2765a.build();
            if (this.f2771g != 0) {
                if (build.getGroup() != null && (build.flags & IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED) != 0 && this.f2771g == 2) {
                    m24670d(build);
                }
                if (build.getGroup() != null && (build.flags & IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED) == 0 && this.f2771g == 1) {
                    m24670d(build);
                }
            }
            return build;
        } else if (i >= 21) {
            this.f2765a.setExtras(this.f2770f);
            Notification build2 = this.f2765a.build();
            RemoteViews remoteViews = this.f2767c;
            if (remoteViews != null) {
                build2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.f2768d;
            if (remoteViews2 != null) {
                build2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.f2772h;
            if (remoteViews3 != null) {
                build2.headsUpContentView = remoteViews3;
            }
            if (this.f2771g != 0) {
                if (build2.getGroup() != null && (build2.flags & IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED) != 0 && this.f2771g == 2) {
                    m24670d(build2);
                }
                if (build2.getGroup() != null && (build2.flags & IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED) == 0 && this.f2771g == 1) {
                    m24670d(build2);
                }
            }
            return build2;
        } else if (i >= 20) {
            this.f2765a.setExtras(this.f2770f);
            Notification build3 = this.f2765a.build();
            RemoteViews remoteViews4 = this.f2767c;
            if (remoteViews4 != null) {
                build3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.f2768d;
            if (remoteViews5 != null) {
                build3.bigContentView = remoteViews5;
            }
            if (this.f2771g != 0) {
                if (build3.getGroup() != null && (build3.flags & IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED) != 0 && this.f2771g == 2) {
                    m24670d(build3);
                }
                if (build3.getGroup() != null && (build3.flags & IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED) == 0 && this.f2771g == 1) {
                    m24670d(build3);
                }
            }
            return build3;
        } else if (i >= 19) {
            SparseArray<Bundle> m24669a = C0455i.m24669a(this.f2769e);
            if (m24669a != null) {
                this.f2770f.putSparseParcelableArray("android.support.actionExtras", m24669a);
            }
            this.f2765a.setExtras(this.f2770f);
            Notification build4 = this.f2765a.build();
            RemoteViews remoteViews6 = this.f2767c;
            if (remoteViews6 != null) {
                build4.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.f2768d;
            if (remoteViews7 != null) {
                build4.bigContentView = remoteViews7;
            }
            return build4;
        } else if (i < 16) {
            return this.f2765a.getNotification();
        } else {
            Notification build5 = this.f2765a.build();
            Bundle m24703a = C0449g.m24703a(build5);
            Bundle bundle = new Bundle(this.f2770f);
            for (String str : this.f2770f.keySet()) {
                if (m24703a.containsKey(str)) {
                    bundle.remove(str);
                }
            }
            m24703a.putAll(bundle);
            SparseArray<Bundle> m24669a2 = C0455i.m24669a(this.f2769e);
            if (m24669a2 != null) {
                C0449g.m24703a(build5).putSparseParcelableArray("android.support.actionExtras", m24669a2);
            }
            RemoteViews remoteViews8 = this.f2767c;
            if (remoteViews8 != null) {
                build5.contentView = remoteViews8;
            }
            RemoteViews remoteViews9 = this.f2768d;
            if (remoteViews9 != null) {
                build5.bigContentView = remoteViews9;
            }
            return build5;
        }
    }
}
