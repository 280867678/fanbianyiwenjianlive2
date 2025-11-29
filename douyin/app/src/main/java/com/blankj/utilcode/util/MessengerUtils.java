package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.NotificationUtils;
import com.blankj.utilcode.util.g1;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class MessengerUtils {

    /* renamed from: a  reason: collision with root package name */
    private static ConcurrentHashMap<String, b> f3480a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private static Map<String, a> f3481b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private static a f3482c = null;

    /* renamed from: d  reason: collision with root package name */
    private static final int f3483d = 0;
    private static final int e = 1;
    private static final int f = 2;
    private static final String g = "MESSENGER_UTILS";

    /* loaded from: classes.dex */
    public static class ServerService extends Service {
        private final ConcurrentHashMap<Integer, Messenger> o0 = new ConcurrentHashMap<>();
        @SuppressLint({"HandlerLeak"})
        private final Handler p0 = new a();
        private final Messenger q0 = new Messenger(this.p0);

        /* loaded from: classes.dex */
        class a extends Handler {
            a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    ServerService.this.o0.put(Integer.valueOf(message.arg1), message.replyTo);
                } else if (i == 1) {
                    ServerService.this.o0.remove(Integer.valueOf(message.arg1));
                } else if (i != 2) {
                    super.handleMessage(message);
                } else {
                    ServerService.this.b(message);
                    ServerService.this.a(message);
                }
            }
        }

        @Override // android.app.Service
        @Nullable
        public IBinder onBind(Intent intent) {
            return this.q0.getBinder();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            Bundle extras;
            if (Build.VERSION.SDK_INT >= 26) {
                startForeground(1, i1.a(NotificationUtils.a.f3503b, (g1.b<NotificationCompat.e>) null));
            }
            if (!(intent == null || (extras = intent.getExtras()) == null)) {
                Message obtain = Message.obtain(this.p0, 2);
                obtain.replyTo = this.q0;
                obtain.setData(extras);
                b(obtain);
                a(obtain);
            }
            return 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(Message message) {
            for (Messenger messenger : this.o0.values()) {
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
        public void a(Message message) {
            String string;
            b bVar;
            Bundle data = message.getData();
            if (data != null && (string = data.getString(MessengerUtils.g)) != null && (bVar = (b) MessengerUtils.f3480a.get(string)) != null) {
                bVar.a(data);
            }
        }
    }

    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        String f3485a;

        /* renamed from: b  reason: collision with root package name */
        Messenger f3486b;

        /* renamed from: c  reason: collision with root package name */
        LinkedList<Bundle> f3487c = new LinkedList<>();
        @SuppressLint({"HandlerLeak"})

        /* renamed from: d  reason: collision with root package name */
        Handler f3488d = new HandlerC0135a();
        Messenger e = new Messenger(this.f3488d);
        ServiceConnection f = new b();

        /* renamed from: com.blankj.utilcode.util.MessengerUtils$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class HandlerC0135a extends Handler {
            HandlerC0135a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                b bVar;
                Bundle data = message.getData();
                data.setClassLoader(MessengerUtils.class.getClassLoader());
                String string = data.getString(MessengerUtils.g);
                if (string != null && (bVar = (b) MessengerUtils.f3480a.get(string)) != null) {
                    bVar.a(data);
                }
            }
        }

        /* loaded from: classes.dex */
        class b implements ServiceConnection {
            b() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                Log.d("MessengerUtils", "client service connected " + componentName);
                a.this.f3486b = new Messenger(iBinder);
                Message obtain = Message.obtain(a.this.f3488d, 0, i1.e().hashCode(), 0);
                obtain.getData().setClassLoader(MessengerUtils.class.getClassLoader());
                a aVar = a.this;
                obtain.replyTo = aVar.e;
                try {
                    aVar.f3486b.send(obtain);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                a.this.c();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                Log.w("MessengerUtils", "client service disconnected:" + componentName);
                a aVar = a.this;
                aVar.f3486b = null;
                if (!aVar.a()) {
                    Log.e("MessengerUtils", "client service rebind failed: " + componentName);
                }
            }
        }

        a(String str) {
            this.f3485a = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            if (!this.f3487c.isEmpty()) {
                for (int size = this.f3487c.size() - 1; size >= 0; size--) {
                    if (b(this.f3487c.get(size))) {
                        this.f3487c.remove(size);
                    }
                }
            }
        }

        void b() {
            Message obtain = Message.obtain(this.f3488d, 1, i1.e().hashCode(), 0);
            obtain.replyTo = this.e;
            try {
                this.f3486b.send(obtain);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            try {
                g1.a().unbindService(this.f);
            } catch (Exception unused) {
            }
        }

        boolean a() {
            if (TextUtils.isEmpty(this.f3485a)) {
                return g1.a().bindService(new Intent(g1.a(), ServerService.class), this.f, 1);
            } else if (!i1.k(this.f3485a)) {
                Log.e("MessengerUtils", "bind: the app is not installed -> " + this.f3485a);
                return false;
            } else if (i1.l(this.f3485a)) {
                Intent intent = new Intent(this.f3485a + ".messenger");
                intent.setPackage(this.f3485a);
                return g1.a().bindService(intent, this.f, 1);
            } else {
                Log.e("MessengerUtils", "bind: the app is not running -> " + this.f3485a);
                return false;
            }
        }

        private boolean b(Bundle bundle) {
            Message obtain = Message.obtain(this.f3488d, 2);
            bundle.setClassLoader(MessengerUtils.class.getClassLoader());
            obtain.setData(bundle);
            obtain.replyTo = this.e;
            try {
                this.f3486b.send(obtain);
                return true;
            } catch (RemoteException e) {
                e.printStackTrace();
                return false;
            }
        }

        void a(Bundle bundle) {
            if (this.f3486b == null) {
                this.f3487c.addFirst(bundle);
                Log.i("MessengerUtils", "save the bundle " + bundle);
                return;
            }
            c();
            if (!b(bundle)) {
                this.f3487c.addFirst(bundle);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(Bundle bundle);
    }

    public static void b() {
        if (i1.p()) {
            if (i1.m(ServerService.class.getName())) {
                Log.i("MessengerUtils", "Server service is running.");
            } else {
                a(new Intent(g1.a(), ServerService.class));
            }
        } else if (f3482c == null) {
            a aVar = new a(null);
            if (aVar.a()) {
                f3482c = aVar;
            } else {
                Log.e("MessengerUtils", "Bind service failed.");
            }
        } else {
            Log.i("MessengerUtils", "The client have been bind.");
        }
    }

    public static void c() {
        if (i1.p()) {
            if (!i1.m(ServerService.class.getName())) {
                Log.i("MessengerUtils", "Server service isn't running.");
                return;
            } else {
                g1.a().stopService(new Intent(g1.a(), ServerService.class));
            }
        }
        a aVar = f3482c;
        if (aVar != null) {
            aVar.b();
        }
    }

    public static void a(String str) {
        if (f3481b.containsKey(str)) {
            Log.i("MessengerUtils", "register: client registered: " + str);
            return;
        }
        a aVar = new a(str);
        if (aVar.a()) {
            f3481b.put(str, aVar);
            return;
        }
        Log.e("MessengerUtils", "register: client bind failed: " + str);
    }

    public static void a(@NonNull String str, @NonNull b bVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (bVar != null) {
            f3480a.put(str, bVar);
        } else {
            throw new NullPointerException("Argument 'callback' of type MessageCallback (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void c(@NonNull String str) {
        if (str != null) {
            f3480a.remove(str);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(@NonNull String str, @NonNull Bundle bundle) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (bundle != null) {
            bundle.putString(g, str);
            a aVar = f3482c;
            if (aVar != null) {
                aVar.a(bundle);
            } else {
                Intent intent = new Intent(g1.a(), ServerService.class);
                intent.putExtras(bundle);
                a(intent);
            }
            for (a aVar2 : f3481b.values()) {
                aVar2.a(bundle);
            }
        } else {
            throw new NullPointerException("Argument 'data' of type Bundle (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(String str) {
        if (!f3481b.containsKey(str)) {
            Log.i("MessengerUtils", "unregister: client didn't register: " + str);
            return;
        }
        a aVar = f3481b.get(str);
        f3481b.remove(str);
        if (aVar != null) {
            aVar.b();
        }
    }

    private static void a(Intent intent) {
        try {
            intent.setFlags(32);
            if (Build.VERSION.SDK_INT >= 26) {
                g1.a().startForegroundService(intent);
            } else {
                g1.a().startService(intent);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
