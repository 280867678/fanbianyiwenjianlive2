package com.tencent.bugly.crashreport.crash;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.bugly.crashreport.biz.C12209b;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.info.C12214b;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.proguard.C12289u;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;

/* loaded from: classes5.dex */
public class BuglyBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: d */
    private static BuglyBroadcastReceiver f41499d;

    /* renamed from: b */
    private Context f41501b;

    /* renamed from: c */
    private String f41502c;

    /* renamed from: e */
    private boolean f41503e = true;

    /* renamed from: a */
    private IntentFilter f41500a = new IntentFilter();

    public static synchronized BuglyBroadcastReceiver getInstance() {
        BuglyBroadcastReceiver buglyBroadcastReceiver;
        synchronized (BuglyBroadcastReceiver.class) {
            if (f41499d == null) {
                f41499d = new BuglyBroadcastReceiver();
            }
            buglyBroadcastReceiver = f41499d;
        }
        return buglyBroadcastReceiver;
    }

    public synchronized void addFilter(String str) {
        if (!this.f41500a.hasAction(str)) {
            this.f41500a.addAction(str);
        }
        C12296x.m30571c("add action %s", str);
    }

    public synchronized void register(Context context) {
        this.f41501b = context;
        C12300z.m30534a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.BuglyBroadcastReceiver.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C12296x.m30577a(BuglyBroadcastReceiver.f41499d.getClass(), "Register broadcast receiver of Bugly.", new Object[0]);
                    synchronized (this) {
                        BuglyBroadcastReceiver.this.f41501b.registerReceiver(BuglyBroadcastReceiver.f41499d, BuglyBroadcastReceiver.this.f41500a);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    public synchronized void unregister(Context context) {
        try {
            C12296x.m30577a(getClass(), "Unregister broadcast receiver of Bugly.", new Object[0]);
            context.unregisterReceiver(this);
            this.f41501b = context;
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            m30903a(context, intent);
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private synchronized boolean m30903a(Context context, Intent intent) {
        if (!(context == null || intent == null)) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                if (this.f41503e) {
                    this.f41503e = false;
                    return true;
                }
                String c = C12214b.m30948c(this.f41501b);
                C12296x.m30571c("is Connect BC " + c, new Object[0]);
                C12296x.m30576a("network %s changed to %s", this.f41502c, c);
                if (c == null) {
                    this.f41502c = null;
                    return true;
                }
                String str = this.f41502c;
                this.f41502c = c;
                long currentTimeMillis = System.currentTimeMillis();
                C12216a a = C12216a.m30917a();
                C12289u a2 = C12289u.m30621a();
                C12213a a3 = C12213a.m30993a(context);
                if (!(a == null || a2 == null || a3 == null)) {
                    if (!c.equals(str)) {
                        if (currentTimeMillis - a2.m30620a(C12231c.f41602a) > 30000) {
                            C12296x.m30576a("try to upload crash on network changed.", new Object[0]);
                            C12231c a4 = C12231c.m30856a();
                            if (a4 != null) {
                                a4.m30853a(0L);
                            }
                        }
                        if (currentTimeMillis - a2.m30620a(1001) > 30000) {
                            C12296x.m30576a("try to upload userinfo on network changed.", new Object[0]);
                            C12209b.f41361a.m31052b();
                        }
                    }
                    return true;
                }
                C12296x.m30570d("not inited BC not work", new Object[0]);
                return true;
            }
        }
        return false;
    }
}
