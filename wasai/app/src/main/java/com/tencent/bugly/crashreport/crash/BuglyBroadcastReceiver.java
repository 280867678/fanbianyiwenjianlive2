package com.tencent.bugly.crashreport.crash;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.bugly.crashreport.biz.C3884b;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.info.C3889b;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import com.tencent.bugly.proguard.C3965u;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3975z;
import com.tencent.imsdk.BaseConstants;

/* compiled from: BUGLY */
/* loaded from: classes.dex */
public class BuglyBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: d */
    private static BuglyBroadcastReceiver f18159d;

    /* renamed from: b */
    private Context f18161b;

    /* renamed from: c */
    private String f18162c;

    /* renamed from: e */
    private boolean f18163e = true;

    /* renamed from: a */
    private IntentFilter f18160a = new IntentFilter();

    public static synchronized BuglyBroadcastReceiver getInstance() {
        BuglyBroadcastReceiver buglyBroadcastReceiver;
        synchronized (BuglyBroadcastReceiver.class) {
            if (f18159d == null) {
                f18159d = new BuglyBroadcastReceiver();
            }
            buglyBroadcastReceiver = f18159d;
        }
        return buglyBroadcastReceiver;
    }

    public synchronized void addFilter(String str) {
        if (!this.f18160a.hasAction(str)) {
            this.f18160a.addAction(str);
        }
        C3971x.m5866c("add action %s", str);
    }

    public synchronized void register(Context context) {
        this.f18161b = context;
        C3975z.m5830a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.BuglyBroadcastReceiver.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C3971x.m5872a(BuglyBroadcastReceiver.f18159d.getClass(), "Register broadcast receiver of Bugly.", new Object[0]);
                    synchronized (this) {
                        BuglyBroadcastReceiver.this.f18161b.registerReceiver(BuglyBroadcastReceiver.f18159d, BuglyBroadcastReceiver.this.f18160a, "com.tencent.bugly.BuglyBroadcastReceiver.permission", null);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    public synchronized void unregister(Context context) {
        try {
            C3971x.m5872a(getClass(), "Unregister broadcast receiver of Bugly.", new Object[0]);
            context.unregisterReceiver(this);
            this.f18161b = context;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            m6182a(context, intent);
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private synchronized boolean m6182a(Context context, Intent intent) {
        if (!(context == null || intent == null)) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                if (this.f18163e) {
                    this.f18163e = false;
                    return true;
                }
                String b = C3889b.m6218b(this.f18161b);
                C3971x.m5866c("is Connect BC " + b, new Object[0]);
                C3971x.m5871a("network %s changed to %s", this.f18162c, b);
                if (b == null) {
                    this.f18162c = null;
                    return true;
                }
                String str = this.f18162c;
                this.f18162c = b;
                long currentTimeMillis = System.currentTimeMillis();
                C3891a a = C3891a.m6196a();
                C3965u a2 = C3965u.m5898a();
                C3888a a3 = C3888a.m6262a(context);
                if (!(a == null || a2 == null || a3 == null)) {
                    if (!b.equals(str) && currentTimeMillis - a2.m5897a(C3910c.f18267a) > BaseConstants.DEFAULT_MSG_TIMEOUT) {
                        C3971x.m5871a("try to upload crash on network changed.", new Object[0]);
                        C3910c a4 = C3910c.m6130a();
                        if (a4 != null) {
                            a4.m6127a(0L);
                        }
                        C3971x.m5871a("try to upload userinfo on network changed.", new Object[0]);
                        C3884b.f18039a.m6302b();
                    }
                    return true;
                }
                C3971x.m5865d("not inited BC not work", new Object[0]);
                return true;
            }
        }
        return false;
    }
}
