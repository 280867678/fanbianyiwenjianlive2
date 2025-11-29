package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.framework.C15973d;
import com.umeng.commonsdk.framework.C15976e;
import com.umeng.commonsdk.internal.C15987c;
import com.umeng.commonsdk.internal.C15990f;
import com.umeng.commonsdk.internal.utils.C15997f;
import com.umeng.commonsdk.internal.utils.C16001g;
import com.umeng.commonsdk.internal.utils.C16004h;
import com.umeng.commonsdk.internal.utils.C16013n;
import com.umeng.commonsdk.internal.utils.C16018p;
import com.umeng.commonsdk.proguard.C16020a;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.proguard.C16035ak;
import com.umeng.commonsdk.stateless.C16093a;
import com.umeng.commonsdk.stateless.C16101c;
import com.umeng.commonsdk.stateless.C16108g;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import com.umeng.socialize.net.utils.C16443b;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.c */
/* loaded from: classes3.dex */
public class C15965c {

    /* renamed from: a */
    private static boolean f49565a;

    /* renamed from: b */
    private static boolean f49566b;

    /* renamed from: a */
    public static void m24691a(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            m24689c(applicationContext);
            m24690b(applicationContext);
        }
    }

    /* renamed from: b */
    private static synchronized void m24690b(final Context context) {
        synchronized (C15965c.class) {
            if (context != null) {
                try {
                    if (!f49566b) {
                        String a = C15973d.m24674a(context);
                        String packageName = context.getPackageName();
                        if (!TextUtils.isEmpty(a) && !TextUtils.isEmpty(packageName) && a.equals(packageName)) {
                            new Thread(new Runnable() { // from class: com.umeng.commonsdk.c.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        JSONObject b = C16035ak.m24412b(context);
                                        if (b != null && b.length() > 0) {
                                            C16108g.m24058a(context, context.getFilesDir() + "/" + C16101c.f50080e + "/" + Base64.encodeToString(C15987c.f49630n.getBytes(), 0), 10);
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("lbs", b);
                                            JSONObject jSONObject2 = new JSONObject();
                                            jSONObject2.put(C16443b.f51506r, jSONObject);
                                            C16093a aVar = new C16093a();
                                            aVar.m24161a(context, aVar.m24162a(context), jSONObject2, C15987c.f49630n);
                                        }
                                    } catch (Exception e) {
                                        C16030ag.m24421a(context, e);
                                    }
                                }
                            }).start();
                        }
                        f49566b = true;
                    }
                } catch (Throwable th) {
                    C16030ag.m24421a(context, th);
                }
            }
        }
    }

    /* renamed from: c */
    private static synchronized void m24689c(final Context context) {
        synchronized (C15965c.class) {
            if (context != null) {
                try {
                    if (!f49565a) {
                        new Thread(new Runnable() { // from class: com.umeng.commonsdk.c.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    String a = C15973d.m24674a(context);
                                    String packageName = context.getPackageName();
                                    if (!TextUtils.isEmpty(a) && !TextUtils.isEmpty(packageName) && a.equals(packageName)) {
                                        try {
                                            C16020a.m24451a(context);
                                        } catch (Exception e) {
                                            C16138j.m23888c(C15976e.f49582d, "e is " + e);
                                        }
                                        C16035ak.m24413a(context);
                                        if (!C16004h.m24530a(context).m24531a()) {
                                            C16004h.m24530a(context).m24529b();
                                        }
                                        try {
                                            C16018p.m24455b(context);
                                        } catch (Exception e2) {
                                            C16138j.m23888c(C15976e.f49582d, "e is " + e2);
                                        }
                                        try {
                                            C15997f.m24548n(context);
                                        } catch (Exception e3) {
                                            C16138j.m23888c(C15976e.f49582d, "e is " + e3);
                                        }
                                        try {
                                            C15997f.m24566d(context);
                                        } catch (Exception e4) {
                                            C16138j.m23888c(C15976e.f49582d, "e is " + e4);
                                        }
                                        try {
                                            C16013n.m24484b(context);
                                        } catch (Exception e5) {
                                            C16138j.m23888c(C15976e.f49582d, "e is " + e5);
                                        }
                                        try {
                                            C15990f.m24613b(context);
                                        } catch (Exception e6) {
                                            C16138j.m23888c(C15976e.f49582d, "e is " + e6);
                                        }
                                        try {
                                            C15990f.m24610c(context);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                } catch (Throwable th) {
                                    C16030ag.m24421a(context, th);
                                }
                            }
                        }).start();
                        if (!C16001g.m24540a(context).m24541a()) {
                            C16001g.m24540a(context).m24537b();
                        }
                        f49565a = true;
                    }
                } catch (Throwable th) {
                    C16138j.m23888c(C15976e.f49582d, "e is " + th.getMessage());
                    C16030ag.m24421a(context, th);
                }
            }
        }
    }
}
