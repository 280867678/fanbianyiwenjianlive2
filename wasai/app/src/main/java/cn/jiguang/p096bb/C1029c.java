package cn.jiguang.p096bb;

import android.content.Context;
import cn.jiguang.p097bc.C1037c;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.jiguang.bb.c */
/* loaded from: classes.dex */
public class C1029c {

    /* renamed from: a */
    private static boolean f5574a = false;

    /* renamed from: b */
    private static boolean f5575b = false;

    /* renamed from: c */
    private static boolean f5576c = false;

    /* renamed from: d */
    private static boolean f5577d = false;

    /* renamed from: e */
    private static boolean f5578e = false;

    /* renamed from: f */
    private static boolean f5579f = false;

    /* renamed from: g */
    private static boolean f5580g = false;

    /* renamed from: h */
    private static boolean f5581h = false;

    /* renamed from: i */
    private static boolean f5582i = false;

    /* renamed from: j */
    private static volatile C1029c f5583j;

    /* renamed from: k */
    private static final Object f5584k = new Object();

    /* renamed from: l */
    private static AtomicInteger f5585l = new AtomicInteger(0);

    private C1029c() {
        f5574a = m20388d();
        f5575b = m20387e();
        f5576c = m20386f();
        f5577d = m20385g();
        f5578e = m20384h();
        f5579f = m20382j();
        f5580g = m20383i();
        f5581h = m20381k();
        f5582i = m20380l();
    }

    /* renamed from: a */
    public static C1029c m20392a() {
        if (f5583j == null) {
            f5583j = new C1029c();
        }
        return f5583j;
    }

    /* renamed from: d */
    private static boolean m20388d() {
        int i;
        ClassNotFoundException e;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i = 0;
        }
        if ((f5585l.intValue() & 1) != 0) {
            C1037c.m20344c("JClientsHelper", "p jpush init");
            return f5574a;
        }
        i = f5585l.addAndGet(1);
        try {
            Class.forName("cn.jpush.android.api.JPushInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            e = e3;
            C1037c.m20348a("JClientsHelper", "isPluginJpushSDK:" + e.getMessage());
            C1037c.m20348a("JClientsHelper", "isPluginJpushSDK:" + z + ", mPluginInitState: " + i);
            return z;
        }
        C1037c.m20348a("JClientsHelper", "isPluginJpushSDK:" + z + ", mPluginInitState: " + i);
        return z;
    }

    /* renamed from: e */
    private static boolean m20387e() {
        int i;
        ClassNotFoundException e;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i = 0;
        }
        if ((f5585l.intValue() & 2) != 0) {
            C1037c.m20344c("JClientsHelper", "p jmessage init");
            return f5575b;
        }
        i = f5585l.addAndGet(2);
        try {
            Class.forName("cn.jpush.im.android.api.JMessageClient");
            z = true;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i = i;
            C1037c.m20348a("JClientsHelper", "isPluginJMessageSDK:" + e.getMessage());
            C1037c.m20348a("JClientsHelper", "isPluginJMessageSDK:" + z + ", pluginState: " + i);
            return z;
        }
        C1037c.m20348a("JClientsHelper", "isPluginJMessageSDK:" + z + ", pluginState: " + i);
        return z;
    }

    /* renamed from: f */
    private static boolean m20386f() {
        int i;
        ClassNotFoundException e;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i = 0;
        }
        if ((f5585l.intValue() & 4) != 0) {
            C1037c.m20344c("JClientsHelper", "p janalytics init");
            return f5576c;
        }
        i = f5585l.addAndGet(4);
        try {
            Class.forName("cn.jiguang.analytics.android.api.JAnalyticsInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i = i;
            C1037c.m20348a("JClientsHelper", "isPluginJanalyticsSDK:" + e.getMessage());
            C1037c.m20348a("JClientsHelper", "isPluginJanalyticsSDK:" + z + ", pluginState: " + i);
            return z;
        }
        C1037c.m20348a("JClientsHelper", "isPluginJanalyticsSDK:" + z + ", pluginState: " + i);
        return z;
    }

    /* renamed from: g */
    private static boolean m20385g() {
        int i;
        ClassNotFoundException e;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i = 0;
        }
        if ((f5585l.intValue() & 8) != 0) {
            C1037c.m20344c("JClientsHelper", "p jshare init");
            return f5577d;
        }
        i = f5585l.addAndGet(8);
        try {
            Class.forName("cn.jiguang.share.android.api.JShareInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i = i;
            C1037c.m20348a("JClientsHelper", "isPluginJshareSDK:" + e.getMessage());
            C1037c.m20348a("JClientsHelper", "isPluginJshareSDK:" + z + ", pluginState: " + i);
            return z;
        }
        C1037c.m20348a("JClientsHelper", "isPluginJshareSDK:" + z + ", pluginState: " + i);
        return z;
    }

    /* renamed from: h */
    private static boolean m20384h() {
        int i;
        ClassNotFoundException e;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i = 0;
        }
        if ((f5585l.intValue() & 16) != 0) {
            C1037c.m20344c("JClientsHelper", "p jssp init");
            return f5578e;
        }
        i = f5585l.addAndGet(16);
        try {
            Class.forName("cn.jiguang.adsdk.api.JSSPInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i = i;
            C1037c.m20348a("JClientsHelper", "isPluginJSspSDK:" + e.getMessage());
            C1037c.m20348a("JClientsHelper", "isPluginJSspSDK:" + z + ", pluginState: " + i);
            return z;
        }
        C1037c.m20348a("JClientsHelper", "isPluginJSspSDK:" + z + ", pluginState: " + i);
        return z;
    }

    /* renamed from: i */
    private static boolean m20383i() {
        int i;
        ClassNotFoundException e;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i = 0;
        }
        if ((f5585l.intValue() & 32) != 0) {
            C1037c.m20344c("JClientsHelper", "p jcommon init");
            return f5580g;
        }
        i = f5585l.addAndGet(32);
        try {
            Class.forName("cn.jiguang.i.b");
            z = true;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i = i;
            C1037c.m20348a("JClientsHelper", "isPluginJCommonSDK:" + e.getMessage());
            C1037c.m20348a("JClientsHelper", "isPluginJCommonSDK:" + z + ", pluginState: " + i);
            return z;
        }
        C1037c.m20348a("JClientsHelper", "isPluginJCommonSDK:" + z + ", pluginState: " + i);
        return z;
    }

    /* renamed from: j */
    private static boolean m20382j() {
        int i;
        ClassNotFoundException e;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i = 0;
        }
        if ((f5585l.intValue() & 64) != 0) {
            C1037c.m20344c("JClientsHelper", "p jverification init");
            return f5579f;
        }
        i = f5585l.addAndGet(64);
        try {
            Class.forName("cn.jiguang.verifysdk.api.JVerificationInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i = i;
            C1037c.m20348a("JClientsHelper", "isPluginJVerificationSDK:" + e.getMessage());
            C1037c.m20348a("JClientsHelper", "isPluginJVerificationSDK:" + z + ", pluginState: " + i);
            return z;
        }
        C1037c.m20348a("JClientsHelper", "isPluginJVerificationSDK:" + z + ", pluginState: " + i);
        return z;
    }

    /* renamed from: k */
    private static boolean m20381k() {
        int i;
        ClassNotFoundException e;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i = 0;
        }
        if ((f5585l.intValue() & 128) != 0) {
            C1037c.m20344c("JClientsHelper", "p jmlink init");
            return f5581h;
        }
        i = f5585l.addAndGet(128);
        try {
            Class.forName("cn.jiguang.jmlinksdk.core.JMlinkInterfaceImpl");
            z = true;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i = i;
            C1037c.m20348a("JClientsHelper", "isPluginJMLinkSDK:" + e.getMessage());
            C1037c.m20348a("JClientsHelper", "isPluginJMLinkSDK:" + z + ", pluginState: " + i);
            return z;
        }
        C1037c.m20348a("JClientsHelper", "isPluginJMLinkSDK:" + z + ", pluginState: " + i);
        return z;
    }

    /* renamed from: l */
    private static boolean m20380l() {
        int i;
        ClassNotFoundException e;
        boolean z = false;
        try {
        } catch (ClassNotFoundException e2) {
            e = e2;
            i = 0;
        }
        if ((f5585l.intValue() & 256) != 0) {
            C1037c.m20344c("JClientsHelper", "p junion init");
            return f5582i;
        }
        i = f5585l.addAndGet(256);
        try {
            Class.forName("cn.jiguang.junion.JUnionInterface");
            z = true;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i = i;
            C1037c.m20348a("JClientsHelper", "isPluginJUnionSDK:" + e.getMessage());
            C1037c.m20348a("JClientsHelper", "isPluginJUnionSDK:" + z + ", pluginState: " + i);
            return z;
        }
        C1037c.m20348a("JClientsHelper", "isPluginJUnionSDK:" + z + ", pluginState: " + i);
        return z;
    }

    /* renamed from: a */
    public boolean m20391a(Context context) {
        return f5575b || f5574a;
    }

    /* renamed from: b */
    public boolean m20390b() {
        return f5575b;
    }

    /* renamed from: c */
    public boolean m20389c() {
        return f5574a;
    }
}
