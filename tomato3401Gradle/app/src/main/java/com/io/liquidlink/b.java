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
import java.util.Set;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static volatile b f514a;

    /* renamed from: b  reason: collision with root package name */
    private n f515b;
    private a c;

    private b(Context context) {
        a aVar = new a();
        com.io.liquidlink.b.b bVar = new com.io.liquidlink.b.b();
        c cVar = new c(new d().a(context, "FM_config", null));
        HandlerThread handlerThread = new HandlerThread("CoreHandler-Thread");
        handlerThread.start();
        this.f515b = new com.io.liquidlink.e.a(context, handlerThread.getLooper(), aVar, cVar, bVar);
        this.c = new a(context, aVar, cVar, bVar);
    }

    public static b a(Context context) {
        if (f514a == null) {
            synchronized (b.class) {
                if (f514a == null) {
                    f514a = new b(context);
                }
            }
        }
        return f514a;
    }

    private void a(Uri uri, AppWakeUpListener appWakeUpListener) {
        if (c.f643a) {
            c.b("decodeWakeUp", new Object[0]);
        }
        this.f515b.a(uri, appWakeUpListener);
    }

    public void a(long j, AppInstallListener appInstallListener) {
        this.f515b.a(j, appInstallListener);
    }

    public void a(AppWakeUpListener appWakeUpListener) {
        a((Uri) null, appWakeUpListener);
    }

    public void a(String str) {
        this.f515b.b(str);
        this.c.a(str);
        this.f515b.e();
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
            String string = extras.getString(com.pm.liquidlink.c.a.f640a);
            if (com.pm.liquidlink.c.a.f641b.equalsIgnoreCase(string) || com.pm.liquidlink.c.a.c.equalsIgnoreCase(string)) {
                return true;
            }
        }
        String action = intent.getAction();
        Set<String> categories = intent.getCategories();
        return action == null || categories == null || !action.equals("android.intent.action.MAIN") || !categories.contains("android.intent.category.LAUNCHER");
    }
}
