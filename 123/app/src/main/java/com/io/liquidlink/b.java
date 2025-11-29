package com.io.liquidlink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.HandlerThread;
import com.io.liquidlink.d.a;
import com.io.liquidlink.e.n;
import com.pm.liquidlink.c.c;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.listener.AppWakeUpListener;
import com.pm.liquidlink.listener.GetUpdateApkListener;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class b {
    private static volatile b a;
    private n b;
    private a c;

    private b(Context context) {
        a aVar = new a();
        com.io.liquidlink.b.b bVar = new com.io.liquidlink.b.b();
        c cVar = new c(new d().a(context, "FM_config", null));
        HandlerThread handlerThread = new HandlerThread("CoreHandler-Thread");
        handlerThread.start();
        this.b = new com.io.liquidlink.e.a(context, handlerThread.getLooper(), aVar, cVar, bVar);
        this.c = new a(context, aVar, cVar, bVar);
    }

    public static b a(Context context) {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b(context);
                }
            }
        }
        return a;
    }

    private void a(Uri uri, AppWakeUpListener appWakeUpListener) {
        if (c.a) {
            c.b("decodeWakeUp", new Object[0]);
        }
        this.b.a(uri, appWakeUpListener);
    }

    public void a() {
        if (c.a) {
            c.b("reportRegister", new Object[0]);
        }
        this.b.f();
    }

    public void a(long j, AppInstallListener appInstallListener) {
        this.b.a(j, appInstallListener);
    }

    public void a(Intent intent, AppWakeUpListener appWakeUpListener) {
        a(intent.getData(), appWakeUpListener);
    }

    public void a(AppWakeUpListener appWakeUpListener) {
        a((Uri) null, appWakeUpListener);
    }

    public void a(GetUpdateApkListener getUpdateApkListener) {
        this.b.a(getUpdateApkListener);
    }

    public void a(String str) {
        this.b.b(str);
        this.c.a(str);
        this.b.e();
    }

    public void a(String str, long j) {
        if (c.a) {
            c.b("reportEffectPoint", new Object[0]);
        }
        this.c.a(str, j);
    }

    public void a(String str, String str2) {
        this.b.b(str);
        this.c.a(str);
        this.b.c(str2);
        this.b.e();
    }

    public boolean a(Intent intent) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null || data.getHost() == null) {
            return false;
        }
        return Pattern.compile("^(.+\\.)?(liquidlink\\.cn|liquidlink\\.net)$", 2).matcher(data.getHost()).find();
    }

    public boolean b(Intent intent) {
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if (extras.getBoolean("liquidlink_intent", false)) {
                return false;
            }
            String string = extras.getString(com.pm.liquidlink.c.a.a);
            if (com.pm.liquidlink.c.a.b.equalsIgnoreCase(string) || com.pm.liquidlink.c.a.c.equalsIgnoreCase(string)) {
                return true;
            }
        }
        String action = intent.getAction();
        Set<String> categories = intent.getCategories();
        return action == null || categories == null || !action.equals("android.intent.action.MAIN") || !categories.contains("android.intent.category.LAUNCHER");
    }
}
