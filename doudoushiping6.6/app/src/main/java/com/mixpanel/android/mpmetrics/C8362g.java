package com.mixpanel.android.mpmetrics;

import android.os.Process;
import com.mixpanel.android.mpmetrics.C8369j;
import java.lang.Thread;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.mixpanel.android.mpmetrics.g */
/* loaded from: classes3.dex */
public class C8362g implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private static final String f26973a = "MixpanelAPI.Exception";

    /* renamed from: b */
    private static final int f26974b = 400;

    /* renamed from: c */
    private static C8362g f26975c;

    /* renamed from: d */
    private final Thread.UncaughtExceptionHandler f26976d = Thread.getDefaultUncaughtExceptionHandler();

    public C8362g() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* renamed from: a */
    public static void m42808a() {
        if (f26975c == null) {
            synchronized (C8362g.class) {
                if (f26975c == null) {
                    f26975c = new C8362g();
                }
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, final Throwable th) {
        C8369j.m42744a(new C8369j.AbstractC8378c() { // from class: com.mixpanel.android.mpmetrics.g.1
            @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8378c
            /* renamed from: a */
            public void mo42597a(C8369j jVar) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C8352b.f26942i, th.toString());
                    jVar.m42721a(C8352b.f26941h, jSONObject, true);
                } catch (JSONException unused) {
                }
            }
        });
        C8369j.m42744a(new C8369j.AbstractC8378c() { // from class: com.mixpanel.android.mpmetrics.g.2
            @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8378c
            /* renamed from: a */
            public void mo42597a(C8369j jVar) {
                jVar.m42665v();
            }
        });
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f26976d;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            m42807b();
        }
    }

    /* renamed from: b */
    private void m42807b() {
        try {
            Thread.sleep(400L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Process.killProcess(Process.myPid());
        System.exit(10);
    }
}
