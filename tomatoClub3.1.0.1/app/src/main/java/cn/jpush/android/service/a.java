package cn.jpush.android.service;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import cn.jiguang.api.JCoreInterface;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.data.JPushLocalNotification;
import cn.jpush.android.data.d;
import cn.jpush.android.data.e;
import cn.jpush.android.e.g;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class a {
    private static volatile a a;
    private static ExecutorService b = Executors.newSingleThreadExecutor();
    private static final Object f = new Object();
    private Handler c;
    private Context d;
    private String e;

    private a(Context context) {
        this.c = null;
        this.d = null;
        this.e = "";
        this.c = new Handler(Looper.getMainLooper());
        this.d = context;
        this.e = this.d.getPackageName();
    }

    public static a a(Context context) {
        if (a == null) {
            synchronized (f) {
                if (a == null) {
                    a = new a(context);
                }
            }
        }
        return a;
    }

    private synchronized void a(long j, long j2) {
        if (this.c != null) {
            c cVar = new c(this, j);
            if (j2 <= 0) {
                this.c.post(cVar);
                return;
            }
            this.c.postDelayed(cVar, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(JPushInterface.ACTION_NOTIFICATION_RECEIVED_PROXY);
        intent.putExtra("senderId", str3);
        intent.putExtra("appId", str2);
        intent.putExtra("message", str);
        intent.putExtra("notificaion_type", 1);
        intent.addCategory(str2);
        context.sendOrderedBroadcast(intent, str2 + ".permission.JPUSH_MESSAGE");
    }

    private synchronized boolean a(Context context, JPushLocalNotification jPushLocalNotification) {
        g.a("JPushLocalNotificationCenter", "add LocalNotification");
        long currentTimeMillis = System.currentTimeMillis();
        long broadcastTime = jPushLocalNotification.getBroadcastTime() - currentTimeMillis;
        ServiceInterface.d(context);
        long notificationId = jPushLocalNotification.getNotificationId();
        try {
            d a2 = d.a(context);
            if (a2.a(notificationId, 0) != null) {
                a2.b(notificationId, 1, 0, 0, jPushLocalNotification.toJSON(), jPushLocalNotification.getBroadcastTime(), currentTimeMillis);
            } else {
                a2.a(notificationId, 1, 0, 0, jPushLocalNotification.toJSON(), jPushLocalNotification.getBroadcastTime(), currentTimeMillis);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (broadcastTime >= 300000) {
            return true;
        }
        a(jPushLocalNotification.getNotificationId(), broadcastTime);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c A[Catch: all -> 0x0089, TRY_ENTER, TryCatch #3 {, blocks: (B:3:0x0001, B:15:0x004c, B:16:0x004f, B:27:0x0076, B:28:0x0079, B:32:0x0080, B:33:0x0083, B:34:0x0086), top: B:42:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void e(Context context) {
        Throwable th;
        Cursor cursor;
        Exception e;
        d a2 = d.a(context);
        if (a2.a(false)) {
            Cursor cursor2 = null;
            try {
                try {
                    cursor = a2.a(1, System.currentTimeMillis());
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursor2;
            }
            try {
                if (cursor.moveToFirst()) {
                    do {
                        e a3 = d.a(cursor);
                        if (a3 != null) {
                            a(context, a3.d(), this.e, "");
                            a2.b(a3.a(), 0, 0, 0, a3.d(), a3.f(), a3.e());
                        }
                    } while (cursor.moveToNext());
                    if (cursor != null) {
                        cursor.close();
                    }
                    a2.b(false);
                }
                if (cursor != null) {
                }
                a2.b(false);
            } catch (Exception e3) {
                e = e3;
                cursor2 = cursor;
                g.c("JPushLocalNotificationCenter", "triggerLNKillProcess: " + e.getMessage());
                if (cursor2 != null) {
                    cursor2.close();
                }
                a2.b(false);
            } catch (Throwable th3) {
                th = th3;
                if (cursor != null) {
                    cursor.close();
                }
                a2.b(false);
                throw th;
            }
        }
    }

    public final synchronized boolean a(Context context, long j) {
        g.a("JPushLocalNotificationCenter", "remove LocalNotification ");
        long j2 = (int) j;
        try {
            d a2 = d.a(context);
            if (a2.a(j2, 0) == null) {
                return false;
            }
            a2.a(j2);
            JPushInterface.clearNotificationById(this.d, (int) j2);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final synchronized boolean a(Context context, JPushLocalNotification jPushLocalNotification, boolean z) {
        if (z) {
            a(context, jPushLocalNotification);
        } else {
            Bundle bundle = new Bundle();
            e.a(context, bundle, "intent.MULTI_PROCESS");
            bundle.putInt("multi_type", 6);
            bundle.putSerializable("local_notification", jPushLocalNotification);
            JCoreInterface.sendAction(context, cn.jpush.android.a.a, bundle);
        }
        return true;
    }

    public final synchronized void b(Context context) {
        g.a("JPushLocalNotificationCenter", "clear all local notification ");
        int[] a2 = d.a(context).a();
        if (a2 != null && a2.length > 0) {
            for (int i : a2) {
                JPushInterface.clearNotificationById(this.d, i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038 A[Catch: all -> 0x0058, TRY_ENTER, TryCatch #2 {, blocks: (B:3:0x0001, B:14:0x0038, B:15:0x003b, B:21:0x0045, B:22:0x0048, B:23:0x004b, B:25:0x004e, B:26:0x0051, B:6:0x000d, B:8:0x001e, B:10:0x0024, B:11:0x0030), top: B:32:0x0001, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void c(Context context) {
        d a2 = d.a(context);
        if (a2.a(false)) {
            Cursor cursor = null;
            try {
                long currentTimeMillis = System.currentTimeMillis();
                cursor = a2.a(currentTimeMillis, 300000L);
                if (cursor.moveToFirst()) {
                    do {
                        e a3 = d.a(cursor);
                        if (a3 != null) {
                            a(a3.a(), a3.f() - currentTimeMillis);
                        }
                    } while (cursor.moveToNext());
                    if (cursor != null) {
                        cursor.close();
                    }
                    a2.b(false);
                }
                if (cursor != null) {
                }
                a2.b(false);
            } catch (Exception unused) {
                if (cursor != null) {
                    cursor.close();
                }
                a2.b(false);
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                a2.b(false);
                throw th;
            }
        }
    }

    public final void d(Context context) {
        b.execute(new b(this, context));
    }
}
