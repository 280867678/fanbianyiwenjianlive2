package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class BusUtils {

    /* renamed from: a */
    private static final Object f10646a = new Object();

    /* renamed from: b */
    private static final Map<Class, Set<Object>> f10647b = new HashMap();

    /* renamed from: c */
    private static final Map<String, Set<C3553a>> f10648c = new HashMap();

    /* renamed from: d */
    private static final Set<C3558d> f10649d = new HashSet();

    /* renamed from: e */
    private static ConcurrentHashMap<String, AbstractC3557c> f10650e = new ConcurrentHashMap<>();

    /* renamed from: f */
    private static Map<String, C3554b> f10651f = new HashMap();

    /* renamed from: g */
    private static C3554b f10652g = null;

    /* renamed from: h */
    private static final int f10653h = 0;

    /* renamed from: i */
    private static final int f10654i = 1;

    /* renamed from: j */
    private static final int f10655j = 2;

    /* renamed from: k */
    private static final String f10656k = "MESSENGER_UTILS";

    /* renamed from: com.blankj.utilcode.util.BusUtils$c */
    /* loaded from: classes2.dex */
    public interface AbstractC3557c {
        /* renamed from: a */
        void m60049a(Bundle bundle);
    }

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.CLASS)
    /* renamed from: com.blankj.utilcode.util.BusUtils$e */
    /* loaded from: classes3.dex */
    public @interface AbstractC3559e {
        /* renamed from: a */
        String m60048a() default "";

        /* renamed from: b */
        int m60047b() default 0;
    }

    /* renamed from: a */
    private static void m60081a(Object obj, String str, Object[] objArr) {
    }

    /* renamed from: c */
    private static Object m60069c(String str, Object[] objArr) {
        return f10646a;
    }

    /* renamed from: a */
    public static <T> T m60076a(String str, Object... objArr) {
        if (str == null || str.length() == 0) {
            return null;
        }
        T t = (T) m60069c(str, objArr);
        C3616af.m59400e("BusUtils");
        if (!f10646a.equals(t)) {
            return t;
        }
        C3616af.m59400e("BusUtils", "static bus of <" + str + "> didn't exist.");
        return null;
    }

    /* renamed from: a */
    public static void m60082a(Object obj) {
        if (obj != null) {
            Class<?> cls = obj.getClass();
            Set<Object> set = f10647b.get(cls);
            if (set == null) {
                set = new HashSet<>();
                f10647b.put(cls, set);
            }
            set.add(obj);
        }
    }

    /* renamed from: b */
    public static void m60072b(String str, Object... objArr) {
        if (!(str == null || str.length() == 0)) {
            for (C3553a aVar : f10648c.get(str)) {
                Set<Object> set = f10647b.get(aVar.f10661a);
                if (set == null || set.isEmpty()) {
                    Log.e("BusUtils", "bus of <" + str + "{" + aVar + "}> in didn't exist.");
                } else {
                    for (Object obj : set) {
                        m60081a(obj, str, objArr);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public static void m60074b(Object obj) {
        if (obj != null) {
            Set<Object> set = f10647b.get(obj.getClass());
            if (set == null || set.contains(obj)) {
                Log.i("BusUtils", "Subscriber to unregister was not registered before: " + obj);
                return;
            }
            set.remove(obj);
        }
    }

    /* renamed from: a */
    private static void m60077a(String str, Class cls, int i) {
        Set<C3553a> set = f10648c.get(str);
        if (set == null) {
            set = new TreeSet<>();
            f10648c.put(str, set);
        }
        set.add(new C3553a(cls, i));
    }

    /* renamed from: com.blankj.utilcode.util.BusUtils$d */
    /* loaded from: classes2.dex */
    static class C3558d {

        /* renamed from: a */
        String f10671a;

        /* renamed from: b */
        Object[] f10672b;

        C3558d(String str, Object[] objArr) {
            this.f10671a = str;
            this.f10672b = objArr;
        }
    }

    /* renamed from: com.blankj.utilcode.util.BusUtils$a */
    /* loaded from: classes2.dex */
    static class C3553a implements Comparable<C3553a> {

        /* renamed from: a */
        private Class f10661a;

        /* renamed from: b */
        private int f10662b;

        C3553a(Class cls, int i) {
            this.f10661a = cls;
            this.f10662b = i;
        }

        /* renamed from: a */
        public int compareTo(@AbstractC0208af C3553a aVar) {
            if (aVar != null) {
                int i = aVar.f10662b;
                int i2 = this.f10662b;
                return i != i2 ? i - i2 : aVar.hashCode() - this.f10661a.hashCode();
            }
            throw new NullPointerException("Argument 'o' of type Bus (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }

        public String toString() {
            return this.f10661a.getName() + ": " + this.f10662b;
        }
    }

    /* renamed from: a */
    public static void m60083a() {
        if (m60066e()) {
            Utils.m59791a().startService(new Intent(Utils.m59791a(), ServerService.class));
            return;
        }
        m60075b();
    }

    /* renamed from: a */
    public static void m60080a(String str) {
        if (f10651f.containsKey(str)) {
            Log.i("BusUtils", "registerClient: client registered: " + str);
            return;
        }
        C3554b bVar = new C3554b(str);
        if (bVar.m60055a()) {
            f10651f.put(str, bVar);
            return;
        }
        Log.e("BusUtils", "registerClient: client bind failed: " + str);
    }

    /* renamed from: b */
    public static void m60073b(String str) {
        if (f10651f.containsKey(str)) {
            f10651f.get(str).m60052b();
            return;
        }
        Log.i("BusUtils", "unregisterClient: client didn't register: " + str);
    }

    /* renamed from: b */
    public static void m60075b() {
        C3554b bVar = new C3554b(null);
        if (bVar.m60055a()) {
            f10652g = bVar;
        } else {
            Log.e("BusUtils", "bind service failed.");
        }
    }

    /* renamed from: c */
    public static void m60071c() {
        C3554b bVar = f10652g;
        if (bVar != null) {
            bVar.m60052b();
        }
    }

    /* renamed from: a */
    public static void m60078a(@AbstractC0208af String str, @AbstractC0208af AbstractC3557c cVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cVar != null) {
            f10650e.put(str, cVar);
        } else {
            throw new NullPointerException("Argument 'callback' of type MessageCallback (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: c */
    public static void m60070c(@AbstractC0208af String str) {
        if (str != null) {
            f10650e.remove(str);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m60079a(@AbstractC0208af String str, @AbstractC0208af Bundle bundle) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (bundle != null) {
            bundle.putString(f10656k, str);
            C3554b bVar = f10652g;
            if (bVar != null) {
                bVar.m60054a(bundle);
            } else {
                Intent intent = new Intent(Utils.m59791a(), ServerService.class);
                intent.putExtras(bundle);
                Utils.m59791a().startService(intent);
            }
            for (C3554b bVar2 : f10651f.values()) {
                bVar2.m60054a(bundle);
            }
        } else {
            throw new NullPointerException("Argument 'data' of type Bundle (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: e */
    private static boolean m60066e() {
        return Utils.m59791a().getPackageName().equals(Utils.m59781f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static boolean m60064f(@AbstractC0208af String str) {
        if (str != null) {
            try {
                return Utils.m59791a().getPackageManager().getApplicationInfo(str, 0) != null;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return false;
            }
        } else {
            throw new NullPointerException("Argument 'pkgName' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static boolean m60063g(@AbstractC0208af String str) {
        if (str != null) {
            try {
                ApplicationInfo applicationInfo = Utils.m59791a().getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo == null) {
                    return false;
                }
                int i = applicationInfo.uid;
                ActivityManager activityManager = (ActivityManager) Utils.m59791a().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                if (activityManager != null) {
                    List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(Integer.MAX_VALUE);
                    if (runningTasks != null && runningTasks.size() > 0) {
                        for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
                            if (str.equals(runningTaskInfo.baseActivity.getPackageName())) {
                                return true;
                            }
                        }
                    }
                    List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(Integer.MAX_VALUE);
                    if (runningServices != null && runningServices.size() > 0) {
                        for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
                            if (i == runningServiceInfo.uid) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return false;
            }
        } else {
            throw new NullPointerException("Argument 'pkgName' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.BusUtils$b */
    /* loaded from: classes2.dex */
    public static class C3554b {

        /* renamed from: a */
        String f10663a;

        /* renamed from: b */
        Messenger f10664b;

        /* renamed from: c */
        LinkedList<Bundle> f10665c = new LinkedList<>();
        @SuppressLint({"HandlerLeak"})

        /* renamed from: d */
        Handler f10666d = new Handler() { // from class: com.blankj.utilcode.util.BusUtils.b.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                String string;
                AbstractC3557c cVar;
                Bundle data = message.getData();
                if (data != null && (string = data.getString(BusUtils.f10656k)) != null && (cVar = (AbstractC3557c) BusUtils.f10650e.get(string)) != null) {
                    cVar.m60049a(data);
                }
            }
        };

        /* renamed from: e */
        Messenger f10667e = new Messenger(this.f10666d);

        /* renamed from: f */
        ServiceConnection f10668f = new ServiceConnection() { // from class: com.blankj.utilcode.util.BusUtils.b.2
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                Log.d("BusUtils", "client service connected " + componentName);
                C3554b.this.f10664b = new Messenger(iBinder);
                Message obtain = Message.obtain(C3554b.this.f10666d, 0, Utils.m59781f().hashCode(), 0);
                obtain.replyTo = C3554b.this.f10667e;
                try {
                    C3554b.this.f10664b.send(obtain);
                } catch (RemoteException e) {
                    Log.e("BusUtils", "onServiceConnected: ", e);
                }
                C3554b.this.m60050c();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                Log.w("BusUtils", "client service disconnected:" + componentName);
                C3554b bVar = C3554b.this;
                bVar.f10664b = null;
                if (!bVar.m60055a()) {
                    Log.e("BusUtils", "client service rebind failed: " + componentName);
                }
            }
        };

        C3554b(String str) {
            this.f10663a = str;
        }

        /* renamed from: a */
        boolean m60055a() {
            if (TextUtils.isEmpty(this.f10663a)) {
                return Utils.m59791a().bindService(new Intent(Utils.m59791a(), ServerService.class), this.f10668f, 1);
            } else if (!BusUtils.m60064f(this.f10663a)) {
                Log.e("BusUtils", "bind: the app is not installed -> " + this.f10663a);
                return false;
            } else if (BusUtils.m60063g(this.f10663a)) {
                Intent intent = new Intent(this.f10663a + ".messenger");
                intent.setPackage(this.f10663a);
                return Utils.m59791a().bindService(intent, this.f10668f, 1);
            } else {
                Log.e("BusUtils", "bind: the app is not running -> " + this.f10663a);
                return false;
            }
        }

        /* renamed from: b */
        void m60052b() {
            Message obtain = Message.obtain(this.f10666d, 1);
            obtain.replyTo = this.f10667e;
            try {
                this.f10664b.send(obtain);
            } catch (RemoteException e) {
                Log.e("BusUtils", "unbind: ", e);
            }
            Utils.m59791a().unbindService(this.f10668f);
        }

        /* renamed from: a */
        void m60054a(Bundle bundle) {
            if (this.f10664b == null) {
                this.f10665c.addFirst(bundle);
                Log.i("BusUtils", "save the bundle " + bundle);
                return;
            }
            m60050c();
            if (!m60051b(bundle)) {
                this.f10665c.addFirst(bundle);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m60050c() {
            if (!this.f10665c.isEmpty()) {
                for (int size = this.f10665c.size() - 1; size >= 0; size--) {
                    if (m60051b(this.f10665c.get(size))) {
                        this.f10665c.remove(size);
                    }
                }
            }
        }

        /* renamed from: b */
        private boolean m60051b(Bundle bundle) {
            Message obtain = Message.obtain(this.f10666d, 2);
            obtain.setData(bundle);
            obtain.replyTo = this.f10667e;
            try {
                this.f10664b.send(obtain);
                return true;
            } catch (RemoteException e) {
                Log.e("BusUtils", "send2Server: ", e);
                return false;
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class ServerService extends Service {

        /* renamed from: a */
        private final ConcurrentHashMap<Integer, Messenger> f10657a = new ConcurrentHashMap<>();
        @SuppressLint({"HandlerLeak"})

        /* renamed from: b */
        private final Handler f10658b = new Handler() { // from class: com.blankj.utilcode.util.BusUtils.ServerService.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    ServerService.this.f10657a.put(Integer.valueOf(message.arg1), message.replyTo);
                } else if (i == 1) {
                    ServerService.this.f10657a.remove(Integer.valueOf(message.arg1));
                } else if (i != 2) {
                    super.handleMessage(message);
                } else {
                    ServerService.this.m60062a(message);
                    ServerService.this.m60059b(message);
                }
            }
        };

        /* renamed from: c */
        private final Messenger f10659c = new Messenger(this.f10658b);

        @Override // android.app.Service
        @AbstractC0209ag
        public IBinder onBind(Intent intent) {
            return this.f10659c.getBinder();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            Bundle extras;
            if (!(intent == null || (extras = intent.getExtras()) == null)) {
                Message obtain = Message.obtain(this.f10658b, 2);
                obtain.replyTo = this.f10659c;
                obtain.setData(extras);
                m60062a(obtain);
                m60059b(obtain);
            }
            return 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m60062a(Message message) {
            for (Messenger messenger : this.f10657a.values()) {
                if (messenger != null) {
                    try {
                        messenger.send(message);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m60059b(Message message) {
            String string;
            AbstractC3557c cVar;
            Bundle data = message.getData();
            if (data != null && (string = data.getString(BusUtils.f10656k)) != null && (cVar = (AbstractC3557c) BusUtils.f10650e.get(string)) != null) {
                cVar.m60049a(data);
            }
        }
    }
}
