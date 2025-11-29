package tencent.p147e0;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: NotificationCompat.java */
/* renamed from: tencent.e0.g */
/* loaded from: classes.dex */
public class C1684g {

    /* renamed from: a */
    public Context f8131a;

    /* renamed from: e */
    public CharSequence f8135e;

    /* renamed from: f */
    public CharSequence f8136f;

    /* renamed from: g */
    public PendingIntent f8137g;

    /* renamed from: j */
    public int f8140j;

    /* renamed from: k */
    public int f8141k;

    /* renamed from: l */
    public boolean f8142l;

    /* renamed from: m */
    public Bundle f8143m;

    /* renamed from: n */
    public String f8144n;

    /* renamed from: p */
    public Notification f8146p;

    /* renamed from: b */
    public ArrayList<NotificationCompat> f8132b = new ArrayList<>();

    /* renamed from: c */
    public ArrayList<Person> f8133c = new ArrayList<>();

    /* renamed from: d */
    public ArrayList<NotificationCompat> f8134d = new ArrayList<>();

    /* renamed from: i */
    public boolean f8139i = true;

    /* renamed from: h */
    public int f8138h = 0;
    @Deprecated

    /* renamed from: q */
    public ArrayList<String> f8147q = new ArrayList<>();

    /* renamed from: o */
    public boolean f8145o = true;

    public C1684g(Context context, String str) {
        Notification notification = new Notification();
        this.f8146p = notification;
        this.f8131a = context;
        this.f8144n = str;
        notification.when = System.currentTimeMillis();
        this.f8146p.audioStreamType = -1;
    }

    /* renamed from: b */
    public static CharSequence m8980b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* renamed from: a */
    public Notification m8981a() {
        List<String> list;
        new ArrayList();
        Bundle bundle = new Bundle();
        Notification.Builder builder = new Notification.Builder(this.f8131a, this.f8144n);
        Notification notification = this.f8146p;
        boolean z = true;
        Notification.Builder deleteIntent = builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.f8135e).setContentText(this.f8136f).setContentInfo(null).setContentIntent(this.f8137g).setDeleteIntent(notification.deleteIntent);
        if ((notification.flags & RecyclerView.AbstractC0155d0.FLAG_IGNORE) == 0) {
            z = false;
        }
        deleteIntent.setFullScreenIntent(null, z).setLargeIcon((Bitmap) null).setNumber(0).setProgress(this.f8140j, this.f8141k, this.f8142l);
        builder.setSubText(null).setUsesChronometer(false).setPriority(this.f8138h);
        Iterator<NotificationCompat> it = this.f8132b.iterator();
        while (it.hasNext()) {
            int i = Build.VERSION.SDK_INT;
            Objects.requireNonNull(it.next());
            Notification.Action.Builder builder2 = new Notification.Action.Builder((Icon) null, (CharSequence) null, (PendingIntent) null);
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("android.support.allowGeneratedReplies", false);
            builder2.setAllowGeneratedReplies(false);
            bundle2.putInt("android.support.action.semanticAction", 0);
            if (i >= 28) {
                builder2.setSemanticAction(0);
            }
            if (i >= 29) {
                builder2.setContextual(false);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", false);
            builder2.addExtras(bundle2);
            builder.addAction(builder2.build());
        }
        Bundle bundle3 = this.f8143m;
        if (bundle3 != null) {
            bundle.putAll(bundle3);
        }
        int i2 = Build.VERSION.SDK_INT;
        builder.setShowWhen(this.f8139i);
        builder.setLocalOnly(false).setGroup(null).setGroupSummary(false).setSortKey(null);
        builder.setCategory(null).setColor(0).setVisibility(0).setPublicVersion(null).setSound(notification.sound, notification.audioAttributes);
        if (i2 < 28) {
            list = NotificationCompatBuilder.m8978a(NotificationCompatBuilder.m8977b(this.f8133c), this.f8147q);
        } else {
            list = this.f8147q;
        }
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                builder.addPerson(str);
            }
        }
        if (this.f8134d.size() > 0) {
            if (this.f8143m == null) {
                this.f8143m = new Bundle();
            }
            Bundle bundle4 = this.f8143m.getBundle("android.car.EXTENSIONS");
            if (bundle4 == null) {
                bundle4 = new Bundle();
            }
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            for (int i3 = 0; i3 < this.f8134d.size(); i3++) {
                String num = Integer.toString(i3);
                Object obj = NotificationCompatJellybean.f8148a;
                Bundle bundle7 = new Bundle();
                Objects.requireNonNull(this.f8134d.get(i3));
                bundle7.putInt("icon", 0);
                bundle7.putCharSequence("title", null);
                bundle7.putParcelable("actionIntent", null);
                Bundle bundle8 = new Bundle();
                bundle8.putBoolean("android.support.allowGeneratedReplies", false);
                bundle7.putBundle("extras", bundle8);
                bundle7.putParcelableArray("remoteInputs", NotificationCompatJellybean.m8976a(null));
                bundle7.putBoolean("showsUserInterface", false);
                bundle7.putInt("semanticAction", 0);
                bundle6.putBundle(num, bundle7);
            }
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            if (this.f8143m == null) {
                this.f8143m = new Bundle();
            }
            this.f8143m.putBundle("android.car.EXTENSIONS", bundle4);
            bundle.putBundle("android.car.EXTENSIONS", bundle5);
        }
        int i4 = Build.VERSION.SDK_INT;
        builder.setExtras(this.f8143m).setRemoteInputHistory(null);
        builder.setBadgeIconType(0).setSettingsText(null).setShortcutId(null).setTimeoutAfter(0L).setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(this.f8144n)) {
            builder.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i4 >= 28) {
            Iterator<Person> it2 = this.f8133c.iterator();
            while (it2.hasNext()) {
                Objects.requireNonNull(it2.next());
                builder.addPerson(new Person.Builder().setName(null).setIcon(null).setUri(null).setKey(null).setBot(false).setImportant(false).build());
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            builder.setAllowSystemGeneratedContextualActions(this.f8145o);
            builder.setBubbleMetadata(null);
        }
        Objects.requireNonNull(this);
        Notification build = builder.build();
        Objects.requireNonNull(this);
        return build;
    }

    /* renamed from: c */
    public final void m8979c(int i, boolean z) {
        if (z) {
            Notification notification = this.f8146p;
            notification.flags = i | notification.flags;
            return;
        }
        Notification notification2 = this.f8146p;
        notification2.flags = (~i) & notification2.flags;
    }
}
