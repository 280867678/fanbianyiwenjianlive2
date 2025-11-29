package android.support.p025v4.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import android.support.p025v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: android.support.v4.app.y */
/* loaded from: classes.dex */
class NotificationCompatBuilder implements NotificationBuilderWithBuilderAccessor {

    /* renamed from: a */
    private final Notification.Builder f1878a;

    /* renamed from: b */
    private final NotificationCompat.C0298b f1879b;

    /* renamed from: c */
    private RemoteViews f1880c;

    /* renamed from: d */
    private RemoteViews f1881d;

    /* renamed from: e */
    private final List<Bundle> f1882e = new ArrayList();

    /* renamed from: f */
    private final Bundle f1883f = new Bundle();

    /* renamed from: g */
    private int f1884g;

    /* renamed from: h */
    private RemoteViews f1885h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NotificationCompatBuilder(NotificationCompat.C0298b bVar) {
        this.f1879b = bVar;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1878a = new Notification.Builder(bVar.f1852a, bVar.f1845I);
        } else {
            this.f1878a = new Notification.Builder(bVar.f1852a);
        }
        Notification notification = bVar.f1850N;
        this.f1878a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, bVar.f1859h).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(bVar.f1855d).setContentText(bVar.f1856e).setContentInfo(bVar.f1861j).setContentIntent(bVar.f1857f).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(bVar.f1858g, (notification.flags & 128) != 0).setLargeIcon(bVar.f1860i).setNumber(bVar.f1862k).setProgress(bVar.f1869r, bVar.f1870s, bVar.f1871t);
        if (Build.VERSION.SDK_INT < 21) {
            this.f1878a.setSound(notification.sound, notification.audioStreamType);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            this.f1878a.setSubText(bVar.f1867p).setUsesChronometer(bVar.f1865n).setPriority(bVar.f1863l);
            Iterator<NotificationCompat.C0297a> it2 = bVar.f1853b.iterator();
            while (it2.hasNext()) {
                m24494a(it2.next());
            }
            if (bVar.f1838B != null) {
                this.f1883f.putAll(bVar.f1838B);
            }
            if (Build.VERSION.SDK_INT < 20) {
                if (bVar.f1875x) {
                    this.f1883f.putBoolean("android.support.localOnly", true);
                }
                if (bVar.f1872u != null) {
                    this.f1883f.putString("android.support.groupKey", bVar.f1872u);
                    if (bVar.f1873v) {
                        this.f1883f.putBoolean("android.support.isGroupSummary", true);
                    } else {
                        this.f1883f.putBoolean("android.support.useSideChannel", true);
                    }
                }
                if (bVar.f1874w != null) {
                    this.f1883f.putString("android.support.sortKey", bVar.f1874w);
                }
            }
            this.f1880c = bVar.f1842F;
            this.f1881d = bVar.f1843G;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1878a.setShowWhen(bVar.f1864m);
            if (Build.VERSION.SDK_INT < 21 && bVar.f1851O != null && !bVar.f1851O.isEmpty()) {
                this.f1883f.putStringArray("android.people", (String[]) bVar.f1851O.toArray(new String[bVar.f1851O.size()]));
            }
        }
        if (Build.VERSION.SDK_INT >= 20) {
            this.f1878a.setLocalOnly(bVar.f1875x).setGroup(bVar.f1872u).setGroupSummary(bVar.f1873v).setSortKey(bVar.f1874w);
            this.f1884g = bVar.f1849M;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.f1878a.setCategory(bVar.f1837A).setColor(bVar.f1839C).setVisibility(bVar.f1840D).setPublicVersion(bVar.f1841E).setSound(notification.sound, notification.audioAttributes);
            Iterator<String> it3 = bVar.f1851O.iterator();
            while (it3.hasNext()) {
                this.f1878a.addPerson(it3.next());
            }
            this.f1885h = bVar.f1844H;
            if (bVar.f1854c.size() > 0) {
                Bundle bundle = bVar.m24515a().getBundle("android.car.EXTENSIONS");
                bundle = bundle == null ? new Bundle() : bundle;
                Bundle bundle2 = new Bundle();
                for (int i = 0; i < bVar.f1854c.size(); i++) {
                    bundle2.putBundle(Integer.toString(i), NotificationCompatJellybean.m24489a(bVar.f1854c.get(i)));
                }
                bundle.putBundle("invisible_actions", bundle2);
                bVar.m24515a().putBundle("android.car.EXTENSIONS", bundle);
                this.f1883f.putBundle("android.car.EXTENSIONS", bundle);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.f1878a.setExtras(bVar.f1838B).setRemoteInputHistory(bVar.f1868q);
            if (bVar.f1842F != null) {
                this.f1878a.setCustomContentView(bVar.f1842F);
            }
            if (bVar.f1843G != null) {
                this.f1878a.setCustomBigContentView(bVar.f1843G);
            }
            if (bVar.f1844H != null) {
                this.f1878a.setCustomHeadsUpContentView(bVar.f1844H);
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1878a.setBadgeIconType(bVar.f1846J).setShortcutId(bVar.f1847K).setTimeoutAfter(bVar.f1848L).setGroupAlertBehavior(bVar.f1849M);
            if (bVar.f1877z) {
                this.f1878a.setColorized(bVar.f1876y);
            }
            if (!TextUtils.isEmpty(bVar.f1845I)) {
                this.f1878a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
    }

    /* renamed from: a */
    public Notification m24496a() {
        Bundle a;
        RemoteViews d;
        RemoteViews c;
        NotificationCompat.AbstractC0299c cVar = this.f1879b.f1866o;
        if (cVar != null) {
            cVar.m24500a(this);
        }
        RemoteViews b = cVar != null ? cVar.m24499b(this) : null;
        Notification b2 = m24493b();
        if (b != null) {
            b2.contentView = b;
        } else if (this.f1879b.f1842F != null) {
            b2.contentView = this.f1879b.f1842F;
        }
        if (!(Build.VERSION.SDK_INT < 16 || cVar == null || (c = cVar.m24498c(this)) == null)) {
            b2.bigContentView = c;
        }
        if (!(Build.VERSION.SDK_INT < 21 || cVar == null || (d = this.f1879b.f1866o.m24497d(this)) == null)) {
            b2.headsUpContentView = d;
        }
        if (!(Build.VERSION.SDK_INT < 16 || cVar == null || (a = NotificationCompat.m24525a(b2)) == null)) {
            cVar.m24501a(a);
        }
        return b2;
    }

    /* renamed from: a */
    private void m24494a(NotificationCompat.C0297a aVar) {
        Bundle bundle;
        if (Build.VERSION.SDK_INT >= 20) {
            Notification.Action.Builder builder = new Notification.Action.Builder(aVar.m24524a(), aVar.m24523b(), aVar.m24522c());
            if (aVar.m24519f() != null) {
                for (RemoteInput remoteInput : RemoteInput.m24844a(aVar.m24519f())) {
                    builder.addRemoteInput(remoteInput);
                }
            }
            if (aVar.m24521d() != null) {
                bundle = new Bundle(aVar.m24521d());
            } else {
                bundle = new Bundle();
            }
            bundle.putBoolean("android.support.allowGeneratedReplies", aVar.m24520e());
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setAllowGeneratedReplies(aVar.m24520e());
            }
            bundle.putInt("android.support.action.semanticAction", aVar.m24518g());
            if (Build.VERSION.SDK_INT >= 28) {
                builder.setSemanticAction(aVar.m24518g());
            }
            bundle.putBoolean("android.support.action.showsUserInterface", aVar.m24516i());
            builder.addExtras(bundle);
            this.f1878a.addAction(builder.build());
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f1882e.add(NotificationCompatJellybean.m24492a(this.f1878a, aVar));
        }
    }

    /* renamed from: b */
    protected Notification m24493b() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f1878a.build();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Notification build = this.f1878a.build();
            if (this.f1884g != 0) {
                if (!(build.getGroup() == null || (build.flags & 512) == 0 || this.f1884g != 2)) {
                    m24495a(build);
                }
                if (build.getGroup() != null && (build.flags & 512) == 0 && this.f1884g == 1) {
                    m24495a(build);
                }
            }
            return build;
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.f1878a.setExtras(this.f1883f);
            Notification build2 = this.f1878a.build();
            RemoteViews remoteViews = this.f1880c;
            if (remoteViews != null) {
                build2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.f1881d;
            if (remoteViews2 != null) {
                build2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.f1885h;
            if (remoteViews3 != null) {
                build2.headsUpContentView = remoteViews3;
            }
            if (this.f1884g != 0) {
                if (!(build2.getGroup() == null || (build2.flags & 512) == 0 || this.f1884g != 2)) {
                    m24495a(build2);
                }
                if (build2.getGroup() != null && (build2.flags & 512) == 0 && this.f1884g == 1) {
                    m24495a(build2);
                }
            }
            return build2;
        } else if (Build.VERSION.SDK_INT >= 20) {
            this.f1878a.setExtras(this.f1883f);
            Notification build3 = this.f1878a.build();
            RemoteViews remoteViews4 = this.f1880c;
            if (remoteViews4 != null) {
                build3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.f1881d;
            if (remoteViews5 != null) {
                build3.bigContentView = remoteViews5;
            }
            if (this.f1884g != 0) {
                if (!(build3.getGroup() == null || (build3.flags & 512) == 0 || this.f1884g != 2)) {
                    m24495a(build3);
                }
                if (build3.getGroup() != null && (build3.flags & 512) == 0 && this.f1884g == 1) {
                    m24495a(build3);
                }
            }
            return build3;
        } else if (Build.VERSION.SDK_INT >= 19) {
            SparseArray<Bundle> a = NotificationCompatJellybean.m24488a(this.f1882e);
            if (a != null) {
                this.f1883f.putSparseParcelableArray("android.support.actionExtras", a);
            }
            this.f1878a.setExtras(this.f1883f);
            Notification build4 = this.f1878a.build();
            RemoteViews remoteViews6 = this.f1880c;
            if (remoteViews6 != null) {
                build4.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.f1881d;
            if (remoteViews7 != null) {
                build4.bigContentView = remoteViews7;
            }
            return build4;
        } else if (Build.VERSION.SDK_INT < 16) {
            return this.f1878a.getNotification();
        } else {
            Notification build5 = this.f1878a.build();
            Bundle a2 = NotificationCompat.m24525a(build5);
            Bundle bundle = new Bundle(this.f1883f);
            for (String str : this.f1883f.keySet()) {
                if (a2.containsKey(str)) {
                    bundle.remove(str);
                }
            }
            a2.putAll(bundle);
            SparseArray<Bundle> a3 = NotificationCompatJellybean.m24488a(this.f1882e);
            if (a3 != null) {
                NotificationCompat.m24525a(build5).putSparseParcelableArray("android.support.actionExtras", a3);
            }
            RemoteViews remoteViews8 = this.f1880c;
            if (remoteViews8 != null) {
                build5.contentView = remoteViews8;
            }
            RemoteViews remoteViews9 = this.f1881d;
            if (remoteViews9 != null) {
                build5.bigContentView = remoteViews9;
            }
            return build5;
        }
    }

    /* renamed from: a */
    private void m24495a(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -2;
        notification.defaults &= -3;
    }
}
