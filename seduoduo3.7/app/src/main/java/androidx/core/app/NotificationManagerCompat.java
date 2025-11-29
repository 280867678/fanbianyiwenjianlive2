package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.p004v4.app.INotificationSideChannel;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class NotificationManagerCompat {

    /* renamed from: b */
    public static String f3146b;

    /* renamed from: e */
    public static SideChannelManager f3149e;

    /* renamed from: f */
    public final Context f3150f;

    /* renamed from: g */
    public final NotificationManager f3151g;

    /* renamed from: a */
    public static final Object f3145a = new Object();

    /* renamed from: c */
    public static Set<String> f3147c = new HashSet();

    /* renamed from: d */
    public static final Object f3148d = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class CancelTask implements Task {

        /* renamed from: a */
        public final String f3152a;

        /* renamed from: b */
        public final int f3153b;

        /* renamed from: c */
        public final String f3154c;

        /* renamed from: d */
        public final boolean f3155d = false;

        public CancelTask(String str, int i, String str2) {
            this.f3152a = str;
            this.f3153b = i;
            this.f3154c = str2;
        }

        @Override // androidx.core.app.NotificationManagerCompat.Task
        /* renamed from: a */
        public void mo40184a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            if (this.f3155d) {
                iNotificationSideChannel.cancelAll(this.f3152a);
            } else {
                iNotificationSideChannel.cancel(this.f3152a, this.f3153b, this.f3154c);
            }
        }

        @NonNull
        public String toString() {
            return "CancelTask[packageName:" + this.f3152a + ", id:" + this.f3153b + ", tag:" + this.f3154c + ", all:" + this.f3155d + "]";
        }
    }

    /* loaded from: classes.dex */
    private static class NotifyTask implements Task {

        /* renamed from: a */
        public final String f3156a;

        /* renamed from: b */
        public final int f3157b;

        /* renamed from: c */
        public final String f3158c;

        /* renamed from: d */
        public final Notification f3159d;

        @Override // androidx.core.app.NotificationManagerCompat.Task
        /* renamed from: a */
        public void mo40184a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.notify(this.f3156a, this.f3157b, this.f3158c, this.f3159d);
        }

        @NonNull
        public String toString() {
            return "NotifyTask[packageName:" + this.f3156a + ", id:" + this.f3157b + ", tag:" + this.f3158c + "]";
        }
    }

    /* loaded from: classes.dex */
    private static class ServiceConnectedEvent {

        /* renamed from: a */
        public final ComponentName f3160a;

        /* renamed from: b */
        public final IBinder f3161b;

        public ServiceConnectedEvent(ComponentName componentName, IBinder iBinder) {
            this.f3160a = componentName;
            this.f3161b = iBinder;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SideChannelManager implements Handler.Callback, ServiceConnection {

        /* renamed from: a */
        public final Context f3162a;

        /* renamed from: d */
        public final Map<ComponentName, ListenerRecord> f3165d = new HashMap();

        /* renamed from: e */
        public Set<String> f3166e = new HashSet();

        /* renamed from: b */
        public final HandlerThread f3163b = new HandlerThread("NotificationManagerCompat");

        /* renamed from: c */
        public final Handler f3164c = new Handler(this.f3163b.getLooper(), this);

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static class ListenerRecord {

            /* renamed from: a */
            public final ComponentName f3167a;

            /* renamed from: c */
            public INotificationSideChannel f3169c;

            /* renamed from: b */
            public boolean f3168b = false;

            /* renamed from: d */
            public ArrayDeque<Task> f3170d = new ArrayDeque<>();

            /* renamed from: e */
            public int f3171e = 0;

            public ListenerRecord(ComponentName componentName) {
                this.f3167a = componentName;
            }
        }

        public SideChannelManager(Context context) {
            this.f3162a = context;
            this.f3163b.start();
        }

        /* renamed from: a */
        public final void m40190a(Task task) {
            m40194a();
            for (ListenerRecord listenerRecord : this.f3165d.values()) {
                listenerRecord.f3170d.add(task);
                m40186c(listenerRecord);
            }
        }

        /* renamed from: b */
        public void m40187b(Task task) {
            this.f3164c.obtainMessage(0, task).sendToTarget();
        }

        /* renamed from: c */
        public final void m40186c(ListenerRecord listenerRecord) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + listenerRecord.f3167a + ", " + listenerRecord.f3170d.size() + " queued tasks");
            }
            if (!listenerRecord.f3170d.isEmpty()) {
                if (!m40191a(listenerRecord) || listenerRecord.f3169c == null) {
                    m40185d(listenerRecord);
                    return;
                }
                while (true) {
                    Task peek = listenerRecord.f3170d.peek();
                    if (peek == null) {
                        break;
                    }
                    try {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Sending task " + peek);
                        }
                        peek.mo40184a(listenerRecord.f3169c);
                        listenerRecord.f3170d.remove();
                    } catch (DeadObjectException unused) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Remote service has died: " + listenerRecord.f3167a);
                        }
                    } catch (RemoteException e) {
                        Log.w("NotifManCompat", "RemoteException communicating with " + listenerRecord.f3167a, e);
                    }
                }
                if (!listenerRecord.f3170d.isEmpty()) {
                    m40185d(listenerRecord);
                }
            }
        }

        /* renamed from: d */
        public final void m40185d(ListenerRecord listenerRecord) {
            if (!this.f3164c.hasMessages(3, listenerRecord.f3167a)) {
                listenerRecord.f3171e++;
                int i = listenerRecord.f3171e;
                if (i > 6) {
                    Log.w("NotifManCompat", "Giving up on delivering " + listenerRecord.f3170d.size() + " tasks to " + listenerRecord.f3167a + " after " + listenerRecord.f3171e + " retries");
                    listenerRecord.f3170d.clear();
                    return;
                }
                int i2 = (1 << (i - 1)) * 1000;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i2 + " ms");
                }
                this.f3164c.sendMessageDelayed(this.f3164c.obtainMessage(3, listenerRecord.f3167a), i2);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                m40190a((Task) message.obj);
                return true;
            } else if (i == 1) {
                ServiceConnectedEvent serviceConnectedEvent = (ServiceConnectedEvent) message.obj;
                m40192a(serviceConnectedEvent.f3160a, serviceConnectedEvent.f3161b);
                return true;
            } else if (i == 2) {
                m40189b((ComponentName) message.obj);
                return true;
            } else if (i != 3) {
                return false;
            } else {
                m40193a((ComponentName) message.obj);
                return true;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f3164c.obtainMessage(1, new ServiceConnectedEvent(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f3164c.obtainMessage(2, componentName).sendToTarget();
        }

        /* renamed from: b */
        public final void m40189b(ComponentName componentName) {
            ListenerRecord listenerRecord = this.f3165d.get(componentName);
            if (listenerRecord != null) {
                m40188b(listenerRecord);
            }
        }

        /* renamed from: b */
        public final void m40188b(ListenerRecord listenerRecord) {
            if (listenerRecord.f3168b) {
                this.f3162a.unbindService(this);
                listenerRecord.f3168b = false;
            }
            listenerRecord.f3169c = null;
        }

        /* renamed from: a */
        public final void m40192a(ComponentName componentName, IBinder iBinder) {
            ListenerRecord listenerRecord = this.f3165d.get(componentName);
            if (listenerRecord != null) {
                listenerRecord.f3169c = INotificationSideChannel.Stub.asInterface(iBinder);
                listenerRecord.f3171e = 0;
                m40186c(listenerRecord);
            }
        }

        /* renamed from: a */
        public final void m40193a(ComponentName componentName) {
            ListenerRecord listenerRecord = this.f3165d.get(componentName);
            if (listenerRecord != null) {
                m40186c(listenerRecord);
            }
        }

        /* renamed from: a */
        public final void m40194a() {
            Set<String> b = NotificationManagerCompat.m40195b(this.f3162a);
            if (!b.equals(this.f3166e)) {
                this.f3166e = b;
                List<ResolveInfo> queryIntentServices = this.f3162a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (b.contains(resolveInfo.serviceInfo.packageName)) {
                        ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet) {
                    if (!this.f3165d.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.f3165d.put(componentName2, new ListenerRecord(componentName2));
                    }
                }
                Iterator<Map.Entry<ComponentName, ListenerRecord>> it = this.f3165d.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<ComponentName, ListenerRecord> next = it.next();
                    if (!hashSet.contains(next.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + next.getKey());
                        }
                        m40188b(next.getValue());
                        it.remove();
                    }
                }
            }
        }

        /* renamed from: a */
        public final boolean m40191a(ListenerRecord listenerRecord) {
            if (listenerRecord.f3168b) {
                return true;
            }
            listenerRecord.f3168b = this.f3162a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(listenerRecord.f3167a), this, 33);
            if (listenerRecord.f3168b) {
                listenerRecord.f3171e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + listenerRecord.f3167a);
                this.f3162a.unbindService(this);
            }
            return listenerRecord.f3168b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface Task {
        /* renamed from: a */
        void mo40184a(INotificationSideChannel iNotificationSideChannel) throws RemoteException;
    }

    public NotificationManagerCompat(Context context) {
        this.f3150f = context;
        this.f3151g = (NotificationManager) this.f3150f.getSystemService(ServiceManagerNative.NOTIFICATION);
    }

    @NonNull
    /* renamed from: a */
    public static NotificationManagerCompat m40198a(@NonNull Context context) {
        return new NotificationManagerCompat(context);
    }

    @NonNull
    /* renamed from: b */
    public static Set<String> m40195b(@NonNull Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f3145a) {
            if (string != null) {
                if (!string.equals(f3146b)) {
                    String[] split = string.split(":", -1);
                    HashSet hashSet = new HashSet(split.length);
                    for (String str : split) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                        if (unflattenFromString != null) {
                            hashSet.add(unflattenFromString.getPackageName());
                        }
                    }
                    f3147c = hashSet;
                    f3146b = string;
                }
            }
            set = f3147c;
        }
        return set;
    }

    /* renamed from: a */
    public void m40199a(int i) {
        m40196a(null, i);
    }

    /* renamed from: a */
    public void m40196a(@Nullable String str, int i) {
        this.f3151g.cancel(str, i);
        if (Build.VERSION.SDK_INT <= 19) {
            m40197a(new CancelTask(this.f3150f.getPackageName(), i, str));
        }
    }

    /* renamed from: a */
    public boolean m40200a() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return this.f3151g.areNotificationsEnabled();
        }
        if (i < 19) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f3150f.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f3150f.getApplicationInfo();
        String packageName = this.f3150f.getApplicationContext().getPackageName();
        int i2 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            return ((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i2), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    /* renamed from: a */
    public final void m40197a(Task task) {
        synchronized (f3148d) {
            if (f3149e == null) {
                f3149e = new SideChannelManager(this.f3150f.getApplicationContext());
            }
            f3149e.m40187b(task);
        }
    }
}
