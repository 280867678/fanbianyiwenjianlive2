package com.mixpanel.android.mpmetrics;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.mixpanel.android.util.C8435f;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.mixpanel.android.mpmetrics.e */
/* loaded from: classes3.dex */
public class C8358e {

    /* renamed from: e */
    private static final String f26953e = "MixpanelAPI.CnctInts";

    /* renamed from: f */
    private static final int f26954f = 3;

    /* renamed from: a */
    private final C8369j f26955a;

    /* renamed from: b */
    private Context f26956b;

    /* renamed from: c */
    private String f26957c;

    /* renamed from: d */
    private int f26958d;

    public C8358e(C8369j jVar, Context context) {
        this.f26955a = jVar;
        this.f26956b = context;
    }

    /* renamed from: a */
    public void m42827a() {
        this.f26957c = null;
        this.f26958d = 0;
    }

    /* renamed from: a */
    public void m42825a(Set<String> set) {
        if (set.contains("urbanairship")) {
            m42824b();
        }
        if (set.contains("braze")) {
            m42823c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m42824b() {
        try {
            Object invoke = Class.forName("com.urbanairship.UAirship").getMethod("shared", new Class[0]).invoke(null, new Object[0]);
            Object invoke2 = invoke.getClass().getMethod("getPushManager", new Class[0]).invoke(invoke, new Object[0]);
            String str = (String) invoke2.getClass().getMethod("getChannelId", new Class[0]).invoke(invoke2, new Object[0]);
            if (str == null || str.isEmpty()) {
                this.f26958d++;
                if (this.f26958d <= 3) {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mixpanel.android.mpmetrics.e.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C8358e.this.m42824b();
                        }
                    }, C6676a.f21793f);
                }
            } else {
                this.f26958d = 0;
                if (this.f26957c == null || !this.f26957c.equals(str)) {
                    this.f26955a.m42687g().mo42641a("$android_urban_airship_channel_id", str);
                    this.f26957c = str;
                }
            }
        } catch (ClassNotFoundException e) {
            C8435f.m42386d(f26953e, "Airship SDK not found but Urban Airship is integrated on Mixpanel", e);
        } catch (IllegalAccessException e2) {
            C8435f.m42384e(f26953e, "method invocation failed", e2);
        } catch (NoSuchMethodException e3) {
            C8435f.m42384e(f26953e, "Airship SDK class exists but methods do not", e3);
        } catch (InvocationTargetException e4) {
            C8435f.m42384e(f26953e, "method invocation failed", e4);
        } catch (Exception e5) {
            C8435f.m42384e(f26953e, "Error setting Airship people property", e5);
        }
    }

    /* renamed from: c */
    private void m42823c() {
        try {
            Object invoke = Class.forName("com.appboy.Appboy").getMethod("getInstance", Context.class).invoke(null, this.f26956b);
            String str = (String) invoke.getClass().getMethod("getDeviceId", new Class[0]).invoke(invoke, new Object[0]);
            Object invoke2 = invoke.getClass().getMethod("getCurrentUser", new Class[0]).invoke(invoke, new Object[0]);
            if (invoke2 == null) {
                C8435f.m42387d(f26953e, "Make sure Braze is initialized properly before Mixpanel.");
                return;
            }
            String str2 = (String) invoke2.getClass().getMethod("getUserId", new Class[0]).invoke(invoke2, new Object[0]);
            if (str != null && !str.isEmpty()) {
                this.f26955a.m42710b(str, this.f26955a.m42705c());
                this.f26955a.m42687g().mo42641a("$braze_device_id", str);
            }
            if (str2 != null && !str2.isEmpty()) {
                this.f26955a.m42710b(str2, this.f26955a.m42705c());
                this.f26955a.m42687g().mo42641a("$braze_external_id", str2);
            }
        } catch (ClassNotFoundException e) {
            C8435f.m42386d(f26953e, "Braze SDK not found but Braze is integrated on Mixpanel", e);
        } catch (IllegalAccessException e2) {
            C8435f.m42384e(f26953e, "method invocation failed", e2);
        } catch (NoSuchMethodException e3) {
            C8435f.m42384e(f26953e, "Braze SDK class exists but methods do not", e3);
        } catch (InvocationTargetException e4) {
            C8435f.m42384e(f26953e, "method invocation failed", e4);
        } catch (Exception e5) {
            C8435f.m42384e(f26953e, "Error setting braze people properties", e5);
        }
    }
}
