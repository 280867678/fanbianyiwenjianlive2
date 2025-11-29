package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.framework.C15971b;
import com.umeng.commonsdk.framework.C15973d;
import com.umeng.commonsdk.framework.C15976e;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.internal.C15987c;
import com.umeng.commonsdk.internal.C15988d;
import com.umeng.commonsdk.statistics.p407a.C16138j;

/* renamed from: com.umeng.commonsdk.d */
/* loaded from: classes3.dex */
public class C15968d {

    /* renamed from: a */
    private static boolean f49569a;

    /* renamed from: a */
    public static synchronized void m24688a(final Context context) {
        synchronized (C15968d.class) {
            if (context != null) {
                try {
                    if (!f49569a) {
                        new Thread(new Runnable() { // from class: com.umeng.commonsdk.d.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    String a = C15973d.m24674a(context);
                                    String packageName = context.getPackageName();
                                    if (!TextUtils.isEmpty(a) && !TextUtils.isEmpty(packageName) && a.equals(packageName) && C15970a.m24686a(context, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                                        C15971b.m24681a(context, C15987c.f49629m, C15988d.m24619a(context).m24620a(), null);
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        }).start();
                        f49569a = true;
                    }
                } catch (Throwable th) {
                    C16138j.m23888c(C15976e.f49582d, "e is " + th.getMessage());
                }
            }
        }
    }
}
