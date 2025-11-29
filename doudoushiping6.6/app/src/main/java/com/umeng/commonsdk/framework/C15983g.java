package com.umeng.commonsdk.framework;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.framework.g */
/* loaded from: classes3.dex */
public class C15983g {

    /* renamed from: a */
    private static HandlerThread f49610a = null;

    /* renamed from: b */
    private static Handler f49611b = null;

    /* renamed from: c */
    private static C15977f f49612c = null;

    /* renamed from: d */
    private static Object f49613d = new Object();

    /* renamed from: e */
    private static final int f49614e = 768;

    /* renamed from: f */
    private static final int f49615f = 769;

    /* renamed from: g */
    private static final int f49616g = 770;

    /* renamed from: a */
    public static void m24631a(Context context, int i, UMLogDataProtocol uMLogDataProtocol, Object obj) {
        if (context == null || uMLogDataProtocol == null) {
            C16138j.m23897b("--->>> Context or UMLogDataProtocol parameter cannot be null!");
            return;
        }
        C15976e.m24652a(context.getApplicationContext());
        if (C15976e.m24653a(i, uMLogDataProtocol)) {
            if (f49610a == null || f49611b == null) {
                m24624e();
            }
            try {
                if (f49611b != null) {
                    if (f49612c == null) {
                        synchronized (f49613d) {
                            C15973d.m24662f(context);
                            f49612c = new C15977f(context, f49611b);
                        }
                    }
                    Message obtainMessage = f49611b.obtainMessage();
                    obtainMessage.what = 768;
                    obtainMessage.arg1 = i;
                    obtainMessage.obj = obj;
                    f49611b.sendMessage(obtainMessage);
                }
            } catch (Throwable th) {
                C16030ag.m24421a(C15976e.m24655a(), th);
            }
        }
    }

    private C15983g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m24625d() {
        C16138j.m23897b("--->>> autoProcess Enter...");
        Context a = C15976e.m24655a();
        if (a != null) {
            long a2 = C15970a.m24687a(a);
            UMLogDataProtocol a3 = C15976e.m24651a("analytics");
            JSONObject jSONObject = null;
            int i = 0;
            try {
                if (!(!C15970a.m24686a(a, UMLogDataProtocol.UMBusinessType.U_DPLUS) || a3 == null || (jSONObject = a3.mo22954a(a2)) == null)) {
                    i = jSONObject.toString().getBytes().length;
                }
                if (jSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("header", new JSONObject());
                    jSONObject2.put(C16398a.f51310e, new JSONObject());
                    if (jSONObject != null && i > 0) {
                        jSONObject2 = m24629a(m24629a(jSONObject2, jSONObject.optJSONObject("header"), "header"), jSONObject.optJSONObject(C16398a.f51310e), C16398a.f51310e);
                    }
                    if (jSONObject2 != null && C15970a.m24684a(a, jSONObject2.optJSONObject("header"), jSONObject2.optJSONObject(C16398a.f51310e)) != null && jSONObject != null) {
                        a3.mo22952a(jSONObject);
                    }
                }
            } catch (Throwable th) {
                C16030ag.m24421a(a, th);
            }
        }
    }

    /* renamed from: a */
    private static JSONObject m24629a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        String str2;
        Context a = C15976e.m24655a();
        if (!(jSONObject == null || jSONObject2 == null)) {
            try {
                if (jSONObject.opt(str) != null && (jSONObject.opt(str) instanceof JSONObject)) {
                    JSONObject jSONObject3 = (JSONObject) jSONObject.opt(str);
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        if (!(next == null || !(next instanceof String) || (str2 = next) == null || jSONObject2.opt(str2) == null)) {
                            try {
                                jSONObject3.put(str2, jSONObject2.opt(str2));
                            } catch (Exception e) {
                                C16030ag.m24421a(a, e);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                C16030ag.m24421a(a, th);
            }
        }
        return jSONObject;
    }

    /* renamed from: e */
    private static synchronized void m24624e() {
        synchronized (C15983g.class) {
            C16138j.m23897b("--->>> Dispatch: init Enter...");
            if (f49610a == null) {
                f49610a = new HandlerThread("work_thread");
                f49610a.start();
                if (f49611b == null) {
                    f49611b = new Handler(f49610a.getLooper()) { // from class: com.umeng.commonsdk.framework.g.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            switch (message.what) {
                                case 768:
                                    C15983g.m24627b(message);
                                    return;
                                case C15983g.f49615f /* 769 */:
                                    C15983g.m24625d();
                                    return;
                                case C15983g.f49616g /* 770 */:
                                    C15983g.m24622g();
                                    return;
                                default:
                                    return;
                            }
                        }
                    };
                }
            }
            C16138j.m23897b("--->>> Dispatch: init Exit...");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m24627b(Message message) {
        int i = message.arg1;
        Object obj = message.obj;
        UMLogDataProtocol a = C15976e.m24651a(C15976e.m24654a(i));
        if (a != null) {
            C16138j.m23897b("--->>> dispatch:handleEvent: call back workEvent with msg type [ 0x" + Integer.toHexString(i) + "]");
            a.mo22951a(obj, i);
        }
    }

    /* renamed from: f */
    private static void m24623f() {
        if (f49610a != null) {
            f49610a = null;
        }
        if (f49611b != null) {
            f49611b = null;
        }
        if (f49612c != null) {
            f49612c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m24622g() {
        if (f49612c != null && f49610a != null) {
            C15977f.m24650a();
            C16138j.m23897b("--->>> handleQuit: Quit dispatch thread.");
            f49610a.quit();
            m24623f();
        }
    }

    /* renamed from: a */
    public static void m24632a() {
        Handler handler = f49611b;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = f49616g;
            f49611b.sendMessage(obtainMessage);
        }
    }
}
