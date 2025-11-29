package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import androidx.collection.ArraySet;
import androidx.core.app.NotificationCompat;
import androidx.core.content.LocusIdCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class NotificationCompatBuilder implements NotificationBuilderWithBuilderAccessor {

    /* renamed from: a */
    public final Context f3132a;

    /* renamed from: b */
    public final Notification.Builder f3133b;

    /* renamed from: c */
    public final NotificationCompat.Builder f3134c;

    /* renamed from: d */
    public RemoteViews f3135d;

    /* renamed from: e */
    public RemoteViews f3136e;

    /* renamed from: f */
    public final List<Bundle> f3137f = new ArrayList();

    /* renamed from: g */
    public final Bundle f3138g = new Bundle();

    /* renamed from: h */
    public int f3139h;

    /* renamed from: i */
    public RemoteViews f3140i;

    public NotificationCompatBuilder(NotificationCompat.Builder builder) {
        Icon icon;
        List<String> list;
        List<String> a;
        this.f3134c = builder;
        Context context = builder.f3075a;
        this.f3132a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3133b = new Notification.Builder(context, builder.f3063L);
        } else {
            this.f3133b = new Notification.Builder(context);
        }
        Notification notification = builder.f3071T;
        this.f3133b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, builder.f3083i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(builder.f3079e).setContentText(builder.f3080f).setContentInfo(builder.f3085k).setContentIntent(builder.f3081g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(builder.f3082h, (notification.flags & 128) != 0).setLargeIcon(builder.f3084j).setNumber(builder.f3086l).setProgress(builder.f3095u, builder.f3096v, builder.f3097w);
        if (Build.VERSION.SDK_INT < 21) {
            this.f3133b.setSound(notification.sound, notification.audioStreamType);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            this.f3133b.setSubText(builder.f3092r).setUsesChronometer(builder.f3089o).setPriority(builder.f3087m);
            Iterator<NotificationCompat.Action> it = builder.f3076b.iterator();
            while (it.hasNext()) {
                m40216a(it.next());
            }
            Bundle bundle = builder.f3056E;
            if (bundle != null) {
                this.f3138g.putAll(bundle);
            }
            if (Build.VERSION.SDK_INT < 20) {
                if (builder.f3052A) {
                    this.f3138g.putBoolean("android.support.localOnly", true);
                }
                String str = builder.f3098x;
                if (str != null) {
                    this.f3138g.putString("android.support.groupKey", str);
                    if (builder.f3099y) {
                        this.f3138g.putBoolean("android.support.isGroupSummary", true);
                    } else {
                        this.f3138g.putBoolean("android.support.useSideChannel", true);
                    }
                }
                String str2 = builder.f3100z;
                if (str2 != null) {
                    this.f3138g.putString("android.support.sortKey", str2);
                }
            }
            this.f3135d = builder.f3060I;
            this.f3136e = builder.f3061J;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            this.f3133b.setShowWhen(builder.f3088n);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 19 && i < 21 && (a = m40214a(m40215a(builder.f3077c), builder.f3074W)) != null && !a.isEmpty()) {
            this.f3138g.putStringArray("android.people", (String[]) a.toArray(new String[a.size()]));
        }
        if (Build.VERSION.SDK_INT >= 20) {
            this.f3133b.setLocalOnly(builder.f3052A).setGroup(builder.f3098x).setGroupSummary(builder.f3099y).setSortKey(builder.f3100z);
            this.f3139h = builder.f3068Q;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.f3133b.setCategory(builder.f3055D).setColor(builder.f3057F).setVisibility(builder.f3058G).setPublicVersion(builder.f3059H).setSound(notification.sound, notification.audioAttributes);
            if (Build.VERSION.SDK_INT < 28) {
                list = m40214a(m40215a(builder.f3077c), builder.f3074W);
            } else {
                list = builder.f3074W;
            }
            if (list != null && !list.isEmpty()) {
                for (String str3 : list) {
                    this.f3133b.addPerson(str3);
                }
            }
            this.f3140i = builder.f3062K;
            if (builder.f3078d.size() > 0) {
                Bundle bundle2 = builder.m40251e().getBundle("android.car.EXTENSIONS");
                bundle2 = bundle2 == null ? new Bundle() : bundle2;
                Bundle bundle3 = new Bundle(bundle2);
                Bundle bundle4 = new Bundle();
                for (int i2 = 0; i2 < builder.f3078d.size(); i2++) {
                    bundle4.putBundle(Integer.toString(i2), NotificationCompatJellybean.m40208a(builder.f3078d.get(i2)));
                }
                bundle2.putBundle("invisible_actions", bundle4);
                bundle3.putBundle("invisible_actions", bundle4);
                builder.m40251e().putBundle("android.car.EXTENSIONS", bundle2);
                this.f3138g.putBundle("android.car.EXTENSIONS", bundle3);
            }
        }
        if (Build.VERSION.SDK_INT >= 23 && (icon = builder.f3073V) != null) {
            this.f3133b.setSmallIcon(icon);
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.f3133b.setExtras(builder.f3056E).setRemoteInputHistory(builder.f3094t);
            RemoteViews remoteViews = builder.f3060I;
            if (remoteViews != null) {
                this.f3133b.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = builder.f3061J;
            if (remoteViews2 != null) {
                this.f3133b.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = builder.f3062K;
            if (remoteViews3 != null) {
                this.f3133b.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3133b.setBadgeIconType(builder.f3064M).setSettingsText(builder.f3093s).setShortcutId(builder.f3065N).setTimeoutAfter(builder.f3067P).setGroupAlertBehavior(builder.f3068Q);
            if (builder.f3054C) {
                this.f3133b.setColorized(builder.f3053B);
            }
            if (!TextUtils.isEmpty(builder.f3063L)) {
                this.f3133b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Iterator<Person> it2 = builder.f3077c.iterator();
            while (it2.hasNext()) {
                this.f3133b.addPerson(it2.next().m40176h());
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f3133b.setAllowSystemGeneratedContextualActions(builder.f3069R);
            this.f3133b.setBubbleMetadata(NotificationCompat.BubbleMetadata.m40277a(builder.f3070S));
            LocusIdCompat locusIdCompat = builder.f3066O;
            if (locusIdCompat != null) {
                this.f3133b.setLocusId(locusIdCompat.m40128b());
            }
        }
        if (builder.f3072U) {
            if (this.f3134c.f3099y) {
                this.f3139h = 2;
            } else {
                this.f3139h = 1;
            }
            this.f3133b.setVibrate(null);
            this.f3133b.setSound(null);
            notification.defaults &= -2;
            notification.defaults &= -3;
            this.f3133b.setDefaults(notification.defaults);
            if (Build.VERSION.SDK_INT >= 26) {
                if (TextUtils.isEmpty(this.f3134c.f3098x)) {
                    this.f3133b.setGroup("silent");
                }
                this.f3133b.setGroupAlertBehavior(this.f3139h);
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static List<String> m40214a(@Nullable List<String> list, @Nullable List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        ArraySet arraySet = new ArraySet(list.size() + list2.size());
        arraySet.addAll(list);
        arraySet.addAll(list2);
        return new ArrayList(arraySet);
    }

    /* renamed from: b */
    public Notification m40213b() {
        Bundle a;
        RemoteViews d;
        RemoteViews b;
        NotificationCompat.Style style = this.f3134c.f3091q;
        if (style != null) {
            style.mo38011a(this);
        }
        RemoteViews c = style != null ? style.mo38007c(this) : null;
        Notification c2 = m40212c();
        if (c != null) {
            c2.contentView = c;
        } else {
            RemoteViews remoteViews = this.f3134c.f3060I;
            if (remoteViews != null) {
                c2.contentView = remoteViews;
            }
        }
        if (!(Build.VERSION.SDK_INT < 16 || style == null || (b = style.mo38009b(this)) == null)) {
            c2.bigContentView = b;
        }
        if (!(Build.VERSION.SDK_INT < 21 || style == null || (d = this.f3134c.f3091q.mo38014d(this)) == null)) {
            c2.headsUpContentView = d;
        }
        if (!(Build.VERSION.SDK_INT < 16 || style == null || (a = NotificationCompat.m40293a(c2)) == null)) {
            style.mo40225a(a);
        }
        return c2;
    }

    /* renamed from: c */
    public Notification m40212c() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            return this.f3133b.build();
        }
        if (i >= 24) {
            Notification build = this.f3133b.build();
            if (this.f3139h != 0) {
                if (!(build.getGroup() == null || (build.flags & 512) == 0 || this.f3139h != 2)) {
                    m40217a(build);
                }
                if (build.getGroup() != null && (build.flags & 512) == 0 && this.f3139h == 1) {
                    m40217a(build);
                }
            }
            return build;
        } else if (i >= 21) {
            this.f3133b.setExtras(this.f3138g);
            Notification build2 = this.f3133b.build();
            RemoteViews remoteViews = this.f3135d;
            if (remoteViews != null) {
                build2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.f3136e;
            if (remoteViews2 != null) {
                build2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.f3140i;
            if (remoteViews3 != null) {
                build2.headsUpContentView = remoteViews3;
            }
            if (this.f3139h != 0) {
                if (!(build2.getGroup() == null || (build2.flags & 512) == 0 || this.f3139h != 2)) {
                    m40217a(build2);
                }
                if (build2.getGroup() != null && (build2.flags & 512) == 0 && this.f3139h == 1) {
                    m40217a(build2);
                }
            }
            return build2;
        } else if (i >= 20) {
            this.f3133b.setExtras(this.f3138g);
            Notification build3 = this.f3133b.build();
            RemoteViews remoteViews4 = this.f3135d;
            if (remoteViews4 != null) {
                build3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.f3136e;
            if (remoteViews5 != null) {
                build3.bigContentView = remoteViews5;
            }
            if (this.f3139h != 0) {
                if (!(build3.getGroup() == null || (build3.flags & 512) == 0 || this.f3139h != 2)) {
                    m40217a(build3);
                }
                if (build3.getGroup() != null && (build3.flags & 512) == 0 && this.f3139h == 1) {
                    m40217a(build3);
                }
            }
            return build3;
        } else if (i >= 19) {
            SparseArray<Bundle> a = NotificationCompatJellybean.m40206a(this.f3137f);
            if (a != null) {
                this.f3138g.putSparseParcelableArray("android.support.actionExtras", a);
            }
            this.f3133b.setExtras(this.f3138g);
            Notification build4 = this.f3133b.build();
            RemoteViews remoteViews6 = this.f3135d;
            if (remoteViews6 != null) {
                build4.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.f3136e;
            if (remoteViews7 != null) {
                build4.bigContentView = remoteViews7;
            }
            return build4;
        } else if (i < 16) {
            return this.f3133b.getNotification();
        } else {
            Notification build5 = this.f3133b.build();
            Bundle a2 = NotificationCompat.m40293a(build5);
            Bundle bundle = new Bundle(this.f3138g);
            for (String str : this.f3138g.keySet()) {
                if (a2.containsKey(str)) {
                    bundle.remove(str);
                }
            }
            a2.putAll(bundle);
            SparseArray<Bundle> a3 = NotificationCompatJellybean.m40206a(this.f3137f);
            if (a3 != null) {
                NotificationCompat.m40293a(build5).putSparseParcelableArray("android.support.actionExtras", a3);
            }
            RemoteViews remoteViews8 = this.f3135d;
            if (remoteViews8 != null) {
                build5.contentView = remoteViews8;
            }
            RemoteViews remoteViews9 = this.f3136e;
            if (remoteViews9 != null) {
                build5.bigContentView = remoteViews9;
            }
            return build5;
        }
    }

    /* renamed from: d */
    public Context m40211d() {
        return this.f3132a;
    }

    @Nullable
    /* renamed from: a */
    public static List<String> m40215a(@Nullable List<Person> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (Person person : list) {
            arrayList.add(person.m40177g());
        }
        return arrayList;
    }

    @Override // androidx.core.app.NotificationBuilderWithBuilderAccessor
    /* renamed from: a */
    public Notification.Builder mo40218a() {
        return this.f3133b;
    }

    /* renamed from: a */
    public final void m40216a(NotificationCompat.Action action) {
        Notification.Action.Builder builder;
        Bundle bundle;
        int i = Build.VERSION.SDK_INT;
        if (i >= 20) {
            IconCompat f = action.m40287f();
            if (Build.VERSION.SDK_INT >= 23) {
                builder = new Notification.Action.Builder(f != null ? f.m39930i() : null, action.m40283j(), action.m40292a());
            } else {
                builder = new Notification.Action.Builder(f != null ? f.m39941c() : 0, action.m40283j(), action.m40292a());
            }
            if (action.m40286g() != null) {
                for (RemoteInput remoteInput : RemoteInput.m40172a(action.m40286g())) {
                    builder.addRemoteInput(remoteInput);
                }
            }
            if (action.m40289d() != null) {
                bundle = new Bundle(action.m40289d());
            } else {
                bundle = new Bundle();
            }
            bundle.putBoolean("android.support.allowGeneratedReplies", action.m40291b());
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setAllowGeneratedReplies(action.m40291b());
            }
            bundle.putInt("android.support.action.semanticAction", action.m40285h());
            if (Build.VERSION.SDK_INT >= 28) {
                builder.setSemanticAction(action.m40285h());
            }
            if (Build.VERSION.SDK_INT >= 29) {
                builder.setContextual(action.m40282k());
            }
            bundle.putBoolean("android.support.action.showsUserInterface", action.m40284i());
            builder.addExtras(bundle);
            this.f3133b.addAction(builder.build());
        } else if (i >= 16) {
            this.f3137f.add(NotificationCompatJellybean.m40210a(this.f3133b, action));
        }
    }

    /* renamed from: a */
    public final void m40217a(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -2;
        notification.defaults &= -3;
    }
}
