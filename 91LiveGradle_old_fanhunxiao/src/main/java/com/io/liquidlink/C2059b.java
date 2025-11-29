package com.io.liquidlink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.HandlerThread;
import com.io.liquidlink.p067b.C2061b;
import com.io.liquidlink.p069d.C2068a;
import com.io.liquidlink.p070e.AbstractHandlerC2085n;
import com.io.liquidlink.p070e.HandlerC2072a;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.listener.AppWakeUpListener;
import com.pm.liquidlink.p089c.C2716a;
import com.pm.liquidlink.p089c.C2718c;
import java.util.Set;

/* renamed from: com.io.liquidlink.b */
public class C2059b {

    /* renamed from: a */
    private static volatile C2059b f1429a;

    /* renamed from: b */
    private AbstractHandlerC2085n f1430b;

    /* renamed from: c */
    private C2068a f1431c;

    private C2059b(Context context) {
        C2055a aVar = new C2055a();
        C2061b bVar = new C2061b();
        C2062c cVar = new C2062c(new C2067d().mo33402a(context, "FM_config", null));
        HandlerThread handlerThread = new HandlerThread("CoreHandler-Thread");
        handlerThread.start();
        this.f1430b = new HandlerC2072a(context, handlerThread.getLooper(), aVar, cVar, bVar);
        this.f1431c = new C2068a(context, aVar, cVar, bVar);
    }

    /* renamed from: a */
    public static C2059b m1742a(Context context) {
        if (f1429a == null) {
            synchronized (C2059b.class) {
                if (f1429a == null) {
                    f1429a = new C2059b(context);
                }
            }
        }
        return f1429a;
    }

    /* renamed from: a */
    private void m1743a(Uri uri, AppWakeUpListener appWakeUpListener) {
        if (C2718c.f1804a) {
            C2718c.m2092b("decodeWakeUp", new Object[0]);
        }
        this.f1430b.mo33435a(uri, appWakeUpListener);
    }

    /* renamed from: a */
    public void mo33361a(long j, AppInstallListener appInstallListener) {
        this.f1430b.mo33433a(j, appInstallListener);
    }

    /* renamed from: a */
    public void mo33362a(AppWakeUpListener appWakeUpListener) {
        m1743a((Uri) null, appWakeUpListener);
    }

    /* renamed from: a */
    public void mo33363a(String str) {
        this.f1430b.mo33437b(str);
        this.f1431c.mo33404a(str);
        this.f1430b.mo33439e();
    }

    /* renamed from: b */
    public boolean mo33364b(Intent intent) {
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if (extras.getBoolean("liquidlink_intent", false)) {
                return false;
            }
            String string = extras.getString(C2716a.f1799a);
            if (C2716a.f1800b.equalsIgnoreCase(string) || C2716a.f1801c.equalsIgnoreCase(string)) {
                return true;
            }
        }
        String action = intent.getAction();
        Set<String> categories = intent.getCategories();
        return action == null || categories == null || !action.equals("android.intent.action.MAIN") || !categories.contains("android.intent.category.LAUNCHER");
    }
}
