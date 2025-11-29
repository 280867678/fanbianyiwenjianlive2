package com.p037io.liquidlink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.HandlerThread;
import com.p037io.liquidlink.p039b.C3043b;
import com.p037io.liquidlink.p041d.C3050a;
import com.p037io.liquidlink.p042e.AbstractHandlerC3067n;
import com.p037io.liquidlink.p042e.HandlerC3054a;
import com.p054pm.liquidlink.listener.AppInstallListener;
import com.p054pm.liquidlink.listener.AppWakeUpListener;
import com.p054pm.liquidlink.listener.GetUpdateApkListener;
import com.p054pm.liquidlink.p057c.C3576a;
import com.p054pm.liquidlink.p057c.C3578c;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: com.io.liquidlink.b */
/* loaded from: classes7.dex */
public class C3041b {

    /* renamed from: a */
    private static volatile C3041b f1251a;

    /* renamed from: b */
    private AbstractHandlerC3067n f1252b;

    /* renamed from: c */
    private C3050a f1253c;

    private C3041b(Context context) {
        C3037a aVar = new C3037a();
        C3043b bVar = new C3043b();
        C3044c cVar = new C3044c(new C3049d().m1449a(context, "FM_config", null));
        HandlerThread handlerThread = new HandlerThread("CoreHandler-Thread");
        handlerThread.start();
        this.f1252b = new HandlerC3054a(context, handlerThread.getLooper(), aVar, cVar, bVar);
        this.f1253c = new C3050a(context, aVar, cVar, bVar);
    }

    /* renamed from: a */
    public static C3041b m1500a(Context context) {
        if (f1251a == null) {
            synchronized (C3041b.class) {
                if (f1251a == null) {
                    f1251a = new C3041b(context);
                }
            }
        }
        return f1251a;
    }

    /* renamed from: a */
    private void m1497a(Uri uri, AppWakeUpListener appWakeUpListener) {
        if (C3578c.f1495a) {
            C3578c.m1263b("decodeWakeUp", new Object[0]);
        }
        this.f1252b.m1417a(uri, appWakeUpListener);
    }

    /* renamed from: a */
    public void m1502a() {
        if (C3578c.f1495a) {
            C3578c.m1263b("reportRegister", new Object[0]);
        }
        this.f1252b.m1410f();
    }

    /* renamed from: a */
    public void m1501a(long j, AppInstallListener appInstallListener) {
        this.f1252b.m1419a(j, appInstallListener);
    }

    /* renamed from: a */
    public void m1498a(Intent intent, AppWakeUpListener appWakeUpListener) {
        m1497a(intent.getData(), appWakeUpListener);
    }

    /* renamed from: a */
    public void m1496a(AppWakeUpListener appWakeUpListener) {
        m1497a((Uri) null, appWakeUpListener);
    }

    /* renamed from: a */
    public void m1495a(GetUpdateApkListener getUpdateApkListener) {
        this.f1252b.m1416a(getUpdateApkListener);
    }

    /* renamed from: a */
    public void m1494a(String str) {
        this.f1252b.m1414b(str);
        this.f1253c.m1445a(str);
        this.f1252b.m1411e();
    }

    /* renamed from: a */
    public void m1493a(String str, long j) {
        if (C3578c.f1495a) {
            C3578c.m1263b("reportEffectPoint", new Object[0]);
        }
        this.f1253c.m1444a(str, j);
    }

    /* renamed from: a */
    public void m1492a(String str, String str2) {
        this.f1252b.m1414b(str);
        this.f1253c.m1445a(str);
        this.f1252b.m1413c(str2);
        this.f1252b.m1411e();
    }

    /* renamed from: a */
    public boolean m1499a(Intent intent) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null || data.getHost() == null) {
            return false;
        }
        return Pattern.compile("^(.+\\.)?(liquidlink\\.cn|liquidlink\\.net)$", 2).matcher(data.getHost()).find();
    }

    /* renamed from: b */
    public boolean m1491b(Intent intent) {
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if (extras.getBoolean("liquidlink_intent", false)) {
                return false;
            }
            String string = extras.getString(C3576a.f1489a);
            if (C3576a.f1490b.equalsIgnoreCase(string) || C3576a.f1491c.equalsIgnoreCase(string)) {
                return true;
            }
        }
        String action = intent.getAction();
        Set<String> categories = intent.getCategories();
        return action == null || categories == null || !action.equals("android.intent.action.MAIN") || !categories.contains("android.intent.category.LAUNCHER");
    }
}
