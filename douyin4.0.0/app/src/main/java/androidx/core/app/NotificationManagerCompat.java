package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.p002v4.app.INotificationSideChannel;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: androidx.core.app.p */
/* loaded from: classes.dex */
public final class NotificationManagerCompat {

    /* renamed from: a */
    public static final String f4534a = "android.support.useSideChannel";

    /* renamed from: b */
    public static final String f4535b = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";

    /* renamed from: c */
    static final int f4536c = 19;

    /* renamed from: d */
    public static final int f4537d = -1000;

    /* renamed from: e */
    public static final int f4538e = 0;

    /* renamed from: f */
    public static final int f4539f = 1;

    /* renamed from: g */
    public static final int f4540g = 2;

    /* renamed from: h */
    public static final int f4541h = 3;

    /* renamed from: i */
    public static final int f4542i = 4;

    /* renamed from: j */
    public static final int f4543j = 5;

    /* renamed from: k */
    private static final String f4544k = "NotifManCompat";

    /* renamed from: l */
    private static final String f4545l = "checkOpNoThrow";

    /* renamed from: m */
    private static final String f4546m = "OP_POST_NOTIFICATION";

    /* renamed from: n */
    private static final int f4547n = 1000;

    /* renamed from: o */
    private static final int f4548o = 6;

    /* renamed from: p */
    private static final String f4549p = "enabled_notification_listeners";
    @GuardedBy("sEnabledNotificationListenersLock")

    /* renamed from: r */
    private static String f4551r;
    @GuardedBy("sLock")

    /* renamed from: w */
    private static ServiceConnectionC0494d f4554w;

    /* renamed from: t */
    private final Context f4555t;

    /* renamed from: u */
    private final NotificationManager f4556u;

    /* renamed from: q */
    private static final Object f4550q = new Object();
    @GuardedBy("sEnabledNotificationListenersLock")

    /* renamed from: s */
    private static Set<String> f4552s = new HashSet();

    /* renamed from: v */
    private static final Object f4553v = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.p$e */
    /* loaded from: classes.dex */
    public interface AbstractC0496e {
        /* renamed from: a */
        void mo39875a(INotificationSideChannel iNotificationSideChannel) throws RemoteException;
    }

    @NonNull
    /* renamed from: a */
    public static NotificationManagerCompat m39900a(@NonNull Context context) {
        return new NotificationManagerCompat(context);
    }

    private NotificationManagerCompat(Context context) {
        this.f4555t = context;
        this.f4556u = (NotificationManager) this.f4555t.getSystemService("notification");
    }

    /* renamed from: a */
    public void m39905a(int i) {
        m39897a((String) null, i);
    }

    /* renamed from: a */
    public void m39897a(@Nullable String str, int i) {
        this.f4556u.cancel(str, i);
        if (Build.VERSION.SDK_INT <= 19) {
            m39899a(new C0491a(this.f4555t.getPackageName(), i, str));
        }
    }

    /* renamed from: a */
    public void m39906a() {
        this.f4556u.cancelAll();
        if (Build.VERSION.SDK_INT <= 19) {
            m39899a(new C0491a(this.f4555t.getPackageName()));
        }
    }

    /* renamed from: a */
    public void m39904a(int i, @NonNull Notification notification) {
        m39896a(null, i, notification);
    }

    /* renamed from: a */
    public void m39896a(@Nullable String str, int i, @NonNull Notification notification) {
        if (m39903a(notification)) {
            m39899a(new C0492b(this.f4555t.getPackageName(), i, str, notification));
            this.f4556u.cancel(str, i);
            return;
        }
        this.f4556u.notify(str, i, notification);
    }

    /* renamed from: b */
    public boolean m39894b() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f4556u.areNotificationsEnabled();
        }
        if (Build.VERSION.SDK_INT < 19) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f4555t.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f4555t.getApplicationInfo();
        String packageName = this.f4555t.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            return ((Integer) cls.getMethod(f4545l, Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField(f4546m).get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    /* renamed from: c */
    public int m39890c() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f4556u.getImportance();
        }
        return -1000;
    }

    /* renamed from: a */
    public void m39902a(@NonNull NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4556u.createNotificationChannel(notificationChannel);
        }
    }

    /* renamed from: a */
    public void m39901a(@NonNull NotificationChannelGroup notificationChannelGroup) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4556u.createNotificationChannelGroup(notificationChannelGroup);
        }
    }

    /* renamed from: a */
    public void m39895a(@NonNull List<NotificationChannel> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4556u.createNotificationChannels(list);
        }
    }

    /* renamed from: b */
    public void m39891b(@NonNull List<NotificationChannelGroup> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4556u.createNotificationChannelGroups(list);
        }
    }

    /* renamed from: a */
    public void m39898a(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4556u.deleteNotificationChannel(str);
        }
    }

    /* renamed from: b */
    public void m39892b(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4556u.deleteNotificationChannelGroup(str);
        }
    }

    @Nullable
    /* renamed from: c */
    public NotificationChannel m39889c(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f4556u.getNotificationChannel(str);
        }
        return null;
    }

    @Nullable
    /* renamed from: d */
    public NotificationChannelGroup m39887d(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f4556u.getNotificationChannelGroup(str);
        }
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        for (NotificationChannelGroup notificationChannelGroup : m39886e()) {
            if (notificationChannelGroup.getId().equals(str)) {
                return notificationChannelGroup;
            }
        }
        return null;
    }

    @NonNull
    /* renamed from: d */
    public List<NotificationChannel> m39888d() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f4556u.getNotificationChannels();
        }
        return Collections.emptyList();
    }

    @NonNull
    /* renamed from: e */
    public List<NotificationChannelGroup> m39886e() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f4556u.getNotificationChannelGroups();
        }
        return Collections.emptyList();
    }

    @NonNull
    /* renamed from: b */
    public static Set<String> m39893b(@NonNull Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), f4549p);
        synchronized (f4550q) {
            if (string != null) {
                if (!string.equals(f4551r)) {
                    String[] split = string.split(":", -1);
                    HashSet hashSet = new HashSet(split.length);
                    for (String str : split) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                        if (unflattenFromString != null) {
                            hashSet.add(unflattenFromString.getPackageName());
                        }
                    }
                    f4552s = hashSet;
                    f4551r = string;
                }
            }
            set = f4552s;
        }
        return set;
    }

    /* renamed from: a */
    private static boolean m39903a(Notification notification) {
        Bundle a = NotificationCompat.m40303a(notification);
        return a != null && a.getBoolean(f4534a);
    }

    /* renamed from: a */
    private void m39899a(AbstractC0496e eVar) {
        synchronized (f4553v) {
            if (f4554w == null) {
                f4554w = new ServiceConnectionC0494d(this.f4555t.getApplicationContext());
            }
            f4554w.m39881a(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.p$d */
    /* loaded from: classes.dex */
    public static class ServiceConnectionC0494d implements ServiceConnection, Handler.Callback {

        /* renamed from: a */
        private static final int f4567a = 0;

        /* renamed from: b */
        private static final int f4568b = 1;

        /* renamed from: c */
        private static final int f4569c = 2;

        /* renamed from: d */
        private static final int f4570d = 3;

        /* renamed from: e */
        private final Context f4571e;

        /* renamed from: h */
        private final Map<ComponentName, C0495a> f4574h = new HashMap();

        /* renamed from: i */
        private Set<String> f4575i = new HashSet();

        /* renamed from: f */
        private final HandlerThread f4572f = new HandlerThread("NotificationManagerCompat");

        /* renamed from: g */
        private final Handler f4573g = new Handler(this.f4572f.getLooper(), this);

        ServiceConnectionC0494d(Context context) {
            this.f4571e = context;
            this.f4572f.start();
        }

        /* renamed from: a */
        public void m39881a(AbstractC0496e eVar) {
            this.f4573g.obtainMessage(0, eVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    m39878b((AbstractC0496e) message.obj);
                    return true;
                case 1:
                    C0493c cVar = (C0493c) message.obj;
                    m39883a(cVar.f4565a, cVar.f4566b);
                    return true;
                case 2:
                    m39884a((ComponentName) message.obj);
                    return true;
                case 3:
                    m39880b((ComponentName) message.obj);
                    return true;
                default:
                    return false;
            }
        }

        /* renamed from: b */
        private void m39878b(AbstractC0496e eVar) {
            m39885a();
            for (C0495a aVar : this.f4574h.values()) {
                aVar.f4579d.add(eVar);
                m39876d(aVar);
            }
        }

        /* renamed from: a */
        private void m39883a(ComponentName componentName, IBinder iBinder) {
            C0495a aVar = this.f4574h.get(componentName);
            if (aVar != null) {
                aVar.f4578c = INotificationSideChannel.Stub.asInterface(iBinder);
                aVar.f4580e = 0;
                m39876d(aVar);
            }
        }

        /* renamed from: a */
        private void m39884a(ComponentName componentName) {
            C0495a aVar = this.f4574h.get(componentName);
            if (aVar != null) {
                m39879b(aVar);
            }
        }

        /* renamed from: b */
        private void m39880b(ComponentName componentName) {
            C0495a aVar = this.f4574h.get(componentName);
            if (aVar != null) {
                m39876d(aVar);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable(NotificationManagerCompat.f4544k, 3)) {
                Log.d(NotificationManagerCompat.f4544k, "Connected to service " + componentName);
            }
            this.f4573g.obtainMessage(1, new C0493c(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable(NotificationManagerCompat.f4544k, 3)) {
                Log.d(NotificationManagerCompat.f4544k, "Disconnected from service " + componentName);
            }
            this.f4573g.obtainMessage(2, componentName).sendToTarget();
        }

        /* renamed from: a */
        private void m39885a() {
            Set<String> b = NotificationManagerCompat.m39893b(this.f4571e);
            if (!b.equals(this.f4575i)) {
                this.f4575i = b;
                List<ResolveInfo> queryIntentServices = this.f4571e.getPackageManager().queryIntentServices(new Intent().setAction(NotificationManagerCompat.f4535b), 0);
                HashSet<ComponentName> hashSet = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (b.contains(resolveInfo.serviceInfo.packageName)) {
                        ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w(NotificationManagerCompat.f4544k, "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet) {
                    if (!this.f4574h.containsKey(componentName2)) {
                        if (Log.isLoggable(NotificationManagerCompat.f4544k, 3)) {
                            Log.d(NotificationManagerCompat.f4544k, "Adding listener record for " + componentName2);
                        }
                        this.f4574h.put(componentName2, new C0495a(componentName2));
                    }
                }
                Iterator<Map.Entry<ComponentName, C0495a>> it = this.f4574h.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<ComponentName, C0495a> next = it.next();
                    if (!hashSet.contains(next.getKey())) {
                        if (Log.isLoggable(NotificationManagerCompat.f4544k, 3)) {
                            Log.d(NotificationManagerCompat.f4544k, "Removing listener record for " + next.getKey());
                        }
                        m39879b(next.getValue());
                        it.remove();
                    }
                }
            }
        }

        /* renamed from: a */
        private boolean m39882a(C0495a aVar) {
            if (aVar.f4577b) {
                return true;
            }
            aVar.f4577b = this.f4571e.bindService(new Intent(NotificationManagerCompat.f4535b).setComponent(aVar.f4576a), this, 33);
            if (aVar.f4577b) {
                aVar.f4580e = 0;
            } else {
                Log.w(NotificationManagerCompat.f4544k, "Unable to bind to listener " + aVar.f4576a);
                this.f4571e.unbindService(this);
            }
            return aVar.f4577b;
        }

        /* renamed from: b */
        private void m39879b(C0495a aVar) {
            if (aVar.f4577b) {
                this.f4571e.unbindService(this);
                aVar.f4577b = false;
            }
            aVar.f4578c = null;
        }

        /* renamed from: c */
        private void m39877c(C0495a aVar) {
            if (!this.f4573g.hasMessages(3, aVar.f4576a)) {
                aVar.f4580e++;
                if (aVar.f4580e > 6) {
                    Log.w(NotificationManagerCompat.f4544k, "Giving up on delivering " + aVar.f4579d.size() + " tasks to " + aVar.f4576a + " after " + aVar.f4580e + " retries");
                    aVar.f4579d.clear();
                    return;
                }
                int i = (1 << (aVar.f4580e - 1)) * 1000;
                if (Log.isLoggable(NotificationManagerCompat.f4544k, 3)) {
                    Log.d(NotificationManagerCompat.f4544k, "Scheduling retry for " + i + " ms");
                }
                this.f4573g.sendMessageDelayed(this.f4573g.obtainMessage(3, aVar.f4576a), i);
            }
        }

        /* renamed from: d */
        private void m39876d(C0495a aVar) {
            if (Log.isLoggable(NotificationManagerCompat.f4544k, 3)) {
                Log.d(NotificationManagerCompat.f4544k, "Processing component " + aVar.f4576a + ", " + aVar.f4579d.size() + " queued tasks");
            }
            if (!aVar.f4579d.isEmpty()) {
                if (!m39882a(aVar) || aVar.f4578c == null) {
                    m39877c(aVar);
                    return;
                }
                while (true) {
                    AbstractC0496e peek = aVar.f4579d.peek();
                    if (peek == null) {
                        break;
                    }
                    try {
                        if (Log.isLoggable(NotificationManagerCompat.f4544k, 3)) {
                            Log.d(NotificationManagerCompat.f4544k, "Sending task " + peek);
                        }
                        peek.mo39875a(aVar.f4578c);
                        aVar.f4579d.remove();
                    } catch (DeadObjectException unused) {
                        if (Log.isLoggable(NotificationManagerCompat.f4544k, 3)) {
                            Log.d(NotificationManagerCompat.f4544k, "Remote service has died: " + aVar.f4576a);
                        }
                    } catch (RemoteException e) {
                        Log.w(NotificationManagerCompat.f4544k, "RemoteException communicating with " + aVar.f4576a, e);
                    }
                }
                if (!aVar.f4579d.isEmpty()) {
                    m39877c(aVar);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: NotificationManagerCompat.java */
        /* renamed from: androidx.core.app.p$d$a */
        /* loaded from: classes.dex */
        public static class C0495a {

            /* renamed from: a */
            final ComponentName f4576a;

            /* renamed from: c */
            INotificationSideChannel f4578c;

            /* renamed from: b */
            boolean f4577b = false;

            /* renamed from: d */
            ArrayDeque<AbstractC0496e> f4579d = new ArrayDeque<>();

            /* renamed from: e */
            int f4580e = 0;

            C0495a(ComponentName componentName) {
                this.f4576a = componentName;
            }
        }
    }

    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.p$c */
    /* loaded from: classes.dex */
    private static class C0493c {

        /* renamed from: a */
        final ComponentName f4565a;

        /* renamed from: b */
        final IBinder f4566b;

        C0493c(ComponentName componentName, IBinder iBinder) {
            this.f4565a = componentName;
            this.f4566b = iBinder;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.p$b */
    /* loaded from: classes.dex */
    public static class C0492b implements AbstractC0496e {

        /* renamed from: a */
        final String f4561a;

        /* renamed from: b */
        final int f4562b;

        /* renamed from: c */
        final String f4563c;

        /* renamed from: d */
        final Notification f4564d;

        C0492b(String str, int i, String str2, Notification notification) {
            this.f4561a = str;
            this.f4562b = i;
            this.f4563c = str2;
            this.f4564d = notification;
        }

        @Override // androidx.core.app.NotificationManagerCompat.AbstractC0496e
        /* renamed from: a */
        public void mo39875a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.notify(this.f4561a, this.f4562b, this.f4563c, this.f4564d);
        }

        @NonNull
        public String toString() {
            return "NotifyTask[packageName:" + this.f4561a + ", id:" + this.f4562b + ", tag:" + this.f4563c + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.p$a */
    /* loaded from: classes.dex */
    public static class C0491a implements AbstractC0496e {

        /* renamed from: a */
        final String f4557a;

        /* renamed from: b */
        final int f4558b;

        /* renamed from: c */
        final String f4559c;

        /* renamed from: d */
        final boolean f4560d;

        C0491a(String str) {
            this.f4557a = str;
            this.f4558b = 0;
            this.f4559c = null;
            this.f4560d = true;
        }

        C0491a(String str, int i, String str2) {
            this.f4557a = str;
            this.f4558b = i;
            this.f4559c = str2;
            this.f4560d = false;
        }

        @Override // androidx.core.app.NotificationManagerCompat.AbstractC0496e
        /* renamed from: a */
        public void mo39875a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            if (this.f4560d) {
                iNotificationSideChannel.cancelAll(this.f4557a);
            } else {
                iNotificationSideChannel.cancel(this.f4557a, this.f4558b, this.f4559c);
            }
        }

        @NonNull
        public String toString() {
            return "CancelTask[packageName:" + this.f4557a + ", id:" + this.f4558b + ", tag:" + this.f4559c + ", all:" + this.f4560d + "]";
        }
    }
}
