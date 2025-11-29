package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.util.Pair;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6497fw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.xiaomi.push.service.p */
/* loaded from: classes2.dex */
public class C6737p {

    /* renamed from: a */
    private static final Map<String, byte[]> f26081a = new HashMap();

    /* renamed from: a */
    private static ArrayList<Pair<String, byte[]>> f26080a = new ArrayList<>();

    /* renamed from: a */
    public static void m469a(Context context, int i, String str) {
        synchronized (f26081a) {
            for (String str2 : f26081a.keySet()) {
                m468a(context, str2, f26081a.get(str2), i, str);
            }
            f26081a.clear();
        }
    }

    /* renamed from: a */
    public static void m468a(Context context, String str, byte[] bArr, int i, String str2) {
        Intent intent = new Intent("com.xiaomi.mipush.ERROR");
        intent.setPackage(str);
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mipush_error_code", i);
        intent.putExtra("mipush_error_msg", str2);
        context.sendBroadcast(intent, C6747y.m430a(str));
    }

    /* renamed from: a */
    public static void m467a(XMPushService xMPushService) {
        try {
            synchronized (f26081a) {
                for (String str : f26081a.keySet()) {
                    C6747y.m433a(xMPushService, str, f26081a.get(str));
                }
                f26081a.clear();
            }
        } catch (C6497fw e) {
            AbstractC6188c.m3163d("fail to deal with pending register request. " + e);
            xMPushService.m888a(10, e);
        }
    }

    /* renamed from: a */
    public static void m466a(String str, byte[] bArr) {
        synchronized (f26081a) {
            f26081a.put(str, bArr);
        }
    }

    /* renamed from: b */
    public static void m465b(XMPushService xMPushService) {
        ArrayList<Pair<String, byte[]>> arrayList;
        try {
            synchronized (f26080a) {
                arrayList = f26080a;
                f26080a = new ArrayList<>();
            }
            boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
            Iterator<Pair<String, byte[]>> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Pair<String, byte[]> next = it2.next();
                C6747y.m433a(xMPushService, (String) next.first, (byte[]) next.second);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        } catch (C6497fw e) {
            AbstractC6188c.m3163d("meet error when process pending message. " + e);
            xMPushService.m888a(10, e);
        }
    }

    /* renamed from: b */
    public static void m464b(String str, byte[] bArr) {
        synchronized (f26080a) {
            f26080a.add(new Pair<>(str, bArr));
            if (f26080a.size() > 50) {
                f26080a.remove(0);
            }
        }
    }
}
