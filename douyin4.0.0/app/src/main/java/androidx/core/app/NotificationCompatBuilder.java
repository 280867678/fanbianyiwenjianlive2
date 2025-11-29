package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.app.m */
/* loaded from: classes.dex */
public class NotificationCompatBuilder implements NotificationBuilderWithBuilderAccessor {

    /* renamed from: a */
    private final Notification.Builder f4495a;

    /* renamed from: b */
    private final NotificationCompat.C0466d f4496b;

    /* renamed from: c */
    private RemoteViews f4497c;

    /* renamed from: d */
    private RemoteViews f4498d;

    /* renamed from: e */
    private final List<Bundle> f4499e = new ArrayList();

    /* renamed from: f */
    private final Bundle f4500f = new Bundle();

    /* renamed from: g */
    private int f4501g;

    /* renamed from: h */
    private RemoteViews f4502h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NotificationCompatBuilder(NotificationCompat.C0466d dVar) {
        this.f4496b = dVar;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4495a = new Notification.Builder(dVar.f4292a, dVar.f4282J);
        } else {
            this.f4495a = new Notification.Builder(dVar.f4292a);
        }
        Notification notification = dVar.f4289Q;
        this.f4495a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, dVar.f4299h).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(dVar.f4295d).setContentText(dVar.f4296e).setContentInfo(dVar.f4301j).setContentIntent(dVar.f4297f).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(dVar.f4298g, (notification.flags & 128) != 0).setLargeIcon(dVar.f4300i).setNumber(dVar.f4302k).setProgress(dVar.f4310s, dVar.f4311t, dVar.f4312u);
        if (Build.VERSION.SDK_INT < 21) {
            this.f4495a.setSound(notification.sound, notification.audioStreamType);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            this.f4495a.setSubText(dVar.f4308q).setUsesChronometer(dVar.f4305n).setPriority(dVar.f4303l);
            Iterator<NotificationCompat.Action> it = dVar.f4293b.iterator();
            while (it.hasNext()) {
                m39924a(it.next());
            }
            if (dVar.f4275C != null) {
                this.f4500f.putAll(dVar.f4275C);
            }
            if (Build.VERSION.SDK_INT < 20) {
                if (dVar.f4316y) {
                    this.f4500f.putBoolean(NotificationCompatExtras.f4503a, true);
                }
                if (dVar.f4313v != null) {
                    this.f4500f.putString(NotificationCompatExtras.f4504b, dVar.f4313v);
                    if (dVar.f4314w) {
                        this.f4500f.putBoolean(NotificationCompatExtras.f4505c, true);
                    } else {
                        this.f4500f.putBoolean(NotificationManagerCompat.f4534a, true);
                    }
                }
                if (dVar.f4315x != null) {
                    this.f4500f.putString(NotificationCompatExtras.f4506d, dVar.f4315x);
                }
            }
            this.f4497c = dVar.f4279G;
            this.f4498d = dVar.f4280H;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.f4495a.setShowWhen(dVar.f4304m);
            if (Build.VERSION.SDK_INT < 21 && dVar.f4291S != null && !dVar.f4291S.isEmpty()) {
                this.f4500f.putStringArray(NotificationCompat.f4144P, (String[]) dVar.f4291S.toArray(new String[dVar.f4291S.size()]));
            }
        }
        if (Build.VERSION.SDK_INT >= 20) {
            this.f4495a.setLocalOnly(dVar.f4316y).setGroup(dVar.f4313v).setGroupSummary(dVar.f4314w).setSortKey(dVar.f4315x);
            this.f4501g = dVar.f4286N;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.f4495a.setCategory(dVar.f4274B).setColor(dVar.f4276D).setVisibility(dVar.f4277E).setPublicVersion(dVar.f4278F).setSound(notification.sound, notification.audioAttributes);
            Iterator<String> it2 = dVar.f4291S.iterator();
            while (it2.hasNext()) {
                this.f4495a.addPerson(it2.next());
            }
            this.f4502h = dVar.f4281I;
            if (dVar.f4294c.size() > 0) {
                Bundle bundle = dVar.m40198b().getBundle("android.car.EXTENSIONS");
                bundle = bundle == null ? new Bundle() : bundle;
                Bundle bundle2 = new Bundle();
                for (int i = 0; i < dVar.f4294c.size(); i++) {
                    bundle2.putBundle(Integer.toString(i), NotificationCompatJellybean.m39914a(dVar.f4294c.get(i)));
                }
                bundle.putBundle("invisible_actions", bundle2);
                dVar.m40198b().putBundle("android.car.EXTENSIONS", bundle);
                this.f4500f.putBundle("android.car.EXTENSIONS", bundle);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.f4495a.setExtras(dVar.f4275C).setRemoteInputHistory(dVar.f4309r);
            if (dVar.f4279G != null) {
                this.f4495a.setCustomContentView(dVar.f4279G);
            }
            if (dVar.f4280H != null) {
                this.f4495a.setCustomBigContentView(dVar.f4280H);
            }
            if (dVar.f4281I != null) {
                this.f4495a.setCustomHeadsUpContentView(dVar.f4281I);
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4495a.setBadgeIconType(dVar.f4283K).setShortcutId(dVar.f4284L).setTimeoutAfter(dVar.f4285M).setGroupAlertBehavior(dVar.f4286N);
            if (dVar.f4273A) {
                this.f4495a.setColorized(dVar.f4317z);
            }
            if (!TextUtils.isEmpty(dVar.f4282J)) {
                this.f4495a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f4495a.setAllowSystemGeneratedContextualActions(dVar.f4287O);
            this.f4495a.setBubbleMetadata(NotificationCompat.C0464c.m40240a(dVar.f4288P));
        }
        if (dVar.f4290R) {
            if (this.f4496b.f4314w) {
                this.f4501g = 2;
            } else {
                this.f4501g = 1;
            }
            this.f4495a.setVibrate(null);
            this.f4495a.setSound(null);
            notification.defaults &= -2;
            notification.defaults &= -3;
            this.f4495a.setDefaults(notification.defaults);
            if (Build.VERSION.SDK_INT >= 26) {
                if (TextUtils.isEmpty(this.f4496b.f4313v)) {
                    this.f4495a.setGroup(NotificationCompat.f4156aA);
                }
                this.f4495a.setGroupAlertBehavior(this.f4501g);
            }
        }
    }

    @Override // androidx.core.app.NotificationBuilderWithBuilderAccessor
    /* renamed from: a */
    public Notification.Builder mo39926a() {
        return this.f4495a;
    }

    /* renamed from: b */
    public Notification m39923b() {
        Bundle a;
        RemoteViews d;
        RemoteViews c;
        NotificationCompat.AbstractC0475j jVar = this.f4496b.f4307p;
        if (jVar != null) {
            jVar.mo36882a(this);
        }
        RemoteViews b = jVar != null ? jVar.mo36878b(this) : null;
        Notification c2 = m39922c();
        if (b != null) {
            c2.contentView = b;
        } else if (this.f4496b.f4279G != null) {
            c2.contentView = this.f4496b.f4279G;
        }
        if (!(Build.VERSION.SDK_INT < 16 || jVar == null || (c = jVar.mo36876c(this)) == null)) {
            c2.bigContentView = c;
        }
        if (!(Build.VERSION.SDK_INT < 21 || jVar == null || (d = this.f4496b.f4307p.mo36890d(this)) == null)) {
            c2.headsUpContentView = d;
        }
        if (!(Build.VERSION.SDK_INT < 16 || jVar == null || (a = NotificationCompat.m40303a(c2)) == null)) {
            jVar.mo40095a(a);
        }
        return c2;
    }

    /* renamed from: a */
    private void m39924a(NotificationCompat.Action action) {
        Notification.Action.Builder builder;
        Bundle bundle;
        if (Build.VERSION.SDK_INT >= 20) {
            IconCompat b = action.m40284b();
            if (Build.VERSION.SDK_INT >= 23) {
                builder = new Notification.Action.Builder(b != null ? b.m39494f() : null, action.m40283c(), action.m40282d());
            } else {
                builder = new Notification.Action.Builder(b != null ? b.m39503c() : 0, action.m40283c(), action.m40282d());
            }
            if (action.m40279g() != null) {
                for (RemoteInput remoteInput : RemoteInput.m40017a(action.m40279g())) {
                    builder.addRemoteInput(remoteInput);
                }
            }
            if (action.m40281e() != null) {
                bundle = new Bundle(action.m40281e());
            } else {
                bundle = new Bundle();
            }
            bundle.putBoolean("android.support.allowGeneratedReplies", action.m40280f());
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setAllowGeneratedReplies(action.m40280f());
            }
            bundle.putInt("android.support.action.semanticAction", action.m40278h());
            if (Build.VERSION.SDK_INT >= 28) {
                builder.setSemanticAction(action.m40278h());
            }
            if (Build.VERSION.SDK_INT >= 29) {
                builder.setContextual(action.m40277i());
            }
            bundle.putBoolean("android.support.action.showsUserInterface", action.m40275k());
            builder.addExtras(bundle);
            this.f4495a.addAction(builder.build());
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f4499e.add(NotificationCompatJellybean.m39919a(this.f4495a, action));
        }
    }

    /* renamed from: c */
    protected Notification m39922c() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f4495a.build();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Notification build = this.f4495a.build();
            if (this.f4501g != 0) {
                if (!(build.getGroup() == null || (build.flags & 512) == 0 || this.f4501g != 2)) {
                    m39925a(build);
                }
                if (build.getGroup() != null && (build.flags & 512) == 0 && this.f4501g == 1) {
                    m39925a(build);
                }
            }
            return build;
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.f4495a.setExtras(this.f4500f);
            Notification build2 = this.f4495a.build();
            RemoteViews remoteViews = this.f4497c;
            if (remoteViews != null) {
                build2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.f4498d;
            if (remoteViews2 != null) {
                build2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.f4502h;
            if (remoteViews3 != null) {
                build2.headsUpContentView = remoteViews3;
            }
            if (this.f4501g != 0) {
                if (!(build2.getGroup() == null || (build2.flags & 512) == 0 || this.f4501g != 2)) {
                    m39925a(build2);
                }
                if (build2.getGroup() != null && (build2.flags & 512) == 0 && this.f4501g == 1) {
                    m39925a(build2);
                }
            }
            return build2;
        } else if (Build.VERSION.SDK_INT >= 20) {
            this.f4495a.setExtras(this.f4500f);
            Notification build3 = this.f4495a.build();
            RemoteViews remoteViews4 = this.f4497c;
            if (remoteViews4 != null) {
                build3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.f4498d;
            if (remoteViews5 != null) {
                build3.bigContentView = remoteViews5;
            }
            if (this.f4501g != 0) {
                if (!(build3.getGroup() == null || (build3.flags & 512) == 0 || this.f4501g != 2)) {
                    m39925a(build3);
                }
                if (build3.getGroup() != null && (build3.flags & 512) == 0 && this.f4501g == 1) {
                    m39925a(build3);
                }
            }
            return build3;
        } else if (Build.VERSION.SDK_INT >= 19) {
            SparseArray<Bundle> a = NotificationCompatJellybean.m39912a(this.f4499e);
            if (a != null) {
                this.f4500f.putSparseParcelableArray(NotificationCompatExtras.f4507e, a);
            }
            this.f4495a.setExtras(this.f4500f);
            Notification build4 = this.f4495a.build();
            RemoteViews remoteViews6 = this.f4497c;
            if (remoteViews6 != null) {
                build4.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.f4498d;
            if (remoteViews7 != null) {
                build4.bigContentView = remoteViews7;
            }
            return build4;
        } else if (Build.VERSION.SDK_INT < 16) {
            return this.f4495a.getNotification();
        } else {
            Notification build5 = this.f4495a.build();
            Bundle a2 = NotificationCompat.m40303a(build5);
            Bundle bundle = new Bundle(this.f4500f);
            for (String str : this.f4500f.keySet()) {
                if (a2.containsKey(str)) {
                    bundle.remove(str);
                }
            }
            a2.putAll(bundle);
            SparseArray<Bundle> a3 = NotificationCompatJellybean.m39912a(this.f4499e);
            if (a3 != null) {
                NotificationCompat.m40303a(build5).putSparseParcelableArray(NotificationCompatExtras.f4507e, a3);
            }
            RemoteViews remoteViews8 = this.f4497c;
            if (remoteViews8 != null) {
                build5.contentView = remoteViews8;
            }
            RemoteViews remoteViews9 = this.f4498d;
            if (remoteViews9 != null) {
                build5.bigContentView = remoteViews9;
            }
            return build5;
        }
    }

    /* renamed from: a */
    private void m39925a(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -2;
        notification.defaults &= -3;
    }
}
