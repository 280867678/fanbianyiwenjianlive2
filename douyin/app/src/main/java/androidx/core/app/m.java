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
/* compiled from: NotificationCompatBuilder.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class m implements l {

    /* renamed from: a  reason: collision with root package name */
    private final Notification.Builder f761a;

    /* renamed from: b  reason: collision with root package name */
    private final NotificationCompat.e f762b;

    /* renamed from: c  reason: collision with root package name */
    private RemoteViews f763c;

    /* renamed from: d  reason: collision with root package name */
    private RemoteViews f764d;
    private final List<Bundle> e = new ArrayList();
    private final Bundle f = new Bundle();
    private int g;
    private RemoteViews h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(NotificationCompat.e eVar) {
        ArrayList<String> arrayList;
        this.f762b = eVar;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f761a = new Notification.Builder(eVar.f694a, eVar.J);
        } else {
            this.f761a = new Notification.Builder(eVar.f694a);
        }
        Notification notification = eVar.Q;
        this.f761a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.h).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f697d).setContentText(eVar.e).setContentInfo(eVar.j).setContentIntent(eVar.f).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.g, (notification.flags & 128) != 0).setLargeIcon(eVar.i).setNumber(eVar.k).setProgress(eVar.s, eVar.t, eVar.u);
        if (Build.VERSION.SDK_INT < 21) {
            this.f761a.setSound(notification.sound, notification.audioStreamType);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            this.f761a.setSubText(eVar.q).setUsesChronometer(eVar.n).setPriority(eVar.l);
            Iterator<NotificationCompat.Action> it = eVar.f695b.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            Bundle bundle = eVar.C;
            if (bundle != null) {
                this.f.putAll(bundle);
            }
            if (Build.VERSION.SDK_INT < 20) {
                if (eVar.y) {
                    this.f.putBoolean(n.f765a, true);
                }
                String str = eVar.v;
                if (str != null) {
                    this.f.putString(n.f766b, str);
                    if (eVar.w) {
                        this.f.putBoolean(n.f767c, true);
                    } else {
                        this.f.putBoolean(p.f, true);
                    }
                }
                String str2 = eVar.x;
                if (str2 != null) {
                    this.f.putString(n.f768d, str2);
                }
            }
            this.f763c = eVar.G;
            this.f764d = eVar.H;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.f761a.setShowWhen(eVar.m);
            if (Build.VERSION.SDK_INT < 21 && (arrayList = eVar.S) != null && !arrayList.isEmpty()) {
                Bundle bundle2 = this.f;
                ArrayList<String> arrayList2 = eVar.S;
                bundle2.putStringArray(NotificationCompat.P, (String[]) arrayList2.toArray(new String[arrayList2.size()]));
            }
        }
        if (Build.VERSION.SDK_INT >= 20) {
            this.f761a.setLocalOnly(eVar.y).setGroup(eVar.v).setGroupSummary(eVar.w).setSortKey(eVar.x);
            this.g = eVar.N;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.f761a.setCategory(eVar.B).setColor(eVar.D).setVisibility(eVar.E).setPublicVersion(eVar.F).setSound(notification.sound, notification.audioAttributes);
            Iterator<String> it2 = eVar.S.iterator();
            while (it2.hasNext()) {
                this.f761a.addPerson(it2.next());
            }
            this.h = eVar.I;
            if (eVar.f696c.size() > 0) {
                Bundle bundle3 = eVar.f().getBundle("android.car.EXTENSIONS");
                bundle3 = bundle3 == null ? new Bundle() : bundle3;
                Bundle bundle4 = new Bundle();
                for (int i = 0; i < eVar.f696c.size(); i++) {
                    bundle4.putBundle(Integer.toString(i), o.a(eVar.f696c.get(i)));
                }
                bundle3.putBundle("invisible_actions", bundle4);
                eVar.f().putBundle("android.car.EXTENSIONS", bundle3);
                this.f.putBundle("android.car.EXTENSIONS", bundle3);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.f761a.setExtras(eVar.C).setRemoteInputHistory(eVar.r);
            RemoteViews remoteViews = eVar.G;
            if (remoteViews != null) {
                this.f761a.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = eVar.H;
            if (remoteViews2 != null) {
                this.f761a.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = eVar.I;
            if (remoteViews3 != null) {
                this.f761a.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.f761a.setBadgeIconType(eVar.K).setShortcutId(eVar.L).setTimeoutAfter(eVar.M).setGroupAlertBehavior(eVar.N);
            if (eVar.A) {
                this.f761a.setColorized(eVar.z);
            }
            if (!TextUtils.isEmpty(eVar.J)) {
                this.f761a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f761a.setAllowSystemGeneratedContextualActions(eVar.O);
            this.f761a.setBubbleMetadata(NotificationCompat.d.a(eVar.P));
        }
        if (eVar.R) {
            if (this.f762b.w) {
                this.g = 2;
            } else {
                this.g = 1;
            }
            this.f761a.setVibrate(null);
            this.f761a.setSound(null);
            notification.defaults &= -2;
            notification.defaults &= -3;
            this.f761a.setDefaults(notification.defaults);
            if (Build.VERSION.SDK_INT >= 26) {
                if (TextUtils.isEmpty(this.f762b.v)) {
                    this.f761a.setGroup(NotificationCompat.A0);
                }
                this.f761a.setGroupAlertBehavior(this.g);
            }
        }
    }

    @Override // androidx.core.app.l
    public Notification.Builder a() {
        return this.f761a;
    }

    public Notification b() {
        Bundle h;
        RemoteViews d2;
        RemoteViews b2;
        NotificationCompat.k kVar = this.f762b.p;
        if (kVar != null) {
            kVar.a(this);
        }
        RemoteViews c2 = kVar != null ? kVar.c(this) : null;
        Notification c3 = c();
        if (c2 != null) {
            c3.contentView = c2;
        } else {
            RemoteViews remoteViews = this.f762b.G;
            if (remoteViews != null) {
                c3.contentView = remoteViews;
            }
        }
        if (!(Build.VERSION.SDK_INT < 16 || kVar == null || (b2 = kVar.b(this)) == null)) {
            c3.bigContentView = b2;
        }
        if (!(Build.VERSION.SDK_INT < 21 || kVar == null || (d2 = this.f762b.p.d(this)) == null)) {
            c3.headsUpContentView = d2;
        }
        if (!(Build.VERSION.SDK_INT < 16 || kVar == null || (h = NotificationCompat.h(c3)) == null)) {
            kVar.a(h);
        }
        return c3;
    }

    protected Notification c() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            return this.f761a.build();
        }
        if (i >= 24) {
            Notification build = this.f761a.build();
            if (this.g != 0) {
                if (!(build.getGroup() == null || (build.flags & 512) == 0 || this.g != 2)) {
                    a(build);
                }
                if (build.getGroup() != null && (build.flags & 512) == 0 && this.g == 1) {
                    a(build);
                }
            }
            return build;
        } else if (i >= 21) {
            this.f761a.setExtras(this.f);
            Notification build2 = this.f761a.build();
            RemoteViews remoteViews = this.f763c;
            if (remoteViews != null) {
                build2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.f764d;
            if (remoteViews2 != null) {
                build2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.h;
            if (remoteViews3 != null) {
                build2.headsUpContentView = remoteViews3;
            }
            if (this.g != 0) {
                if (!(build2.getGroup() == null || (build2.flags & 512) == 0 || this.g != 2)) {
                    a(build2);
                }
                if (build2.getGroup() != null && (build2.flags & 512) == 0 && this.g == 1) {
                    a(build2);
                }
            }
            return build2;
        } else if (i >= 20) {
            this.f761a.setExtras(this.f);
            Notification build3 = this.f761a.build();
            RemoteViews remoteViews4 = this.f763c;
            if (remoteViews4 != null) {
                build3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.f764d;
            if (remoteViews5 != null) {
                build3.bigContentView = remoteViews5;
            }
            if (this.g != 0) {
                if (!(build3.getGroup() == null || (build3.flags & 512) == 0 || this.g != 2)) {
                    a(build3);
                }
                if (build3.getGroup() != null && (build3.flags & 512) == 0 && this.g == 1) {
                    a(build3);
                }
            }
            return build3;
        } else if (i >= 19) {
            SparseArray<Bundle> a2 = o.a(this.e);
            if (a2 != null) {
                this.f.putSparseParcelableArray(n.e, a2);
            }
            this.f761a.setExtras(this.f);
            Notification build4 = this.f761a.build();
            RemoteViews remoteViews6 = this.f763c;
            if (remoteViews6 != null) {
                build4.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.f764d;
            if (remoteViews7 != null) {
                build4.bigContentView = remoteViews7;
            }
            return build4;
        } else if (i < 16) {
            return this.f761a.getNotification();
        } else {
            Notification build5 = this.f761a.build();
            Bundle h = NotificationCompat.h(build5);
            Bundle bundle = new Bundle(this.f);
            for (String str : this.f.keySet()) {
                if (h.containsKey(str)) {
                    bundle.remove(str);
                }
            }
            h.putAll(bundle);
            SparseArray<Bundle> a3 = o.a(this.e);
            if (a3 != null) {
                NotificationCompat.h(build5).putSparseParcelableArray(n.e, a3);
            }
            RemoteViews remoteViews8 = this.f763c;
            if (remoteViews8 != null) {
                build5.contentView = remoteViews8;
            }
            RemoteViews remoteViews9 = this.f764d;
            if (remoteViews9 != null) {
                build5.bigContentView = remoteViews9;
            }
            return build5;
        }
    }

    private void a(NotificationCompat.Action action) {
        Notification.Action.Builder builder;
        Bundle bundle;
        int i = Build.VERSION.SDK_INT;
        if (i >= 20) {
            IconCompat f = action.f();
            if (Build.VERSION.SDK_INT >= 23) {
                builder = new Notification.Action.Builder(f != null ? f.n() : null, action.j(), action.a());
            } else {
                builder = new Notification.Action.Builder(f != null ? f.j() : 0, action.j(), action.a());
            }
            if (action.g() != null) {
                for (RemoteInput remoteInput : RemoteInput.a(action.g())) {
                    builder.addRemoteInput(remoteInput);
                }
            }
            if (action.d() != null) {
                bundle = new Bundle(action.d());
            } else {
                bundle = new Bundle();
            }
            bundle.putBoolean("android.support.allowGeneratedReplies", action.b());
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setAllowGeneratedReplies(action.b());
            }
            bundle.putInt("android.support.action.semanticAction", action.h());
            if (Build.VERSION.SDK_INT >= 28) {
                builder.setSemanticAction(action.h());
            }
            if (Build.VERSION.SDK_INT >= 29) {
                builder.setContextual(action.k());
            }
            bundle.putBoolean("android.support.action.showsUserInterface", action.i());
            builder.addExtras(bundle);
            this.f761a.addAction(builder.build());
        } else if (i >= 16) {
            this.e.add(o.a(this.f761a, action));
        }
    }

    private void a(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -2;
        notification.defaults &= -3;
    }
}
