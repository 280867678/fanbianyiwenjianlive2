package cn.jpush.android.p164w;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.data.JPushLocalNotification;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p151k.C1388a;

/* renamed from: cn.jpush.android.w.a */
/* loaded from: classes.dex */
public class C1511a {

    /* renamed from: a */
    private static volatile C1511a f7267a;

    /* renamed from: e */
    private static final Object f7268e = new Object();

    /* renamed from: b */
    private Handler f7269b;

    /* renamed from: c */
    private Context f7270c;

    /* renamed from: d */
    private String f7271d;

    private C1511a(Context context) {
        this.f7269b = null;
        this.f7270c = null;
        this.f7271d = "";
        Logger.m18398d("JPushLocalNotificationCenter", "Constructor : JPushLocalNotificationCenter");
        this.f7269b = new Handler(Looper.getMainLooper());
        this.f7270c = context;
        this.f7271d = this.f7270c.getPackageName();
    }

    /* renamed from: a */
    public static C1511a m17676a(Context context) {
        Logger.m18390v("JPushLocalNotificationCenter", "getInstance");
        if (f7267a == null) {
            synchronized (f7268e) {
                if (f7267a == null) {
                    f7267a = new C1511a(context);
                }
            }
        }
        return f7267a;
    }

    /* renamed from: a */
    private synchronized void m17677a(final long j, long j2, int i) {
        Logger.m18398d("JPushLocalNotificationCenter", "LocalNotification scheduleReadiedLN");
        if (this.f7269b != null) {
            Runnable runnable = new Runnable() { // from class: cn.jpush.android.w.a.2
                @Override // java.lang.Runnable
                public void run() {
                    String str;
                    String str2;
                    long a;
                    int i2;
                    int i3;
                    int i4;
                    String d;
                    long f;
                    long e;
                    try {
                        C1514b a2 = C1514b.m17660a(C1511a.this.f7270c);
                        C1515c a3 = a2.m17663a(j, 0);
                        if (a3 != null) {
                            if (a3.m17650c() == 1) {
                                Logger.m18398d("JPushLocalNotificationCenter", "remove ");
                                a = a3.m17657a();
                                i2 = 0;
                                i3 = 1;
                                i4 = 0;
                                d = a3.m17647d();
                                f = a3.m17645f();
                                e = a3.m17646e();
                            } else if (a3.m17653b() > 1) {
                                Logger.m18398d("JPushLocalNotificationCenter", "repeat add");
                                a2.m17658b(a3.m17657a(), a3.m17653b() - 1, 0, 0, a3.m17647d(), a3.m17645f(), a3.m17646e());
                                return;
                            } else {
                                if (a3.m17653b() == 1) {
                                    Logger.m18398d("JPushLocalNotificationCenter", "send broadcast");
                                    if (a3.m17645f() > System.currentTimeMillis()) {
                                        str = "JPushLocalNotificationCenter";
                                        str2 = "repeat add";
                                    } else {
                                        C1511a.this.m17673a(C1511a.this.f7270c, a3.m17647d());
                                        a = a3.m17657a();
                                        i2 = 0;
                                        i3 = 0;
                                        i4 = 0;
                                        d = a3.m17647d();
                                        f = a3.m17645f();
                                        e = a3.m17646e();
                                    }
                                } else {
                                    str = "JPushLocalNotificationCenter";
                                    str2 = "already triggered";
                                }
                                Logger.m18398d(str, str2);
                                return;
                            }
                            a2.m17658b(a, i2, i3, i4, d, f, e);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        Logger.m18396e("JPushLocalNotificationCenter", "exception:" + e2.getMessage());
                    }
                }
            };
            if (j2 <= 0) {
                Logger.m18398d("JPushLocalNotificationCenter", "post right now ");
                this.f7269b.post(runnable);
            } else {
                Logger.m18398d("JPushLocalNotificationCenter", "post delayed : " + j2);
                this.f7269b.postDelayed(runnable, j2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f A[Catch: all -> 0x0091, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:15:0x004f, B:16:0x0052, B:25:0x007b, B:27:0x0081, B:28:0x0084, B:29:0x0087, B:30:0x0088), top: B:35:0x0001 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m17667e(android.content.Context r15) {
        /*
            r14 = this;
            monitor-enter(r14)
            java.lang.String r0 = "JPushLocalNotificationCenter"
            java.lang.String r1 = "triggerLNKillProcess"
            cn.jpush.android.helper.Logger.m18398d(r0, r1)     // Catch: all -> 0x0091
            cn.jpush.android.w.b r0 = cn.jpush.android.p164w.C1514b.m17660a(r15)     // Catch: all -> 0x0091
            r1 = 0
            boolean r2 = r0.m17641a(r1)     // Catch: all -> 0x0091
            if (r2 == 0) goto L_0x0088
            r2 = 0
            long r3 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x005c, Exception -> 0x005e
            r5 = 1
            android.database.Cursor r13 = r0.m17665a(r5, r3)     // Catch: all -> 0x005c, Exception -> 0x005e
            boolean r2 = r13.moveToFirst()     // Catch: all -> 0x0056, Exception -> 0x0059
            if (r2 == 0) goto L_0x004d
        L_0x0023:
            cn.jpush.android.w.c r2 = cn.jpush.android.p164w.C1514b.m17659a(r13)     // Catch: all -> 0x0056, Exception -> 0x0059
            if (r2 == 0) goto L_0x0047
            java.lang.String r3 = r2.m17647d()     // Catch: all -> 0x0056, Exception -> 0x0059
            r14.m17673a(r15, r3)     // Catch: all -> 0x0056, Exception -> 0x0059
            long r3 = r2.m17657a()     // Catch: all -> 0x0056, Exception -> 0x0059
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.String r8 = r2.m17647d()     // Catch: all -> 0x0056, Exception -> 0x0059
            long r9 = r2.m17645f()     // Catch: all -> 0x0056, Exception -> 0x0059
            long r11 = r2.m17646e()     // Catch: all -> 0x0056, Exception -> 0x0059
            r2 = r0
            r2.m17658b(r3, r5, r6, r7, r8, r9, r11)     // Catch: all -> 0x0056, Exception -> 0x0059
        L_0x0047:
            boolean r2 = r13.moveToNext()     // Catch: all -> 0x0056, Exception -> 0x0059
            if (r2 != 0) goto L_0x0023
        L_0x004d:
            if (r13 == 0) goto L_0x0052
            r13.close()     // Catch: all -> 0x0091
        L_0x0052:
            r0.m17640b(r1)     // Catch: all -> 0x0091
            goto L_0x008f
        L_0x0056:
            r15 = move-exception
            r2 = r13
            goto L_0x007f
        L_0x0059:
            r15 = move-exception
            r2 = r13
            goto L_0x005f
        L_0x005c:
            r15 = move-exception
            goto L_0x007f
        L_0x005e:
            r15 = move-exception
        L_0x005f:
            java.lang.String r3 = "JPushLocalNotificationCenter"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x005c
            r4.<init>()     // Catch: all -> 0x005c
            java.lang.String r5 = "triggerLNKillProcess: "
            r4.append(r5)     // Catch: all -> 0x005c
            java.lang.String r15 = r15.getMessage()     // Catch: all -> 0x005c
            r4.append(r15)     // Catch: all -> 0x005c
            java.lang.String r15 = r4.toString()     // Catch: all -> 0x005c
            cn.jpush.android.helper.Logger.m18387ww(r3, r15)     // Catch: all -> 0x005c
            if (r2 == 0) goto L_0x0052
            r2.close()     // Catch: all -> 0x0091
            goto L_0x0052
        L_0x007f:
            if (r2 == 0) goto L_0x0084
            r2.close()     // Catch: all -> 0x0091
        L_0x0084:
            r0.m17640b(r1)     // Catch: all -> 0x0091
            throw r15     // Catch: all -> 0x0091
        L_0x0088:
            java.lang.String r15 = "JPushLocalNotificationCenter"
            java.lang.String r0 = "init LocalNotification cast expt: db open failed"
            cn.jpush.android.helper.Logger.m18396e(r15, r0)     // Catch: all -> 0x0091
        L_0x008f:
            monitor-exit(r14)
            return
        L_0x0091:
            r15 = move-exception
            monitor-exit(r14)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p164w.C1511a.m17667e(android.content.Context):void");
    }

    /* renamed from: a */
    public void m17673a(Context context, String str) {
        Logger.m18398d("JPushLocalNotificationCenter", "start LocalNotification broadCastToPushService");
        Bundle bundle = new Bundle();
        bundle.putString("local_notify_msg", str);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "show_local_notify", bundle);
        Logger.m18398d("JPushLocalNotificationCenter", "end LocalNotification broadCastToPushService");
    }

    /* renamed from: a */
    public synchronized boolean m17675a(Context context, long j) {
        C1515c a;
        Logger.m18397dd("JPushLocalNotificationCenter", "remove LocalNotification ");
        long j2 = (int) j;
        try {
            C1514b a2 = C1514b.m17660a(context);
            if (a2.m17663a(j2, 0) == null) {
                return false;
            }
            Logger.m18398d("JPushLocalNotificationCenter", "remove local count : " + a.m17653b());
            a2.m17664a(j2);
            JPushInterface.clearNotificationById(this.f7270c, (int) j2);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            Logger.m18396e("JPushLocalNotificationCenter", "exception:" + e.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public synchronized boolean m17674a(Context context, JPushLocalNotification jPushLocalNotification) {
        Logger.m18397dd("JPushLocalNotificationCenter", "add LocalNotification");
        long currentTimeMillis = System.currentTimeMillis();
        long broadcastTime = jPushLocalNotification.getBroadcastTime() - currentTimeMillis;
        if (C1352a.m18471d(context)) {
            Logger.m18398d("JPushLocalNotificationCenter", "push has stopped");
        }
        long notificationId = jPushLocalNotification.getNotificationId();
        try {
            C1514b a = C1514b.m17660a(context);
            if (a.m17663a(notificationId, 0) != null) {
                a.m17658b(notificationId, 1, 0, 0, jPushLocalNotification.toJSON(), jPushLocalNotification.getBroadcastTime(), currentTimeMillis);
            } else {
                a.m17662a(notificationId, 1, 0, 0, jPushLocalNotification.toJSON(), jPushLocalNotification.getBroadcastTime(), currentTimeMillis);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Logger.m18396e("JPushLocalNotificationCenter", "exception:" + e.getMessage());
        }
        if (broadcastTime >= 300000) {
            return true;
        }
        m17677a(jPushLocalNotification.getNotificationId(), broadcastTime, 0);
        return true;
    }

    /* renamed from: b */
    public synchronized void m17670b(Context context) {
        Logger.m18397dd("JPushLocalNotificationCenter", "clear all local notification ");
        int[] a = C1514b.m17660a(context).m17666a();
        if (a != null && a.length > 0) {
            Logger.m18398d("JPushLocalNotificationCenter", " success");
            for (int i : a) {
                JPushInterface.clearNotificationById(this.f7270c, i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042 A[Catch: all -> 0x007a, TRY_ENTER, TryCatch #2 {, blocks: (B:3:0x0001, B:14:0x0042, B:15:0x0045, B:19:0x0064, B:20:0x0071, B:6:0x0014, B:8:0x0025, B:10:0x002b, B:11:0x003a, B:17:0x004c), top: B:27:0x0001 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m17669c(android.content.Context r12) {
        /*
            r11 = this;
            monitor-enter(r11)
            java.lang.String r0 = "JPushLocalNotificationCenter"
            java.lang.String r1 = "init LocalNotification"
            cn.jpush.android.helper.Logger.m18398d(r0, r1)     // Catch: all -> 0x007a
            cn.jpush.android.w.b r12 = cn.jpush.android.p164w.C1514b.m17660a(r12)     // Catch: all -> 0x007a
            r0 = 0
            boolean r1 = r12.m17641a(r0)     // Catch: all -> 0x007a
            if (r1 == 0) goto L_0x0071
            r1 = 0
            long r2 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0049, Exception -> 0x004b
            r4 = 300000(0x493e0, double:1.482197E-318)
            android.database.Cursor r1 = r12.m17661a(r2, r4)     // Catch: all -> 0x0049, Exception -> 0x004b
            boolean r4 = r1.moveToFirst()     // Catch: all -> 0x0049, Exception -> 0x004b
            if (r4 == 0) goto L_0x0040
        L_0x0025:
            cn.jpush.android.w.c r4 = cn.jpush.android.p164w.C1514b.m17659a(r1)     // Catch: all -> 0x0049, Exception -> 0x004b
            if (r4 == 0) goto L_0x003a
            long r6 = r4.m17657a()     // Catch: all -> 0x0049, Exception -> 0x004b
            long r4 = r4.m17645f()     // Catch: all -> 0x0049, Exception -> 0x004b
            long r8 = r4 - r2
            r10 = 0
            r5 = r11
            r5.m17677a(r6, r8, r10)     // Catch: all -> 0x0049, Exception -> 0x004b
        L_0x003a:
            boolean r4 = r1.moveToNext()     // Catch: all -> 0x0049, Exception -> 0x004b
            if (r4 != 0) goto L_0x0025
        L_0x0040:
            if (r1 == 0) goto L_0x0045
            r1.close()     // Catch: all -> 0x007a
        L_0x0045:
            r12.m17640b(r0)     // Catch: all -> 0x007a
            goto L_0x0078
        L_0x0049:
            r2 = move-exception
            goto L_0x0068
        L_0x004b:
            r2 = move-exception
            java.lang.String r3 = "JPushLocalNotificationCenter"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0049
            r4.<init>()     // Catch: all -> 0x0049
            java.lang.String r5 = "init LocalNotification cast expt:"
            r4.append(r5)     // Catch: all -> 0x0049
            r4.append(r2)     // Catch: all -> 0x0049
            java.lang.String r2 = r4.toString()     // Catch: all -> 0x0049
            cn.jpush.android.helper.Logger.m18396e(r3, r2)     // Catch: all -> 0x0049
            if (r1 == 0) goto L_0x0045
            r1.close()     // Catch: all -> 0x007a
            goto L_0x0045
        L_0x0068:
            if (r1 == 0) goto L_0x006d
            r1.close()     // Catch: all -> 0x007a
        L_0x006d:
            r12.m17640b(r0)     // Catch: all -> 0x007a
            throw r2     // Catch: all -> 0x007a
        L_0x0071:
            java.lang.String r12 = "JPushLocalNotificationCenter"
            java.lang.String r0 = "init LocalNotification cast expt: db open failed"
            cn.jpush.android.helper.Logger.m18396e(r12, r0)     // Catch: all -> 0x007a
        L_0x0078:
            monitor-exit(r11)
            return
        L_0x007a:
            r12 = move-exception
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p164w.C1511a.m17669c(android.content.Context):void");
    }

    /* renamed from: d */
    public void m17668d(final Context context) {
        Logger.m18398d("JPushLocalNotificationCenter", "LocalNotification onHeartBeat");
        JCoreHelper.futureExecutor(context, "JPushLocalNotificationCenter", new AbstractRunnableC1327e("JPushLocationNotificationCenter#onHeartBeat") { // from class: cn.jpush.android.w.a.1
            @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
            /* renamed from: a */
            public void mo17533a() {
                C1511a.this.m17667e(context);
                C1511a.this.m17669c(context);
                C1388a.m18302c(context);
            }
        });
    }
}
