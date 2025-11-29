package com.p037io.liquidlink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.HandlerThread;
import com.p037io.liquidlink.p039b.C3045b;
import com.p037io.liquidlink.p041d.C3052a;
import com.p037io.liquidlink.p042e.AbstractHandlerC3069n;
import com.p037io.liquidlink.p042e.HandlerC3056a;
import com.p054pm.liquidlink.listener.AppInstallListener;
import com.p054pm.liquidlink.listener.AppWakeUpListener;
import com.p054pm.liquidlink.listener.GetUpdateApkListener;
import com.p054pm.liquidlink.p057c.C3588a;
import com.p054pm.liquidlink.p057c.C3590c;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: com.io.liquidlink.b */
/* loaded from: classes6.dex */
public class C3043b {

    /* renamed from: a */
    private static volatile C3043b f1251a;

    /* renamed from: b */
    private AbstractHandlerC3069n f1252b;

    /* renamed from: c */
    private C3052a f1253c;

    private C3043b(Context context) {
        C3039a aVar = new C3039a();
        C3045b bVar = new C3045b();
        C3046c cVar = new C3046c(new C3051d().m1576a(context, "FM_config", null));
        HandlerThread handlerThread = new HandlerThread("CoreHandler-Thread");
        handlerThread.start();
        this.f1252b = new HandlerC3056a(context, handlerThread.getLooper(), aVar, cVar, bVar);
        this.f1253c = new C3052a(context, aVar, cVar, bVar);
    }

    /* renamed from: a */
    public static C3043b m1627a(Context context) {
        if (f1251a == null) {
            synchronized (C3043b.class) {
                if (f1251a == null) {
                    f1251a = new C3043b(context);
                }
            }
        }
        return f1251a;
    }

    /* renamed from: a */
    private void m1624a(Uri uri, AppWakeUpListener appWakeUpListener) {
        if (C3590c.f1496a) {
            C3590c.m1390b("decodeWakeUp", new Object[0]);
        }
        this.f1252b.m1544a(uri, appWakeUpListener);
    }

    /* renamed from: a */
    public void m1629a() {
        if (C3590c.f1496a) {
            C3590c.m1390b("reportRegister", new Object[0]);
        }
        this.f1252b.m1537f();
    }

    /* renamed from: a */
    public void m1628a(long j, AppInstallListener appInstallListener) {
        this.f1252b.m1546a(j, appInstallListener);
    }

    /* renamed from: a */
    public void m1625a(Intent intent, AppWakeUpListener appWakeUpListener) {
        m1624a(intent.getData(), appWakeUpListener);
    }

    /* renamed from: a */
    public void m1623a(AppWakeUpListener appWakeUpListener) {
        m1624a((Uri) null, appWakeUpListener);
    }

    /* renamed from: a */
    public void m1622a(GetUpdateApkListener getUpdateApkListener) {
        this.f1252b.m1543a(getUpdateApkListener);
    }

    /* renamed from: a */
    public void m1621a(String str) {
        this.f1252b.m1541b(str);
        this.f1253c.m1572a(str);
        this.f1252b.m1538e();
    }

    /* renamed from: a */
    public void m1620a(String str, long j) {
        if (C3590c.f1496a) {
            C3590c.m1390b("reportEffectPoint", new Object[0]);
        }
        this.f1253c.m1571a(str, j);
    }

    /* renamed from: a */
    public void m1619a(String str, String str2) {
        this.f1252b.m1541b(str);
        this.f1253c.m1572a(str);
        this.f1252b.m1540c(str2);
        this.f1252b.m1538e();
    }

    /* renamed from: a */
    public boolean m1626a(Intent intent) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null || data.getHost() == null) {
            return false;
        }
        return Pattern.compile("^(.+\\.)?(liquidlink\\.cn|liquidlink\\.net)$", 2).matcher(data.getHost()).find();
    }

    /* renamed from: b */
    public boolean m1618b(Intent intent) {
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if (extras.getBoolean("liquidlink_intent", false)) {
                return false;
            }
            String string = extras.getString(C3588a.f1490a);
            if (C3588a.f1491b.equalsIgnoreCase(string) || C3588a.f1492c.equalsIgnoreCase(string)) {
                return true;
            }
        }
        String action = intent.getAction();
        Set<String> categories = intent.getCategories();
        return action == null || categories == null || !action.equals("android.intent.action.MAIN") || !categories.contains("android.intent.category.LAUNCHER");
    }
}
