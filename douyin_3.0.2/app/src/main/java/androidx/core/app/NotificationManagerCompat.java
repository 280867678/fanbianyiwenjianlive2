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
    public static final String f3177a = "android.support.useSideChannel";

    /* renamed from: b */
    public static final String f3178b = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";

    /* renamed from: c */
    static final int f3179c = 19;

    /* renamed from: d */
    public static final int f3180d = -1000;

    /* renamed from: e */
    public static final int f3181e = 0;

    /* renamed from: f */
    public static final int f3182f = 1;

    /* renamed from: g */
    public static final int f3183g = 2;

    /* renamed from: h */
    public static final int f3184h = 3;

    /* renamed from: i */
    public static final int f3185i = 4;

    /* renamed from: j */
    public static final int f3186j = 5;

    /* renamed from: k */
    private static final String f3187k = "NotifManCompat";

    /* renamed from: l */
    private static final String f3188l = "checkOpNoThrow";

    /* renamed from: m */
    private static final String f3189m = "OP_POST_NOTIFICATION";

    /* renamed from: n */
    private static final int f3190n = 1000;

    /* renamed from: o */
    private static final int f3191o = 6;

    /* renamed from: p */
    private static final String f3192p = "enabled_notification_listeners";
    @GuardedBy("sEnabledNotificationListenersLock")

    /* renamed from: r */
    private static String f3194r;
    @GuardedBy("sLock")

    /* renamed from: w */
    private static ServiceConnectionC0378d f3197w;

    /* renamed from: t */
    private final Context f3198t;

    /* renamed from: u */
    private final NotificationManager f3199u;

    /* renamed from: q */
    private static final Object f3193q = new Object();
    @GuardedBy("sEnabledNotificationListenersLock")

    /* renamed from: s */
    private static Set<String> f3195s = new HashSet();

    /* renamed from: v */
    private static final Object f3196v = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.p$e */
    /* loaded from: classes.dex */
    public interface AbstractC0380e {
        /* renamed from: a */
        void mo36074a(INotificationSideChannel iNotificationSideChannel) throws RemoteException;
    }

    @NonNull
    /* renamed from: a */
    public static NotificationManagerCompat m36099a(@NonNull Context context) {
        return new NotificationManagerCompat(context);
    }

    private NotificationManagerCompat(Context context) {
        this.f3198t = context;
        this.f3199u = (NotificationManager) this.f3198t.getSystemService("notification");
    }

    /* renamed from: a */
    public void m36104a(int i) {
        m36096a((String) null, i);
    }

    /* renamed from: a */
    public void m36096a(@Nullable String str, int i) {
        this.f3199u.cancel(str, i);
        if (Build.VERSION.SDK_INT <= 19) {
            m36098a(new C0375a(this.f3198t.getPackageName(), i, str));
        }
    }

    /* renamed from: a */
    public void m36105a() {
        this.f3199u.cancelAll();
        if (Build.VERSION.SDK_INT <= 19) {
            m36098a(new C0375a(this.f3198t.getPackageName()));
        }
    }

    /* renamed from: a */
    public void m36103a(int i, @NonNull Notification notification) {
        m36095a(null, i, notification);
    }

    /* renamed from: a */
    public void m36095a(@Nullable String str, int i, @NonNull Notification notification) {
        if (m36102a(notification)) {
            m36098a(new C0376b(this.f3198t.getPackageName(), i, str, notification));
            this.f3199u.cancel(str, i);
            return;
        }
        this.f3199u.notify(str, i, notification);
    }

    /* renamed from: b */
    public boolean m36093b() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f3199u.areNotificationsEnabled();
        }
        if (Build.VERSION.SDK_INT < 19) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f3198t.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f3198t.getApplicationInfo();
        String packageName = this.f3198t.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            return ((Integer) cls.getMethod(f3188l, Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField(f3189m).get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    /* renamed from: c */
    public int m36089c() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f3199u.getImportance();
        }
        return -1000;
    }

    /* renamed from: a */
    public void m36101a(@NonNull NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3199u.createNotificationChannel(notificationChannel);
        }
    }

    /* renamed from: a */
    public void m36100a(@NonNull NotificationChannelGroup notificationChannelGroup) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3199u.createNotificationChannelGroup(notificationChannelGroup);
        }
    }

    /* renamed from: a */
    public void m36094a(@NonNull List<NotificationChannel> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3199u.createNotificationChannels(list);
        }
    }

    /* renamed from: b */
    public void m36090b(@NonNull List<NotificationChannelGroup> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3199u.createNotificationChannelGroups(list);
        }
    }

    /* renamed from: a */
    public void m36097a(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3199u.deleteNotificationChannel(str);
        }
    }

    /* renamed from: b */
    public void m36091b(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3199u.deleteNotificationChannelGroup(str);
        }
    }

    @Nullable
    /* renamed from: c */
    public NotificationChannel m36088c(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f3199u.getNotificationChannel(str);
        }
        return null;
    }

    @Nullable
    /* renamed from: d */
    public NotificationChannelGroup m36086d(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f3199u.getNotificationChannelGroup(str);
        }
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        for (NotificationChannelGroup notificationChannelGroup : m36085e()) {
            if (notificationChannelGroup.getId().equals(str)) {
                return notificationChannelGroup;
            }
        }
        return null;
    }

    @NonNull
    /* renamed from: d */
    public List<NotificationChannel> m36087d() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f3199u.getNotificationChannels();
        }
        return Collections.emptyList();
    }

    @NonNull
    /* renamed from: e */
    public List<NotificationChannelGroup> m36085e() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f3199u.getNotificationChannelGroups();
        }
        return Collections.emptyList();
    }

    @NonNull
    /* renamed from: b */
    public static Set<String> m36092b(@NonNull Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), f3192p);
        synchronized (f3193q) {
            if (string != null) {
                if (!string.equals(f3194r)) {
                    String[] split = string.split(":", -1);
                    HashSet hashSet = new HashSet(split.length);
                    for (String str : split) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                        if (unflattenFromString != null) {
                            hashSet.add(unflattenFromString.getPackageName());
                        }
                    }
                    f3195s = hashSet;
                    f3194r = string;
                }
            }
            set = f3195s;
        }
        return set;
    }

    /* renamed from: a */
    private static boolean m36102a(Notification notification) {
        Bundle a = NotificationCompat.m36468a(notification);
        return a != null && a.getBoolean(f3177a);
    }

    /* renamed from: a */
    private void m36098a(AbstractC0380e eVar) {
        synchronized (f3196v) {
            if (f3197w == null) {
                f3197w = new ServiceConnectionC0378d(this.f3198t.getApplicationContext());
            }
            f3197w.m36080a(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.p$d */
    /* loaded from: classes.dex */
    public static class ServiceConnectionC0378d implements ServiceConnection, Handler.Callback {

        /* renamed from: a */
        private static final int f3210a = 0;

        /* renamed from: b */
        private static final int f3211b = 1;

        /* renamed from: c */
        private static final int f3212c = 2;

        /* renamed from: d */
        private static final int f3213d = 3;

        /* renamed from: e */
        private final Context f3214e;

        /* renamed from: h */
        private final Map<ComponentName, C0379a> f3217h = new HashMap();

        /* renamed from: i */
        private Set<String> f3218i = new HashSet();

        /* renamed from: f */
        private final HandlerThread f3215f = new HandlerThread("NotificationManagerCompat");

        /* renamed from: g */
        private final Handler f3216g = new Handler(this.f3215f.getLooper(), this);

        ServiceConnectionC0378d(Context context) {
            this.f3214e = context;
            this.f3215f.start();
        }

        /* renamed from: a */
        public void m36080a(AbstractC0380e eVar) {
            this.f3216g.obtainMessage(0, eVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    m36077b((AbstractC0380e) message.obj);
                    return true;
                case 1:
                    C0377c cVar = (C0377c) message.obj;
                    m36082a(cVar.f3208a, cVar.f3209b);
                    return true;
                case 2:
                    m36083a((ComponentName) message.obj);
                    return true;
                case 3:
                    m36079b((ComponentName) message.obj);
                    return true;
                default:
                    return false;
            }
        }

        /* renamed from: b */
        private void m36077b(AbstractC0380e eVar) {
            m36084a();
            for (C0379a aVar : this.f3217h.values()) {
                aVar.f3222d.add(eVar);
                m36075d(aVar);
            }
        }

        /* renamed from: a */
        private void m36082a(ComponentName componentName, IBinder iBinder) {
            C0379a aVar = this.f3217h.get(componentName);
            if (aVar != null) {
                aVar.f3221c = INotificationSideChannel.Stub.asInterface(iBinder);
                aVar.f3223e = 0;
                m36075d(aVar);
            }
        }

        /* renamed from: a */
        private void m36083a(ComponentName componentName) {
            C0379a aVar = this.f3217h.get(componentName);
            if (aVar != null) {
                m36078b(aVar);
            }
        }

        /* renamed from: b */
        private void m36079b(ComponentName componentName) {
            C0379a aVar = this.f3217h.get(componentName);
            if (aVar != null) {
                m36075d(aVar);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable(NotificationManagerCompat.f3187k, 3)) {
                Log.d(NotificationManagerCompat.f3187k, "Connected to service " + componentName);
            }
            this.f3216g.obtainMessage(1, new C0377c(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable(NotificationManagerCompat.f3187k, 3)) {
                Log.d(NotificationManagerCompat.f3187k, "Disconnected from service " + componentName);
            }
            this.f3216g.obtainMessage(2, componentName).sendToTarget();
        }

        /* renamed from: a */
        private void m36084a() {
            Set<String> b = NotificationManagerCompat.m36092b(this.f3214e);
            if (!b.equals(this.f3218i)) {
                this.f3218i = b;
                List<ResolveInfo> queryIntentServices = this.f3214e.getPackageManager().queryIntentServices(new Intent().setAction(NotificationManagerCompat.f3178b), 0);
                HashSet<ComponentName> hashSet = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (b.contains(resolveInfo.serviceInfo.packageName)) {
                        ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w(NotificationManagerCompat.f3187k, "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet) {
                    if (!this.f3217h.containsKey(componentName2)) {
                        if (Log.isLoggable(NotificationManagerCompat.f3187k, 3)) {
                            Log.d(NotificationManagerCompat.f3187k, "Adding listener record for " + componentName2);
                        }
                        this.f3217h.put(componentName2, new C0379a(componentName2));
                    }
                }
                Iterator<Map.Entry<ComponentName, C0379a>> it = this.f3217h.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<ComponentName, C0379a> next = it.next();
                    if (!hashSet.contains(next.getKey())) {
                        if (Log.isLoggable(NotificationManagerCompat.f3187k, 3)) {
                            Log.d(NotificationManagerCompat.f3187k, "Removing listener record for " + next.getKey());
                        }
                        m36078b(next.getValue());
                        it.remove();
                    }
                }
            }
        }

        /* renamed from: a */
        private boolean m36081a(C0379a aVar) {
            if (aVar.f3220b) {
                return true;
            }
            aVar.f3220b = this.f3214e.bindService(new Intent(NotificationManagerCompat.f3178b).setComponent(aVar.f3219a), this, 33);
            if (aVar.f3220b) {
                aVar.f3223e = 0;
            } else {
                Log.w(NotificationManagerCompat.f3187k, "Unable to bind to listener " + aVar.f3219a);
                this.f3214e.unbindService(this);
            }
            return aVar.f3220b;
        }

        /* renamed from: b */
        private void m36078b(C0379a aVar) {
            if (aVar.f3220b) {
                this.f3214e.unbindService(this);
                aVar.f3220b = false;
            }
            aVar.f3221c = null;
        }

        /* renamed from: c */
        private void m36076c(C0379a aVar) {
            if (!this.f3216g.hasMessages(3, aVar.f3219a)) {
                aVar.f3223e++;
                if (aVar.f3223e > 6) {
                    Log.w(NotificationManagerCompat.f3187k, "Giving up on delivering " + aVar.f3222d.size() + " tasks to " + aVar.f3219a + " after " + aVar.f3223e + " retries");
                    aVar.f3222d.clear();
                    return;
                }
                int i = (1 << (aVar.f3223e - 1)) * 1000;
                if (Log.isLoggable(NotificationManagerCompat.f3187k, 3)) {
                    Log.d(NotificationManagerCompat.f3187k, "Scheduling retry for " + i + " ms");
                }
                this.f3216g.sendMessageDelayed(this.f3216g.obtainMessage(3, aVar.f3219a), i);
            }
        }

        /* renamed from: d */
        private void m36075d(C0379a aVar) {
            if (Log.isLoggable(NotificationManagerCompat.f3187k, 3)) {
                Log.d(NotificationManagerCompat.f3187k, "Processing component " + aVar.f3219a + ", " + aVar.f3222d.size() + " queued tasks");
            }
            if (!aVar.f3222d.isEmpty()) {
                if (!m36081a(aVar) || aVar.f3221c == null) {
                    m36076c(aVar);
                    return;
                }
                while (true) {
                    AbstractC0380e peek = aVar.f3222d.peek();
                    if (peek == null) {
                        break;
                    }
                    try {
                        if (Log.isLoggable(NotificationManagerCompat.f3187k, 3)) {
                            Log.d(NotificationManagerCompat.f3187k, "Sending task " + peek);
                        }
                        peek.mo36074a(aVar.f3221c);
                        aVar.f3222d.remove();
                    } catch (DeadObjectException unused) {
                        if (Log.isLoggable(NotificationManagerCompat.f3187k, 3)) {
                            Log.d(NotificationManagerCompat.f3187k, "Remote service has died: " + aVar.f3219a);
                        }
                    } catch (RemoteException e) {
                        Log.w(NotificationManagerCompat.f3187k, "RemoteException communicating with " + aVar.f3219a, e);
                    }
                }
                if (!aVar.f3222d.isEmpty()) {
                    m36076c(aVar);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: NotificationManagerCompat.java */
        /* renamed from: androidx.core.app.p$d$a */
        /* loaded from: classes.dex */
        public static class C0379a {

            /* renamed from: a */
            final ComponentName f3219a;

            /* renamed from: c */
            INotificationSideChannel f3221c;

            /* renamed from: b */
            boolean f3220b = false;

            /* renamed from: d */
            ArrayDeque<AbstractC0380e> f3222d = new ArrayDeque<>();

            /* renamed from: e */
            int f3223e = 0;

            C0379a(ComponentName componentName) {
                this.f3219a = componentName;
            }
        }
    }

    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.p$c */
    /* loaded from: classes.dex */
    private static class C0377c {

        /* renamed from: a */
        final ComponentName f3208a;

        /* renamed from: b */
        final IBinder f3209b;

        C0377c(ComponentName componentName, IBinder iBinder) {
            this.f3208a = componentName;
            this.f3209b = iBinder;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.p$b */
    /* loaded from: classes.dex */
    public static class C0376b implements AbstractC0380e {

        /* renamed from: a */
        final String f3204a;

        /* renamed from: b */
        final int f3205b;

        /* renamed from: c */
        final String f3206c;

        /* renamed from: d */
        final Notification f3207d;

        C0376b(String str, int i, String str2, Notification notification) {
            this.f3204a = str;
            this.f3205b = i;
            this.f3206c = str2;
            this.f3207d = notification;
        }

        @Override // androidx.core.app.NotificationManagerCompat.AbstractC0380e
        /* renamed from: a */
        public void mo36074a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.notify(this.f3204a, this.f3205b, this.f3206c, this.f3207d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f3204a + ", id:" + this.f3205b + ", tag:" + this.f3206c + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.p$a */
    /* loaded from: classes.dex */
    public static class C0375a implements AbstractC0380e {

        /* renamed from: a */
        final String f3200a;

        /* renamed from: b */
        final int f3201b;

        /* renamed from: c */
        final String f3202c;

        /* renamed from: d */
        final boolean f3203d;

        C0375a(String str) {
            this.f3200a = str;
            this.f3201b = 0;
            this.f3202c = null;
            this.f3203d = true;
        }

        C0375a(String str, int i, String str2) {
            this.f3200a = str;
            this.f3201b = i;
            this.f3202c = str2;
            this.f3203d = false;
        }

        @Override // androidx.core.app.NotificationManagerCompat.AbstractC0380e
        /* renamed from: a */
        public void mo36074a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            if (this.f3203d) {
                iNotificationSideChannel.cancelAll(this.f3200a);
            } else {
                iNotificationSideChannel.cancel(this.f3200a, this.f3201b, this.f3202c);
            }
        }

        public String toString() {
            return "CancelTask[packageName:" + this.f3200a + ", id:" + this.f3201b + ", tag:" + this.f3202c + ", all:" + this.f3203d + "]";
        }
    }
}
