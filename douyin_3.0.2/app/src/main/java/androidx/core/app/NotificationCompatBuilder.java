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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.app.m */
/* loaded from: classes.dex */
public class NotificationCompatBuilder implements NotificationBuilderWithBuilderAccessor {

    /* renamed from: a */
    private final Notification.Builder f3138a;

    /* renamed from: b */
    private final NotificationCompat.C0350c f3139b;

    /* renamed from: c */
    private RemoteViews f3140c;

    /* renamed from: d */
    private RemoteViews f3141d;

    /* renamed from: e */
    private final List<Bundle> f3142e = new ArrayList();

    /* renamed from: f */
    private final Bundle f3143f = new Bundle();

    /* renamed from: g */
    private int f3144g;

    /* renamed from: h */
    private RemoteViews f3145h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NotificationCompatBuilder(NotificationCompat.C0350c cVar) {
        this.f3139b = cVar;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3138a = new Notification.Builder(cVar.f2940a, cVar.f2933I);
        } else {
            this.f3138a = new Notification.Builder(cVar.f2940a);
        }
        Notification notification = cVar.f2938N;
        this.f3138a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, cVar.f2947h).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(cVar.f2943d).setContentText(cVar.f2944e).setContentInfo(cVar.f2949j).setContentIntent(cVar.f2945f).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(cVar.f2946g, (notification.flags & 128) != 0).setLargeIcon(cVar.f2948i).setNumber(cVar.f2950k).setProgress(cVar.f2957r, cVar.f2958s, cVar.f2959t);
        if (Build.VERSION.SDK_INT < 21) {
            this.f3138a.setSound(notification.sound, notification.audioStreamType);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3138a.setSubText(cVar.f2955p).setUsesChronometer(cVar.f2953n).setPriority(cVar.f2951l);
            Iterator<NotificationCompat.Action> it = cVar.f2941b.iterator();
            while (it.hasNext()) {
                m36123a(it.next());
            }
            if (cVar.f2926B != null) {
                this.f3143f.putAll(cVar.f2926B);
            }
            if (Build.VERSION.SDK_INT < 20) {
                if (cVar.f2963x) {
                    this.f3143f.putBoolean(NotificationCompatExtras.f3146a, true);
                }
                if (cVar.f2960u != null) {
                    this.f3143f.putString(NotificationCompatExtras.f3147b, cVar.f2960u);
                    if (cVar.f2961v) {
                        this.f3143f.putBoolean(NotificationCompatExtras.f3148c, true);
                    } else {
                        this.f3143f.putBoolean(NotificationManagerCompat.f3177a, true);
                    }
                }
                if (cVar.f2962w != null) {
                    this.f3143f.putString(NotificationCompatExtras.f3149d, cVar.f2962w);
                }
            }
            this.f3140c = cVar.f2930F;
            this.f3141d = cVar.f2931G;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.f3138a.setShowWhen(cVar.f2952m);
            if (Build.VERSION.SDK_INT < 21 && cVar.f2939O != null && !cVar.f2939O.isEmpty()) {
                this.f3143f.putStringArray(NotificationCompat.f2814N, (String[]) cVar.f2939O.toArray(new String[cVar.f2939O.size()]));
            }
        }
        if (Build.VERSION.SDK_INT >= 20) {
            this.f3138a.setLocalOnly(cVar.f2963x).setGroup(cVar.f2960u).setGroupSummary(cVar.f2961v).setSortKey(cVar.f2962w);
            this.f3144g = cVar.f2937M;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3138a.setCategory(cVar.f2925A).setColor(cVar.f2927C).setVisibility(cVar.f2928D).setPublicVersion(cVar.f2929E).setSound(notification.sound, notification.audioAttributes);
            Iterator<String> it2 = cVar.f2939O.iterator();
            while (it2.hasNext()) {
                this.f3138a.addPerson(it2.next());
            }
            this.f3145h = cVar.f2932H;
            if (cVar.f2942c.size() > 0) {
                Bundle bundle = cVar.m36413a().getBundle("android.car.EXTENSIONS");
                bundle = bundle == null ? new Bundle() : bundle;
                Bundle bundle2 = new Bundle();
                for (int i = 0; i < cVar.f2942c.size(); i++) {
                    bundle2.putBundle(Integer.toString(i), NotificationCompatJellybean.m36113a(cVar.f2942c.get(i)));
                }
                bundle.putBundle("invisible_actions", bundle2);
                cVar.m36413a().putBundle("android.car.EXTENSIONS", bundle);
                this.f3143f.putBundle("android.car.EXTENSIONS", bundle);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.f3138a.setExtras(cVar.f2926B).setRemoteInputHistory(cVar.f2956q);
            if (cVar.f2930F != null) {
                this.f3138a.setCustomContentView(cVar.f2930F);
            }
            if (cVar.f2931G != null) {
                this.f3138a.setCustomBigContentView(cVar.f2931G);
            }
            if (cVar.f2932H != null) {
                this.f3138a.setCustomHeadsUpContentView(cVar.f2932H);
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3138a.setBadgeIconType(cVar.f2934J).setShortcutId(cVar.f2935K).setTimeoutAfter(cVar.f2936L).setGroupAlertBehavior(cVar.f2937M);
            if (cVar.f2965z) {
                this.f3138a.setColorized(cVar.f2964y);
            }
            if (!TextUtils.isEmpty(cVar.f2933I)) {
                this.f3138a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
    }

    @Override // androidx.core.app.NotificationBuilderWithBuilderAccessor
    /* renamed from: a */
    public Notification.Builder mo36125a() {
        return this.f3138a;
    }

    /* renamed from: b */
    public Notification m36122b() {
        Bundle a;
        RemoteViews d;
        RemoteViews c;
        NotificationCompat.AbstractC0359i iVar = this.f3139b.f2954o;
        if (iVar != null) {
            iVar.mo33184a(this);
        }
        RemoteViews b = iVar != null ? iVar.mo33180b(this) : null;
        Notification c2 = m36121c();
        if (b != null) {
            c2.contentView = b;
        } else if (this.f3139b.f2930F != null) {
            c2.contentView = this.f3139b.f2930F;
        }
        if (!(Build.VERSION.SDK_INT < 16 || iVar == null || (c = iVar.mo33178c(this)) == null)) {
            c2.bigContentView = c;
        }
        if (!(Build.VERSION.SDK_INT < 21 || iVar == null || (d = this.f3139b.f2954o.mo33192d(this)) == null)) {
            c2.headsUpContentView = d;
        }
        if (!(Build.VERSION.SDK_INT < 16 || iVar == null || (a = NotificationCompat.m36468a(c2)) == null)) {
            iVar.mo36290a(a);
        }
        return c2;
    }

    /* renamed from: a */
    private void m36123a(NotificationCompat.Action action) {
        Bundle bundle;
        if (Build.VERSION.SDK_INT >= 20) {
            Notification.Action.Builder builder = new Notification.Action.Builder(action.m36452a(), action.m36451b(), action.m36450c());
            if (action.m36447f() != null) {
                for (RemoteInput remoteInput : RemoteInput.m36214a(action.m36447f())) {
                    builder.addRemoteInput(remoteInput);
                }
            }
            if (action.m36449d() != null) {
                bundle = new Bundle(action.m36449d());
            } else {
                bundle = new Bundle();
            }
            bundle.putBoolean("android.support.allowGeneratedReplies", action.m36448e());
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setAllowGeneratedReplies(action.m36448e());
            }
            bundle.putInt("android.support.action.semanticAction", action.m36446g());
            if (Build.VERSION.SDK_INT >= 28) {
                builder.setSemanticAction(action.m36446g());
            }
            bundle.putBoolean("android.support.action.showsUserInterface", action.m36444i());
            builder.addExtras(bundle);
            this.f3138a.addAction(builder.build());
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f3142e.add(NotificationCompatJellybean.m36118a(this.f3138a, action));
        }
    }

    /* renamed from: c */
    protected Notification m36121c() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f3138a.build();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Notification build = this.f3138a.build();
            if (this.f3144g != 0) {
                if (!(build.getGroup() == null || (build.flags & 512) == 0 || this.f3144g != 2)) {
                    m36124a(build);
                }
                if (build.getGroup() != null && (build.flags & 512) == 0 && this.f3144g == 1) {
                    m36124a(build);
                }
            }
            return build;
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.f3138a.setExtras(this.f3143f);
            Notification build2 = this.f3138a.build();
            RemoteViews remoteViews = this.f3140c;
            if (remoteViews != null) {
                build2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.f3141d;
            if (remoteViews2 != null) {
                build2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.f3145h;
            if (remoteViews3 != null) {
                build2.headsUpContentView = remoteViews3;
            }
            if (this.f3144g != 0) {
                if (!(build2.getGroup() == null || (build2.flags & 512) == 0 || this.f3144g != 2)) {
                    m36124a(build2);
                }
                if (build2.getGroup() != null && (build2.flags & 512) == 0 && this.f3144g == 1) {
                    m36124a(build2);
                }
            }
            return build2;
        } else if (Build.VERSION.SDK_INT >= 20) {
            this.f3138a.setExtras(this.f3143f);
            Notification build3 = this.f3138a.build();
            RemoteViews remoteViews4 = this.f3140c;
            if (remoteViews4 != null) {
                build3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.f3141d;
            if (remoteViews5 != null) {
                build3.bigContentView = remoteViews5;
            }
            if (this.f3144g != 0) {
                if (!(build3.getGroup() == null || (build3.flags & 512) == 0 || this.f3144g != 2)) {
                    m36124a(build3);
                }
                if (build3.getGroup() != null && (build3.flags & 512) == 0 && this.f3144g == 1) {
                    m36124a(build3);
                }
            }
            return build3;
        } else if (Build.VERSION.SDK_INT >= 19) {
            SparseArray<Bundle> a = NotificationCompatJellybean.m36111a(this.f3142e);
            if (a != null) {
                this.f3143f.putSparseParcelableArray(NotificationCompatExtras.f3150e, a);
            }
            this.f3138a.setExtras(this.f3143f);
            Notification build4 = this.f3138a.build();
            RemoteViews remoteViews6 = this.f3140c;
            if (remoteViews6 != null) {
                build4.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.f3141d;
            if (remoteViews7 != null) {
                build4.bigContentView = remoteViews7;
            }
            return build4;
        } else if (Build.VERSION.SDK_INT < 16) {
            return this.f3138a.getNotification();
        } else {
            Notification build5 = this.f3138a.build();
            Bundle a2 = NotificationCompat.m36468a(build5);
            Bundle bundle = new Bundle(this.f3143f);
            for (String str : this.f3143f.keySet()) {
                if (a2.containsKey(str)) {
                    bundle.remove(str);
                }
            }
            a2.putAll(bundle);
            SparseArray<Bundle> a3 = NotificationCompatJellybean.m36111a(this.f3142e);
            if (a3 != null) {
                NotificationCompat.m36468a(build5).putSparseParcelableArray(NotificationCompatExtras.f3150e, a3);
            }
            RemoteViews remoteViews8 = this.f3140c;
            if (remoteViews8 != null) {
                build5.contentView = remoteViews8;
            }
            RemoteViews remoteViews9 = this.f3141d;
            if (remoteViews9 != null) {
                build5.bigContentView = remoteViews9;
            }
            return build5;
        }
    }

    /* renamed from: a */
    private void m36124a(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -2;
        notification.defaults &= -3;
    }
}
