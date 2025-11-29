package com.bytedance.pangle.servermanager;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.c;
import com.bytedance.pangle.d;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.service.client.ServiceManagerNative;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a */
    private static final Object f997a = new Object();

    /* renamed from: b */
    private static final Object f998b = new Object();
    private static final Object c = new Object();
    private static final Map<String, Boolean> d = new ConcurrentHashMap();
    private static final Map<String, d> e = new ConcurrentHashMap();
    private static c f;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095 A[Catch: RemoteException -> 0x009a, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x009a, blocks: (B:14:0x0056, B:23:0x0090, B:26:0x0095, B:28:0x0077, B:31:0x0081), top: B:13:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081 A[Catch: RemoteException -> 0x009a, TryCatch #0 {RemoteException -> 0x009a, blocks: (B:14:0x0056, B:23:0x0090, B:26:0x0095, B:28:0x0077, B:31:0x0081), top: B:13:0x0056 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static IInterface a(String str, final String str2) {
        ProviderInfo providerInfo;
        final IBinder iBinder;
        int hashCode;
        if (Zeus.hasInit()) {
            if (Zeus.getServerManagerHashMap().get(str2) == null) {
                throw new RuntimeException("宿主中没有找对对应进程的serverManager ".concat(String.valueOf(str2)));
            }
            Bundle call = Zeus.getAppApplication().getContentResolver().call(Uri.parse("content://" + providerInfo.authority), "query_binder", str, (Bundle) null);
            if (call != null) {
                call.setClassLoader(AbsServerManager.class.getClassLoader());
                a aVar = (a) call.getParcelable("binder");
                if (aVar != null) {
                    iBinder = aVar.f996a;
                    if (iBinder != null && iBinder.isBinderAlive()) {
                        try {
                            char c2 = 0;
                            iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.bytedance.pangle.servermanager.b.1
                                @Override // android.os.IBinder.DeathRecipient
                                public final void binderDied() {
                                    b.d.put(str2, Boolean.FALSE);
                                    ZeusLogger.e(ZeusLogger.TAG_SERVER, "generateServerManager binderDied.");
                                    HashMap<ServiceConnection, HashSet<ComponentName>> hashMap = ServiceManagerNative.getInstance().process2ConnAndService.get(iBinder);
                                    for (ServiceConnection serviceConnection : hashMap.keySet()) {
                                        Iterator<ComponentName> it = hashMap.get(serviceConnection).iterator();
                                        while (it.hasNext()) {
                                            serviceConnection.onServiceDisconnected(it.next());
                                        }
                                    }
                                }
                            }, 0);
                            d.put(str2, Boolean.TRUE);
                            hashCode = str.hashCode();
                            if (hashCode == -807062458) {
                                if (hashCode == 1984153269 && str.equals(NotificationCompat.CATEGORY_SERVICE)) {
                                    c2 = 1;
                                    if (c2 != 0) {
                                        return c.a.a(iBinder);
                                    }
                                    if (c2 == 1) {
                                        return d.a.a(iBinder);
                                    }
                                }
                                c2 = 65535;
                                if (c2 != 0) {
                                }
                            } else {
                                if (str.equals("package")) {
                                    if (c2 != 0) {
                                    }
                                }
                                c2 = 65535;
                                if (c2 != 0) {
                                }
                            }
                        } catch (RemoteException e2) {
                            ZeusLogger.e(ZeusLogger.TAG_SERVER, "generateServerManager failed.", e2);
                        }
                    }
                    return null;
                }
            }
            iBinder = null;
            if (iBinder != null) {
                char c22 = 0;
                iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.bytedance.pangle.servermanager.b.1
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        b.d.put(str2, Boolean.FALSE);
                        ZeusLogger.e(ZeusLogger.TAG_SERVER, "generateServerManager binderDied.");
                        HashMap<ServiceConnection, HashSet<ComponentName>> hashMap = ServiceManagerNative.getInstance().process2ConnAndService.get(iBinder);
                        for (ServiceConnection serviceConnection : hashMap.keySet()) {
                            Iterator<ComponentName> it = hashMap.get(serviceConnection).iterator();
                            while (it.hasNext()) {
                                serviceConnection.onServiceDisconnected(it.next());
                            }
                        }
                    }
                }, 0);
                d.put(str2, Boolean.TRUE);
                hashCode = str.hashCode();
                if (hashCode == -807062458) {
                }
            }
            return null;
        }
        throw new RuntimeException("generateServerManager 请先初始化Zeus, processName:".concat(String.valueOf(str2)));
    }

    public static c a() {
        Boolean bool = d.get("main");
        if (bool == null || !bool.booleanValue()) {
            f = null;
        }
        if (f == null) {
            synchronized (c) {
                c cVar = (c) a("package", "main");
                if (cVar == null) {
                    ZeusLogger.e(ZeusLogger.TAG_SERVER, "getPackageManager failed!!!");
                    return null;
                }
                f = cVar;
            }
        }
        return f;
    }

    public static d a(String str) {
        Boolean bool = d.get(str);
        if (bool == null || !bool.booleanValue()) {
            e.remove(str);
        }
        Map<String, d> map = e;
        if (map.get(str) == null) {
            synchronized (f998b) {
                d dVar = (d) a(NotificationCompat.CATEGORY_SERVICE, str);
                if (dVar == null) {
                    ZeusLogger.e(ZeusLogger.TAG_SERVER, "getServiceManager failed!!!");
                    return null;
                }
                map.put(str, dVar);
            }
        }
        return map.get(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0000, code lost:
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b1648608942813dc(String str) {
        while (true) {
            char c2 = 'I';
            char c3 = '`';
            while (true) {
                switch (c2) {
                    case 'H':
                        c2 = 'J';
                        c3 = '7';
                    case 'I':
                        switch (c3) {
                            case '_':
                            case '`':
                                c2 = 'J';
                                c3 = '7';
                        }
                        break;
                    case 'J':
                        break;
                    default:
                        c2 = 'H';
                }
                switch (c3) {
                    case '7':
                        char[] charArray = str.toCharArray();
                        for (int i = 0; i < charArray.length; i++) {
                            charArray[i] = (char) (charArray[i] ^ i);
                        }
                        return new String(charArray);
                }
            }
        }
    }
}
