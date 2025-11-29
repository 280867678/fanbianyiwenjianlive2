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
import android.support.v4.app.INotificationSideChannel;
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

/* compiled from: NotificationManagerCompat.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: c  reason: collision with root package name */
    private static final String f773c = "NotifManCompat";

    /* renamed from: d  reason: collision with root package name */
    private static final String f774d = "checkOpNoThrow";
    private static final String e = "OP_POST_NOTIFICATION";
    public static final String f = "android.support.useSideChannel";
    public static final String g = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";
    static final int h = 19;
    private static final int i = 1000;
    private static final int j = 6;
    private static final String k = "enabled_notification_listeners";
    @GuardedBy("sEnabledNotificationListenersLock")
    private static String m = null;
    @GuardedBy("sLock")
    private static d p = null;
    public static final int q = -1000;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 2;
    public static final int u = 3;
    public static final int v = 4;
    public static final int w = 5;

    /* renamed from: a  reason: collision with root package name */
    private final Context f775a;

    /* renamed from: b  reason: collision with root package name */
    private final NotificationManager f776b;
    private static final Object l = new Object();
    @GuardedBy("sEnabledNotificationListenersLock")
    private static Set<String> n = new HashSet();
    private static final Object o = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* loaded from: classes.dex */
    public static class b implements e {

        /* renamed from: a  reason: collision with root package name */
        final String f781a;

        /* renamed from: b  reason: collision with root package name */
        final int f782b;

        /* renamed from: c  reason: collision with root package name */
        final String f783c;

        /* renamed from: d  reason: collision with root package name */
        final Notification f784d;

        b(String str, int i, String str2, Notification notification) {
            this.f781a = str;
            this.f782b = i;
            this.f783c = str2;
            this.f784d = notification;
        }

        @Override // androidx.core.app.p.e
        public void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.notify(this.f781a, this.f782b, this.f783c, this.f784d);
        }

        @NonNull
        public String toString() {
            return "NotifyTask[packageName:" + this.f781a + ", id:" + this.f782b + ", tag:" + this.f783c + "]";
        }
    }

    /* compiled from: NotificationManagerCompat.java */
    /* loaded from: classes.dex */
    private static class c {

        /* renamed from: a  reason: collision with root package name */
        final ComponentName f785a;

        /* renamed from: b  reason: collision with root package name */
        final IBinder f786b;

        c(ComponentName componentName, IBinder iBinder) {
            this.f785a = componentName;
            this.f786b = iBinder;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* loaded from: classes.dex */
    public static class d implements Handler.Callback, ServiceConnection {
        private static final int t0 = 0;
        private static final int u0 = 1;
        private static final int v0 = 2;
        private static final int w0 = 3;
        private final Context o0;
        private final Map<ComponentName, a> r0 = new HashMap();
        private Set<String> s0 = new HashSet();
        private final HandlerThread p0 = new HandlerThread("NotificationManagerCompat");
        private final Handler q0 = new Handler(this.p0.getLooper(), this);

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: NotificationManagerCompat.java */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            final ComponentName f787a;

            /* renamed from: c  reason: collision with root package name */
            INotificationSideChannel f789c;

            /* renamed from: b  reason: collision with root package name */
            boolean f788b = false;

            /* renamed from: d  reason: collision with root package name */
            ArrayDeque<e> f790d = new ArrayDeque<>();
            int e = 0;

            a(ComponentName componentName) {
                this.f787a = componentName;
            }
        }

        d(Context context) {
            this.o0 = context;
            this.p0.start();
        }

        private void b(e eVar) {
            a();
            for (a aVar : this.r0.values()) {
                aVar.f790d.add(eVar);
                c(aVar);
            }
        }

        private void c(a aVar) {
            if (Log.isLoggable(p.f773c, 3)) {
                Log.d(p.f773c, "Processing component " + aVar.f787a + ", " + aVar.f790d.size() + " queued tasks");
            }
            if (!aVar.f790d.isEmpty()) {
                if (!a(aVar) || aVar.f789c == null) {
                    d(aVar);
                    return;
                }
                while (true) {
                    e peek = aVar.f790d.peek();
                    if (peek == null) {
                        break;
                    }
                    try {
                        if (Log.isLoggable(p.f773c, 3)) {
                            Log.d(p.f773c, "Sending task " + peek);
                        }
                        peek.a(aVar.f789c);
                        aVar.f790d.remove();
                    } catch (DeadObjectException unused) {
                        if (Log.isLoggable(p.f773c, 3)) {
                            Log.d(p.f773c, "Remote service has died: " + aVar.f787a);
                        }
                    } catch (RemoteException e) {
                        Log.w(p.f773c, "RemoteException communicating with " + aVar.f787a, e);
                    }
                }
                if (!aVar.f790d.isEmpty()) {
                    d(aVar);
                }
            }
        }

        private void d(a aVar) {
            if (!this.q0.hasMessages(3, aVar.f787a)) {
                aVar.e++;
                int i = aVar.e;
                if (i > 6) {
                    Log.w(p.f773c, "Giving up on delivering " + aVar.f790d.size() + " tasks to " + aVar.f787a + " after " + aVar.e + " retries");
                    aVar.f790d.clear();
                    return;
                }
                int i2 = (1 << (i - 1)) * 1000;
                if (Log.isLoggable(p.f773c, 3)) {
                    Log.d(p.f773c, "Scheduling retry for " + i2 + " ms");
                }
                this.q0.sendMessageDelayed(this.q0.obtainMessage(3, aVar.f787a), i2);
            }
        }

        public void a(e eVar) {
            this.q0.obtainMessage(0, eVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                b((e) message.obj);
                return true;
            } else if (i == 1) {
                c cVar = (c) message.obj;
                a(cVar.f785a, cVar.f786b);
                return true;
            } else if (i == 2) {
                b((ComponentName) message.obj);
                return true;
            } else if (i != 3) {
                return false;
            } else {
                a((ComponentName) message.obj);
                return true;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable(p.f773c, 3)) {
                Log.d(p.f773c, "Connected to service " + componentName);
            }
            this.q0.obtainMessage(1, new c(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable(p.f773c, 3)) {
                Log.d(p.f773c, "Disconnected from service " + componentName);
            }
            this.q0.obtainMessage(2, componentName).sendToTarget();
        }

        private void a(ComponentName componentName, IBinder iBinder) {
            a aVar = this.r0.get(componentName);
            if (aVar != null) {
                aVar.f789c = INotificationSideChannel.Stub.asInterface(iBinder);
                aVar.e = 0;
                c(aVar);
            }
        }

        private void b(ComponentName componentName) {
            a aVar = this.r0.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void a(ComponentName componentName) {
            a aVar = this.r0.get(componentName);
            if (aVar != null) {
                c(aVar);
            }
        }

        private void b(a aVar) {
            if (aVar.f788b) {
                this.o0.unbindService(this);
                aVar.f788b = false;
            }
            aVar.f789c = null;
        }

        private void a() {
            Set<String> b2 = p.b(this.o0);
            if (!b2.equals(this.s0)) {
                this.s0 = b2;
                List<ResolveInfo> queryIntentServices = this.o0.getPackageManager().queryIntentServices(new Intent().setAction(p.g), 0);
                HashSet<ComponentName> hashSet = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (b2.contains(resolveInfo.serviceInfo.packageName)) {
                        ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w(p.f773c, "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet) {
                    if (!this.r0.containsKey(componentName2)) {
                        if (Log.isLoggable(p.f773c, 3)) {
                            Log.d(p.f773c, "Adding listener record for " + componentName2);
                        }
                        this.r0.put(componentName2, new a(componentName2));
                    }
                }
                Iterator<Map.Entry<ComponentName, a>> it = this.r0.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<ComponentName, a> next = it.next();
                    if (!hashSet.contains(next.getKey())) {
                        if (Log.isLoggable(p.f773c, 3)) {
                            Log.d(p.f773c, "Removing listener record for " + next.getKey());
                        }
                        b(next.getValue());
                        it.remove();
                    }
                }
            }
        }

        private boolean a(a aVar) {
            if (aVar.f788b) {
                return true;
            }
            aVar.f788b = this.o0.bindService(new Intent(p.g).setComponent(aVar.f787a), this, 33);
            if (aVar.f788b) {
                aVar.e = 0;
            } else {
                Log.w(p.f773c, "Unable to bind to listener " + aVar.f787a);
                this.o0.unbindService(this);
            }
            return aVar.f788b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* loaded from: classes.dex */
    public interface e {
        void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException;
    }

    private p(Context context) {
        this.f775a = context;
        this.f776b = (NotificationManager) this.f775a.getSystemService("notification");
    }

    @NonNull
    public static p a(@NonNull Context context) {
        return new p(context);
    }

    public void b() {
        this.f776b.cancelAll();
        if (Build.VERSION.SDK_INT <= 19) {
            a(new a(this.f775a.getPackageName()));
        }
    }

    public int c() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f776b.getImportance();
        }
        return -1000;
    }

    @Nullable
    public NotificationChannelGroup d(@NonNull String str) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return this.f776b.getNotificationChannelGroup(str);
        }
        if (i2 >= 26) {
            for (NotificationChannelGroup notificationChannelGroup : d()) {
                if (notificationChannelGroup.getId().equals(str)) {
                    return notificationChannelGroup;
                }
            }
        }
        return null;
    }

    @NonNull
    public List<NotificationChannel> e() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f776b.getNotificationChannels();
        }
        return Collections.emptyList();
    }

    public void a(int i2) {
        a((String) null, i2);
    }

    public void a(@Nullable String str, int i2) {
        this.f776b.cancel(str, i2);
        if (Build.VERSION.SDK_INT <= 19) {
            a(new a(this.f775a.getPackageName(), i2, str));
        }
    }

    @Nullable
    public NotificationChannel c(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f776b.getNotificationChannel(str);
        }
        return null;
    }

    public void b(@NonNull List<NotificationChannel> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f776b.createNotificationChannels(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* loaded from: classes.dex */
    public static class a implements e {

        /* renamed from: a  reason: collision with root package name */
        final String f777a;

        /* renamed from: b  reason: collision with root package name */
        final int f778b;

        /* renamed from: c  reason: collision with root package name */
        final String f779c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f780d;

        a(String str) {
            this.f777a = str;
            this.f778b = 0;
            this.f779c = null;
            this.f780d = true;
        }

        @Override // androidx.core.app.p.e
        public void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            if (this.f780d) {
                iNotificationSideChannel.cancelAll(this.f777a);
            } else {
                iNotificationSideChannel.cancel(this.f777a, this.f778b, this.f779c);
            }
        }

        @NonNull
        public String toString() {
            return "CancelTask[packageName:" + this.f777a + ", id:" + this.f778b + ", tag:" + this.f779c + ", all:" + this.f780d + "]";
        }

        a(String str, int i, String str2) {
            this.f777a = str;
            this.f778b = i;
            this.f779c = str2;
            this.f780d = false;
        }
    }

    @NonNull
    public List<NotificationChannelGroup> d() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f776b.getNotificationChannelGroups();
        }
        return Collections.emptyList();
    }

    public void a(int i2, @NonNull Notification notification) {
        a(null, i2, notification);
    }

    public void b(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f776b.deleteNotificationChannelGroup(str);
        }
    }

    public void a(@Nullable String str, int i2, @NonNull Notification notification) {
        if (a(notification)) {
            a(new b(this.f775a.getPackageName(), i2, str, notification));
            this.f776b.cancel(str, i2);
            return;
        }
        this.f776b.notify(str, i2, notification);
    }

    @NonNull
    public static Set<String> b(@NonNull Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), k);
        synchronized (l) {
            if (string != null) {
                if (!string.equals(m)) {
                    String[] split = string.split(":", -1);
                    HashSet hashSet = new HashSet(split.length);
                    for (String str : split) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                        if (unflattenFromString != null) {
                            hashSet.add(unflattenFromString.getPackageName());
                        }
                    }
                    n = hashSet;
                    m = string;
                }
            }
            set = n;
        }
        return set;
    }

    public boolean a() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            return this.f776b.areNotificationsEnabled();
        }
        if (i2 < 19) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f775a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f775a.getApplicationInfo();
        String packageName = this.f775a.getApplicationContext().getPackageName();
        int i3 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            return ((Integer) cls.getMethod(f774d, Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField(e).get(Integer.class)).intValue()), Integer.valueOf(i3), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public void a(@NonNull NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f776b.createNotificationChannel(notificationChannel);
        }
    }

    public void a(@NonNull NotificationChannelGroup notificationChannelGroup) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f776b.createNotificationChannelGroup(notificationChannelGroup);
        }
    }

    public void a(@NonNull List<NotificationChannelGroup> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f776b.createNotificationChannelGroups(list);
        }
    }

    public void a(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f776b.deleteNotificationChannel(str);
        }
    }

    private static boolean a(Notification notification) {
        Bundle h2 = NotificationCompat.h(notification);
        return h2 != null && h2.getBoolean(f);
    }

    private void a(e eVar) {
        synchronized (o) {
            if (p == null) {
                p = new d(this.f775a.getApplicationContext());
            }
            p.a(eVar);
        }
    }
}
